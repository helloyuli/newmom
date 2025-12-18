
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelConfirmViewDto;
import com.cnatii.mom.pdm.biz.MaterialBiz;
import com.cnatii.mom.pdm.biz.ModelConfirmBiz;
import com.cnatii.mom.pdm.entity.Material;
import com.cnatii.mom.pdm.entity.ModelConfirm;
import com.cnatii.mom.pdm.mapper.MaterialMapper;
import com.cnatii.mom.pdm.mapper.ModelConfirmMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/pdm_material")
@RequiredArgsConstructor
public class PdmMaterialRemote {

    private final MaterialBiz materialBiz;

    @PostMapping("/queryList")
    List<MaterialViewDto> queryList(@RequestBody MaterialQueryDto queryDto){
        List<Material> materials = materialBiz.queryList(queryDto);
        if (CollUtil.isEmpty(materials)){
            return null;
        }

        return MaterialMapper.INSTANCE.entityList2ViewDtoList(materials);
    }

}
