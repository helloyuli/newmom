package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.CropSupermarketCarAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketCarModifyDto;

/**
 * <p>
 * 裁片车管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
public interface SupermarketCarService {

    Boolean add(CropSupermarketCarAddDto addDto);

    Boolean update(CropSupermarketCarModifyDto modifyDto);
}
