package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 样衣库位表
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SampleClothingLocal extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 库位主键
     */
    private String localId;


    /**
     * 库位代码
     */
    private String localCode;


    /**
     * 样衣编号
     */
    private String sampleNo;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 样衣状态 1-入库 2-出库 3-借出 4-归还 5-装箱 6-报废
     */
    private Integer status;

    /**
     * 出库备注
     */
    private String memo;

    /**
     * 装箱条码号
     */
    private String packingCode;

    /**
     * 装箱人id
     */
    private String packerId;

    /**
     * 装箱人名字
     */
    private String packerName;

    /**
     * 装箱时间
     */
    private LocalDateTime packingTime;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}
