package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.WelfareSubsidies;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.WelfareSubsidiesAddDto;
import com.cnatii.mom.common.report.dto.modify.WelfareSubsidiesModifyDto;
import com.cnatii.mom.common.report.dto.query.WelfareSubsidiesQueryDto;
import com.cnatii.mom.common.report.dto.view.WelfareSubsidiesViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 固定薪及非福利性补贴 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
public interface WelfareSubsidiesBiz extends IService<WelfareSubsidies> {

    /**
     * 新增固定薪及非福利性补贴信息
     *
     * @param addWelfareSubsidiesDto 新增固定薪及非福利性补贴信息
     * @return 新增固定薪及非福利性补贴信息
     */
    Boolean add(WelfareSubsidiesAddDto addWelfareSubsidiesDto);


    /**
     * 批量新增固定薪及非福利性补贴信息
     *
     * @param addWelfareSubsidiesDtoList 批量新增固定薪及非福利性补贴信息
     * @return 批量新增固定薪及非福利性补贴信息
     */
    Boolean batchAdd(List<WelfareSubsidiesAddDto> addWelfareSubsidiesDtoList);


    /**
     * 更新固定薪及非福利性补贴信息
     *
     * @param modifyWelfareSubsidiesDto 更新固定薪及非福利性补贴信息
     * @return 更新固定薪及非福利性补贴信息
     */
    Boolean update(WelfareSubsidiesModifyDto modifyWelfareSubsidiesDto);


    /**
     * 删除固定薪及非福利性补贴信息
     *
     * @param id 固定薪及非福利性补贴Id
     * @return 删除固定薪及非福利性补贴信息
     */
    Boolean delete(String id);


    /**
     * 根据固定薪及非福利性补贴ID查询固定薪及非福利性补贴信息
     *
     * @param id 固定薪及非福利性补贴ID
     * @return 根据固定薪及非福利性补贴ID查询固定薪及非福利性补贴信息
     */
    WelfareSubsidies queryById(String id);


    /**
     * 根据条件查询固定薪及非福利性补贴 信息
     *
     * @param queryWelfareSubsidiesDto 查询固定薪及非福利性补贴dto
     * @return 固定薪及非福利性补贴 信息
     */
    WelfareSubsidies queryByModel(WelfareSubsidiesQueryDto queryWelfareSubsidiesDto);


    /**
     * 查询固定薪及非福利性补贴列表（不分页）
     *
     * @param queryWelfareSubsidiesDto 查询固定薪及非福利性补贴dto
     * @return 固定薪及非福利性补贴列表
     */
    List<WelfareSubsidies> queryList(WelfareSubsidiesQueryDto queryWelfareSubsidiesDto);


    /**
     * 分页查询固定薪及非福利性补贴列表
     *
     * @param queryWelfareSubsidiesDto 查询固定薪及非福利性补贴dto
     * @return 固定薪及非福利性补贴列表
     */
    PageInfo<WelfareSubsidiesViewDto> queryWelfareSubsidiesPage(WelfareSubsidiesQueryDto queryWelfareSubsidiesDto);

}
