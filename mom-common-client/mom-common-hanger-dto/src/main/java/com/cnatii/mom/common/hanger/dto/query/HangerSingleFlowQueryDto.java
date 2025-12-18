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
public class HangerSingleFlowQueryDto extends CommonQueryDto implements Serializable {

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
     * 单间流主键
     */
    private String id;

    /**
     * 单间流主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 单件流编号
     */
    private String singleFlowCode;
    /**
     * 精准匹配
     */
    private String eqSingleFlowCode;

    /**
     * 单件流状态(默认:0:未上架|1:已上架)
     */
    private Boolean singleFlowStatus;

    /**
     * 吊挂产线ID
     */
    private String lineId;
    /**
     * 精准匹配
     */
    private String eqLineId;

    /**
     * 吊挂产线编号
     */
    private String lineCode;
    /**
     * 精准匹配
     */
    private String eqLineCode;

    /**
     * 吊挂产线名称
     */
    private String lineName;
    /**
     * 精准匹配
     */
    private String eqLineName;

    /**
     * 上架类型(1:单件上架|2:双件上架)
     */
    private String putOnType;
    /**
     * 精准匹配
     */
    private String eqPutOnType;

    /**
     * 当前衣架编号
     */
    private String carrierCode;
    /**
     * 精准匹配
     */
    private String eqCarrierCode;

    /**
     * 款式部位主键
     */
    private String modelPartId;
    /**
     * 精准匹配
     */
    private String eqModelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;
    /**
     * 精准匹配
     */
    private String eqModelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;
    /**
     * 精准匹配
     */
    private String eqModelPartName;

    /**
     * 小包码ID
     */
    private String minPackageId;
    /**
     * 精准匹配
     */
    private String eqMinPackageId;

    /**
     * 大包码ID
     */
    private String maxPackageId;
    /**
     * 精准匹配
     */
    private String eqMaxPackageId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 面料code
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 面料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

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
     * 精准匹配
     */
    private String eqPiecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;
    /**
     * 精准匹配
     */
    private String eqPgNumber;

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
     * 精准匹配
     */
    private String eqCode;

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
     * 更新时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 更新时间止
     */
    private LocalDateTime endUpdateTime;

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

}
