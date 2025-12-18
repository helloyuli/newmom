package com.cnatii.mom.report.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.MatingStatisticAddDto;
import com.cnatii.mom.report.entity.MatingStatisticMain;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
public interface MatingStatisticMainBiz extends IService<MatingStatisticMain> {

    /**
     * 新增报工记录表信息
     *
     * @param addMatingStatisticDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    Boolean add(MatingStatisticAddDto addMatingStatisticDto);


    /**
     * 批量新增报工记录表信息
     *
     * @param addMatingStatisticDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    Boolean batchAdd(List<MatingStatisticAddDto> addMatingStatisticDtoList);


    /**
     * 删除报工记录表信息
     *
     * @param id 报工记录表Id
     * @return 删除报工记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据报工记录表ID查询报工记录表信息
     *
     * @param id 报工记录表ID
     * @return 根据报工记录表ID查询报工记录表信息
     */
    MatingStatisticMain queryById(String id);
}
