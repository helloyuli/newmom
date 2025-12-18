package com.cnatii.mom.report.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @program: mom
 * @description:
 * @author: sxm
 * @create: 2024-04-10 14:38
 **/
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "拉布记录卷包明细表")
public class SpreaderClothInfoQueryVo {
    @Schema(description = "裁剪任务主键")
    @NotEmpty
    private List<String> instructFormIdList;
}
