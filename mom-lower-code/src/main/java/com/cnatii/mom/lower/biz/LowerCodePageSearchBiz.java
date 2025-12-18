package com.cnatii.mom.lower.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageSearchAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageSearchModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageSearchQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageSearchViewDto;
import com.cnatii.mom.lower.entity.CodePageSearch;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 页面选项表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodePageSearchBiz extends IService<CodePageSearch> {

    /**
     * 新增页面选项表信息
     *
     * @param addLowerCodePageSearchDto 新增页面选项表信息
     * @return 新增页面选项表信息
     */
    Boolean add(LowerCodePageSearchAddDto addLowerCodePageSearchDto);


    /**
     * 批量新增页面选项表信息
     *
     * @param addLowerCodePageSearchDtoList 批量新增页面选项表信息
     * @return 批量新增页面选项表信息
     */
    Boolean batchAdd(List<LowerCodePageSearchAddDto> addLowerCodePageSearchDtoList);


    /**
     * 更新页面选项表信息
     *
     * @param modifyLowerCodePageSearchDto 更新页面选项表信息
     * @return 更新页面选项表信息
     */
    Boolean update(LowerCodePageSearchModifyDto modifyLowerCodePageSearchDto);


    /**
     * 删除页面选项表信息
     *
     * @param id 页面选项表Id
     * @return 删除页面选项表信息
     */
    Boolean delete(Long id);


    /**
     * 根据页面选项表ID查询页面选项表信息
     *
     * @param id 页面选项表ID
     * @return 根据页面选项表ID查询页面选项表信息
     */
    CodePageSearch queryById(Long id);


    /**
     * 根据条件查询页面选项表 信息
     *
     * @param queryLowerCodePageSearchDto 查询页面选项表dto
     * @return 页面选项表 信息
     */
    CodePageSearch queryByModel(LowerCodePageSearchQueryDto queryLowerCodePageSearchDto);


    /**
     * 查询页面选项表列表（不分页）
     *
     * @param queryLowerCodePageSearchDto 查询页面选项表dto
     * @return 页面选项表列表
     */
    List<CodePageSearch> queryList(LowerCodePageSearchQueryDto queryLowerCodePageSearchDto);


    /**
     * 分页查询页面选项表列表
     *
     * @param queryLowerCodePageSearchDto 查询页面选项表dto
     * @return 页面选项表列表
     */
    PageInfo<LowerCodePageSearchViewDto> queryLowerCodePageSearchPage(LowerCodePageSearchQueryDto queryLowerCodePageSearchDto);

}
