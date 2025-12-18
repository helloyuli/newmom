package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.HangerCrossLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCrossLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCrossLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCrossLineViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 吊挂跨线配置 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
public interface CrossLineService {

    /**
     * 新增跨线配置
     * @param addDto 新增dto
     * @return 处理结果
     */
    Boolean add(HangerCrossLineAddDto addDto);

    /**
     * 修改跨线配置
     * @param modifyDto 修改dto
     * @return 处理结果
     */
    Boolean update(HangerCrossLineModifyDto modifyDto);

    /**
     * 按条件查询列表
     * @param queryDto 查询dto
     * @return 返回列表
     */
    PageInfo<HangerCrossLineViewDto> queryCrossLinePage(HangerCrossLineQueryDto queryDto);


}
