package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
 * 研发机构属性库VO
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "研发机构属性库VO")
public class AgencyNatureQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "员工名称")
    private String userName;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "姓名|工号组合查询")
    private String userNameNo;

    @Schema(description = "机构编码")
    private String agencyCode;

    @Schema(description = "品牌ID组")
    private String brandId;

    @Schema(description = "品名ID组")
    private String styleClassifyId;

    @Schema(description = "针梭织类型(字典)")
    private String knittingCode;

    @Schema(description = "上下装类型(字典)")
    private String clothingTypeCode;

    @Schema(description = "性别类型(字典)")
    private String genderTypeCode;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;
}
