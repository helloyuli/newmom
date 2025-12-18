package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.SchedulingWeight;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.SchedulingWeightAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingWeightModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingWeightQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingWeightViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 预排产权重 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface SchedulingWeightBiz extends IService<SchedulingWeight> {

    /**
     * 新增预排产权重信息
     *
     * @param addSchedulingWeightDto 新增预排产权重信息
     * @return 新增预排产权重信息
     */
    Boolean add(SchedulingWeightAddDto addSchedulingWeightDto);


    /**
     * 批量新增预排产权重信息
     *
     * @param addSchedulingWeightDtoList 批量新增预排产权重信息
     * @return 批量新增预排产权重信息
     */
    Boolean batchAdd(List<SchedulingWeightAddDto> addSchedulingWeightDtoList);


    /**
     * 更新预排产权重信息
     *
     * @param modifySchedulingWeightDto 更新预排产权重信息
     * @return 更新预排产权重信息
     */
    Boolean update(SchedulingWeightModifyDto modifySchedulingWeightDto);


    /**
     * 删除预排产权重信息
     *
     * @param id 预排产权重Id
     * @return 删除预排产权重信息
     */
    Boolean delete(String id);


    /**
     * 拨号
     *
     * @param ids 身份证件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 15:50:10
     */
    Boolean batchdelete(List<String> ids);


    /**
     * 根据预排产权重ID查询预排产权重信息
     *
     * @param id 预排产权重ID
     * @return 根据预排产权重ID查询预排产权重信息
     */
    SchedulingWeight queryById(String id);


    /**
     * 根据条件查询预排产权重 信息
     *
     * @param querySchedulingWeightDto 查询预排产权重dto
     * @return 预排产权重 信息
     */
    SchedulingWeight queryByModel(SchedulingWeightQueryDto querySchedulingWeightDto);


    /**
     * 查询预排产权重列表（不分页）
     *
     * @param querySchedulingWeightDto 查询预排产权重dto
     * @return 预排产权重列表
     */
    List<SchedulingWeight> queryList(SchedulingWeightQueryDto querySchedulingWeightDto);


    /**
     * 分页查询预排产权重列表
     *
     * @param querySchedulingWeightDto 查询预排产权重dto
     * @return 预排产权重列表
     */
    PageInfo<SchedulingWeightViewDto> querySchedulingWeightPage(SchedulingWeightQueryDto querySchedulingWeightDto);

}
