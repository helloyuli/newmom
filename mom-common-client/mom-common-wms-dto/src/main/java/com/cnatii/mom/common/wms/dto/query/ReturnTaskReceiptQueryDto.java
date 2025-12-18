package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 退货任务DTO
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReturnTaskReceiptQueryDto extends CommonQueryDto implements Serializable {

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
     * 退货任务id
     */
    private String id;

    /**
     * 退货任务id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 退货任务单号
     */
    private String returnTaskNumber;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 退货状态(0:待开始 1:进行中 2:已完成 3:已取消)
     */
    private Integer returnStatus;

    /**
     * 退货原因
     */
    private String returnReason;


    /**
     * 备注
     */
    private String remark;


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
     * 创建时间列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createTimeList;

}
