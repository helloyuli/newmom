package com.cnatii.mom.lower.service;

import com.cnatii.mom.common.lower.dto.query.LowerCodePageQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageViewDto;

import java.util.List;

/**
 * <p>
 * 页面表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodePageService {


    /**
     * 查询页面列表,并根据返回数据进行数据整理
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    List<LowerCodePageViewDto> queryPageList(LowerCodePageQueryDto queryDto);


    /**
     * 查询页面列表，并返回子页面层级信息
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    List<LowerCodePageViewDto> queryPageHasSonList(LowerCodePageQueryDto queryDto);


    /**
     * 根据主键查询页面信息
     *
     * @param id id
     * @return {@link LowerCodePageViewDto}
     */
    LowerCodePageViewDto queryPageById(String id);

    /**
     * 查询页面列表，并返回按钮层级信息
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link LowerCodePageViewDto}>
     */
    List<LowerCodePageViewDto> queryPageButtonList(LowerCodePageQueryDto queryDto);


}
