package com.cnatii.mom.common.crop.client.fallback;

import com.cnatii.mom.common.crop.client.CropInstructSpreaderDetailClothClient;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 拉布记录卷包明细表
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@Component
public class CropInstructSpreaderDetailClothClientFallback implements CropInstructSpreaderDetailClothClient {

    @Override
    public List<InstructSpreaderDetailClothViewDto> queryList(InstructSpreaderDetailClothQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
