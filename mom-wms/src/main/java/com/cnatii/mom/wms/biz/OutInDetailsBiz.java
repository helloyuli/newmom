package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.OutInDetails;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.OutInDetailsAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutInDetailsModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutInDetailsQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutInDetailsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 出入库明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
public interface OutInDetailsBiz extends IService<OutInDetails> {

    /**
     * 新增出入库明细信息
     *
     * @param addOutInDetailsDto 新增出入库明细信息
     * @return 新增出入库明细信息
     */
    Boolean add(OutInDetailsAddDto addOutInDetailsDto);


    /**
     * 批量新增出入库明细信息
     *
     * @param addOutInDetailsDtoList 批量新增出入库明细信息
     * @return 批量新增出入库明细信息
     */
    Boolean batchAdd(List<OutInDetailsAddDto> addOutInDetailsDtoList);


    /**
     * 更新出入库明细信息
     *
     * @param modifyOutInDetailsDto 更新出入库明细信息
     * @return 更新出入库明细信息
     */
    Boolean update(OutInDetailsModifyDto modifyOutInDetailsDto);


    /**
     * 删除出入库明细信息
     *
     * @param id 出入库明细Id
     * @return 删除出入库明细信息
     */
    Boolean delete(String id);


    /**
     * 根据出入库明细ID查询出入库明细信息
     *
     * @param id 出入库明细ID
     * @return 根据出入库明细ID查询出入库明细信息
     */
    OutInDetails queryById(String id);


    /**
     * 根据条件查询出入库明细 信息
     *
     * @param queryOutInDetailsDto 查询出入库明细dto
     * @return 出入库明细 信息
     */
    OutInDetails queryByModel(OutInDetailsQueryDto queryOutInDetailsDto);


    /**
     * 查询出入库明细列表（不分页）
     *
     * @param queryOutInDetailsDto 查询出入库明细dto
     * @return 出入库明细列表
     */
    List<OutInDetails> queryList(OutInDetailsQueryDto queryOutInDetailsDto);


    /**
     * 分页查询出入库明细列表
     *
     * @param queryOutInDetailsDto 查询出入库明细dto
     * @return 出入库明细列表
     */
    PageInfo<OutInDetailsViewDto> queryOutInDetailsPage(OutInDetailsQueryDto queryOutInDetailsDto);

}
