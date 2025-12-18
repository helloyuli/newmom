package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 班组定位VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新班组定位VO")
public class TeamPositioningPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "班组定位主键")
    @NotBlank(message = "班组定位主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "班组主键")
    private String lineId;

    @Schema(description = "班组名称")
    private String lineName;

    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "产线属性(0:吊挂 1:线外)")
    private Integer lineAttribute;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌主键集合")
    private List<String> brandIdList;

    @Schema(description = "款式品类主键")
    private String dataStyleClassifyId;

    @Schema(description = "款式品类主键集合")
    private List<String> dataStyleClassifyIdList;

    @Schema(description = "款式品类列表")
    private List<TeamPositioningStyleClassifyPutVo> dataStyleClassifyList;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "上下装code集合")
    private List<String> udClothingDictionaryDetailCodeList;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织code集合")
    private List<String> knitWovenDictionaryDetailCodeList;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段code集合")
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "历史数据计算效率(0:否 1:是)")
    private Boolean oldEfficiencyStatus;

    @Schema(description = "订单时效信息")
    private List<OrderEfficiencyPutVo> orderEfficiencyList;

    @Schema(description = "班组顺序")
    private Integer sequence;

    @Schema(description = "人数")
    private Integer peopleNumber;

    /**
     * 自定义日期
     */
    @Schema(description = "自定义日期")
    private LocalDate customizeTime;

    /**
     * 已排产开始日期
     */
    @Schema(description = "已排产开始日期")
    private LocalDate startTime;

    /**
     * 生产产能
     */
    @Schema(description = "生产产能")
    private BigDecimal productionCapacity;

    @Schema(description = "生产产能类型：-1 小于 0 等于 1 大于")
    private Integer productionCapacityType;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
