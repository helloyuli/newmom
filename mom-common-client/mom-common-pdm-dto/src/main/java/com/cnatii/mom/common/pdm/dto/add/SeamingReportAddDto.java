package com.cnatii.mom.common.pdm.dto.add;
import cn.hutool.json.JSONObject;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 缝制报工表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SeamingReportAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 款条码主键
     */
    private String modelBarcodeId;
    /**
     * 款条码主键
     */
    private List<String> modelBarcodeIdList;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;
    /**
     * 打样任务id
     */
    private List<String> sampleingTaskIdList;

    /**
     * 领料表id
     */
    private String pickMaterialId;

    /**
     * 报工人id
     */
    private String reportPersonId;

    /**
     * 报工人名称
     */
    private String reportPersonName;

    /**
     * 报工数量
     */
    private Integer reportNum;

    /**
     * 报工审核状态(0-待审核,1-审核通过,2-审核不通过)
     */
    private Byte reportStatus;

    /**
     * 审核数量
     */
    private Integer auditQuantity;

    /**
     * 审核人id
     */
    private String auditPersonId;


    /**
     * 审核人name
     */
    private String auditPersonName;

    /**
     * 报工备注
     */
    private String memo;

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
     * 套装标识单个
     */
    private String suit;

    /**
     * 报工人列表
     */
    private List<ObjectNode> reportPersonList;

}
