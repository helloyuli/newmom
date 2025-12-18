package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.LineUsageProcessItemAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageProcessItemModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessItemQueryDto;
import com.cnatii.mom.product.entity.LineUsageProcessItem;

import java.util.List;

/**
 * <p>
 * 线用量工序明细 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
public interface LineUsageProcessItemBiz extends IService<LineUsageProcessItem> {

    /**
     * 新增线用量工序明细信息
     *
     * @param addLineUsageProcessItemDto 新增线用量工序明细信息
     * @return 新增线用量工序明细信息
     */
    Boolean add(LineUsageProcessItemAddDto addLineUsageProcessItemDto);

 
    /**
     * 批量新增线用量工序明细信息
     *
     * @param addLineUsageProcessItemDtoList 批量新增线用量工序明细信息
     * @return 批量新增线用量工序明细信息
     */
    Boolean batchAdd(List<LineUsageProcessItemAddDto> addLineUsageProcessItemDtoList);


    /**
     * 更新线用量工序明细信息
     *
     * @param modifyLineUsageProcessItemDto 更新线用量工序明细信息
     * @return 更新线用量工序明细信息
     */
    Boolean update(LineUsageProcessItemModifyDto modifyLineUsageProcessItemDto);


    /**
     * 删除线用量工序明细信息
     *
     * @param id 线用量工序明细Id
     * @return 删除线用量工序明细信息
     */
    Boolean delete(String id);


    /**
     * 根据线用量工序明细ID查询线用量工序明细信息
     *
     * @param id 线用量工序明细ID
     * @return 根据线用量工序明细ID查询线用量工序明细信息
     */
    LineUsageProcessItem queryById(String id);


    /**
     * 根据条件查询线用量工序明细 信息
     *
     * @param queryLineUsageProcessItemDto 查询线用量工序明细dto
     * @return 线用量工序明细 信息
     */
    LineUsageProcessItem queryByModel(LineUsageProcessItemQueryDto queryLineUsageProcessItemDto);

    /**
     * 根据条件查询线用量工序明细列表
     *
     * @param queryLineUsageProcessItemDto 线用量工序明细dto
     * @return 线用量工序明细列表
     */
    List<LineUsageProcessItem> queryList(LineUsageProcessItemQueryDto queryLineUsageProcessItemDto);
}
