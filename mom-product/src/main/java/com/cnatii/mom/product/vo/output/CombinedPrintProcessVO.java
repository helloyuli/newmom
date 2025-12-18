package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.product.vo.output.BaoGongGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "报工记录表VO")
public class CombinedPrintProcessVO implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<InstructFormPrintViewDto> printList; // 菲票信息
    private List<String> articleNoList;
    private List<BaoGongGetVo> processList; // 工序信息
}