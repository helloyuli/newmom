package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "班组定位VO")
public class TeamPositioningGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "班组定位主键")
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

    @Schema(description = "产线属性中文")
    private String lineAttributeName;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "品牌主键集合")
    private List<String> brandIdList;

    @Schema(description = "款式品类主键")
    private String dataStyleClassifyId;

    @Schema(description = "款式品类名称")
    private String dataStyleClassifyName;

    @Schema(description = "款式品类名称集合")
    private List<String> dataStyleClassifyNameList;

    @Schema(description = "款式品类主键集合")
    private List<String> dataStyleClassifyIdList;

    @Schema(description = "款式品类集合")
    private List<TeamPositioningStyleClassifyGetVo> dataStyleClassifyList;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "上下装名称")
    private String udClothingDictionaryDetailName;

    @Schema(description = "上下装-字典表详情-code集合")
    private List<String> udClothingDictionaryDetailCodeList;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织名称")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "针梭织-字典表详情-code集合")
    private List<String> knitWovenDictionaryDetailCodeList;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段名称")
    private String stageDictionaryDetailName;

    @Schema(description = " 阶段-字典表详情-code集合")
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "历史数据计算效率(0:否 1:是)")
    private Boolean oldEfficiencyStatus;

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

    /**
     * 生产产能
     */
    @Schema(description = "生产产能类型：1-小于， 2-大于")
    private Integer productionCapacityType;

    /**
     * 生产产能
     */
    @Schema(description = "生产产能字符串")
    private String productionCapacityStr;

    @Schema(description = "订单时效信息")
    private List<OrderEfficiencyGetVo> orderEfficiencyList;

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
