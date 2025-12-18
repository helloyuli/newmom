package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import com.cnatii.mom.data.biz.WorkshopAccountBiz;
import com.cnatii.mom.data.entity.WorkshopAccount;
import com.cnatii.mom.data.mapper.WorkshopAccountMapper;
import com.cnatii.mom.data.mapper.WorkshopAccountMapperImpl;
import com.cnatii.mom.data.mapper.WorkshopMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/remote/workshopAccount")
public class WorkshopAccountRemote {

    private final WorkshopAccountBiz biz;

    @PostMapping("/queryList")
    List<WorkshopAccountViewDto> queryList(@RequestBody WorkshopAccountQueryDto workshopAccountQueryDto){
        return WorkshopAccountMapper.INSTANCE.entityList2ViewDtoList(biz.queryList(workshopAccountQueryDto));
    }
}
