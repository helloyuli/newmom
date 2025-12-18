package com.cnatii.mom.resource.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.resource.config.FileConfig;
import com.cnatii.mom.resource.config.FileEncryptConfig;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * The type File controller.
 *
 * @className: FileController
 * @description: 文件服务
 * @author: xhxsn
 * @date: 2021 /7/6
 */
@RestController
@RequestMapping("/file")
public class FileController {
    /**
     * The File config.
     */
    @Resource
    private FileConfig fileConfig;

    /**
     * Config rest response.
     *
     * @param request the request
     * @return the rest response
     */
    @GetMapping("/config")
    public RestResult<FileEncryptConfig> config(HttpServletRequest request) {
        FileConfig config = fileConfig.initConfig();
        return RestResult.success(config.getConfig());
    }


}
