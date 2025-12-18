package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.TransferEfficiencySpecifyTimeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.TransferEfficiencySpecifyTimeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.TransferEfficiencySpecifyTimeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.TransferEfficiencySpecifyTimeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 转款效率指定时间表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
public interface TransferEfficiencySpecifyTimeService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/20 13:57:03
     */
    Boolean add(TransferEfficiencySpecifyTimeAddDto addDto);

    /**
     * 查询传输效率指定时间页
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询传输效率指定时间dto
     * @return {@link PageInfo }<{@link TransferEfficiencySpecifyTimeViewDto }>
     * @author lifuhao
     * @date 2024/08/21 09:55:15
     */
    PageInfo<TransferEfficiencySpecifyTimeViewDto> queryTransferEfficiencySpecifyTimePage(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto);

    /**
     * 查询列表
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询传输效率指定时间dto
     * @return {@link List }<{@link TransferEfficiencySpecifyTimeViewDto }>
     * @author lifuhao
     * @date 2024/08/21 09:56:33
     */
    List<TransferEfficiencySpecifyTimeViewDto> queryList(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto);

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/21 19:03:58
     */
    Boolean update(List<TransferEfficiencySpecifyTimeModifyDto> modifyDto);
}
