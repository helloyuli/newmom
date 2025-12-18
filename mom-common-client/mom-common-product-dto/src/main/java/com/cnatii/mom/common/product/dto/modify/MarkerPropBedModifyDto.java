package com.cnatii.mom.common.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 唛架床次表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropBedModifyDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 唛架配比床次表主键
     */
    private String id;


    /**
     * 唛架配比床次表主键
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 唛架配比表主键
     */
    private String propId;

    /**
     * 床次
     */
    private Integer bedCode;

    /**
     * 层数
     */
    private Integer storey;

    /**
     * 件份(马克配比)
     */
    private Integer marker;

    /**
     * 唛架长
     */
    private BigDecimal markerLength;

    /**
     * 用布量
     */
    private BigDecimal clothUsage;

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
     * 部位代码
     * */
    private String partCode;


    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;

    /**
     * 马克长
     */
    private BigDecimal markerPropLength;

    /**
     * 实际幅宽
     */
    private BigDecimal actualWidth;

    /**
     * 裁剪下发明细状态(0-待下发 1-已下发)
     */
    private Boolean cropPushStatus;

    /**
     * 拆分层数
     */
    private Integer splitStorey;


    /**
     * 老床次层数
     */
    private Integer oldBedStorey;


    /**
     * 老床次货号
     */
    private String splitOldArticleNo;

    /**
     * 新床次货号
     */
    private String splitNewArticleNo;

    /**
     * 拆分源床次id
     */
    private String spiltSourceBedId;


    /**
     * 新床次货号
     */
    private List<MarkerPropBedModifyDto> bedMarkerModifyDtoList;


    /**
     * 新床次货号
     */
    private List<MarkerPropBedNumModifyDto> bedNumMarkerModifyDtoList;
}
