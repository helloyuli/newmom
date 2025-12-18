package com.cnatii.mom.common.product.dto.add;

import com.cnatii.mom.common.product.dto.view.ModelProcessLibShowViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import lombok.Data;

import java.util.List;

/**
 * 款式工序流删除连线请求对象
 *
 * @author WangY
 * @date 2023/11/23
 */
@Data
public class ModelProcessLibDeleteLineViewDto {


    /**
     * 连线关联的节点列表
     * */
    private List<ModelProcessLibViewDto> lineConnectPointList;


    /**
     * 款式工序流模型
     * */
    private List<ModelProcessLibShowViewDto> allLineList;
}
