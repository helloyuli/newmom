package com.cnatii.mom.crop.remote;

import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.cnatii.mom.crop.biz.InstructSpreaderDetailClothBiz;
import com.cnatii.mom.crop.entity.InstructSpreaderDetailCloth;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailClothMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description:
 * @Author: sxm
 * @Date: 2024/4/11 11:27
 */
@Slf4j
@RestController
@RequestMapping("/remote/crop_instruct_spreader_detail_cloth")
public class CropInstructSpreaderDetailRemote {

    @Resource
    private InstructSpreaderDetailClothBiz biz;

    /**
     * @Description:
     * @Author: sxm
     * @Date: 2024/4/11 11:25
     */
    @PostMapping("/queryList")
    List<InstructSpreaderDetailClothViewDto> queryList(@RequestBody InstructSpreaderDetailClothQueryDto queryDto) {
        List<InstructSpreaderDetailCloth> list = biz.queryList(queryDto);
        return InstructSpreaderDetailClothMapper.INSTANCE.entityList2ViewDtoList(list);
    }
}
