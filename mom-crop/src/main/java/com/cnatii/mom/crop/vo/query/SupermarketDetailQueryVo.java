package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * 裁片超市详情VO
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁片超市详情VO")
public class SupermarketDetailQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "出入库类型(0:出库|1:入库)")
    private Integer inOutType;

    @Schema(description = "区域ID")
    private String regId;

    @Schema(description = "区域名称")
    private String regName;

    @Schema(description = "库位ID")
    private String locationId;

    @Schema(description = "库位名称")
    private String locationName;

    @Schema(description = "裁片编码")
    private String modelPartCode;

    @Schema(description = "裁片名称")
    private String modelPartName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号模糊匹配")
    private String likeModelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "创建时间组", example = "[\"2023-10-19 05:07:33\"，\"2023-11-22 05:07:33\"]")
    private List<String> createTimes;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "组合查询(裁片名称、裁片编码、对应布料、款号)")
    private String composeQuery;

    /**
     * 品牌
     */
    @Schema(description = "品牌")
    private String brandId;
    @Schema(description = "品牌")
    private List<String> brandIdList;

    /**
     * 季度code
     */
    @Schema(description = "季度code")
    private String quarterDictionaryDetailCode;

    /**
     * 季度code
     */
    @Schema(description = "季度code")
    private List<String> quarterDictionaryDetailCodeList;

    /**
     * 国家id
     * */
    @Schema(description = "国家id")
    private String countryId;

    /**
     * 国家名称
     * */
    @Schema(description = "国家名称")
    private String countryName;

    /**
     * 尺码
     * */
    @Schema(description = "尺码")
    private String measures;


    /**
     * 颜色
     */
    @Schema(description = "颜色")
    private String color;
}
