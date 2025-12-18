package com.cnatii.mom.crop.remote;

import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.crop.dto.add.ClassMeteAddDto;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import com.cnatii.mom.crop.biz.ClassMeteBiz;
import com.cnatii.mom.crop.entity.ClassMete;
import com.cnatii.mom.crop.mapper.ClassMeteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/classMete")
public class ClassMeteRemote {

    private final ClassMeteBiz classMeteBiz;

    @PostMapping(value = "/create/batch")
    public Boolean batchAdd(@RequestBody List<ClassMeteAddDto> list) {
        return classMeteBiz.batchAdd(list);
    }

    @DeleteMapping(value = "/del/{cropPlanId}")
    public Boolean delByCropPlanId(@PathVariable("cropPlanId") String cropPlanId) {
        return classMeteBiz.delByCropPlanId(cropPlanId);
    }


    @GetMapping(value = "/query/{cropPlanId}")
    ClassMeteViewDto queryByCropPlanId(@PathVariable("cropPlanId") String cropPlanId){
        ClassMete classMete = classMeteBiz.queryByModel(ClassMeteQueryDto.builder().cropPlanId(cropPlanId).build());
        return ClassMeteMapper.INSTANCE.entity2ViewDto(classMete);
    }

    /**
     *  根据条件查询裁剪班组分配列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link ClassMeteViewDto }>
     */
    @PostMapping(value = "/queryList")
    List<ClassMeteViewDto> queryList(@RequestBody ClassMeteQueryDto queryDto) {
        List<ClassMete> list = classMeteBiz.queryList(queryDto);
        return ClassMeteMapper.INSTANCE.entityList2ViewDtoList(list);
    }
}
