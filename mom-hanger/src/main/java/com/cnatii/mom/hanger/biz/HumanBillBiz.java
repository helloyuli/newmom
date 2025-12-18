package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HumanBillModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HumanBillQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HumanBillViewDto;
import com.cnatii.mom.hanger.entity.HumanBill;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 手工打菲 服务类
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
public interface HumanBillBiz extends IService<HumanBill> {

    /**
     * 新增手工打菲信息
     *
     * @param addHumanBillDto 新增手工打菲信息
     * @return 新增手工打菲信息
     */
    Boolean add(HumanBillAddDto addHumanBillDto);


    /**
     * 批量新增手工打菲信息
     *
     * @param addHumanBillDtoList 批量新增手工打菲信息
     * @return 批量新增手工打菲信息
     */
    Boolean batchAdd(List<HumanBillAddDto> addHumanBillDtoList);


    /**
     * 更新手工打菲信息
     *
     * @param modifyHumanBillDto 更新手工打菲信息
     * @return 更新手工打菲信息
     */
    Boolean update(HumanBillModifyDto modifyHumanBillDto);


    /**
     * 删除手工打菲信息
     *
     * @param id 手工打菲Id
     * @return 删除手工打菲信息
     */
    Boolean delete(String id);


    /**
     * 根据手工打菲ID查询手工打菲信息
     *
     * @param id 手工打菲ID
     * @return 根据手工打菲ID查询手工打菲信息
     */
    HumanBill queryById(String id);


    /**
     * 根据条件查询手工打菲 信息
     *
     * @param queryHumanBillDto 查询手工打菲dto
     * @return 手工打菲 信息
     */
    HumanBill queryByModel(HumanBillQueryDto queryHumanBillDto);


    /**
     * 查询手工打菲列表（不分页）
     *
     * @param queryHumanBillDto 查询手工打菲dto
     * @return 手工打菲列表
     */
    List<HumanBill> queryList(HumanBillQueryDto queryHumanBillDto);


    /**
     * 分页查询手工打菲列表
     *
     * @param queryHumanBillDto 查询手工打菲dto
     * @return 手工打菲列表
     */
    PageInfo<HumanBillViewDto> queryHumanBillPage(HumanBillQueryDto queryHumanBillDto);

}
