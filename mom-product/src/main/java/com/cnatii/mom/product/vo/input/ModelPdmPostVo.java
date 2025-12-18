package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

/**
 * pdm款式提交对象
 *
 * @author WangY
 * @date 2024/11/25
 */
@Data
public class ModelPdmPostVo {

    @Schema(description = "款式主键")
    private String id;

    @Schema(description = "款式主键列表")
    private List<String> idList;

    @Schema(description = "跟单员主键")
    private String merchandiser;

    @Schema(description = "跟单员工名称")
    private String merchandiserName;

    @Schema(description = "版师id")
    private String patternMaker;

    @Schema(description = "版师名称")
    private String patternMakerName;

    @Schema(description = "交期")
    private LocalDate deliveryDate;

}
