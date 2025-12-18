package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 样衣库位表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣库位表VO")
public class SampleClothingLocalQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "库位主键")
    private String localId;

    @Schema(description = "库位代码")
    private String localCode;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "样衣编号-模糊")
    private String likeSampleNo;

    @Schema(description = "样衣状态:1-在库|2-出库|3-借出|4-归还|5-装箱|6-报废")
    private Integer status;

    @Schema(description = "出库备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式code-模糊")
    private String likeModelCode;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "仓库编码")
    private String warehouseCode;

    @Schema(description = "仓库id")
    private String warehouseId;

    @Schema(description = "库区编码")
    private String areaCode;

    @Schema(description = "库区id")
    private String areaId;

    @Schema(description = "创建时间区间")
    private List<LocalDate> queryCreateTime;

    @Schema(description = "装箱明细-批量操作")
    private List<Integer> statusList;

    @Schema(description = "装箱码")
    private String packingCode;

    @Schema(description = "是否装箱查询")
    private Boolean isPackingQuery = false;
}
