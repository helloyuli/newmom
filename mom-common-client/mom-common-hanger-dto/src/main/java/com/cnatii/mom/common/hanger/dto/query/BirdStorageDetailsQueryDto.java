package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 鸟勾存储站位库存明细(衣架级别)DTO
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BirdStorageDetailsQueryDto extends CommonQueryDto implements Serializable {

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
     * 鸟勾存储站位库存明细id
     */
    private String id;

    /**
     * 鸟勾存储站位库存明细id列表
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 关联鸟勾存储站位库存id
     */
    private String birdStorageId;

    /**
     * 衣架id
     */
    private String carrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;

    /**
     * 站位id
     */
    private String stationId;

    /**
     * 站位编号
     */
    private String stationCode;

    /**
     * 站位名称
     */
    private String stationName;

    /**
     * 产线id
     */
    private String lineId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 国家编号
     */
    private String countryCode;

    /**
     * 排序队列值
     */
    private Long trainSort;

    /**
     * 鸟勾衣架在库状态(0:未出库1:已出库)
     */
    private Long bridStorageDetailsStatus;

    /**
     * 是否已生成呼叫任务(0:未生成1:已生成)
     */
    private Integer bridStorageDetailsCreatTask;

    /**
     * 单件流id
     */
    private String singleFlowId;

    /**
     * 单件流编号
     */
    private String singleFlowCode;

    /**
     * 备注
     */
    private String remarks;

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
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

}
