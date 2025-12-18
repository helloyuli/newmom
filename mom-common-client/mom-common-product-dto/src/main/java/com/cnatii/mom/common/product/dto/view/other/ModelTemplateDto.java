package com.cnatii.mom.common.product.dto.view.other;

import com.cnatii.mom.common.product.dto.view.ModelComponentViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import lombok.Data;

import java.util.List;

@Data
public class ModelTemplateDto {

    /**
     * 款式部件列表
     */
    List<ModelComponentViewDto> modelComponentList;

    /**
     * 款式工序列表
     */
    List<ModelProcessLibViewDto> modelProcessLibList;
}
