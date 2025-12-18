package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DoneLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DoneLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DoneLogViewDto;
import com.cnatii.mom.hanger.entity.DoneLog;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂完工流水表信息 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
public interface DoneLogBiz extends IService<DoneLog> {

    /**
     * 新增吊挂完工流水表信息信息
     *
     * @param addDoneLogDto 新增吊挂完工流水表信息信息
     * @return 新增吊挂完工流水表信息信息
     */
    Boolean add(DoneLogAddDto addDoneLogDto);


    /**
     * 批量新增吊挂完工流水表信息信息
     *
     * @param addDoneLogDtoList 批量新增吊挂完工流水表信息信息
     * @return 批量新增吊挂完工流水表信息信息
     */
    List<String> batchAdd(List<DoneLogAddDto> addDoneLogDtoList);


    /**
     * 更新吊挂完工流水表信息信息
     *
     * @param modifyDoneLogDto 更新吊挂完工流水表信息信息
     * @return 更新吊挂完工流水表信息信息
     */
    Boolean update(DoneLogModifyDto modifyDoneLogDto);


    /**
     * 删除吊挂完工流水表信息信息
     *
     * @param id 吊挂完工流水表信息Id
     * @return 删除吊挂完工流水表信息信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂完工流水表信息ID查询吊挂完工流水表信息信息
     *
     * @param id 吊挂完工流水表信息ID
     * @return 根据吊挂完工流水表信息ID查询吊挂完工流水表信息信息
     */
    DoneLog queryById(String id);


    /**
     * 根据条件查询吊挂完工流水表信息 信息
     *
     * @param queryDoneLogDto 查询吊挂完工流水表信息dto
     * @return 吊挂完工流水表信息 信息
     */
    DoneLog queryByModel(DoneLogQueryDto queryDoneLogDto);


    /**
     * 查询吊挂完工流水表信息列表（不分页）
     *
     * @param queryDoneLogDto 查询吊挂完工流水表信息dto
     * @return 吊挂完工流水表信息列表
     */
    List<DoneLog> queryList(DoneLogQueryDto queryDoneLogDto);


    /**
     * 分页查询吊挂完工流水表信息列表
     *
     * @param queryDoneLogDto 查询吊挂完工流水表信息dto
     * @return 吊挂完工流水表信息列表
     */
    PageInfo<DoneLogViewDto> queryDoneLogPage(DoneLogQueryDto queryDoneLogDto);

    List<DoneLog> groupByDate(String date);
}
