package com.cnatii.mom.common.core.utils;


import cn.hutool.extra.qrcode.BufferedImageLuminanceSource;
import com.google.zxing.*;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.HybridBinarizer;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;


/**
 * @Author: fyname
 * @CreateTime: 2023-10-13  21:45
 * @Description:
 * @Version: 1.0
 */
@Slf4j
public final class QRCodeCreateUtil {

    private static final int BLACK = 0xff000000;
    private static final int WHITE = 0xFFFFFFFF;

    /**
     * 仅生成二维码，返回二维码图片网络地址，可直接扫码访问
     *
     * @param contents：内容
     * @param UPLOAD_PATH_PREFIX 二维码存放地址
     * @return
     */
    public static File getQRCode(String contents, String UPLOAD_PATH_PREFIX) {
        String ftpPath = "";
        // 生成二维码的格式
        String filePostfix = "png";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMDD");
        String today = sdf.format(new Date());//以日期分文件夹
        // 二维码图片名
        String fileName = UUID.randomUUID().toString().replace("-", "") + "." + filePostfix;
        //创建文件夹
        try {
            // 配置中配置
            File file = new File(UPLOAD_PATH_PREFIX);
            // 如果文件夹不存在就新建一个文件夹
            if (!file.exists() && !file.isDirectory()) {
                if (file.mkdirs() == false) {
                    return null;
                } else {
                    ftpPath = file.getPath();
                }
                // 如果存在就取得本地址
            } else {
                ftpPath = file.getPath();
            }
        } catch (Exception e) {
            log.error("", e);
        }
        // 保存文件的路径
        String fileUrl = ftpPath + "\\" + fileName;
        File file = new File(fileUrl);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        Hashtable hints = new Hashtable();
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");

        // 生成QRCode二维码
        encode(contents, file, filePostfix, BarcodeFormat.QR_CODE, 650, 650, hints);
        // 返回二维码地址
        return file;
    }

    /**
     * 生成QRCode二维码的数据流<br>
     * 在编码时需要将com.google.zxing.qrcode.encoder.Encoder.java中的<br>
     * static final String DEFAULT_BYTE_MODE_ENCODING = "ISO8859-1";<br>
     * 修改为UTF-8，否则中文编译后解析不了<br>
     *
     * @param contents 二维码的内容
     *                 //     * @param file 二维码保存的路径，如：C://test_QR_CODE.png
     *                 //     * @param filePostfix 生成二维码图片的格式：png,jpeg,gif等格式
     * @param format   qrcode码的生成格式
     * @param width    图片宽度
     * @param height   图片高度
     */
    public static String encodeStream(String contents, BarcodeFormat format, int width, int height) {

        String base64Img = "";
        try {
            BitMatrix bitMatrix = new MultiFormatWriter().encode(contents, format, width, height);
            BufferedImage image = toBufferedImage(bitMatrix);

            ByteArrayOutputStream os = new ByteArrayOutputStream();
            Base64 base64 = new Base64();
            ImageIO.write(image, "png", os);
            base64Img = new String(base64.encode(os.toByteArray()));
        } catch (Exception e) {
            log.error("", e);
        }
        return base64Img;
    }


    /**
     * 生成QRCode二维码<br>
     * 在编码时需要将com.google.zxing.qrcode.encoder.Encoder.java中的<br>
     * static final String DEFAULT_BYTE_MODE_ENCODING = "ISO8859-1";<br>
     * 修改为UTF-8，否则中文编译后解析不了<br>
     *
     * @param contents    二维码的内容
     * @param file        二维码保存的路径，如：C://test_QR_CODE.png
     * @param filePostfix 生成二维码图片的格式：png,jpeg,gif等格式
     * @param format      qrcode码的生成格式
     * @param width       图片宽度
     * @param height      图片高度
     * @param hints
     */
    public static void encode(String contents, File file, String filePostfix, BarcodeFormat format, int width, int height, Map<EncodeHintType, ?> hints) {
        try {
            BitMatrix bitMatrix = new MultiFormatWriter().encode(contents, format, width, height, hints);
            writeToFile(bitMatrix, filePostfix, file);
        } catch (Exception e) {
            log.error("", e);
        }
    }

    /**
     * 生成二维码图片<br>
     *
     * @param matrix
     * @param format 图片格式
     * @param file   生成二维码图片位置
     * @throws IOException
     */
    public static void writeToFile(BitMatrix matrix, String format, File file) throws IOException {
        BufferedImage image = toBufferedImage(matrix);
        ImageIO.write(image, format, file);
    }

    /**
     * 生成二维码内容<br>
     *
     * @param matrix
     * @return
     */
    public static BufferedImage toBufferedImage(BitMatrix matrix) {
        int width = matrix.getWidth();
        int height = matrix.getHeight();
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                image.setRGB(x, y, matrix.get(x, y) == true ? BLACK : WHITE);
            }
        }
        return image;
    }

    /**
     * 解析QRCode二维码
     */
    @SuppressWarnings("unchecked")
    public static String decode(String filePath) {

        String resultStr = "";
        try {
            BufferedImage image;
            try {
                File imageFile = new File(filePath);
                image = ImageIO.read(imageFile);
                if (image == null) {
                    System.out.println("Could not decode image");
                }
                BufferedImageLuminanceSource source = new BufferedImageLuminanceSource(image);
                BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));
                Result result;
                @SuppressWarnings("rawtypes")
                Hashtable hints = new Hashtable();
                //解码设置编码方式为：utf-8
                hints.put(DecodeHintType.CHARACTER_SET, "utf-8");
                result = new MultiFormatReader().decode(bitmap, hints);
                resultStr = result.getText();
                System.out.println(resultStr);
            } catch (IOException ioe) {
                System.out.println("二维码解析失败");
            } catch (ReaderException re) {
                System.out.println("二维码解析失败");
            }
        } catch (Exception ex) {
            System.out.println("二维码解析失败");
        }
        return resultStr;
    }

}