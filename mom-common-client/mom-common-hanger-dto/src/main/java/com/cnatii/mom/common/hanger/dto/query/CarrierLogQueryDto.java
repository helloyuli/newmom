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
public class CarrierLogQueryDto extends CommonQueryDto implements Serializable {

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
     * hanger_carrier主键
     */
    private String carrierId;
    /**
     * 精准匹配
     */
    private String eqCarrierId;

    /**
     * 衣架编号
     */
    private String carrierCode;
    /**
     * 精准匹配
     */
    private String eqCarrierCode;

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
     * 单件流ID
     */
    private String singleFlowId;
    /**
     * 精准匹配
     */
    private String eqSingleFlowId;

    /**
     * 单件流code
     */
    private String singleFlowCode;
    /**
     * 精准匹配
     */
    private String eqSingleFlowCode;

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
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;
    /**
     * 工序编码
     */
    private String eqProcessLibCode;

    /**
     * 工序名
     */
    private String processLibName;
    /**
     * 工序名
     */
    private String eqProcessLibName;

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
    private String eqUserName;
    /**
     * 用户名称
     */
    private String userName;

    /**
     * 员工工号
     */
    private String eqWorkNo;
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
