package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 工价创建货号工段状态表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisArticleWorkshopStatusQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式code
     */
    private String modelCode;


    /**
     * 工序分析主键
     */
    private String analysisId;

    /**
     * 工序分析主键集合
     */
    private List<String> analysisIdList;



    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段
     */
    @QueryWrapperConfig(field = "workshop", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> workshopList;


    /**
     * 工段代码
     */
    private String workshopNo;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 工价上传状态
     */
    private Integer status;

    /**
     * 确认人
     */
    private String confirmPerson;


    /**
     * 确认人名称
     */
    private String confirmPersonName;


    /**
     * 确认完成时间
     */
    private LocalDateTime confirmTime;

    /**
     * 确认备注
     */
    private String confirmMemo;


    /**
     * 审核提交状态(0-未提交,1-已提交)
     */
    private Integer auditSubmitFlag;

    /**
     * 同步状态(0-未同步,1-已同步)
     */
    private Integer syncFlag;

    /**
     * 审核状态(0-待审核,1-审核中,2-已审核,3-已驳回)
     */
    private Integer auditStatus;

    /**
     * 审批路径
     */
    private String passAuditPath;


    /**
     * 审批人
     */
    private String auditPerson;


    /**
     * 审批人名称
     */
    private String auditPersonName;


    /**
     * 生产货号
     */
    private String produceArticleNo;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     工价创建状态表主键
     *
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> articleStatusIdList;

}
