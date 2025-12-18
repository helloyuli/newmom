package com.cnatii.mom.resource.config;

import lombok.Data;

/**
 * The type File encrypt config.
 *
 * @className: FileEncryptConfig
 * @description: 文件加密配置信息
 * @author: laiweifeng
 * @date: 2022 /6/1
 */
@Data
public class FileEncryptConfig {

    private String env;
    private String clientPath;
    private byte[] encryptAK;

    private byte[] encryptSK;

    private byte[] encryptEndPoint;

    private byte[] encryptBucketName;

    private byte[] encryptAutoUpdateAddress;

    private byte[] encryptAutoUpdatePort;

    private byte[] encryptAutoUpdatePath;

    private byte[] encryptAutoUpdateUser;

    private byte[] encryptAutoUpdatePassword;

    private byte[] encryptReadOnlyAK;

    private byte[] encryptReadOnlySK;

    private byte[] encryptReadOnlyEndPoint;

    private byte[] encryptReadOnlyBucketName;

}
