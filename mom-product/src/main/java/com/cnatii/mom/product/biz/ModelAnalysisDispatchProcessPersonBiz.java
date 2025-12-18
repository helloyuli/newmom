package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcessPerson;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessPersonAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessPersonModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessPersonQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessPersonViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序派工员工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
public interface ModelAnalysisDispatchProcessPersonBiz extends IService<ModelAnalysisDispatchProcessPerson> {

    /**
     * 新增工序派工员工表信息
     *
     * @param addModelAnalysisDispatchProcessPersonDto 新增工序派工员工表信息
     * @return 新增工序派工员工表信息
     */
    Boolean add(ModelAnalysisDispatchProcessPersonAddDto addModelAnalysisDispatchProcessPersonDto);


    /**
     * 批量新增工序派工员工表信息
     *
     * @param addModelAnalysisDispatchProcessPersonDtoList 批量新增工序派工员工表信息
     * @return 批量新增工序派工员工表信息
     */
    Boolean batchAdd(List<ModelAnalysisDispatchProcessPersonAddDto> addModelAnalysisDispatchProcessPersonDtoList);


    /**
     * 更新工序派工员工表信息
     *
     * @param modifyModelAnalysisDispatchProcessPersonDto 更新工序派工员工表信息
     * @return 更新工序派工员工表信息
     */
    Boolean update(ModelAnalysisDispatchProcessPersonModifyDto modifyModelAnalysisDispatchProcessPersonDto);


    /**
     * 删除工序派工员工表信息
     *
     * @param id 工序派工员工表Id
     * @return 删除工序派工员工表信息
     */
    Boolean delete(String id);


    /**
     * 根据工序派工员工表ID查询工序派工员工表信息
     *
     * @param id 工序派工员工表ID
     * @return 根据工序派工员工表ID查询工序派工员工表信息
     */
    ModelAnalysisDispatchProcessPerson queryById(String id);


    /**
     * 根据条件查询工序派工员工表 信息
     *
     * @param queryModelAnalysisDispatchProcessPersonDto 查询工序派工员工表dto
     * @return 工序派工员工表 信息
     */
    ModelAnalysisDispatchProcessPerson queryByModel(ModelAnalysisDispatchProcessPersonQueryDto queryModelAnalysisDispatchProcessPersonDto);


    /**
     * 查询工序派工员工表列表（不分页）
     *
     * @param queryModelAnalysisDispatchProcessPersonDto 查询工序派工员工表dto
     * @return 工序派工员工表列表
     */
    List<ModelAnalysisDispatchProcessPerson> queryList(ModelAnalysisDispatchProcessPersonQueryDto queryModelAnalysisDispatchProcessPersonDto);


    /**
     * 分页查询工序派工员工表列表
     *
     * @param queryModelAnalysisDispatchProcessPersonDto 查询工序派工员工表dto
     * @return 工序派工员工表列表
     */
    PageInfo<ModelAnalysisDispatchProcessPersonViewDto> queryModelAnalysisDispatchProcessPersonPage(ModelAnalysisDispatchProcessPersonQueryDto queryModelAnalysisDispatchProcessPersonDto);

}
