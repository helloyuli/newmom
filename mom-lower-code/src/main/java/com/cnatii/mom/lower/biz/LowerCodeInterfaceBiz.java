package com.cnatii.mom.lower.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.lower.dto.add.LowerCodeInterfaceAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeInterfaceModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeInterfaceQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeInterfaceViewDto;
import com.cnatii.mom.lower.entity.CodeInterface;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 页面接口表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodeInterfaceBiz extends IService<CodeInterface> {

    /**
     * 新增页面接口表信息
     *
     * @param addLowerCodeInterfaceDto 新增页面接口表信息
     * @return 新增页面接口表信息
     */
    Boolean add(LowerCodeInterfaceAddDto addLowerCodeInterfaceDto);


    /**
     * 批量新增页面接口表信息
     *
     * @param addLowerCodeInterfaceDtoList 批量新增页面接口表信息
     * @return 批量新增页面接口表信息
     */
    Boolean batchAdd(List<LowerCodeInterfaceAddDto> addLowerCodeInterfaceDtoList);


    /**
     * 更新页面接口表信息
     *
     * @param modifyLowerCodeInterfaceDto 更新页面接口表信息
     * @return 更新页面接口表信息
     */
    Boolean update(LowerCodeInterfaceModifyDto modifyLowerCodeInterfaceDto);


    /**
     * 删除页面接口表信息
     *
     * @param id 页面接口表Id
     * @return 删除页面接口表信息
     */
    Boolean delete(Long id);


    /**
     * 根据页面接口表ID查询页面接口表信息
     *
     * @param id 页面接口表ID
     * @return 根据页面接口表ID查询页面接口表信息
     */
    CodeInterface queryById(Long id);


    /**
     * 根据条件查询页面接口表 信息
     *
     * @param queryLowerCodeInterfaceDto 查询页面接口表dto
     * @return 页面接口表 信息
     */
    CodeInterface queryByModel(LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto);


    /**
     * 查询页面接口表列表（不分页）
     *
     * @param queryLowerCodeInterfaceDto 查询页面接口表dto
     * @return 页面接口表列表
     */
    List<CodeInterface> queryList(LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto);


    /**
     * 分页查询页面接口表列表
     *
     * @param queryLowerCodeInterfaceDto 查询页面接口表dto
     * @return 页面接口表列表
     */
    PageInfo<LowerCodeInterfaceViewDto> queryLowerCodeInterfacePage(LowerCodeInterfaceQueryDto queryLowerCodeInterfaceDto);

}
