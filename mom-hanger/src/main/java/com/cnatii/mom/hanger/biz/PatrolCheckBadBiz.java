package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckBadAddDto;
import com.cnatii.mom.hanger.entity.PatrolCheckBad;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
public interface PatrolCheckBadBiz extends IService<PatrolCheckBad> {


    /**
     * 批量新增信息
     *
     * @param addPatrolCheckBadDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<PatrolCheckBadAddDto> addPatrolCheckBadDtoList);

}
