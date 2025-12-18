package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.DispatchProcessPersonAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessPersonModifyDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.cnatii.mom.hanger.vo.output.DispatchProcessPersonGetVo;

/**
 * <p>
 * 派工工序员工表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
public interface DispatchProcessPersonService {


    /**
     * 创建
     *
     * @param addDto 添加dto
     */
    void create(DispatchProcessPersonAddDto addDto);

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     */
    void update(DispatchProcessPersonModifyDto modifyDto);


    /**
     * 删除
     *
     * @param id 本我
     */
    void delete(String id);


    /**
     * 查询员工报工情况
     *
     * @param id 本我
     * @return {@link DispatchProcessPersonViewDto }
     */
    DispatchProcessPersonGetVo queryPersonReport(String id);
}
