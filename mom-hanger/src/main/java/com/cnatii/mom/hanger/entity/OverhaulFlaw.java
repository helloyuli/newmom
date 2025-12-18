package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 检修疵点记录表
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class OverhaulFlaw extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 检修疵点工序主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean finishStatus;

    /**
     * 产线类型
     */
    private Integer lineType;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 做工站位ID
     */
    private String doneStationId;

    /**
     * 做工站位CODE
     */
    private String doneStationCode;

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
    private String workNo;
    private String userName;

}
