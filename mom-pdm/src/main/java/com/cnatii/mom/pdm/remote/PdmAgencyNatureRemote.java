
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.cnatii.mom.pdm.biz.AgencyNatureBiz;
import com.cnatii.mom.pdm.biz.MaterialBiz;
import com.cnatii.mom.pdm.entity.AgencyNature;
import com.cnatii.mom.pdm.entity.Material;
import com.cnatii.mom.pdm.mapper.AgencyNatureMapper;
import com.cnatii.mom.pdm.mapper.MaterialMapper;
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
@RequestMapping("/remote/pdm_agency_nature")
@RequiredArgsConstructor
public class PdmAgencyNatureRemote {

    private final AgencyNatureBiz agencyNatureBiz;

    @PostMapping("/queryList")
    List<AgencyNatureViewDto> queryList(@RequestBody AgencyNatureQueryDto queryDto){
        List<AgencyNature> agencyNatures = agencyNatureBiz.queryList(queryDto);
        if (CollUtil.isEmpty(agencyNatures)){
            return null;
        }

        return AgencyNatureMapper.INSTANCE.entityList2ViewDtoList(agencyNatures);
    }

}
