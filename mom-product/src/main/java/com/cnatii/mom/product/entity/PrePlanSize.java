package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 产前计划-尺码
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PrePlanSize extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前计划主键
     */
    private String planId;


    /**
     * 产前任务id
     */
    private String preJobId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String colorDetail;


    /**
     * 尺码
     */
    private String measure;


    /**
     * 排序
     */
    private Integer sort;


    /**
     * 封样数量
     */
    private Integer sealedSampleNum;


    /**
     * 培训样/技转样数量
     */
    private Integer trainingSampleNum;


    /**
     * 产前样数量
     */
    private Integer preProductSampleNum;


    /**
     * 内检数量
     */
    private Integer internalInspectNum;


    /**
     * 外检数量
     */
    private Integer externalInspectNum;


    /**
     * 汇总数量
     */
    private Integer sumNum;


    /**
     * 其他数量
     * */
    private Integer otherNum;

    /**
     * 备注
     * */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}
