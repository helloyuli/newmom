package com.cnatii.mom.common.product.dto.query;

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
 * 报工汇总查询表DTO
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportGroupPrintQueryDto extends CommonQueryDto implements Serializable {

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
     * tenantId
     */
    private String tenantId;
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
     * 款式主键
     * */
    private List<String> modelIdList;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款式代码列表
     * */
    private List<String> modelCodeList;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号
     */
    private String eqArticleNo;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 尺码
     */
    private String eqMeasures;

    /**
     * 顺序号
     */
    private Integer printNextId;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 工序编码
     */
    private String processLibCode;

    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段code
     */
    private String workshopCode;

    /**
     * 工段name
     */
    private String workshopName;

    /**
     * 报工类型:3 配套线外,6车缝线外,7车缝线内
     */
    private Byte reportType;

    /**
     * 用户主键
     */
    private String userId;

    /**
     * 用户主键列表
     * */
    private List<String> userIdList;

    /**
     * 员工工号
     */
    private String workNo;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 吊挂产线or部门主键
     */
    private String productLineId;

    /**
     * 产线名称or部门名称
     */
    private String lineName;

    /**
     * 报工数量
     */
    private Integer reportCount;

    /**
     * 报工日期
     */
    private String reportDate;
    /**
     * 报工日期
     */
    private String eqReportDate;

    /**
     * 报工日期列表
     * */
    private List<String> reportDateList;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    private String startReportDate;

    private String endReportDate;

}
