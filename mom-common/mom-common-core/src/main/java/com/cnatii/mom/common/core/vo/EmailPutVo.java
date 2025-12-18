package com.cnatii.mom.common.core.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 类名称：EmailPutVo
 * <p>
 * 描述：电子邮件输入vo
 * 创建人: lifuhao
 * 创建时间: 2024/05/18 09:32:58
 */
@Data
public class EmailPutVo implements Serializable {
    private static final long serialVersionUID = 1L;
    //原文件名
    private String fileName;
    //文件的外网路径
    private String filePath;

    public EmailPutVo() {
    }

    public EmailPutVo(String fileName, String filePath) {
        this.fileName = fileName;
        this.filePath = filePath;
    }
}