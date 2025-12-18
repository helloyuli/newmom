package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工序库DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataProcessLibQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 工序库主键
     */
    private String id;
    /**
     * 不等于
     * */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.NE)
    private String neId;

    /**
     * 工序库主键列表
     */
    private List<String> idList;
    /**
     * 工序代码
     */
    @QueryWrapperConfig(field = "process_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processCode;
    /**
     * 精准匹配
     */
    private String eqProcessCode;

    /**
     * 工序代码列表
     */
    private List<String> processCodeList;

    /**
     * 工序名称
     */
    @QueryWrapperConfig(field = "process_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String processName;
    /**
     * 精准匹配
     */
    private String eqProcessName;

    /**
     * 工序名称列表
     */
    private List<String> processNameList;

    /**
     * 工序类别
     */
    private String categoryCode;

    /**
     * 没有空格的工序名称列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> noSpaceProcessNameList;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 机种名
     */
    private String machineName;

    /**
     * 工段
     */
    private String workshop;
    /**
     * 精准匹配
     */
    private String eqWorkshop;

    /**
     * 工段名称
     */
    private String workshopName;
    /**
     * 精准匹配
     */
    private String eqWorkshopName;

    /**
     * 针梭织代码
     */
    private String knittingCode;
    /**
     * 精准匹配
     */
    private String eqKnittingCode;

    /**
     * 针梭织名称
     */
    private String knittingName;
    /**
     * 精准匹配
     */
    private String eqKnittingName;

    /**
     * 针布代码
     */
    private String clothingTypeCode;
    /**
     * 精准匹配
     */
    private String eqClothingTypeCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;
    /**
     * 精准匹配
     */
    private String eqClothingTypeName;

    /**
     * 排流水时间:分析时间*0.7
     */
    private Integer drainageTime;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 款式类型
     */
    private String styleType;
    /**
     * 精准匹配
     */
    private String eqStyleType;

    /**
     * 款式类型名
     */
    private String styleName;
    /**
     * 精准匹配
     */
    private String eqStyleName;

    /**
     * 部件
     */
    private String component;
    /**
     * 精准匹配
     */
    private String eqComponent;

    /**
     * 部件名
     */
    private String componentName;
    /**
     * 精准匹配
     */
    private String eqComponentName;

    /**
     * 宽放
     */
    private BigDecimal widthSite;

    /**
     * 工序等级
     */
    private String processLevel;
    /**
     * 精准匹配
     */
    private String eqProcessLevel;


    /**
     * 梭织代码+款式品类代码+部件代码+针步类别代码
     */
    private String code;
    /**
     * 工序编码
     */
    @QueryWrapperConfig(field = "code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeCode;

    /**
     * 初始值0001
     */
    private Long number;
    /**
     * 创建时间(排序用)
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;
    /**
     * 修改时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 修改时间止
     */
    private LocalDateTime endUpdateTime;


    /**
     * 款式类型查询列表
     */
    private List<String> styleTypeList;

    /**
     * 部件列表
     */
    private List<String> componentList;

    /**
     * 工段列表
     */
    @QueryWrapperConfig(field = "workshop", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> workShopList;

    /**
     * 工段列表
     */
    private String neWorkshopName;

}
