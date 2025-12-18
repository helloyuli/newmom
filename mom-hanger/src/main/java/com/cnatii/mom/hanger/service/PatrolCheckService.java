package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.PatrolCheckAddDto;
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.modify.PatrolCheckModifyDto;
import com.cnatii.mom.hanger.vo.input.PatrolCheckAuditVo;
import com.cnatii.mom.hanger.vo.output.PatrolCheckGetVo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
public interface PatrolCheckService {
    /**
     * 添加巡检记录
     *
     * @param addDto        巡检记录添加数据传输对象
     * @param badAddDtoList 巡检不良项添加数据传输对象列表
     */
    void add(PatrolCheckAddDto addDto, List<PatrolCheckBadAddDto> badAddDtoList);

    /**
     * 添加巡检记录
     *
     * @param modifyDto     巡检记录添加数据传输对象
     * @param badAddDtoList 巡检不良项添加数据传输对象列表
     */
    void update(PatrolCheckModifyDto modifyDto, List<PatrolCheckBadAddDto> badAddDtoList);

    /**
     * 修改状态
     *
     */
    Boolean updateStatus(PatrolCheckAuditVo patrolCheckAuditVo);

    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    PatrolCheckGetVo queryById(String id);
}
