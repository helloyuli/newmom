package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisOperateAuditQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键ID
     */
    private String id;

    /**
     * 不等于主键
     */
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.NE)
    private String neId;

    /**
     * 主键ID列表
     */
    private List<String> idList;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键列表
     * */
    private List<String> modelIdList;

    /**
     * 款号
     */
    private String modelCode;


    /**
     * 款式工序分析主键
     */
    private String analysisId;

    /**
     * 款式工序分析主键
     */
    private List<String> analysisIdList;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 生产货号
     */
    private String produceArticleNo;

    /**
     * 生产货号列表
     */
    private List<String> produceArticleNoList;

    /**
     * 款式工序分析阶段
     */
    private Integer stage;

    /**
     * 审核状态(0-否,1-是)
     */
    private Integer auditStatus;

    /**
     * 是否为线上版本(1是|0否)
     */
    private Boolean isOnline;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
