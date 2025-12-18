package com.cnatii.mom.product.vo.query;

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
 * 待排产订单池主表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "待排产订单池主表VO")
public class WaitOrderPoolQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;


    @Schema(description = "款式主键")
    private String modelId;
    private List<String> modelIdList;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

//    @Schema(description = "品类-name")
//    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

//    @Schema(description = "品牌-name")
//    private String brandName;

//    @Schema(description = "季度-字典表详情-name")
//    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

//    @Schema(description = "阶段-字典表详情-name")
//    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-name")
    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-name")
    private String knitWovenDictionaryDetailName;

    //    @Schema(description = "SAH")
    //    private BigDecimal sah;

//    @Schema(description = "订单总数")
//    private Integer totalOrderNum;

    /**
     * 查询接口需要
     */
    @Schema(description = "待排产合并订单主键")
    private String waitOrderPoolId;

//    @Schema(description = "生产排产状态")
//    private Integer produceStatus;

//    @Schema(description = "绑定状态")
//    private Integer bindStatus;

}
