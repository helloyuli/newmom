package com.cnatii.mom.common.core.utils;

import java.util.Base64;

/**
 * Base64工具类
 *
 * @author WangY
 * @date 2024/10/08
 */
public class Base64Util {
    private static final int BASELENGTH = 128;
    private static final int LOOKUPLENGTH = 64;
    private static final int TWENTYFOURBITGROUP = 24;
    private static final int EIGHTBIT = 8;
    private static final int SIXTEENBIT = 16;
    private static final int FOURBYTE = 4;
    private static final int SIGN = -128;
    private static char PAD = '=';
    private static byte[] base64Alphabet = new byte[BASELENGTH];
    private static char[] lookUpBase64Alphabet = new char[LOOKUPLENGTH];

    static {
        for (int i = 0; i < BASELENGTH; ++i) {
            base64Alphabet[i] = -1;
        }
        for (int i = 'Z'; i >= 'A'; i--) {
            base64Alphabet[i] = (byte) (i - 'A');
        }
        for (int i = 'z'; i >= 'a'; i--) {
            base64Alphabet[i] = (byte) (i - 'a' + 26);
        }
        for (int i = '9'; i >= '0'; i--) {
            base64Alphabet[i] = (byte) (i - '0' + 52);
        }
        base64Alphabet['+'] = 62;
        base64Alphabet['/'] = 63;
        for (int i = 0; i <= 25; i++) {
            lookUpBase64Alphabet[i] = (char) ('A' + i);
        }
        for (int i = 26, j = 0; i <= 51; i++, j++) {
            lookUpBase64Alphabet[i] = (char) ('a' + j);
        }
        for (int i = 52, j = 0; i <= 61; i++, j++) {
            lookUpBase64Alphabet[i] = (char) ('0' + j);
        }
        lookUpBase64Alphabet[62] = (char) '+';
        lookUpBase64Alphabet[63] = (char) '/';
    }

    private static boolean isWhiteSpace(char octect) {
        return (octect == 0x20 || octect == 0xd || octect == 0xa || octect == 0x9);
    }

    private static boolean isPad(char octect) {
        return (octect == PAD);
    }

    private static boolean isData(char octect) {
        return (octect < BASELENGTH && base64Alphabet[octect] != -1);
    }

    /**
     * 把64位byte数组转换成String
     * 请使用 {@link java.util.Base64#getEncoder()} 代替
     */
    @Deprecated
    public static String encode(byte[] binaryData) {
        throw new UnsupportedOperationException("请使用 java.util.Base64.getEncoder() 代替");
    }

    /**
     * 把Base64位编码转换成byte数组
     */
    @Deprecated
    public static byte[] decode(String encoded) {
        throw new UnsupportedOperationException("请使用 java.util.Base64.getDecoder() 代替");
    }

    /**
     * 获取数据
     *
     * @param d3           d3
     * @param d4           d4
     * @param b2           b2
     * @param i            我
     * @param decodedData  解码数据
     * @param encodedIndex 编码索引
     * @param b1           b1
     * @return {@link byte[] }
     */
    private static byte[] getData(char d3, char d4, byte b2, int i, byte[] decodedData, int encodedIndex, byte b1) {
        if (isPad(d3) && isPad(d4)) {
            return getD3PadReturn(b2, i, decodedData, encodedIndex, b1);
        } else if (!isPad(d3) && isPad(d4)) {
            return getD4PadReturn(d3, i, decodedData, encodedIndex, b1, b2);
        } else {
            return null;
        }
    }

    /**
     * 获得d4返回
     *
     * @param d3           d3
     * @param i            我
     * @param decodedData  解码数据
     * @param encodedIndex 编码索引
     * @param b1           b1
     * @param b2           b2
     * @return {@link byte[] }
     */
    private static byte[] getD4PadReturn(char d3, int i, byte[] decodedData, int encodedIndex, byte b1, byte b2) {
        byte b3;
        b3 = base64Alphabet[d3];
        if ((b3 & 0x3) != 0)// last 2 bits should be zero
        {
            return null;
        }
        byte[] tmp = new byte[i * 3 + 2];
        System.arraycopy(decodedData, 0, tmp, 0, i * 3);
        tmp[encodedIndex++] = (byte) (b1 << 2 | b2 >> 4);
        tmp[encodedIndex] = (byte) (((b2 & 0xf) << 4) | ((b3 >> 2) & 0xf));
        return tmp;
    }

    /**
     * 获取d3返回
     *
     * @param b2           b2
     * @param i            我
     * @param decodedData  解码数据
     * @param encodedIndex 编码索引
     * @param b1           b1
     * @return {@link byte[] }
     */
    private static byte[] getD3PadReturn(byte b2, int i, byte[] decodedData, int encodedIndex, byte b1) {
        if ((b2 & 0xf) != 0){// last 4 bits should be zero
            return null;
        }
        byte[] tmp = new byte[i * 3 + 1];
        System.arraycopy(decodedData, 0, tmp, 0, i * 3);
        tmp[encodedIndex] = (byte) (b1 << 2 | b2 >> 4);
        return tmp;
    }

    /**
     * remove WhiteSpace from MIME containing encoded Base64Util data.
     *
     * @param data the byte array of base64 data (with WS)
     * @return the new length
     */
    private static int removeWhiteSpace(char[] data) {
        if (data == null) {
            return 0;
        }
        // count characters that's not whitespace
        int newSize = 0;
        int len = data.length;
        for (int i = 0; i < len; i++) {
            if (!isWhiteSpace(data[i])) {
                data[newSize++] = data[i];
            }
        }
        return newSize;
    }

    public static final Base64.Encoder BASE64_ENCODER = Base64.getEncoder();

    public static final Base64.Decoder BASE64_DECODER = Base64.getDecoder();

    /**
     * base64加密
     *
     * @param encodeText 明文
     * @return
     */
    public static byte[] encoder(byte[] encodeText) {
        return BASE64_ENCODER.encode(encodeText);
    }

    /**
     * base64加密
     *
     * @param decodeText 密文
     */
    public static byte[] decoder(byte[] decodeText) {
        return BASE64_DECODER.decode(decodeText);
    }
}
