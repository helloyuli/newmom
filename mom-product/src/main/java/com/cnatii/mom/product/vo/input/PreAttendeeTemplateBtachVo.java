package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;


@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增产前会议-参会人员模板表VO")
public class PreAttendeeTemplateBtachVo {

    private static final long serialVersionUID = 1L;

    @Schema(description = "版本id")
    private String templateVersionId;

    @Schema(description = "版本名称")
    private String templateVersionName;

    @Schema(description = "任务code和责任人")
    @NotEmpty(message = "任务code和责任人不能为空")
    private List<PreAttendeeTemplatetaskCode> taskCodeAndPeopleList;

    @Data
    @Accessors(chain = true)
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PreAttendeeTemplatetaskCode {
        @Schema(description = "任务code(数据来源:数据字典)")
        private String taskCode;

        @Schema(description = "任务名称(数据来源:数据字典)")
        private String taskName;

        @Schema(description = "责任人拼接字段")
        private String responsiblePersons;

        @Schema(description = "责任人集合")
        private List<String> responsiblePersonList;

        @Schema(description = "默认下拉用户数据")
        private List<Map<String, String>> defaultUserList;
    }

}
