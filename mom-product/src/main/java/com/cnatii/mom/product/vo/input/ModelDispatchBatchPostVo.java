package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 款式信息-派工VO
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式信息-派工VO")
public class ModelDispatchBatchPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "款式基础信息主键")
    @NotBlank(message = "款式基础信息主键不能为空")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;


    @Schema(description = "派工信息")
    @NotEmpty(message = "派工信息不能为空")
    private transient List<DispatchUserVo> dispatchUserVo;

    @Data
    public static class DispatchUserVo{

        @Schema(description = "工序库主键")
        private String processLibId;

        @Schema(description = "工序库主键")
        private String processId;

        @Schema(description = "工序库code")
        private String processCode;

        @Schema(description = "工序库名称")
        private String processName;

        @Schema(description = "派工人列表")
        @NotEmpty(message = "派工人列表不能为空")
        private List<AccountUserModifyDto> userList;
    }

}
