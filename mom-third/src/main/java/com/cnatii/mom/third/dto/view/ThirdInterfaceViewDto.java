package com.cnatii.mom.third.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 三方接口信息DTO
 * </p>
 *
 * @author fyname
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdInterfaceViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Integer id;

    /**
     * 租户编码
     */
    private String tenantId;

    /**
     * 关联app 主键
     */
    private Integer appId;

    /**
     * 接口应用名+接口 必须英文见词达意
     */
    private String interfaceCode;

    /**
     * 开发测试接口地址
     */
    private String interfaceDevUrl;


    /**
     * 生产接口地址
     */
    private String interfaceProdUrl;

    /**
     * 1 post, 2 get, 3 put, 4 get, 5 delete
     */
    private Boolean requestType;

    /**
     * 请求参数
     */
    private String requestParams;

    /**
     * 请求参数字段说明
     */
    private String requestParamsDesc;

    /**
     * 返回code表示请求成功
     */
    private String responseCode;

    /**
     * xml/json , 0 xml 1json
     */
    private Byte responseType;

    /**
     * 返回数据结构字段
     */
    private String responseResult;

    /**
     * 返回参数说明
     */
    private String responseResultDesc;

    /**
     * 备注
     */
    private String interfaceDesc;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识(默认0:未删除|1:已删除)
     */
    private Boolean delFlag;

}
