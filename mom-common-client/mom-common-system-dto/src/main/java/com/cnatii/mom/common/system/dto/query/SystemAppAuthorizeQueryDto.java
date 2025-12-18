package com.cnatii.mom.common.system.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 应用授权DTO
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SystemAppAuthorizeQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 应用授权主键
     */
    private String id;

    /**
     * 应用授权主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 应用系统
     */
    private String appSoftware;
    /**
    * 精准匹配
    */
    private String  eqAppSoftware;

    /**
     * 应用名称
     */
    private String appId;
    /**
    * 精准匹配
    */
    private String  eqAppId;

    /**
     * 应用编码(唯一)
     */
    private String appKey;
    /**
    * 精准匹配
    */
    private String  eqAppKey;

    /**
     * 加密密钥
     */
    private String secretKey;
    /**
    * 精准匹配
    */
    private String  eqSecretKey;

    /**
     * 授权时间
     */
    private List<String> authTime;

    /**
     * 授权开始时间
     */
    private LocalDateTime startTime;

    /**
     * 授权结束时间
     */
    private LocalDateTime endTime;

    /**
     * 禁用状态(默认0:未禁用|1:已禁用)
     */
    private Boolean disableStatus;

    /**
     * 审核状态(默认0:未授权|1:已授权)
     */
    private Boolean auditStatus;

    /**
     * 备注
     */
    private String memo;
    /**
    * 精准匹配
    */
    private String  eqMemo;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识(默认0:未删除|1:已删除)
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 授权用户id
     */
    private String authorizedUser;

    /**
     * 授权接口id组合字段1,2,3
     */
    private String interfaceTabulationIds;
}
