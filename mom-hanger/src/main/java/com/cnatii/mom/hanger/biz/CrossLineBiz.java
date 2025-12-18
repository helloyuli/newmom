package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.HangerCrossLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCrossLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCrossLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCrossLineViewDto;
import com.cnatii.mom.hanger.entity.CrossLine;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂跨线配置 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
public interface CrossLineBiz extends IService<CrossLine> {

    /**
     * 新增吊挂跨线配置信息
     *
     * @param addCrossLineDto 新增吊挂跨线配置信息
     * @return 新增吊挂跨线配置信息
     */
    Boolean add(HangerCrossLineAddDto addCrossLineDto);


    /**
     * 批量新增吊挂跨线配置信息
     *
     * @param addCrossLineDtoList 批量新增吊挂跨线配置信息
     * @return 批量新增吊挂跨线配置信息
     */
    Boolean batchAdd(List<HangerCrossLineAddDto> addCrossLineDtoList);


    /**
     * 更新吊挂跨线配置信息
     *
     * @param modifyCrossLineDto 更新吊挂跨线配置信息
     * @return 更新吊挂跨线配置信息
     */
    Boolean update(HangerCrossLineModifyDto modifyCrossLineDto);


    /**
     * 删除吊挂跨线配置信息
     *
     * @param id 吊挂跨线配置Id
     * @return 删除吊挂跨线配置信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂跨线配置ID查询吊挂跨线配置信息
     *
     * @param id 吊挂跨线配置ID
     * @return 根据吊挂跨线配置ID查询吊挂跨线配置信息
     */
    CrossLine queryById(String id);


    /**
     * 根据条件查询吊挂跨线配置 信息
     *
     * @param queryCrossLineDto 查询吊挂跨线配置dto
     * @return 吊挂跨线配置 信息
     */
    CrossLine queryByModel(HangerCrossLineQueryDto queryCrossLineDto);


    /**
     * 查询吊挂跨线配置列表（不分页）
     *
     * @param queryCrossLineDto 查询吊挂跨线配置dto
     * @return 吊挂跨线配置列表
     */
    List<CrossLine> queryList(HangerCrossLineQueryDto queryCrossLineDto);


    /**
     * 分页查询吊挂跨线配置列表
     *
     * @param queryCrossLineDto 查询吊挂跨线配置dto
     * @return 吊挂跨线配置列表
     */
    PageInfo<HangerCrossLineViewDto> queryCrossLinePage(HangerCrossLineQueryDto queryCrossLineDto);

}
