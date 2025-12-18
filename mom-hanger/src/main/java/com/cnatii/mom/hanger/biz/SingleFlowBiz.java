package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.HangerSingleFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerSingleFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片上架单件流表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
public interface SingleFlowBiz extends IService<SingleFlow> {

    /**
     * 新增裁片上架单件流表信息
     *
     * @param addSingleFlowDto 新增裁片上架单件流表信息
     * @return 新增裁片上架单件流表信息
     */
    Boolean add(HangerSingleFlowAddDto addSingleFlowDto);


    /**
     * 批量新增裁片上架单件流表信息
     *
     * @param addSingleFlowDtoList 批量新增裁片上架单件流表信息
     * @return 批量新增裁片上架单件流表信息
     */
    Boolean batchAdd(List<HangerSingleFlowAddDto> addSingleFlowDtoList);


    /**
     * 更新裁片上架单件流表信息
     *
     * @param modifySingleFlowDto 更新裁片上架单件流表信息
     * @return 更新裁片上架单件流表信息
     */
    Boolean update(HangerSingleFlowModifyDto modifySingleFlowDto);


    /**
     * 删除裁片上架单件流表信息
     *
     * @param id 裁片上架单件流表Id
     * @return 删除裁片上架单件流表信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片上架单件流表ID查询裁片上架单件流表信息
     *
     * @param id 裁片上架单件流表ID
     * @return 根据裁片上架单件流表ID查询裁片上架单件流表信息
     */
    SingleFlow queryById(String id);


    /**
     * 根据条件查询裁片上架单件流表 信息
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 裁片上架单件流表 信息
     */
    SingleFlow queryByModel(HangerSingleFlowQueryDto querySingleFlowDto);


    /**
     * 查询裁片上架单件流表列表（不分页）
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 裁片上架单件流表列表
     */
    List<SingleFlow> queryList(HangerSingleFlowQueryDto querySingleFlowDto);


    /**
     * 分页查询裁片上架单件流表列表
     *
     * @param querySingleFlowDto 查询裁片上架单件流表dto
     * @return 裁片上架单件流表列表
     */
    PageInfo<HangerSingleFlowViewDto> querySingleFlowPage(HangerSingleFlowQueryDto querySingleFlowDto);

}
