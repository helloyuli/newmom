package com.cnatii.mom.report.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.MatingStatisticDetailAddDto;
import com.cnatii.mom.report.entity.MatingStatisticDetail;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
public interface MatingStatisticDetailBiz extends IService<MatingStatisticDetail> {

    /**
     * 新增报工记录表信息
     *
     * @param addMatingStatisticDetailDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    Boolean add(MatingStatisticDetailAddDto addMatingStatisticDetailDto);


    /**
     * 批量新增报工记录表信息
     *
     * @param addMatingStatisticDetailDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    Boolean batchAdd(List<MatingStatisticDetailAddDto> addMatingStatisticDetailDtoList);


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
    MatingStatisticDetail queryById(String id);


}
