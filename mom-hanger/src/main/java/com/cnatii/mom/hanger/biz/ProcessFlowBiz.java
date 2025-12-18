package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.common.hanger.dto.add.ProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowViewDto;
import com.cnatii.mom.hanger.entity.ProcessFlow;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式信息-款式工序流 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
public interface ProcessFlowBiz extends IService<ProcessFlow> {

    /**
     * 新增款式信息-款式工序流信息
     *
     * @param addProcessFlowDto 新增款式信息-款式工序流信息
     * @return 新增款式信息-款式工序流信息
     */
    Boolean add(ProcessFlowAddDto addProcessFlowDto);


    /**
     * 批量新增款式信息-款式工序流信息
     *
     * @param addProcessFlowDtoList 批量新增款式信息-款式工序流信息
     * @return 批量新增款式信息-款式工序流信息
     */
    Boolean batchAdd(List<ProcessFlowAddDto> addProcessFlowDtoList);


    /**
     * 更新款式信息-款式工序流信息
     *
     * @param modifyProcessFlowDto 更新款式信息-款式工序流信息
     * @return 更新款式信息-款式工序流信息
     */
    Boolean update(ProcessFlowModifyDto modifyProcessFlowDto);


    /**
     * 删除款式信息-款式工序流信息
     *
     * @param id 款式信息-款式工序流Id
     * @return 删除款式信息-款式工序流信息
     */
    Boolean delete(String id);


    /**
     * 根据款式信息-款式工序流ID查询款式信息-款式工序流信息
     *
     * @param id 款式信息-款式工序流ID
     * @return 根据款式信息-款式工序流ID查询款式信息-款式工序流信息
     */
    ProcessFlow queryById(String id);


    /**
     * 根据条件查询款式信息-款式工序流 信息
     *
     * @param queryProcessFlowDto 查询款式信息-款式工序流dto
     * @return 款式信息-款式工序流 信息
     */
    ProcessFlow queryByModel(ProcessFlowQueryDto queryProcessFlowDto);


    /**
     * 查询款式信息-款式工序流列表（不分页）
     *
     * @param queryProcessFlowDto 查询款式信息-款式工序流dto
     * @return 款式信息-款式工序流列表
     */
    List<ProcessFlow> queryList(ProcessFlowQueryDto queryProcessFlowDto);


    /**
     * 分页查询款式信息-款式工序流列表
     *
     * @param queryProcessFlowDto 查询款式信息-款式工序流dto
     * @return 款式信息-款式工序流列表
     */
    PageInfo<ProcessFlowViewDto> queryProcessFlowPage(ProcessFlowQueryDto queryProcessFlowDto);

}
