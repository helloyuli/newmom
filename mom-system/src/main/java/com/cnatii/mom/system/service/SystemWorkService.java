package com.cnatii.mom.system.service;

import com.cnatii.mom.common.system.dto.add.SystemWorkAddDto;
import com.cnatii.mom.common.system.dto.query.SystemWorkQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemWorkViewDto;
import com.github.pagehelper.PageInfo;


/**
 * <p>
 * 系统运行报表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-04-10
 */
public interface SystemWorkService {
    /**
     * 分页查询列表
     *
     * @param queryDto
     * @return
     */
    PageInfo<SystemWorkViewDto> queryPage(SystemWorkQueryDto queryDto);
    /**
     * 删除
     *
     * @param id
     */
    Boolean delete(String id);
    /**
     * 修改
     *
     * @param dto
     */
    void modify(SystemWorkViewDto dto);

    /**
     * 初始化
     */
    void init(SystemWorkAddDto addDto);
}
