package com.cnatii.mom.account.vo.query;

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
 * 租户表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "租户表VO")
public class TenantQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "租户主键")
    private String id;

    @Schema(description = "租户主键列表")
    private List<String> idList;

    @Schema(description = "公司名称")
    private String tenantName;

    @Schema(description = "账号")
    private String username;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "联系人")
    private String contacts;

    @Schema(description = "联系人手机号")
    private String contactsMobile;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Schema(description = "城市代码")
    private String cityCode;

    @Schema(description = "地区代码")
    private String areaCode;

    @Schema(description = "详细地址")
    private String address;

    @Schema(description = "签约开始时间")
    private LocalDateTime signStartDate;

    @Schema(description = "签约结束时间")
    private LocalDateTime signEndDate;

    @Schema(description = "租户状态(0-启用,1-禁用)")
    private Byte status;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
