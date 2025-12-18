package com.cnatii.mom.crop.vo.output;

import com.cnatii.mom.common.enums.data.ScanCodeType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片车管理VO
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁片车管理VO")
@AllArgsConstructor
@NoArgsConstructor
public class SupermarketCarGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "裁片车编号")
    private String carCode;

    @Schema(description = "裁片车类型")
    private String carType;

    @Schema(description = "禁用状态(0:禁用1:启用)")
    private Boolean carStatus;

    @Schema(description = "当前库位ID")
    private String locationId;

    @Schema(description = "当前库位名称")
    private String locationName;

    @Schema(description = "库位区域ID")
    private String regId;
    @Schema(description = "库位区域name")
    private String regName;

    @Schema(description = "打印扫码类型")
    private String scanCodeType;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
