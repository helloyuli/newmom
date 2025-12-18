package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂衣架信息DTO
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HangerCarrierViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂产线表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 编号
     */
    private String code;

    /**
     * 当前产线
     */
    private String currentLineId;

    /**
     * 状态(0:在途|1:在轨|2:异常)
     */
    private Integer status;

    /**
     * 当前站位
     */
    private String currentStationId;

    /**
     * 当前站位
     */
    private String currentStation;

    /**
     * 当前产线
     */
    private String currentLine;

    /**
     * 上一站
     */
    private String prevStationId;

    /**
     * 上一站
     */
    private String prevStation;

    /**
     * 下一站
     */
    private String nextStationId;

    /**
     * 下一站
     */
    private String nextStation;

    /**
     * 状态(0:在途|1:在轨|2:异常)
     */
    private String statusName;

    /**
     * 款号
     */
    private String style;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 顺序号
     */
    private Integer sort;

    /**
     * 单件流ID
     */
    private String singleFlowId;

    /**
     * 单件流code
     */
    private String singleFlowCode;

    /**
     * 锁定状态(1:已锁定指已经绑定单件流|默认0:未锁定)
     */
    private Boolean lockStatus;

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
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 吊挂品牌(默认:INA)(字典code)
     */
    private String hangerBrandCode;

    /**
     * 吊挂品牌(默认:INA)(字典name)
     */
    private String hangerBrandName;

    /**
     * 下一站的进轨编号
     */
    private String nextOrbitCode;

    /**
     * 排序队列值
     */
    private Long trainSort;

    /**
     * 任务主表id
     */
    private String hangerStorageTaskId;

    /**
     * 国家
     */
    private String countryName;

    /**
     * 尺码
     */
    private String singleFlowMeasures;

    /**
     * 组别
     */
    private String singleFlowLineName;

    /**
     * 下一个工序的code
     */
    private String nextProcessCode;

    /**
     * 人机排位id
     */
    private String rankId;

}
