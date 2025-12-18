package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 产前会议-参会人员模板表VO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前会议-参会人员模板表VO")
public class PreAttendeeTemplateGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "版本id")
    private String templateVersionId;

    @Schema(description = "版本名称")
    private String templateVersionName;

    @Schema(description = "任务code(数据来源:数据字典)")
    private String taskCode;

    @Schema(description = "任务名称(数据来源:数据字典)")
    private String taskName;

    @Schema(description = "责任人(员工id,员工id)")
    private String responsiblePersons;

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

    @Schema(description = "责任人(员工id,员工id)集合")
    private List<String> responsiblePersonList;

    @Schema(description = "默认下拉用户数据")
    private List<Map<String, String>> defaultUserList;


}
