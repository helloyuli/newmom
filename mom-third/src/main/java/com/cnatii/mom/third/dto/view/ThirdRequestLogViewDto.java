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
 * 调用接口记录DTO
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
public class ThirdRequestLogViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 日志编码
     */
    private Integer id;

    /**
     * 租户编码
     */
    private String tenantId;

    /**
     * 应用编码
     */
    private Integer appId;

    /**
     * 应用名称
     */
    private String appName;

    /**
     * 接口编码
     */
    private Integer interfaceId;

    /**
     * 完整请求地址
     */
    private String interfaceUrl;

    /**
     * 1 post, 2 get, 3 put, 4 get, 5 delete
     */
    private Boolean requestType;

    /**
     * 请求参数
     */
    private String requestParams;

    /**
     * 请求耗时秒
     */
    private Integer requestTime;

    /**
     * 0失败,1成功
     */
    private Boolean requestStatus;

    /**
     * 请求返回
     */
    private String responseResult;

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
