package com.cnatii.mom.common.resource.client.fallback;

import com.cnatii.mom.common.resource.client.ResourceOssClient;
import org.springframework.stereotype.Component;

import java.io.File;

/**
 * <p>
 * 裁剪班组分配
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@Component
public class ResourceOssClientFallback implements ResourceOssClient {


    @Override
    public String remoteUploadFile( String fileName, String contentType, byte[] bytes) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public String remoteUploadFile( File file) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public String remoteUploadFile(String fileName, String suffix, String contentType, byte[] bytes) {
        throw  new RuntimeException();
    }
}
