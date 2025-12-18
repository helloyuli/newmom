package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 检验项目DTO
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class QualityTestProjectQueryDto implements Serializable {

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
     * 检验项目主键
     */
    private String id;

    /**
     * 不等于检验项目的主键
     * */
    private String neId;

    /**
     * 检验项目主键列表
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
     * 项目代码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    private List<String> codeList;

    /**
     * 项目名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 质检分类主键
     */
    private String typeId;

    /**
     * 质检分类主键集合
     */
    private List<String> typeIdList;
    /**
     * 精准匹配
     */
    private String eqTypeId;

    /**
     * 质检分类代码
     * */
    @QueryWrapperConfig(ignore = true)
    private String typeCode;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 是否对外状态(1-是,0-否)
     */
    private Boolean foreignFlag;

    /**
     * 状态
     */
    private Boolean status;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
