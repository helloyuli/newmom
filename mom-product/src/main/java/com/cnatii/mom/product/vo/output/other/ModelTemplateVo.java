package com.cnatii.mom.product.vo.output.other;

import com.cnatii.mom.product.vo.output.ModelComponentGetVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetNewVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式模板")
@AllArgsConstructor
@NoArgsConstructor
public class ModelTemplateVo {

    @Schema(description = "款式部件列表")
    List<ModelComponentGetVo> modelComponentList;
    @Schema(description = "款式工序列表")
    List<ModelProcessLibGetNewVo> modelProcessLibList;

}
