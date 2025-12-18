package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
 * 报工汇总表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportGroupQueryDto extends CommonQueryDto implements Serializable {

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
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 款式基础信息颜色主键
     */
    private String modelColourGroupId;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 工序库主键
     */
    private String processLibId;

    /**
     * 用户主键
     */
    private String userId;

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
     * 产线主键
     */
    private String productLineId;

    /**
     * 挂片数量
     */
    private Integer hangCount;

    /**
     * 累计产量
     */
    private Integer sumCount;

    /**
     * 报工数量
     */
    private Integer reportCount;

    /**
     * 审核产量
     */
    private Integer auditCount;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 账单日期起
     */
    private LocalDate startBillDate;
    /**
     * 账单日期结束
     */
    private LocalDate endBillDate;

    /**
     * 状态:0待组长审核,1待课长审核,2审核通过,3已上传
     */
    private Byte status;

    /**
     * 报工日期
     */
    private String reportDate;
    /**
     * 精准匹配
     */
    private String eqReportDate;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 工段id
     */
    private String workshopId;
    /**
     * 工段主键列表
     * */
    private List<String> workshopIdList;

    /**
     * 工段id列表
     */
    private List<String> processLibIdList;

    /**
     * 工序编码
     */
    private String processLibCode;
    /**
     * 工序名
     */
    private String processLibName;

    /**
     * 工段name
     */
    private String workshopName;

    private String startReportDate;

    private String endReportDate;

    private Byte reportType;
    @QueryWrapperConfig(ignore = true)
    private Integer startIndex;
    @QueryWrapperConfig(ignore = true)
    private Integer endIndex;
    /**
     * 顺序号
     */
    private Integer printNextId;
}
