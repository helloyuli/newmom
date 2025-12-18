package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.AccountingDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.AccountingDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.AccountingDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.AccountingDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.AccountingDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 核算明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface AccountingDetailBiz extends IService<AccountingDetail> {

    /**
     * 新增核算明细表信息
     *
     * @param addAccountingDetailDto 新增核算明细表信息
     * @return 新增核算明细表信息
     */
    Boolean add(AccountingDetailAddDto addAccountingDetailDto);


    /**
     * 批量新增核算明细表信息
     *
     * @param addAccountingDetailDtoList 批量新增核算明细表信息
     * @return 批量新增核算明细表信息
     */
    Boolean batchAdd(List<AccountingDetailAddDto> addAccountingDetailDtoList);


    /**
     * 更新核算明细表信息
     *
     * @param modifyAccountingDetailDto 更新核算明细表信息
     * @return 更新核算明细表信息
     */
    Boolean update(AccountingDetailModifyDto modifyAccountingDetailDto);


    /**
     * 删除核算明细表信息
     *
     * @param id 核算明细表Id
     * @return 删除核算明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据核算明细表ID查询核算明细表信息
     *
     * @param id 核算明细表ID
     * @return 根据核算明细表ID查询核算明细表信息
     */
    AccountingDetail queryById(String id);


    /**
     * 根据条件查询核算明细表 信息
     *
     * @param queryAccountingDetailDto 查询核算明细表dto
     * @return 核算明细表 信息
     */
    AccountingDetail queryByModel(AccountingDetailQueryDto queryAccountingDetailDto);


    /**
     * 查询核算明细表列表（不分页）
     *
     * @param queryAccountingDetailDto 查询核算明细表dto
     * @return 核算明细表列表
     */
    List<AccountingDetail> queryList(AccountingDetailQueryDto queryAccountingDetailDto);


    /**
     * 分页查询核算明细表列表
     *
     * @param queryAccountingDetailDto 查询核算明细表dto
     * @return 核算明细表列表
     */
    PageInfo<AccountingDetailViewDto> queryAccountingDetailPage(AccountingDetailQueryDto queryAccountingDetailDto);

}
