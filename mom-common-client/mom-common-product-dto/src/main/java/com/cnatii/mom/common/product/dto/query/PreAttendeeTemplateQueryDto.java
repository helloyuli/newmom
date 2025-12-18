package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 产前会议-参会人员模板表DTO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreAttendeeTemplateQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 版本id
     */
    private String templateVersionId;

    /**
     * 版本id集合
     */
    private List<String> templateVersionIdList;


    /**
     * 版本名称
     */
    private String templateVersionName;


    /**
     * 任务code(数据来源:数据字典)
     */
    private String taskCode;


    /**
     * 任务名称(数据来源:数据字典)
     */
    private String taskName;


    /**
     * 责任人(员工id,员工id)
     */
    private String responsiblePersons;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 查询字段
     */
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    private List<String> groupByColumns;

}
