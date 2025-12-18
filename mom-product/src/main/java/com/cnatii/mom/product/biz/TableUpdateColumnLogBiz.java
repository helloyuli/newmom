package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.TableUpdateColumnLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.TableUpdateColumnLogAddDto;
import com.cnatii.mom.common.product.dto.modify.TableUpdateColumnLogModifyDto;
import com.cnatii.mom.common.product.dto.query.TableUpdateColumnLogQueryDto;
import com.cnatii.mom.common.product.dto.view.TableUpdateColumnLogViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 表字段更新记录 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-11-24
 */
public interface TableUpdateColumnLogBiz extends IService<TableUpdateColumnLog> {

    /**
     * 新增表字段更新记录信息
     *
     * @param addTableUpdateColumnLogDto 新增表字段更新记录信息
     * @return 新增表字段更新记录信息
     */
    Boolean add(TableUpdateColumnLogAddDto addTableUpdateColumnLogDto);


    /**
     * 批量新增表字段更新记录信息
     *
     * @param addTableUpdateColumnLogDtoList 批量新增表字段更新记录信息
     * @return 批量新增表字段更新记录信息
     */
    Boolean batchAdd(List<TableUpdateColumnLogAddDto> addTableUpdateColumnLogDtoList);


    /**
     * 更新表字段更新记录信息
     *
     * @param modifyTableUpdateColumnLogDto 更新表字段更新记录信息
     * @return 更新表字段更新记录信息
     */
    Boolean update(TableUpdateColumnLogModifyDto modifyTableUpdateColumnLogDto);


    /**
     * 删除表字段更新记录信息
     *
     * @param id 表字段更新记录Id
     * @return 删除表字段更新记录信息
     */
    Boolean delete(String id);


    /**
     * 根据表字段更新记录ID查询表字段更新记录信息
     *
     * @param id 表字段更新记录ID
     * @return 根据表字段更新记录ID查询表字段更新记录信息
     */
    TableUpdateColumnLog queryById(String id);


    /**
     * 根据条件查询表字段更新记录 信息
     *
     * @param queryTableUpdateColumnLogDto 查询表字段更新记录dto
     * @return 表字段更新记录 信息
     */
    TableUpdateColumnLog queryByModel(TableUpdateColumnLogQueryDto queryTableUpdateColumnLogDto);


    /**
     * 查询表字段更新记录列表（不分页）
     *
     * @param queryTableUpdateColumnLogDto 查询表字段更新记录dto
     * @return 表字段更新记录列表
     */
    List<TableUpdateColumnLog> queryList(TableUpdateColumnLogQueryDto queryTableUpdateColumnLogDto);


    /**
     * 分页查询表字段更新记录列表
     *
     * @param queryTableUpdateColumnLogDto 查询表字段更新记录dto
     * @return 表字段更新记录列表
     */
    PageInfo<TableUpdateColumnLogViewDto> queryTableUpdateColumnLogPage(TableUpdateColumnLogQueryDto queryTableUpdateColumnLogDto);

}
