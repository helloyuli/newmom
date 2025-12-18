package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.OverhaulFlawAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulFlawModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 检修疵点记录表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
public interface OverhaulFlawBiz extends IService<OverhaulFlaw> {

    /**
     * 新增检修疵点记录表信息
     *
     * @param addOverhaulFlawDto 新增检修疵点记录表信息
     * @return 新增检修疵点记录表信息
     */
    Boolean add(OverhaulFlawAddDto addOverhaulFlawDto);


    /**
     * 批量新增检修疵点记录表信息
     *
     * @param addOverhaulFlawDtoList 批量新增检修疵点记录表信息
     * @return 批量新增检修疵点记录表信息
     */
    Boolean batchAdd(List<OverhaulFlawAddDto> addOverhaulFlawDtoList);


    /**
     * 更新检修疵点记录表信息
     *
     * @param modifyOverhaulFlawDto 更新检修疵点记录表信息
     * @return 更新检修疵点记录表信息
     */
    Boolean update(OverhaulFlawModifyDto modifyOverhaulFlawDto);


    /**
     * 删除检修疵点记录表信息
     *
     * @param id 检修疵点记录表Id
     * @return 删除检修疵点记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据检修疵点记录表ID查询检修疵点记录表信息
     *
     * @param id 检修疵点记录表ID
     * @return 根据检修疵点记录表ID查询检修疵点记录表信息
     */
    OverhaulFlaw queryById(String id);


    /**
     * 根据条件查询检修疵点记录表 信息
     *
     * @param queryOverhaulFlawDto 查询检修疵点记录表dto
     * @return 检修疵点记录表 信息
     */
    OverhaulFlaw queryByModel(OverhaulFlawQueryDto queryOverhaulFlawDto);


    /**
     * 查询检修疵点记录表列表（不分页）
     *
     * @param queryOverhaulFlawDto 查询检修疵点记录表dto
     * @return 检修疵点记录表列表
     */
    List<OverhaulFlaw> queryList(OverhaulFlawQueryDto queryOverhaulFlawDto);


    /**
     * 分页查询检修疵点记录表列表
     *
     * @param queryOverhaulFlawDto 查询检修疵点记录表dto
     * @return 检修疵点记录表列表
     */
    PageInfo<OverhaulFlawViewDto> queryOverhaulFlawPage(OverhaulFlawQueryDto queryOverhaulFlawDto);

    Boolean updateByIdList(List<String> collect);


    /**
     * 通过产线和创建时间获取修疵点记录表
     *
     * @param queryOverhaulFlawDto 查询检修缺陷dto
     * @return {@link List }<{@link OverhaulFlawViewDto }>
     * @author lifuhao
     * @date 2024/11/01 15:50:22
     */
    List<OverhaulFlawViewDto> getOverhaulFlawByLineIdAndCreateTime(OverhaulFlawQueryDto queryOverhaulFlawDto);
}
