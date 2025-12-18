package com.cnatii.mom.crop.vo.output;

import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName InstructFormPrintViewMaxVo
 * @Description
 * @Author fyname
 * @Date 2023-11-17 18:56
 * @Version 1.0
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "大包，含小包")
public class InstructFormPrintViewMaxVo {

    @Schema(description = "大包id")
    private String id;


    @Schema(description = "小码集合")
    private List<InstructFormPrintGetVo> minCodeList = new ArrayList<>();
}
