package com.cnatii.mom.data.remote;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.data.biz.WorkshopBiz;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.mapper.WorkshopMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/remote/workshop")
public class WorkshopRemote {

    private final WorkshopBiz biz;

    @GetMapping("/queryById/{id}")
    public DataWorkshopViewDto queryById(@PathVariable("id") String id) {
        return WorkshopMapper.INSTANCE.entity2ViewDto(biz.queryById(id));
    }

    @GetMapping("/queryByCode/{code}")
    public DataWorkshopViewDto queryByCode(@PathVariable("code") String code) {
        return WorkshopMapper.INSTANCE.entity2ViewDto(biz.getOne(new LambdaQueryWrapper<Workshop>().eq(Workshop::getCode, code)));
    }

    @PostMapping("/queryList")
    public List<DataWorkshopViewDto> queryList(@RequestBody DataWorkshopQueryDto queryWorkshopDto) {
        return WorkshopMapper.INSTANCE.entityList2ViewDtoList(biz.queryList(queryWorkshopDto));
    }

    /**
     * 通过条件查询指定对象
     *
     * @param queryDto 查询dto
     * @return {@link DataWorkshopViewDto }
     */
    @PostMapping("/queryModel")
    public DataWorkshopViewDto queryModel(@RequestBody DataWorkshopQueryDto queryDto){
        return WorkshopMapper.INSTANCE.entity2ViewDto(biz.queryByModel(queryDto));
    }
}
