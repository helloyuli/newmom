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
 * 裁片上架单件流表DTO
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HangerSingleFlowViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 单间流主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 单件流编号
     */
    private String singleFlowCode;

    /**
     * 单件流状态(默认:0:未上架|1:已上架)
     */
    private Boolean singleFlowStatus;

    /**
     * 吊挂产线ID
     */
    private String lineId;

    /**
     * 吊挂产线编号
     */
    private String lineCode;

    /**
     * 吊挂产线名称
     */
    private String lineName;

    /**
     * 上架类型(1:单件上架|2:双件上架)
     */
    private String putOnType;

    /**
     * 当前衣架编号
     */
    private String carrierCode;

    /**
     * 款式部位主键
     */
    private String modelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;

    /**
     * 小包码ID
     */
    private String minPackageId;

    /**
     * 大包码ID
     */
    private String maxPackageId;

    /**
     * 款式主键
     */
    private String modelId;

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
     * 颜色
     */
    private String color;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 面料code
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 包次
     */
    private String packageNumber;

    /**
     * 件/份
     */
    private String piecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;

    /**
     * 总件数
     */
    private Integer number;

    /**
     * 床次顺序号
     */
    private Integer sort;

    /**
     * 编码
     */
    private String code;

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

}
