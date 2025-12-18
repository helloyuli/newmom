package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.OverhaulAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.hanger.entity.Overhaul;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂检修表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
public interface OverhaulBiz extends IService<Overhaul> {

    /**
     * 新增吊挂检修表信息
     *
     * @param addOverhaulDto 新增吊挂检修表信息
     * @return 新增吊挂检修表信息
     */
    String add(OverhaulAddDto addOverhaulDto);


    /**
     * 批量新增吊挂检修表信息
     *
     * @param addOverhaulDtoList 批量新增吊挂检修表信息
     * @return 批量新增吊挂检修表信息
     */
    Boolean batchAdd(List<OverhaulAddDto> addOverhaulDtoList);


    /**
     * 更新吊挂检修表信息
     *
     * @param modifyOverhaulDto 更新吊挂检修表信息
     * @return 更新吊挂检修表信息
     */
    Boolean update(OverhaulModifyDto modifyOverhaulDto);


    /**
     * 删除吊挂检修表信息
     *
     * @param id 吊挂检修表Id
     * @return 删除吊挂检修表信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂检修表ID查询吊挂检修表信息
     *
     * @param id 吊挂检修表ID
     * @return 根据吊挂检修表ID查询吊挂检修表信息
     */
    Overhaul queryById(String id);


    /**
     * 根据条件查询吊挂检修表 信息
     *
     * @param queryOverhaulDto 查询吊挂检修表dto
     * @return 吊挂检修表 信息
     */
    Overhaul queryByModel(OverhaulQueryDto queryOverhaulDto);


    /**
     * 查询吊挂检修表列表（不分页）
     *
     * @param queryOverhaulDto 查询吊挂检修表dto
     * @return 吊挂检修表列表
     */
    List<Overhaul> queryList(OverhaulQueryDto queryOverhaulDto);

    /**
     * 分页查询吊挂检修表列表
     *
     * @param queryOverhaulDto 查询吊挂检修表dto
     * @return 吊挂检修表列表
     */
    PageInfo<OverhaulViewDto> queryOverhaulPage(OverhaulQueryDto queryOverhaulDto);

    /**
     * 批量更新finish_flag
     *
     * @param collect
     * @return
     */
    Boolean updateFinishByIdList(List<String> collect);

    /**
     * pc 多条件多表查询 吊挂检修表列表 （分页）
     *
     * @param queryOverhaulDto
     * @return
     */
    PageInfo<OverhaulViewDto> queryByOverhaulFlowPage(OverhaulQueryDto queryOverhaulDto);


    /**
     * 查询每天的检修数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulViewDto }>
     */
    List<OverhaulViewDto> queryRepairNumByDay(OverhaulQueryDto queryDto);


    /**
     * 查询单流计数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link Overhaul }>
     */
    OverhaulViewDto querySingleFlowCount(OverhaulQueryDto queryDto);


    /**
     * 按产线主键查询单个流
     *
     * @param queryDto 查询dto
     * @return {@link OverhaulViewDto }
     */
    List<OverhaulViewDto> querySingleFlowByLineId(OverhaulQueryDto queryDto);
}
