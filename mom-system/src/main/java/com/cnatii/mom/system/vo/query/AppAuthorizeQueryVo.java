package com.cnatii.mom.system.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 应用授权VO
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "应用授权VO")
public class AppAuthorizeQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "应用授权主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "应用系统")
    private String appSoftware;

    @Schema(description = "应用名称")
    private String appId;

    @Schema(description = "应用编码(唯一)")
    private String appKey;

    @Schema(description = "加密密钥")
    private String secretKey;

    @Schema(description = "授权时间")
    private List<String> authTime;

    @Schema(description = "授权开始时间")
    private LocalDateTime startTime;

    @Schema(description = "授权结束时间")
    private LocalDateTime endTime;

    @Schema(description = "禁用状态(默认0:未禁用|1:已禁用)")
    private Boolean disableStatus;

    @Schema(description = "审核状态(默认0:未授权|1:已授权)")
    private Boolean auditStatus;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "授权用户id")
    private String authorizedUser;

    @Schema(description = "授权接口id组合字段1,2,3")
    private String interfaceTabulationIds;

}
