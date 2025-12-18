package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataProcessLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import com.cnatii.mom.data.entity.ProcessLevel;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序等级 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface ProcessLevelBiz extends IService<ProcessLevel> {

    /**
     * 新增工序等级信息
     *
     * @param addProcessLevelDto 新增工序等级信息
     * @return 新增工序等级信息
     */
    Boolean add(DataProcessLevelAddDto addProcessLevelDto);


    /**
     * 批量新增工序等级信息
     *
     * @param addProcessLevelDtoList 批量新增工序等级信息
     * @return 批量新增工序等级信息
     */
    Boolean batchAdd(List<DataProcessLevelAddDto> addProcessLevelDtoList);


    /**
     * 更新工序等级信息
     *
     * @param modifyProcessLevelDto 更新工序等级信息
     * @return 更新工序等级信息
     */
    Boolean update(DataProcessLevelModifyDto modifyProcessLevelDto);


    /**
     * 删除工序等级信息
     *
     * @param id 工序等级Id
     * @return 删除工序等级信息
     */
    Boolean delete(String id);


    /**
     * 根据工序等级ID查询工序等级信息
     *
     * @param id 工序等级ID
     * @return 根据工序等级ID查询工序等级信息
     */
    ProcessLevel queryById(String id);


    /**
     * 根据条件查询工序等级 信息
     *
     * @param queryProcessLevelDto 查询工序等级dto
     * @return 工序等级 信息
     */
    ProcessLevel queryByModel(DataProcessLevelQueryDto queryProcessLevelDto);


    /**
     * 查询工序等级列表（不分页）
     *
     * @param queryProcessLevelDto 查询工序等级dto
     * @return 工序等级列表
     */
    List<ProcessLevel> queryList(DataProcessLevelQueryDto queryProcessLevelDto);


    /**
     * 分页查询工序等级列表
     *
     * @param queryProcessLevelDto 查询工序等级dto
     * @return 工序等级列表
     */
    PageInfo<DataProcessLevelViewDto> queryProcessLevelPage(DataProcessLevelQueryDto queryProcessLevelDto);

}
