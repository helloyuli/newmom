package com.cnatii.mom.common.product.dto.add;

import com.cnatii.mom.common.product.dto.view.ModelProcessLibShowViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import lombok.Data;

import java.util.List;

/**
 * 款式工序流新增操作对象
 *
 * @author WangY
 * @date 2023/11/21
 */
@Data
public class ModelProcessLibLineToAddDto {


    /**
     * 连线起点
     * */
    private ModelProcessLibViewDto beginPointVo;

    /**
     * 连线终点
     * */
    private ModelProcessLibViewDto endPointVo;

    /**
     * 款式工序流模型
     * */
    private List<ModelProcessLibShowViewDto> allLineList;
}
