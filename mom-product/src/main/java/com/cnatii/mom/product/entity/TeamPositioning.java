package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 班组定位
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class TeamPositioning extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 班组定位主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 品牌主键
     */
    private String brandId;

    /**
     * 款式品类主键
     */
    private String dataStyleClassifyId;

    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 历史数据计算效率(0:否 1:是)
     */
    private Boolean oldEfficiencyStatus;

    /**
     * 班组顺序
     */
    private Integer sequence;

    /**
     * 产线班组人数
     */
    private Integer peopleNumber;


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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}
