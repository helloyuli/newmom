package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 唛架配比批次表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MarkerPropBatchQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 唛架配比批次表主键
     */
    private String id;

    /**
     * 不等于的唛架配比批次主键
     * */
    private String neId;

    /**
     * 唛架配比批次表主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 款式主键
     */
    private String styleId;
    private List<String> styleIdList;
    /**
    * 精准匹配
    */
    private String  eqStyleId;

    /**
     * 批次编码
     */
    private String batchNo;
    /**
    * 精准匹配
    */
    private List<String> batchNoList;
    /**
    * 精准匹配
    */
    private String  eqBatchNo;

    /**
     * 批次名称
     * */
    private String batchName;


    /**
     * 批次备注
     */
    private String memo;
    /**
    * 精准匹配
    */
    private String  eqMemo;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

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

    @Builder.Default
    @QueryWrapperConfig(ignore = true)
    private Boolean isAsc = false;


    /**
     * 合并规则品牌表id
     */
    private String mergingRuleBrandId;

    /**
     * 合并规则品牌表id
     */
    private List<String> mergingRuleBrandIdList;

    /**
     * 布种（部位）
     */
    private String partCode;

}
