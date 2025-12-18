package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 款式BOM-关联明细DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelBomItemQueryDto extends CommonQueryDto implements Serializable {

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
     * 应用授权主键
     */
    private String id;

    /**
     * 应用授权主键列表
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
     * 款式基础信息主键
     */
    private String modelId;
    private List<String> modelIdList;
;

    /**
     * 款式bom主键
     */
    private String modelBomId;

    /**
     * 款式bom主键集合
     */
    private List<String> modelBomIdList;


    /**
     * 款式色域主键
     */
    private String modelColourGroupId;
    private List<String> modelColourGroupIdList;
    /**
     * 精准匹配
     */
    private String eqModelColourGroupId;

    /**
     * 色组号
     */
    private String colourDictionaryDetailCode;

    /**
     * 色组名称
     */
    private String colourDictionaryDetailName;


    /**
     * 色组值
     */
    private String colourDictionaryDetailValue;

    /**
     * 颜色信息(bom手动填写)
     */
    private String itemColour;
    /**
     * 精准匹配
     */
    private String eqItemColour;

    /**
     * 排序
     */
    private Integer sort;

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
     * 色域货号
     */
    private String colourArticleNo;
    private List<String> colourArticleNoList;

    /**
     * 老的套装货号
     */
    private String oldArticleNo;

    private List<String> oldArticleNoList;

}
