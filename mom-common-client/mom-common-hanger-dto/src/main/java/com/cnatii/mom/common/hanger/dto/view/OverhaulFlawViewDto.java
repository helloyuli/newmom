package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 检修疵点记录表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OverhaulFlawViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 检修疵点工序主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 工序对应人机排位站位ID
     */
    private String stationId;

    /**
     * 工序对应人机排位站位编码
     */
    private String stationCode;

    /**
     * 工序对应人机排位站位名称
     */
    private String stationName;

    /**
     * 检修ID
     */
    private String overhaulId;

    /**
     * 检修工序ID
     */
    private String processLibId;

    /**
     * 检修工序名称
     */
    private String processLibName;

    /**
     * 检修工序编码
     */
    private String processLibCode;

    /**
     * 工序顺序号
     */
    private Integer sortNum;

    /**
     * 检修疵点ID
     */
    private String flawId;

    /**
     * 检修疵点名称
     */
    private String flawName;

    /**
     * 检修疵点编码
     */
    private String flawCode;

    /**
     * 检修是否完成(0:否|1:是)
     */
    private Boolean finishStatus;

    /**
     * 检修是否完成
     */
    private String finishStatusName;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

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
     * 做工人员ID
     */
    private String userId;

    /**
     * 做工人员名称
     */
    private String userName;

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

    private String workNo;

    private Integer size;

}
