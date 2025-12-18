package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

/**
 * 用户角色批量提交对象
 *
 * @author WangY
 * @date 2024/03/19
 */
@Data
public class UserRoleBatchPostVo {

    @Schema(description = "主键列表")
    @NotEmpty(message = "主键列表不能为空")
    private List<String> idList;
}
