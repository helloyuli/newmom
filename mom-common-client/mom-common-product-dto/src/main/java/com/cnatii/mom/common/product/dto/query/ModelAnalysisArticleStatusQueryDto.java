package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工价创建货号状态表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisArticleStatusQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式主键列表
     * */
    private List<String> modelIdList;

    /**
     * 工序分析主键
     */
    private String analysisId;
    /**
     * 精准匹配
     */
    private String eqAnalysisId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 货号集合
     */
    private List<String> articleNoList;

    /**
     * 工价上传状态
     */
    private Integer status;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 工序禁用启用标志(0-启用,1-禁用)
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer disableFlag;

    /**
     * 阶段
     * */
    @QueryWrapperConfig(ignore = true)
    private Integer stage;

    /**
     * 是否同步
     * */
    private Integer syncFlag;

    /**
     * 审核流程配置表主键
     */
    private String auditProcessConfigId;

    /**
     * 版本号
     */
    private Integer versionNumber;

    /**
     * 版本列表
     */
    private List<Integer> versionNumberList;

    /**
     * 审核提交状态(0-未提交,1-已提交)
     * */
    private Integer auditSubmitFlag;
}
