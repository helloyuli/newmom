package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 报工汇总表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "报工汇总表VO")
public class ReportGroupQueryVo extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "产线主键")
    private String productLineId;

    @Schema(description = "状态:0待组长审核,1待课长审核,2审核通过,3已上传")
    private Byte status;

    @Schema(description = "报工日期")
    private String reportDate;

    @Schema(description = "货号")
    private String articleNo;

    /**
     * 工序编码
     */
    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工段idList")
    private List<String> workshopIdList;

    @Schema(description = "顺序号")
    private Integer printNextId;
}
