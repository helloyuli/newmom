package com.cnatii.mom.common.product.dto.view;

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
 * 班组定位DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TeamPositioningViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 班组定位主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 班组主键
     */
    private String lineId;

    /**
     * 产线编码
     */
    private String lineCode;

    /**
     * 班组名称
     */
    private String lineName;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 产线属性(0:吊挂 1:线外)
     */
    private Integer lineAttribute;

    /**
     * 产线属性中文
     */
    private String lineAttributeName;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 品牌主键集合
     */
    private List<String> brandIdList;

    /**
     * 款式品类主键
     */
    private String dataStyleClassifyId;

    /**
     * 款式品类名称
     */
    private String dataStyleClassifyName;

    /**
     * 款式品类名称集合
     */
    private List<String> dataStyleClassifyNameList;

    /**
     * 款式品类主键集合
     */
    private List<String> dataStyleClassifyIdList;
    
    /**
     * 款式品类主键集合
     */
    private List<TeamPositioningStyleClassifyViewDto> dataStyleClassifyList;

    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;

    /**
     * 上下装名称
     */
    private String udClothingDictionaryDetailName;

    /**
     * 上下装-字典表详情-code集合
     */
    private List<String> udClothingDictionaryDetailCodeList;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 针梭织名称
     */
    private String knitWovenDictionaryDetailName;

    /**
     * 针梭织-字典表详情-code集合
     */
    private List<String> knitWovenDictionaryDetailCodeList;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段名称
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段-字典表详情-code集合
     */
    private List<String> stageDictionaryDetailCodeList;

    /**
     * 历史数据计算效率(0:否 1:是)
     */
    private Boolean oldEfficiencyStatus;

    /**
     * 班组顺序
     */
    private Integer sequence;

    /**
     * 人数
     */
    private Integer peopleNumber;

    /**
     * 订单时效信息 集合
     */
    private List<OrderEfficiencyViewDto> orderEfficiencyList;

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
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;


    /**
     * 自定义日期
     */
    private LocalDate customizeTime;

    /**
     * 已排产开始日期
     */
    private LocalDate startTime;

    /**
     * 生产产能
     */
    private BigDecimal productionCapacity;

    /**
     * 生产产能
     */
    private Integer productionCapacityType;

    /**
     * 生产产能
     */
    private String productionCapacityStr;
}
