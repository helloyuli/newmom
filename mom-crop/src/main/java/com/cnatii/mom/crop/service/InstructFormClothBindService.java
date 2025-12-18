package com.cnatii.mom.crop.service;


import com.cnatii.mom.common.crop.dto.add.InstructFormClothBindAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormClothBindQueryDto;

import java.util.List;

/**
 * <p>
 * 菲票打印卷包绑定表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
public interface InstructFormClothBindService {

    Boolean batchAdd(InstructFormClothBindAddDto formClothBindAddDto);

    Boolean clearClothBind(InstructFormClothBindQueryDto bindQueryDto);
}
