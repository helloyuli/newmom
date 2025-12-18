package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import com.cnatii.mom.data.biz.SeriesBiz;
import com.cnatii.mom.data.entity.Series;
import com.cnatii.mom.data.mapper.SeriesMapper;
import com.cnatii.mom.data.service.SeriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 系列表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/series")
public class SeriesRemote {

    private final SeriesBiz seriesBiz;
    private final SeriesService service;

    @Autowired
    public SeriesRemote(SeriesBiz seriesBiz, SeriesService service) {
        this.seriesBiz = seriesBiz;
        this.service = service;
    }


    /**
     * 同步数据
     *
     * @param list
     * @return
     */
    @PostMapping(value = "/addOrUpdate")
    public Boolean addOrUpdate(@RequestBody List<DataSeriesAddDto> list) {
        return service.addOrUpdate(list);
    }

    /**
     * 根据条件查询系列信息
     *
     * @param queryDto 查询dto
     * @return 系列详情
     */
    @PostMapping(value = "/queryByModel")
    public DataSeriesViewDto queryByModel(@RequestBody DataSeriesQueryDto queryDto) {
        Series series = seriesBiz.queryByModel(queryDto);
        if (series == null) {
            return null;
        }
        return SeriesMapper.INSTANCE.entity2ViewDto(series);
    }

    /**
     * 通过主键查询系列信息    实现类
     *
     * @param id id
     * @return {@link DataSeriesViewDto}
     */
    @GetMapping(value = "/queryById")
    public DataSeriesViewDto querySeriesById(@RequestParam("id") String id) {

        Series series = seriesBiz.queryById(id);
        if (series == null) {
            return null;
        }
        return SeriesMapper.INSTANCE.entity2ViewDto(series);
    }


    /**
     * 系列查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataSeriesViewDto }>
     */
    @PostMapping("/queryList")
    public List<DataSeriesViewDto> queryList(@RequestBody DataSeriesQueryDto queryDto){
        List<Series> series = seriesBiz.queryList(queryDto);
        return SeriesMapper.INSTANCE.entityList2ViewDtoList(series);
    }

}
