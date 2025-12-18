package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 唛架配比主表DTO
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
public class MarkerPropQueryDto implements Serializable {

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
     * 唛架配比主表主键
     */
    private String id;

    /**
     * 唛架配比主表主键列表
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
     * 款式主键
     */
    @QueryWrapperConfig(field = "style_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> styleIdList;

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
     * 分部件排版
     */
    private Boolean separateStatus;

    /**
     * 部位
     * */
    private String partCode;

    /**
     * 部位
     * */
    private String likePartCode;

    /**
     * 不等于的部位代码
     * */
    private String nePartCode;

    /**
     * 面料名称
     */
    private String fabricName;
    /**
     * 精准匹配
     */
    private String eqFabricName;

    /**
     * 面料编号
     */
    private String fabricCode;
    /**
     * 精准匹配
     */
    private String eqFabricCode;

    /**
     * 面料颜色
     */
    private String fabricColor;
    /**
     * 精准匹配
     */
    private String eqFabricColor;

    /**
     * 幅宽
     */
    private BigDecimal fabricWidth;

    /**
     * 克重
     */
    private BigDecimal fabricWeight;

    /**
     * 采购
     */
    private BigDecimal fabricProcure;

    /**
     * 实耗
     */
    private BigDecimal fabricUse;

    /**
     * 损耗
     */
    private BigDecimal fabricLoss;

    /**
     * 单位
     */
    private String fabricUnit;
    /**
     * 精准匹配
     */
    private String eqFabricUnit;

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
     * 唛架批次
     * */
    private String batchId;

    private String eqBatchId;
    private List<String> batchIdList;
    /**
     * 部位
     */
    private String component;

    /**
     * 裁剪单号
     * */
    private String cropPlanId;

    /**
     * 裁剪单裁次主键
     * */
    private String cropPlanTimesId;

    /**
     * 通码状态 0-不是通码  1-是通码
     */
    private Boolean makeCodeStatus;

    /**
     *
     * 唛架更新状态 0-否 1-是
     * */
    private Boolean markerUpdateStatus;

    /**
     * 查询字段
     */
    @QueryWrapperConfig( ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig( ignore = true)
    private List<String> groupByColumns;

    /**
     * 款号
     */
    @QueryWrapperConfig( ignore = true)
    private String modelCode;

    /**
     * 季度
     */
    private String quarterDictionaryDetailCode;

    /**
     * 目标款式id
     */
    private String targetStyleId;

    /**
     * 目标款式批次id
     */
    private String targetBatchId;

    /**
     * 目标款式货号
     */
    private String targetArticleNo;

    /**
     * 唛架配比复制提交列表
     */
    private List<MarkerPropAddDto> markerPropCopyList;


    /**
     * 裁剪指令单主表id
     */
    private String productInstructCropId;


    /**
     * 裁剪指令单主表id
     */
    private List<String> productInstructCropIdList;


    /**
     * 裁剪下发明细状态(1-待唛架 2-待下发 4-已下发)
     */
    private Integer cropDetailStatus;
    /**
     * 裁剪下发明细状态(1-待唛架 2-待下发 4-已下发)
     */
    private Integer neCropDetailStatus;

    /**
     * 布种查询字段
     */
    private String selectPartCode;
    /**
     * 布种查询字段
     */
    private String likeSelectPartCode;
}
