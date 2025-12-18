package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.query.ClothingTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.ClothingTypeViewDto;
import com.cnatii.mom.data.biz.ClothingTypeBiz;
import com.cnatii.mom.data.entity.ClothingType;
import com.cnatii.mom.data.mapper.ClothingTypeMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 针步类别远程服务
 *
 * @author WangY
 * @date 2024/07/17
 */
@RestController
@RequestMapping("/remote/data_clothing_type")
public class ClothingTypeRemote {

    @Resource
    private ClothingTypeBiz biz;


    /**
     * 通过模型查询对应的针步类别信息
     *
     * @param queryDto 查询dto
     * @return {@link ClothingTypeViewDto }
     */
    @PostMapping(value = "/queryModel")
    public ClothingTypeViewDto queryModel(@RequestBody ClothingTypeQueryDto queryDto){
        ClothingType clothingType = biz.queryByModel(queryDto);
        return ClothingTypeMapper.INSTANCE.entity2ViewDto(clothingType);
    }
}
