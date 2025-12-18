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
 * 生产制单表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MakingOrderQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键ID
     */
    private String id;

    /**
     * 主键ID列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 制单号
     */
    private String makingNumber;


    /**
     * 生产订单号
     */
    private String productionNumber;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式主键
     */
    private List<String> modelIdList;


    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 款式编码模糊查询
     */
    private String likeModelCode;


    /**
     * 品类主键
     */
    private String styleClassifyId;


    /**
     * 品类-name
     */
    private String styleClassifyName;


    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;


    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;


    /**
     * 国家代码
     */
    private String countryCode;


    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * 工序版本
     */
    private String processVersion;


    /**
     * 货号集合
     */
    private String articleNo;


    /**
     * 基础数据品牌-主键
     */
    private String brandId;


    /**
     * 品牌-name
     */
    private String brandName;


    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;


    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;


    /**
     * 创建人主键
     */
    private String creator;


    /**
     * 创建人姓名
     */
    private String createName;


    /**
     * 修改人主键
     */
    private String updater;


    /**
     * 修改人姓名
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
     * 同步状态 0-未同步 1-已同步
     */
    private Integer syncStatus;

    /**
     * 同步时间
     */
    private LocalDateTime syncTime;

    /**
     * 同步时间起
     */
    private LocalDateTime startSyncTime;

    /**
     * 同步时间止
     */
    private LocalDateTime endSyncTime;

    /**
     * 生产订单货号
     */
    @QueryWrapperConfig(ignore = true)
    private String productionArticleNo;


}
