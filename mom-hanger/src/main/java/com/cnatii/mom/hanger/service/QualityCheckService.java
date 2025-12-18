package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.QualityCheckAddDto;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckSizeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityCheckModifyDto;
import com.cnatii.mom.hanger.vo.input.PatrolCheckAuditVo;
import com.cnatii.mom.hanger.vo.output.QualityCheckDetailVo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
public interface QualityCheckService {
    /**
     * 添加质检记录
     */
    void add(QualityCheckAddDto addDto, List<QualityCheckBadAddDto> badAddDtoList, List<QualityCheckSizeAddDto> sizeAddDtoList);

    /**
     * 添加质检记录
     */
    void update(QualityCheckModifyDto modifyDto, List<QualityCheckBadAddDto> badAddDtoList, List<QualityCheckSizeAddDto> sizeAddDtoList);

    /**
     * 修改状态
     *
     * @return 删除信息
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
    QualityCheckDetailVo queryById(String id);
}
