package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataMergingRuleBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleBrandViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 合并规则品牌表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
public interface MergingRuleBrandService {

    /**
     * 分页查询品牌国家合并表
     * @param queryDto 查询dto
     * @return 返回列表
     */
    PageInfo<DataMergingRuleBrandViewDto> queryMergingRuleBrandPage(DataMergingRuleBrandQueryDto queryDto);

    /**
     * 查询品牌国家合并表
     * @param queryDto 查询dto
     * @return 返回列表
     */
    List<DataMergingRuleBrandViewDto> queryList(DataMergingRuleBrandQueryDto queryDto);

    /**
     * 删除国家国标规则表
     * @param id 主键id
     * @return 返回结果
     */
    Boolean delete(String id);

    /**
     * 新增国家合并规则
     * @param addDto 新增dto
     * @return 返回结果
     */
    Boolean add(DataMergingRuleBrandAddDto addDto);

    /**
     * 修改国家合并规则
     * @param modifyDto 修改dit
     * @return 返回结果
     */
    Boolean update(DataMergingRuleBrandModifyDto modifyDto);
}
