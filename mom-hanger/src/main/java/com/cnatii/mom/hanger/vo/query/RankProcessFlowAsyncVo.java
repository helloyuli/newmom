package com.cnatii.mom.hanger.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

/**
 * 人机排位工序流同步对象
 *
 * @author WangY
 * @date 2024/01/24
 */
@Data
public class RankProcessFlowAsyncVo {

    @Schema(description = "人机排位主键")
    @NotEmpty(message = "人机排位主键列表不能为空")
    private List<String> rankIdList;
}
