package com.cnatii.mom.resource.config;

import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The type File config.
 *
 * @className: FileConfig
 * @description: 文件配置
 * @author: laiweifeng
 * @date: 2022 /5/31
 */
@Configuration
@RefreshScope
@Data
public class FileConfig {
    @Value("${file.ras.privateKey}")
    private String privateKey;

    @Value("${file.ras.publicKey}")
    private String publicKey;

    /**
     * Gets garment config.
     *
     * @return the garment config
     */
    @Bean
    @ConfigurationProperties(prefix = "file.garment")
    public FileConfig getGarmentConfig() {
        return new FileConfig();
    }

    private ObsConfig obs;

    private SfptConfig sftp;

    private FileEncryptConfig config;

    /**
     * Gets config.
     *
     * @return the config
     */
    public FileConfig initConfig() {
        FileConfig garmentConfig = getGarmentConfig();
        garmentConfig.initEncryptConfig();
        return garmentConfig;
    }


    /**
     * Init encrypt config.
     */
    public void initEncryptConfig() {
        if (config != null) {
            return;
        }
        RSA rsa = new RSA(privateKey, publicKey);
        config = new FileEncryptConfig();
        config.setEnv(obs.getEnv());
        config.setClientPath(obs.getClientPath());
        config.setEncryptAK(rsa.encrypt(obs.getAk(), KeyType.PublicKey));
        config.setEncryptSK(rsa.encrypt(obs.getSk(), KeyType.PublicKey));
        config.setEncryptBucketName(rsa.encrypt(obs.getBucketName(), KeyType.PublicKey));
        config.setEncryptEndPoint(rsa.encrypt(obs.getEndPoint(), KeyType.PublicKey));

        config.setEncryptAutoUpdateAddress(rsa.encrypt(sftp.getAutoUpdateAddress(), KeyType.PublicKey));
        config.setEncryptAutoUpdatePort(rsa.encrypt(sftp.getAutoUpdatePort(), KeyType.PublicKey));
        config.setEncryptAutoUpdatePath(rsa.encrypt(sftp.getAutoUpdatePath(), KeyType.PublicKey));
        config.setEncryptAutoUpdateUser(rsa.encrypt(sftp.getAutoUpdateUser(), KeyType.PublicKey));
        config.setEncryptAutoUpdatePassword(rsa.encrypt(sftp.getAutoUpdatePassword(), KeyType.PublicKey));
    }

}
