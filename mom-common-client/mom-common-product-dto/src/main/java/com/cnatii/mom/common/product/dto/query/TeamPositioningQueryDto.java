package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
public class TeamPositioningQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 产线编码
     */
    private String lineCode;

    /**
     * 班组定位主键
     */
    private String id;

    /**
     * 班组定位主键列表
     */
    private List<String> idList;


    /**
     * 班组主键
     */
    private String lineId;
    /**
     * 精准匹配
     */
    private String eqLineId;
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
     * 部门id集合
     */
    private List<String> deptIdList;

    /**
     * 产线属性(0:吊挂 1:线外)
     */
    private Integer lineAttribute;

    /**
     * 品牌主键
     */
    private String brandId;
    /**
     * 或 品牌主键
     */
    @QueryWrapperConfig(ignore = true)
    private String orBrandId;

    /**
     * 款式品类主键
     */
    private String dataStyleClassifyId;
    /**
     * 或 款式品类主键
     */
    @QueryWrapperConfig(ignore = true)
    private String orDataStyleClassifyId;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
