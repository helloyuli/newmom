package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂衣架流水表信息
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CarrierLog extends TenantEntity {

    /**
     * 吊挂产线表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * hanger_carrier主键
     */
    private String carrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;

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
     * 上一站
     */
    private String prevStationId;

    /**
     * 下一站
     */
    private String nextStationId;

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
     * 备注
     */
    private String remarks;

    /**
     * 吊挂品牌(默认:INA)(字典code)
     */
    private String hangerBrandCode;

    /**
     * 吊挂品牌(默认:INA)(字典name)
     */
    private String hangerBrandName;

    /**
     * 单件流ID
     */
    private String singleFlowId;

    /**
     * 单件流code
     */
    private String singleFlowCode;

    /**
     * 站位进轨id
     */
    private String stationOrbitId;

    /**
     * 进轨编号
     */
    private String inOrbitCode;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 工序顺序号
     */
    private String sortNum;

    /**
     * 用户主键
     */
    private String userId;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     *
     * 做工时间
     */
    private LocalDateTime doTime;

    /**
     * 下一道工序
     */
    private String nextProcess;

    /**
     * 下一站站位号 多个用,隔开
     */
    private String nextStationCode;

}
