package com.cnatii.mom.lower.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;
import com.cnatii.mom.lower.entity.CodePage;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 页面表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodePageBiz extends IService<CodePage> {

    /**
     * 新增页面表信息
     *
     * @param addLowerCodePageDto 新增页面表信息
     * @return 新增页面表信息
     */
    Boolean add(LowerCodePageAddDto addLowerCodePageDto);


    /**
     * 批量新增页面表信息
     *
     * @param addLowerCodePageDtoList 批量新增页面表信息
     * @return 批量新增页面表信息
     */
    Boolean batchAdd(List<LowerCodePageAddDto> addLowerCodePageDtoList);


    /**
     * 更新页面表信息
     *
     * @param modifyLowerCodePageDto 更新页面表信息
     * @return 更新页面表信息
     */
    Boolean update(LowerCodePageModifyDto modifyLowerCodePageDto);


    /**
     * 删除页面表信息
     *
     * @param id 页面表Id
     * @return 删除页面表信息
     */
    Boolean delete(String id);


    /**
     * 根据页面表ID查询页面表信息
     *
     * @param id 页面表ID
     * @return 根据页面表ID查询页面表信息
     */
    CodePage queryById(String id);


    /**
     * 根据条件查询页面表 信息
     *
     * @param queryLowerCodePageDto 查询页面表dto
     * @return 页面表 信息
     */
    CodePage queryByModel(LowerCodePageQueryDto queryLowerCodePageDto);


    /**
     * 查询页面表列表（不分页）
     *
     * @param queryLowerCodePageDto 查询页面表dto
     * @return 页面表列表
     */
    List<CodePage> queryList(LowerCodePageQueryDto queryLowerCodePageDto);


    /**
     * 分页查询页面表列表
     *
     * @param queryLowerCodePageDto 查询页面表dto
     * @return 页面表列表
     */
    PageInfo<LowerCodePageViewDto> queryLowerCodePagePage(LowerCodePageQueryDto queryLowerCodePageDto);

}
