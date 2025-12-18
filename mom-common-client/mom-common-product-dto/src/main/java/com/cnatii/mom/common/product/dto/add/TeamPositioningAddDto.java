package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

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
public class TeamPositioningAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 班组主键集合
     */
    private List<String> lineIdList;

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
     * 人数
     */
    private Integer peopleNumber;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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

}
