package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 线外报工统计表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OutlineSumQueryDto extends CommonQueryDto implements Serializable {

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
    @QueryWrapperConfig(field = "id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式主键列表
     */
    @QueryWrapperConfig(field = "model_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> modelIdList;

    /**
     * 款号
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 货号列表
     * */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> articleNoList;

    /**
     * 颜色
     */
    private String color;


    /**
     * 报工类型(1-单件流,2-包流)
     */
    private Integer reportType;

    /**
     * 顺序号
     */
    private Integer printNextId;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 工段主键
     */
    private String workshopId;


    /**
     * 工段编码
     */
    private String workshopCode;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 工序主键
     */
    private String processId;


    /**
     * 工序编码
     */
    private String processCode;

    /**
     * 工序编码列表
     * */
    @QueryWrapperConfig(field = "process_code", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> processCodeList;

    /**
     * 工序名称
     */
    private String processName;


    /**
     * 报工部门主键
     */
    private String reportDeptId;


    /**
     * 报工部门名称
     */
    private String reportDeptName;


    /**
     * 报工人主键
     */
    private String reportPersonId;


    /**
     * 报工人主键列表
     * */
    @QueryWrapperConfig(field = "report_person_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> reportPersonIdList;

    /**
     * 报工人工号
     */
    private String reportPersonWorkNo;


    /**
     * 报工人名称
     */
    private String reportPersonName;


    /**
     * 报工数量
     */
    private Integer reportNum;

    /**
     * 报工日期
     */
    private LocalDate reportDate;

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
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;

}
