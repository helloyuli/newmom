package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.DataUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.data.entity.Unit;
import com.cnatii.mom.data.vo.input.UnitPostVo;
import com.cnatii.mom.data.vo.input.UnitPutVo;
import com.cnatii.mom.data.vo.query.UnitQueryVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 计量单位 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface UnitService {

    /**
     * 同步SAP数据
     *
     */
    void syncSap();

    /**
     * 列表查询计量单位
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataUnitViewDto}>
     */
    List<DataUnitViewDto> queryList(DataUnitQueryDto queryDto);


    /**
     * 分页查询计量单位
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataUnitViewDto}>
     */
    PageInfo<DataUnitViewDto> queryPage(DataUnitQueryDto queryDto);


    /**
     * 创建计量单位
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createUnit(DataUnitAddDto addDto);


    /**
     * 修改计量单位
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyUnit(DataUnitModifyDto modifyDto);

    /**
     * 根据主键查询计量单位表
     *
     * @param id 身份
     * @return {@link Unit }
     */
    DataUnitViewDto queryById(String id);

    /**
     * 更新计量单位状态
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean updateStatus(DataUnitModifyDto modifyDto);

    /**
     *  添加采购单位初始化
     *
     * @param queryVo 查询vo
     * @return {@link Boolean }
     */
    Boolean addPurchase(UnitQueryVo queryVo);

    /**
     *  删除计量单位
     *
     * @param id 主键
     * @return {@link Boolean }
     */
    Boolean delete(String id);
}
