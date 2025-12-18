package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 唛架配比床次尺码数量表DTO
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
public class MarkerPropBedNumQueryDto implements Serializable {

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
     * 唛架配比床次尺码数量表主键
     */
    private String id;

    /**
     * 唛架配比床次尺码数量表主键列表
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
    private List<String> articleNoList;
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
     * 唛架配比表主键列表
     * */
    private List<String> propIdList;

    /**
     * 唛架配比床次表主键
     */
    private String propBedId;
    /**
     * 精准匹配
     */
    private String eqPropBedId;

    /**
     *
     * */
    private List<String> propBedIdList;

    /**
     * 床次
     */
    private Integer bedCode;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 尺码的马克配比
     */
    private Integer sizeMaker;

    /**
     * 下单数量
     */
    @QueryWrapperConfig(ignore = true)
    private Integer orderNumber;

    /**
     * 排版数量
     */
    @QueryWrapperConfig(ignore = true)
    private Integer setNumber;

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
     * 本批次当前尺码待排件数
     * */
    private Long quality;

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
     * 旧货号列表
     */
    private List<String>  oldArticleNoList;

    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;

    /**
     * 布种查询字段
     */
    private String selectPartCode;
}
