package com.cnatii.mom.third.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 三方API密钥表
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ThirdApiKey extends BaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 应用ID
     */
    private String appId;


    /**
     * 应用名称
     */
    private String appName;


    /**
     * 应用密钥
     */
    private String appSecret;


    /**
     * 状态
     */
    private Integer status;


    /**
     * 备注
     */
    private String remark;


}
