package com.cnatii.mom.pdm.vo.output;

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
public class AgencyNatureGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "员工名称")
    private String userName;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "机构编码")
    private String agencyCode;

    @Schema(description = "机构名称")
    private String agencyName;

    @Schema(description = "品牌ID组")
    private String brandId;

    @Schema(description = "品牌ID组集合")
    private List<String> brandIdList;

    @Schema(description = "品牌ID组集合名称")
    private String brandIdListName;

    @Schema(description = "品名ID组")
    private String styleClassifyId;

    @Schema(description = "品名ID组集合")
    private List<String> styleClassifyIdList;

    @Schema(description = "品名ID组集合名称")
    private String styleClassifyIdListName;

    @Schema(description = "针梭织类型(字典)")
    private String knittingCode;

    @Schema(description = "针梭织类型(字典)集合")
    private List<String> knittingCodeList;

    @Schema(description = "针梭织类型(字典)集合名称")
    private String knittingCodeListName;

    @Schema(description = "上下装类型(字典)")
    private String clothingTypeCode;

    @Schema(description = "上下装类型(字典)集合")
    private List<String> clothingTypeCodeList;

    @Schema(description = "上下装类型(字典)集合名称")
    private String clothingTypeCodeListName;

    @Schema(description = "性别类型(字典)")
    private String genderTypeCode;

    @Schema(description = "性别类型(字典)集合")
    private List<String> genderTypeCodeList;

    @Schema(description = "性别类型(字典)集合名称")
    private String genderTypeCodeListName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
