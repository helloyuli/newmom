package com.cnatii.mom.common.core.utils;

import cn.hutool.core.codec.Base64;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.symmetric.AES;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * 密码加解密工具类
 *
 * @author Coke
 */
@Slf4j
public class AesUtil {

    private static final String KEY_ALGORITHM = "AES";
    private static final String ABC = "JAMCOLLEGE@#2021";

    /**
     * 密码解密
     *
     * @param content
     * @param uuid
     * @return
     * @throws UnsupportedEncodingException
     */
    public static String decryptAes(String content, String uuid) throws UnsupportedEncodingException {
        if (StringUtils.isEmpty(content) || StringUtils.isEmpty(uuid)) {
            throw new UnsupportedEncodingException("解密参数为空");
        }
        // 构建前端对应解密AES 因子
        AES aes = new AES(Mode.CBC, Padding.ZeroPadding, new SecretKeySpec(ABC.getBytes(), KEY_ALGORITHM), new IvParameterSpec(uuid.getBytes()));
        //解密
        byte[] result = aes.decrypt(Base64.decode(content.getBytes(StandardCharsets.UTF_8)));
        return new String(result, StandardCharsets.UTF_8);
    }


    /**
     * 密码解密
     *
     * @param content
     * @param uuid
     * @return
     * @throws UnsupportedEncodingException
     */
    public static String decryptAesByIna(String content, String uuid) throws UnsupportedEncodingException {
        if (StringUtils.isEmpty(content) || StringUtils.isEmpty(uuid)) {
            throw new UnsupportedEncodingException("解密参数为空");
        }
        // 构建前端对应解密AES 因子
        AES aes = new AES(Mode.CBC, Padding.ZeroPadding, new SecretKeySpec(ABC.getBytes(), KEY_ALGORITHM), new IvParameterSpec(uuid.getBytes()));
        //解密
        byte[] result = aes.decrypt(Base64.decode(content.getBytes(StandardCharsets.UTF_8)));
        return URLDecoder.decode(new String(result, StandardCharsets.UTF_8), "UTF-8");
    }

    /**
     * 密码加密
     *
     * @param content
     * @param uuid
     * @return
     * @throws UnsupportedEncodingException
     */
    public static String encryptAes(String content, String uuid) {
        // 构建前端对应解密AES 因子
        AES aes = new AES(Mode.CBC, Padding.ZeroPadding, new SecretKeySpec(ABC.getBytes(), KEY_ALGORITHM), new IvParameterSpec(uuid.getBytes()));
        // 加密并进行Base转码
        String encrypt = aes.encryptBase64(content);
/*        System.out.println(encrypt);
        // 解密为字符串
        String decrypt = aes.decryptStr(encrypt);
        System.out.println(decrypt);*/
        return encrypt;
    }

}
