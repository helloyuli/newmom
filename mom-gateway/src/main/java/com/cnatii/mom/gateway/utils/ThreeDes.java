package com.cnatii.mom.gateway.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.util.Base64;

/**
 * @className: ThreeDes
 * @description: MDM
 * @author: laiweifeng
 * @date: 2023/3/22
 **/
public class ThreeDes {

    private static final String ALGORITHM = "DESede"; // 定义 加密算法,可用 DES,DESede,Blowfish

    private static final Logger log = LoggerFactory.getLogger(ThreeDes.class);

    public static SecretKey createKey(String key) {
        SecretKey deskey = null;
        try {
            deskey = new SecretKeySpec(key.getBytes("utf-8"), ALGORITHM);

        } catch (Exception e) {
            log.error("createKey error", e);
        }
        return deskey;
    }

    // keybyte为加密密钥，长度为24字节
    // src为被加密的数据缓冲区（源）
    public static byte[] encryptMode(String key, byte[] src) {
        try {
            // 生成密钥
            SecretKey deskey = createKey(key);

            // 加密
            Cipher c1 = Cipher.getInstance(ALGORITHM);
            c1.init(Cipher.ENCRYPT_MODE, deskey);
            return c1.doFinal(src);
        } catch (java.security.NoSuchAlgorithmException e1) {
            log.error("找不到对应算法: ", e1);
        } catch (javax.crypto.NoSuchPaddingException e2) {
            log.error("找不到对应填充方式: ", e2);
        } catch (Exception e3) {
            log.error("加密失败: ", e3);
        }
        return null;
    }

    // keybyte为加密密钥，长度为24字节
    // src为加密后的缓冲区

    public static byte[] decryptMode(String key, byte[] src) {
        try {
            // 生成密钥
            SecretKey deskey = createKey(key);

            // 解密
            Cipher c1 = Cipher.getInstance(ALGORITHM);
            c1.init(Cipher.DECRYPT_MODE, deskey);
            return c1.doFinal(src);
        } catch (java.security.NoSuchAlgorithmException e1) {
            log.error("找不到对应算法:", e1);
        } catch (javax.crypto.NoSuchPaddingException e2) {
            log.error("找不到对应填充方式:", e2);
        } catch (Exception e3) {
            log.error("解密失败: ", e3);
        }
        return null;
    }

    // 转换成十六进制字符串
    public static String byte2hex11(byte[] b) {
        String hs = "";
        String stmp = "";

        for (int n = 0; n < b.length; n++) {
            stmp = (Integer.toHexString(b[n] & 0XFF));
            if (stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }
            if (n < b.length - 1) {
                hs = hs + ":";
            }
        }
        return hs.toUpperCase();
    }

    /**
     * 加密以string 明文输入，string密文输出;
     *
     * @param strMing
     * @return
     */
    public static String getEncString(String strMing, String key) {
        byte[] byteMi = null;
        byte[] byteMing = null;
        String strMi = "";

        try {
            byteMing = strMing.getBytes("utf-8");
            byteMi = encryptMode(key, byteMing);
            strMi = new String(Base64.getEncoder().encode(byteMi), "utf-8");
            // strMi = Base64.encodeBase64String(byteMi);

        } catch (Exception e) {
            log.error("加密失败:", e);
        } finally {
            byteMi = null;
            byteMing = null;
        }
        return strMi;
    }

    /**
     * 解密以string 密文输入,String 明文输出;
     *
     * @param strMi
     * @return
     */
    public static String getDecString(String strMi, String key) {
        byte[] byteMing = null;
        byte[] byteMi = null;
        String strMing = "";
        try {
            byteMi = Base64.getDecoder().decode(strMi);
            // byteMi = Base64.decodeBase64(strMi);
            byteMing = decryptMode(key, byteMi);
            strMing = new String(byteMing, "utf-8");

        } catch (IOException e) {
            log.error("解密失败:", e);
        } finally {
            byteMing = null;
            byteMi = null;
        }
        return strMing;

    }

    public static void main(String[] args) {
        // System.out.println("加密：" + ThreeDes.getEncString("MES" + DateUtil.today(),
        // "MES4VZ5EJM1WESJ202303027"));
        System.out
                .println("解密：" + ThreeDes.getDecString("BP1Z0boyQX9pyzIs294K7DCh5gAsDf/5", "3nr72qkm9g61vzmmmnqt8fww"));
        // 加密：BP1Z0boyQX9pyzIs294K7DCh5gAsDf/5
        // 解密：zhangsan2019-01-22
    }

}
