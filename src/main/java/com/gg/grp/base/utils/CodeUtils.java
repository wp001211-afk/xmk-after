package com.gg.grp.base.utils;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
import com.google.zxing.qrcode.QRCodeWriter;
import lombok.extern.slf4j.Slf4j;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 条形码生成工具类
 * @author rmx
 */
@Slf4j
public class CodeUtils {

    /**
     * 生成Code128条形码并返回Base64编码
     * @param content 条形码内容
     * @param width 条形码宽度
     * @param height 条形码高度
     * @return Base64编码的条形码图片
     */
    public static String generateCode128Barcode(String content, int width, int height) {
        try {
            // 设置条形码参数
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 0);

            // 创建Code128条形码
            Code128Writer writer = new Code128Writer();
            BitMatrix bitMatrix = writer.encode(content, BarcodeFormat.CODE_128, width, height, hints);

            // 转换为BufferedImage
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    image.setRGB(x, y, bitMatrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF);
                }
            }

            // 转换为Base64
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "PNG", baos);
            byte[] imageBytes = baos.toByteArray();
            
            return Base64.getEncoder().encodeToString(imageBytes);

        } catch (WriterException | IOException e) {
            log.error("生成条形码失败：{}", e.getMessage(), e);
            throw new RuntimeException("生成条形码失败", e);
        }
    }

    /**
     * 生成Code128条形码（默认尺寸）
     * @param content 条形码内容
     * @return Base64编码的条形码图片
     */
    public static String generateCode128Barcode(String content) {
        return generateCode128Barcode(content, 300, 100);
    }

    /**
     * 生成二维码并返回Base64编码
     * @param content 二维码内容
     * @param width 二维码宽度
     * @param height 二维码高度
     * @return Base64编码的二维码图片
     */
    public static String generateQRCode(String content, int width, int height) {
        try {
            // 设置二维码参数
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.ERROR_CORRECTION, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.M);
            hints.put(EncodeHintType.MARGIN, 2);

            // 创建二维码
            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, width, height, hints);

            // 转换为BufferedImage
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics2D graphics = image.createGraphics();
            graphics.setColor(Color.WHITE);
            graphics.fillRect(0, 0, width, height);
            graphics.setColor(Color.BLACK);

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    if (bitMatrix.get(x, y)) {
                        graphics.fillRect(x, y, 1, 1);
                    }
                }
            }
            graphics.dispose();

            // 转换为Base64
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "PNG", baos);
            byte[] imageBytes = baos.toByteArray();

            return Base64.getEncoder().encodeToString(imageBytes);

        } catch (WriterException | IOException e) {
            log.error("生成二维码失败：{}", e.getMessage(), e);
            throw new RuntimeException("生成二维码失败", e);
        }
    }

    /**
     * 生成二维码（默认尺寸）
     * @param content 二维码内容
     * @return Base64编码的二维码图片
     */
    public static String generateQRCode(String content) {
        return generateQRCode(content, 300, 300);
    }

    /**
     * 批量生成条形码，竖向排列，适合打印
     * @param contents 条形码内容列表
     * @param barcodeWidth 单个条形码宽度
     * @param barcodeHeight 单个条形码高度
     * @param spacing 条形码之间的间隔
     * @return Base64编码的批量条形码图片
     */
    public static String generateBatchBarcode(List<String> contents, int barcodeWidth, int barcodeHeight, int spacing) {
        try {
            if (contents == null || contents.isEmpty()) {
                throw new IllegalArgumentException("条形码内容列表不能为空");
            }

            // 文本高度预留空间
            int textHeight = 20;
            // 计算总图片尺寸，为每个条形码增加文本空间
            int itemHeight = barcodeHeight + textHeight;
            int totalHeight = contents.size() * itemHeight + (contents.size() - 1) * spacing + 20; // 顶部和底部留白
            int totalWidth = barcodeWidth + 40; // 左右留白

            // 创建总图片
            BufferedImage totalImage = new BufferedImage(totalWidth, totalHeight, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = totalImage.createGraphics();
            
            // 设置白色背景
            g2d.setColor(Color.WHITE);
            g2d.fillRect(0, 0, totalWidth, totalHeight);
            
            // 设置抗锯齿
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            // 设置条形码参数
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 0);

            Code128Writer writer = new Code128Writer();
            int currentY = 10; // 顶部留白
            int barcodeX = 20; // 左侧留白

            // 为每个内容生成条形码
            for (int i = 0; i < contents.size(); i++) {
                String content = contents.get(i);
                
                // 生成单个条形码
                BitMatrix bitMatrix = writer.encode(content, BarcodeFormat.CODE_128, barcodeWidth, barcodeHeight, hints);
                
                // 绘制条形码到总图片上
                for (int x = 0; x < barcodeWidth; x++) {
                    for (int y = 0; y < barcodeHeight; y++) {
                        if (bitMatrix.get(x, y)) {
                            totalImage.setRGB(barcodeX + x, currentY + y, 0xFF000000); // 黑色
                        }
                    }
                }
                
                // 在条形码下方绘制文本
                Font font = new Font("SimSun", Font.PLAIN, 10); // 使用宋体字体
                g2d.setFont(font);
                g2d.setColor(Color.BLACK);
                FontMetrics fm = g2d.getFontMetrics();
                
                // 分割文本：资产编号和资产名称分开显示
                String[] parts = content.split(",", 2);
                String assetCode = parts.length > 0 ? parts[0] : content;
//                String assetName = "";
                
                // 绘制资产编号
                int codeWidth = fm.stringWidth(assetCode);
                int codeX = barcodeX + (barcodeWidth - codeWidth) / 2;
                int codeY = currentY + barcodeHeight + 12;
                g2d.drawString(assetCode, codeX, codeY);
                
                // 绘制资产名称
//                if (!assetName.isEmpty()) {
//                    String displayName = assetName.length() > 25 ? assetName.substring(0, 25) + "..." : assetName;
//                    int nameWidth = fm.stringWidth(displayName);
//                    int nameX = barcodeX + (barcodeWidth - nameWidth) / 2;
//                    int nameY = codeY + 12;
//                    g2d.drawString(displayName, nameX, nameY);
//                }
                
                // 移动到下一个条形码位置
                currentY += itemHeight + spacing;
            }

            g2d.dispose();

            // 转换为Base64
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(totalImage, "PNG", baos);
            byte[] imageBytes = baos.toByteArray();
            
            return Base64.getEncoder().encodeToString(imageBytes);

        } catch (WriterException | IOException e) {
            log.error("生成批量条形码失败：{}", e.getMessage(), e);
            throw new RuntimeException("生成批量条形码失败", e);
        }
    }

    /**
     * 批量生成条形码（默认尺寸和间隔）
     * @param contents 条形码内容列表
     * @return Base64编码的批量条形码图片
     */
    public static String generateBatchBarcode(List<String> contents) {
        return generateBatchBarcode(contents, 350, 60, 20);
    }

} 