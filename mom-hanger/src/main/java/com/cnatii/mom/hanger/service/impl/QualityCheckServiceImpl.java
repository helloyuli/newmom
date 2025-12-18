package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.AuditProcessConfigConfirmClient;
import com.cnatii.mom.common.data.client.UniversalCodeRuleNumClient;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.common.enums.data.AuditModel;
import com.cnatii.mom.common.enums.data.AuditProcessConfigEnum;
import com.cnatii.mom.common.enums.hanger.PatrolCheckStatus;
import com.cnatii.mom.common.enums.hanger.QualityCheckStage;
import com.cnatii.mom.common.enums.hanger.QualityCheckStatus;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckAddDto;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckSizeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityCheckModifyDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.QualityCheckBadBiz;
import com.cnatii.mom.hanger.biz.QualityCheckBiz;
import com.cnatii.mom.hanger.biz.QualityCheckSizeBiz;
import com.cnatii.mom.hanger.entity.QualityCheck;
import com.cnatii.mom.hanger.entity.QualityCheckBad;
import com.cnatii.mom.hanger.entity.QualityCheckSize;
import com.cnatii.mom.hanger.mapper.QualityCheckBadMapper;
import com.cnatii.mom.hanger.mapper.QualityCheckMapper;
import com.cnatii.mom.hanger.mapper.QualityCheckSizeMapper;
import com.cnatii.mom.hanger.service.QualityCheckService;
import com.cnatii.mom.hanger.vo.input.PatrolCheckAuditVo;
import com.cnatii.mom.hanger.vo.output.QualityCheckDetailVo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class QualityCheckServiceImpl implements QualityCheckService {
    @Resource
    private QualityCheckBiz biz;
    @Resource
    private QualityCheckBadBiz badBiz;
    @Resource
    private QualityCheckSizeBiz sizeBiz;
    @Resource
    private UniversalCodeRuleNumClient universalCodeRuleNumClient;
    @Resource
    private AuditProcessConfigConfirmClient configConfirmClient;

    /**
     * 新增
     *
     * @param addDto         新增参数
     * @param badAddDtoList  新增参数
     * @param sizeAddDtoList 新增参数
     * @return 新增结果
     */
    @Override
    public void add(QualityCheckAddDto addDto, List<QualityCheckBadAddDto> badAddDtoList, List<QualityCheckSizeAddDto> sizeAddDtoList) {
        addDto.setBillNo(universalCodeRuleNumClient.getCode("CFZJ"));
        //todo 钱中后期的逻辑待补全
        addDto.setCheckStage(QualityCheckStage.EARLY.getCode());
        addDto.setStatus(QualityCheckStatus.INIT.getCode());
        addDto.setStatusName(PatrolCheckStatus.INIT.getName());
        addDto.setPassNumber(addDto.getCheckNumber() - addDto.getBadNumber());
        addDto.setPassRate(BigDecimal.valueOf((addDto.getPassNumber() * 100 / addDto.getCheckNumber())));
        QualityCheck data = biz.add(addDto);
        if (CollUtil.isNotEmpty(badAddDtoList)) {
            for (QualityCheckBadAddDto patrolCheckBadAddDto : badAddDtoList) {
                patrolCheckBadAddDto.setCheckId(data.getId());
            }
            badBiz.batchAdd(badAddDtoList);
        }
        if (CollUtil.isNotEmpty(sizeAddDtoList)) {
            for (QualityCheckSizeAddDto sizeAddDto : sizeAddDtoList) {
                sizeAddDto.setCheckId(data.getId());
            }
            sizeBiz.batchAdd(sizeAddDtoList);
        }
    }

    /**
     * 修改
     *
     * @param modifyDto
     * @param badAddDtoList
     * @param sizeAddDtoList
     * @return
     */
    @Override
    public void update(QualityCheckModifyDto modifyDto, List<QualityCheckBadAddDto> badAddDtoList, List<QualityCheckSizeAddDto> sizeAddDtoList) {
        QualityCheck data = getQualityCheck(modifyDto.getId());
        if (!data.getStatus().equals(QualityCheckStatus.INIT.getCode())) {
            throw new ServiceException("状态为" + PatrolCheckStatus.getNameByCode(data.getStatus()) + "不允许修改");
        }
        BeanUtils.copyProperties(modifyDto, data);
        data.setPassNumber(data.getCheckNumber() - data.getBadNumber());
        data.setPassRate(BigDecimal.valueOf((data.getPassNumber() * 100 / data.getCheckNumber())));
        biz.updateById(data);

        //删除旧版
        deleteBadAndSize(data.getId());
        //新增
        if (CollUtil.isNotEmpty(badAddDtoList)) {
            for (QualityCheckBadAddDto patrolCheckBadAddDto : badAddDtoList) {
                patrolCheckBadAddDto.setCheckId(data.getId());
            }
            if (CollUtil.isNotEmpty(badAddDtoList)) {
                badBiz.batchAdd(badAddDtoList);
            }
        }
        for (QualityCheckSizeAddDto sizeAddDto : sizeAddDtoList) {
            sizeAddDto.setCheckId(data.getId());
        }
        if (CollUtil.isNotEmpty(sizeAddDtoList)) {
            sizeBiz.batchAdd(sizeAddDtoList);
        }
    }

    /**
     * 根据ID查询
     *
     * @param id
     * @return QualityCheck
     */
    private QualityCheck getQualityCheck(String id) {
        QualityCheck data = biz.getById(id);
        if (data == null) {
            throw new ServiceException("记录不存在");
        }
        return data;
    }

    /**
     * 确认
     *
     * @return
     */
    @Override
    public Boolean updateStatus(PatrolCheckAuditVo patrolCheckAuditVo) {
        QualityCheck data = biz.getById(patrolCheckAuditVo.getId());
        if (data == null) {
            throw new ServiceException("记录不存在");
        }
        if (patrolCheckAuditVo.getAuditResult() == null) {
            patrolCheckAuditVo.setAuditResult(true);
        }
        AuditProcessConfigConfirmAddDto confirmAddDto = AuditProcessConfigConfirmAddDto.builder()
                .model(AuditModel.QUALITY_CHECK.getName())
                .processType(AuditProcessConfigEnum.QUALITY_CHECK.getCode())
                .correlationId(data.getId())
                .auditProcessConfigId(data.getAuditProcessConfigId())
                .auditStatus(patrolCheckAuditVo.getAuditResult())
                .memo(patrolCheckAuditVo.getConfirmMemo())
                .build();
        AuditProcessConfigConfirmViewDto confirmViewDto = configConfirmClient.saveGetNexProcessNodes(confirmAddDto);

        data.setAuditTime(LocalDateTime.now());
        if (confirmViewDto == null) {
            // 审核结束
            data.setStatus(PatrolCheckStatus.APPROVE.getCode());
            data.setStatusName(PatrolCheckStatus.APPROVE.getName());
        } else {
            data.setStatus(PatrolCheckStatus.REVIEW.getCode());
            data.setStatusName(PatrolCheckStatus.REVIEW.getName());

            data.setAuditStatus(confirmViewDto.getProcessCode());
            data.setAuditStatusName(confirmViewDto.getProcessName());
            data.setAuditProcessConfigId(confirmViewDto.getAuditProcessConfigId());
        }
        return biz.updateById(data);
    }

    /**
     * 删除
     *
     * @param id
     * @return 删除结果
     */
    @Override
    public Boolean delete(String id) {
        QualityCheck data = getQualityCheck(id);
        if (!data.getStatus().equals(PatrolCheckStatus.INIT.getCode())) {
            throw new ServiceException("状态为" + PatrolCheckStatus.getNameByCode(data.getStatus()) + "不允许删除");
        }
        biz.delete(data.getId());
        // 删除记录对应的疵点数据
        deleteBadAndSize(data.getId());
        return true;
    }

    /**
     * 删除记录对应的疵点数据
     *
     * @param checkId
     * @return
     */
    private void deleteBadAndSize(String checkId) {
        List<QualityCheckBad> badList = badBiz.list(new LambdaQueryWrapper<QualityCheckBad>()
                .eq(QualityCheckBad::getCheckId, checkId));
        VOUtil.fillDeleteList(badList);
        badBiz.removeBatchByIds(badList);

        List<QualityCheckSize> sizeList = sizeBiz.list(new LambdaQueryWrapper<QualityCheckSize>()
                .eq(QualityCheckSize::getCheckId, checkId));
        VOUtil.fillDeleteList(sizeList);
        badBiz.removeBatchByIds(sizeList);
    }

    /**
     * 根据ID查询
     *
     * @param id
     * @return QualityCheckDetailVo
     */
    @Override
    public QualityCheckDetailVo queryById(String id) {
        QualityCheck data = getQualityCheck(id);
        QualityCheckDetailVo detailVo = QualityCheckMapper.INSTANCE.entity2DetailVo(data);
        List<QualityCheckBad> badList = badBiz.list(new LambdaQueryWrapper<QualityCheckBad>()
                .eq(QualityCheckBad::getCheckId, data.getId()));
        detailVo.setBadList(QualityCheckBadMapper.INSTANCE.entityList2VoList(badList));

        List<QualityCheckSize> sizeList = sizeBiz.list(new LambdaQueryWrapper<QualityCheckSize>()
                .eq(QualityCheckSize::getCheckId, data.getId()));
        detailVo.setSizeList(QualityCheckSizeMapper.INSTANCE.entityList2VoList(sizeList));
        return detailVo;
    }
}
