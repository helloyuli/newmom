package com.cnatii.mom.crop.service.impl;

import com.cnatii.mom.common.crop.dto.add.CropSupermarketCarAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketCarModifyDto;
import com.cnatii.mom.crop.biz.SupermarketCarBiz;
import com.cnatii.mom.crop.service.SupermarketCarService;
import com.cnatii.mom.crop.service.SupermarketService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 裁片车管理 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Service
public class SupermarketCarServiceImpl implements SupermarketCarService {

    @Resource
    private SupermarketCarBiz supermarketCarBiz;

    @Override
    public Boolean add(CropSupermarketCarAddDto addDto) {
        return supermarketCarBiz.add(addDto);
    }

    @Override
    public Boolean update(CropSupermarketCarModifyDto modifyDto) {
        return supermarketCarBiz.update(modifyDto);
    }
}
