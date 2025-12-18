package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.CropInstructSpreaderDetailClothClientFallback;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 拉布记录卷包明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_spreader_detail_cloth", contextId = "CropInstructSpreaderDetailClothClient", fallback = CropInstructSpreaderDetailClothClientFallback.class)
public interface CropInstructSpreaderDetailClothClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link InstructSpreaderDetailClothViewDto }>
     */
    @PostMapping("/queryList")
    List<InstructSpreaderDetailClothViewDto> queryList(@RequestBody InstructSpreaderDetailClothQueryDto queryDto);

}
