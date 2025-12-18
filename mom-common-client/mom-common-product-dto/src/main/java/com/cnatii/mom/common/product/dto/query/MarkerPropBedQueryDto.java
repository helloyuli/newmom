package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
public class MarkerPropBedQueryDto implements Serializable {

    @Serial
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
     * 唛架配比床次表主键
     */
    private String id;

    /**
     * 唛架配比床次表主键列表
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
     * 款式主键
     */
    private String styleId;
    /**
     * 精准匹配
     */
    private String eqStyleId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 唛架配比表主键
     */
    private String propId;
    /**
     * 精准匹配
     */
    private String eqPropId;

    /**
     * 唛架配比主键列表
     * */
    private List<String> propIdList;
    /**
     * 唛架配比主键列表
     * */
    @QueryWrapperConfig(ignore = true)
    private List<String> nePropIdList;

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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 部位代码
     * */
    private String partCode;

    /**
     *
     * 唛架更新状态 0-否 1-是
     * */
    @QueryWrapperConfig(ignore = true)
    private Boolean markerUpdateStatus;


    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    /**
     * 旧货号列表
     */
    private List<String>  oldArticleNoList;


    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 裁剪下发明细状态(0-待下发 1-已下发)
     */
    private Boolean cropPushStatus;

    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;


    private List<String> productInstructCropIdList;

    /**
     * 布种查询字段
     */
    private String selectPartCode;
    /**
     * 布种模糊查询字段
     */
    private String likeSelectPartCode;

    /**
     * 拆分源床次id
     */
    private String spiltSourceBedId;
}
