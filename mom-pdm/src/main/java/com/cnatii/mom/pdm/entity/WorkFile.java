package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 生产文件库
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class WorkFile extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 文件库主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 相关主键
     */
    private String linkId;


    /**
     * 文件产生的相关节点
     */
    private String fileNode;


    /**
     * 文件类型
     */
    private String fileType;


    /**
     * 链接
     */
    private String url;

    @TableLogic
    private Boolean delFlag;

}
