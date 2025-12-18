package com.cnatii.mom.common.hanger.dto.query;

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
public class HangerCarrierQueryDto extends CommonQueryDto implements Serializable {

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
     * 吊挂产线表主键
     */
    private String id;

    /**
     * 吊挂产线表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 编号
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 当前产线
     */
    private String currentLineId;
    /**
     * 精准匹配
     */
    private String eqCurrentLineId;

    /**
     * 状态(0:在途|1:在轨|2:异常)
     */
    private Integer status;

    /**
     * 当前站位
     */
    private String currentStationId;
    
    /**
     * 当前进轨
     */
    private String stationOrbitId;
    
    /**
     * 精准匹配
     */
    private String eqCurrentStationId;

    /**
     * 上一站
     */
    private String prevStationId;
    /**
     * 精准匹配
     */
    private String eqPrevStationId;

    /**
     * 下一站
     */
    private String nextStationId;
    /**
     * 精准匹配
     */
    private String eqNextStationId;

    /**
     * 款号
     */
    private String style;
    /**
     * 精准匹配
     */
    private String eqStyle;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 顺序号
     */
    private Integer sort;

    /**
     * 锁定状态(1:已锁定指已经绑定单件流|默认0:未锁定)
     */
    private Boolean lockStatus;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    private String eqRemarks;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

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
     * 精准匹配
     */
    private String eqHangerBrandCode;

    /**
     * 吊挂品牌(默认:INA)(字典name)
     */
    private String hangerBrandName;
    /**
     * 精准匹配
     */
    private String eqHangerBrandName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 下一站的进轨编号
     */
    private String nextOrbitCode;

    /**
     * 上一站轨道id
     */
    private String prevStationOrbitId;

    /**
     * 上一站轨道编号
     */
    private String prevInOrbitCode;

    /**
     * 尺码(来源:单件流)
     */
    private String singleFlowMeasures;

    /**
     * 颜色
     */
    private String color;

    /**
     * 国家
     */
    private String countryName;

    /**
     * 当前站位集合
     */
    private List<String> currentStationIds;

    /**
     * 款号集合
     */
    private List<String> styleList;

    /**
     * id集合
     */
    private List<String> stationIdList;

    /**
     * 下一个工序的code
     */
    private String nextProcessCode;

    /**
     * 人机排位id
     */
    private String rankId;

    /**
     * 设备MAC编码
     */
    private String deviceExternalCode;

}
