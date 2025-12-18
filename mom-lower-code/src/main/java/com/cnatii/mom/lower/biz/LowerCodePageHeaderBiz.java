package com.cnatii.mom.lower.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageHeaderAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageHeaderModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageHeaderQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageHeaderViewDto;
import com.cnatii.mom.lower.entity.CodePageHeader;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 页面列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodePageHeaderBiz extends IService<CodePageHeader> {

    /**
     * 新增页面列表信息
     *
     * @param addLowerCodePageHeaderDto 新增页面列表信息
     * @return 新增页面列表信息
     */
    Boolean add(LowerCodePageHeaderAddDto addLowerCodePageHeaderDto);


    /**
     * 批量新增页面列表信息
     *
     * @param addLowerCodePageHeaderDtoList 批量新增页面列表信息
     * @return 批量新增页面列表信息
     */
    Boolean batchAdd(List<LowerCodePageHeaderAddDto> addLowerCodePageHeaderDtoList);


    /**
     * 更新页面列表信息
     *
     * @param modifyLowerCodePageHeaderDto 更新页面列表信息
     * @return 更新页面列表信息
     */
    Boolean update(LowerCodePageHeaderModifyDto modifyLowerCodePageHeaderDto);


    /**
     * 删除页面列表信息
     *
     * @param id 页面列表Id
     * @return 删除页面列表信息
     */
    Boolean delete(Long id);


    /**
     * 根据页面列表ID查询页面列表信息
     *
     * @param id 页面列表ID
     * @return 根据页面列表ID查询页面列表信息
     */
    CodePageHeader queryById(Long id);


    /**
     * 根据条件查询页面列表 信息
     *
     * @param queryLowerCodePageHeaderDto 查询页面列表dto
     * @return 页面列表 信息
     */
    CodePageHeader queryByModel(LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto);


    /**
     * 查询页面列表列表（不分页）
     *
     * @param queryLowerCodePageHeaderDto 查询页面列表dto
     * @return 页面列表列表
     */
    List<CodePageHeader> queryList(LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto);


    /**
     * 分页查询页面列表列表
     *
     * @param queryLowerCodePageHeaderDto 查询页面列表dto
     * @return 页面列表列表
     */
    PageInfo<LowerCodePageHeaderViewDto> queryLowerCodePageHeaderPage(LowerCodePageHeaderQueryDto queryLowerCodePageHeaderDto);

}
