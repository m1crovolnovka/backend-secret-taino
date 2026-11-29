package com.taino.image;

import com.taino.common.ApiException;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ImageProcessorTest {

    private final ImageProcessor processor = new ImageProcessor();

    @Test
    void reencodesJpegAndStripsToRgb() throws Exception {
        byte[] png = samplePng(40, 30);
        ImageProcessor.ProcessedImage out = processor.process(png, "image/png");

        assertEquals("image/jpeg", out.mimeType());
        assertEquals(40, out.width());
        assertEquals(30, out.height());
        assertTrue(out.content().length > 0);
        assertEquals("image/jpeg", ImageProcessor.sniffMime(out.content()));
    }

    @Test
    void rejectsNonImage() {
        ApiException ex = assertThrows(ApiException.class,
                () -> processor.process("not-an-image".getBytes(), "text/plain"));
        assertEquals("IMAGE_TYPE", ex.getCode());
    }

    @Test
    void downscalesLargeImage() throws Exception {
        byte[] png = samplePng(2000, 1000);
        ImageProcessor.ProcessedImage out = processor.process(png, "image/png");
        assertTrue(out.width() <= ImageProcessor.MAX_EDGE);
        assertTrue(out.height() <= ImageProcessor.MAX_EDGE);
    }

    @Test
    void acceptsWebpWithoutImageIoDecoder() {
        byte[] webp = sampleVp8xWebp(320, 240);
        ImageProcessor.ProcessedImage out = processor.process(webp, "image/webp");
        assertEquals("image/webp", out.mimeType());
        assertEquals(320, out.width());
        assertEquals(240, out.height());
        assertEquals(webp.length, out.content().length);
    }

    private static byte[] samplePng(int w, int h) throws Exception {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                img.setRGB(x, y, (x * 7 + y * 13) & 0xFFFFFF);
            }
        }
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(img, "png", baos);
        return baos.toByteArray();
    }

    /** Minimal RIFF/WEBP with VP8X chunk (canvas size = w-1 / h-1 encoded). */
    private static byte[] sampleVp8xWebp(int w, int h) {
        int canvasW = w - 1;
        int canvasH = h - 1;
        byte[] payload = new byte[
                4 + 4 // RIFF + size
                        + 4 // WEBP
                        + 4 + 4 + 10 // VP8X header+size+data
        ];
        // RIFF
        payload[0] = 'R';
        payload[1] = 'I';
        payload[2] = 'F';
        payload[3] = 'F';
        int riffSize = payload.length - 8;
        payload[4] = (byte) (riffSize & 0xFF);
        payload[5] = (byte) ((riffSize >> 8) & 0xFF);
        payload[6] = (byte) ((riffSize >> 16) & 0xFF);
        payload[7] = (byte) ((riffSize >> 24) & 0xFF);
        payload[8] = 'W';
        payload[9] = 'E';
        payload[10] = 'B';
        payload[11] = 'P';
        payload[12] = 'V';
        payload[13] = 'P';
        payload[14] = '8';
        payload[15] = 'X';
        payload[16] = 10;
        payload[17] = 0;
        payload[18] = 0;
        payload[19] = 0;
        // flags + reserved
        payload[20] = 0;
        payload[21] = 0;
        payload[22] = 0;
        payload[23] = 0;
        payload[24] = (byte) (canvasW & 0xFF);
        payload[25] = (byte) ((canvasW >> 8) & 0xFF);
        payload[26] = (byte) ((canvasW >> 16) & 0xFF);
        payload[27] = (byte) (canvasH & 0xFF);
        payload[28] = (byte) ((canvasH >> 8) & 0xFF);
        payload[29] = (byte) ((canvasH >> 16) & 0xFF);
        return payload;
    }
}
