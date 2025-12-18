package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * WMS仓储库位表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS仓储库位表VO")
public class WarehouseLocationQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "库位id")
    private String id;

    @Schema(description = "库位id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "库位编号")
    private String locationCode;

    @Schema(description = "库位名称")
    private String locationName;

    @Schema(description = "所属库区id")
    private String areaId;

    @Schema(description = "所属库区id集合")
    private List<String> areaIdList;

    @Schema(description = "所属仓库id")
    private String warehouseId;

    @Schema(description = "最低库存")
    private BigDecimal minStock;

    @Schema(description = "最高库存")
    private BigDecimal maxStock;

    @Schema(description = "计量单位")
    private String locationUnit;

    @Schema(description = "库位状态(1:启用 0:禁用)")
    private Boolean locationStatus;

    @Schema(description = "备注")
    private String remarks;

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

    @Schema(description = "二维码code")
    private String qrCode;

}
