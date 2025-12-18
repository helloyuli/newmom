package com.cnatii.mom.common.hanger.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂衣架流水表信息DTO
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CarrierLogAddDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 租户ID
     */
    private String tenantId;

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
