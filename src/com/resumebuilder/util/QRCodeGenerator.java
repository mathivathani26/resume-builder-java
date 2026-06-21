package com.resumebuilder.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.awt.image.BufferedImage;

/**
 * Generates QR codes for portfolio/GitHub/LinkedIn links using ZXing library.
 */
public class QRCodeGenerator {

    public static BufferedImage generateQRCode(String text, int size) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        try {
            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(text, BarcodeFormat.QR_CODE, size, size);
            return MatrixToImageWriter.toBufferedImage(matrix);
        } catch (WriterException e) {
            System.err.println("QR generation error: " + e.getMessage());
            return null;
        }
    }
}
