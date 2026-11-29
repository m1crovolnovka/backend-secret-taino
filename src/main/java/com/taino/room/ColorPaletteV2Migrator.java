package com.taino.room;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

/**
 * One-shot: reassign unique, updated palette colors to every participant in every room.
 */
@Component
@Order(100)
public class ColorPaletteV2Migrator implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(ColorPaletteV2Migrator.class);
    private static final String FLAG = "color_palette_v4_100_swatches";

    private final JdbcTemplate jdbc;
    private final RoomService roomService;

    public ColorPaletteV2Migrator(JdbcTemplate jdbc, RoomService roomService) {
        this.jdbc = jdbc;
        this.roomService = roomService;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            Boolean done = jdbc.queryForObject(
                    "select exists(select 1 from app_flags where flag = ?)",
                    Boolean.class,
                    FLAG
            );
            if (Boolean.TRUE.equals(done)) {
                return;
            }
        } catch (Exception ex) {
            log.warn("app_flags not ready yet, skip color rebalance: {}", ex.getMessage());
            return;
        }

        int changed = roomService.rebalanceAllMemberColors();
        jdbc.update("insert into app_flags(flag) values (?)", FLAG);
        log.info("Color palette v2 rebalance done, members updated={}", changed);
    }
}
