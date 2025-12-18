package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.HangerLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂产线管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
public interface LineService {

    /**
     * 新增吊挂产线
     *
     * @param addDto 新增dto
     * @return 处理结果
     */
    Boolean add(HangerLineAddDto addDto);

    /**
     * 修改产线管理
     *
     * @param modifyDto 修改dto
     * @return 处理结果
     */
    Boolean update(HangerLineModifyDto modifyDto);

    /**
     * 查询列表
     *
     * @param dto 到
     * @return {@link List }<{@link HangerLineViewDto }>
     */
    List<HangerLineViewDto> queryList(HangerLineQueryDto dto);

    PageInfo<HangerLineViewDto> queryLinePage(HangerLineQueryDto queryLineDto);

    /**
     * 删除
     * @param id
     * @return
     */
    Boolean delete(String id);


    void fixHistoryData();
}
