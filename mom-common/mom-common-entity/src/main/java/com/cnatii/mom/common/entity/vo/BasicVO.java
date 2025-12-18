package com.cnatii.mom.common.entity.vo;

import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class BasicVO implements Serializable {
    /**
     * 创建者
     */
    private String creator;
    private String createName;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 更新者
     */
    private String updater;
    private String updateName;
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
