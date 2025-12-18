package com.cnatii.mom.pdm.service;



import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingDetailModifyDto;

import java.util.List;

/**
 * <p>
 * 款式详情充绒明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
public interface ModelPlushFillingDetailService {

    Boolean updateModelPlushFillingDetailOrAddImage(ModelPlushFillingDetailModifyDto modifyDto);
}
