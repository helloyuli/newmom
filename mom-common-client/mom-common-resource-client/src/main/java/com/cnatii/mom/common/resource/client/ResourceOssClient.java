package com.cnatii.mom.common.resource.client;

import com.cnatii.mom.common.resource.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.resource.client.fallback.ResourceOssClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;

import java.io.File;

/**
 * <p>
 * 文件上传 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.resource.name}", path = "/remote/oss", contextId = "ResourceOssClient", fallback = ResourceOssClientFallback.class)
public interface ResourceOssClient {
    /**
     * 上传文件
     *
     * @param fileName    文件名
     * @param contentType 文件类型
     * @param bytes       文件字节数组
     * @return 文件访问路径
     */
    @PostMapping("/upload")
    String remoteUploadFile(@RequestParam(value = "fileName") String fileName, @RequestParam(value = "contentType") String contentType, @RequestBody byte[] bytes);

    /**
     * 上传文件
     *
     * @param file 文件
     * @return 文件访问路径
     */
    @PostMapping(value = "/upload/file", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    String remoteUploadFile(@RequestPart(value = "file") File file);

    @PostMapping("/upload/fileName")
    String remoteUploadFile(@RequestParam(value = "fileName") String fileName, @RequestParam(value = "suffix") String suffix, @RequestParam(value = "contentType") String contentType, @RequestBody byte[] bytes);

}
