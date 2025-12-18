package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HumanBillModifyDto;

/**
 * <p>
 * 手工打菲 服务类
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
public interface HumanBillService {
    /**
     * 新增手工打菲
     *
     * @param addDto
     * @return
     */
    Boolean add(HumanBillAddDto addDto);

    /**
     * 编辑手工打菲产线信息
     *
     * @param modifyDto
     * @return
     */
    Boolean updateLine(HumanBillModifyDto modifyDto);

    /**
     * 手工校准菲票信息
     *
     * @param id
     * @return
     */
    Boolean alignBill(String id);

    /**
     * 生成单件流
     *
     * @param id
     * @return
     */
    Boolean makeSingleFlow(String id);
}
