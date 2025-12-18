package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.HangerWorktionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerWorktionModifyDto;

/**
 * <p>
 * 吊挂工位管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
public interface WorktionService {
    /**
     *更新 HangerWorktionModifyDto对象
     *
     *@param modifyDto HangerWorktionModifyDto对象
     *@return boolean
     */
    Boolean update(HangerWorktionModifyDto modifyDto);

    /**
     * 新增吊挂工位信息
     *
     * @param addDto
     * @return
     */
    Boolean add(HangerWorktionAddDto addDto);
}
