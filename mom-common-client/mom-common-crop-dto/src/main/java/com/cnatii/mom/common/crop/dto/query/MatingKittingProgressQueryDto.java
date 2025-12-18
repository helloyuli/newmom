package com.cnatii.mom.common.crop.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 配套齐套进度记录表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MatingKittingProgressQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款号(模糊)
     */
    private String likeModelCode;


    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码
     */
    private List<String> measuresList;


    /**
     * 颜色
     */
    private String color;


    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;


    /**
     * 国家主键
     */
    private String countryId;


    /**
     * 国家代码
     */
    private String countryCode;


    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 裁剪指令单id
     */
    private String productInstructCropId;


    /**
     * 裁剪指令单号
     */
    private String productInstructCropCode;


    /**
     * 订单总数
     */
    private Integer orderNum;

    /**
     * 裁剪报工数
     */
    private Integer cropReportNum;

    /**
     * 编号报工数
     */
    private Integer bianhaoReportNum;

    /**
     * 裁片验片数
     */
    private Integer inspectNum;

    /**
     * 裁片是否外发(0-不外发|1-外发)
     */
    private Boolean dispatchStatus;

    /**
     * 裁片外发数
     */
    private Integer dispatchOutNum;

    /**
     * 裁片回收数
     */
    private Integer dispatchInNum;

    /**
     * 回收验片数
     */
    private Integer dispatchInspectNum;

    /**
     * 配套报工数
     */
    private Integer cropReportRecordNum;

    /**
     * 配套数
     */
    private Integer kittingNum;

    /**
     * 配套交接数
     */
    private Integer kittingDeliverNum;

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
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 累计配套数
     */
    private Integer accumulateKittingNum;

}
