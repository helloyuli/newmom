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
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckAddDto;
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.modify.PatrolCheckModifyDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.hanger.biz.PatrolCheckBadBiz;
import com.cnatii.mom.hanger.biz.PatrolCheckBiz;
import com.cnatii.mom.hanger.entity.PatrolCheck;
import com.cnatii.mom.hanger.entity.PatrolCheckBad;
import com.cnatii.mom.hanger.mapper.PatrolCheckBadMapper;
import com.cnatii.mom.hanger.mapper.PatrolCheckMapper;
import com.cnatii.mom.hanger.service.PatrolCheckService;
import com.cnatii.mom.hanger.vo.input.PatrolCheckAuditVo;
import com.cnatii.mom.hanger.vo.output.PatrolCheckGetVo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class PatrolCheckServiceImpl implements PatrolCheckService {
    @Resource
    private PatrolCheckBiz biz;
    @Resource
    private PatrolCheckBadBiz badBiz;
    @Resource
    private UniversalCodeRuleNumClient universalCodeRuleNumClient;
    @Resource
    private AuditProcessConfigConfirmClient configConfirmClient;

    @Override
    public void add(PatrolCheckAddDto addDto, List<PatrolCheckBadAddDto> badAddDtoList) {
        addDto.setBillNo(universalCodeRuleNumClient.getCode("CFXJ"));
        addDto.setStatus(PatrolCheckStatus.INIT.getCode());
        addDto.setStatusName(PatrolCheckStatus.INIT.getName());
        PatrolCheck data = biz.add(addDto);
        if (CollUtil.isNotEmpty(badAddDtoList)) {
            for (PatrolCheckBadAddDto patrolCheckBadAddDto : badAddDtoList) {
                patrolCheckBadAddDto.setCheckId(data.getId());
            }
            badBiz.batchAdd(badAddDtoList);
        }
    }

    @Override
    public void update(PatrolCheckModifyDto modifyDto, List<PatrolCheckBadAddDto> badAddDtoList) {
        PatrolCheck data = getPatrolCheck(modifyDto.getId());
        if (!data.getStatus().equals(PatrolCheckStatus.INIT.getCode())) {
            throw new ServiceException("巡检记录状态为" + PatrolCheckStatus.getNameByCode(data.getStatus()) + "不允许修改");
        }
        BeanUtils.copyProperties(modifyDto, data);
        biz.updateById(data);
        if (CollUtil.isEmpty(badAddDtoList)) {
            badAddDtoList = List.of();
        }
        // 新增和删除原有的疵点数据
        addOrDeleteBadData(badAddDtoList, data);
    }

    @Override
    public Boolean updateStatus(PatrolCheckAuditVo patrolCheckAuditVo) {
        PatrolCheck data = getPatrolCheck(patrolCheckAuditVo.getId());
        if (patrolCheckAuditVo.getAuditResult() == null) {
            patrolCheckAuditVo.setAuditResult(true);
        }
        AuditProcessConfigConfirmAddDto confirmAddDto = AuditProcessConfigConfirmAddDto.builder()
                .model(AuditModel.PATROL_CHECK.getName())
                .processType(AuditProcessConfigEnum.PATROL_CHECK.getCode())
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
        biz.updateById(data);
        return true;
    }

    private PatrolCheck getPatrolCheck(String id) {
        PatrolCheck data = biz.getById(id);
        if (data == null) {
            throw new ServiceException("巡检记录不存在");
        }
        return data;
    }

    @Override
    public Boolean delete(String id) {
        PatrolCheck data = getPatrolCheck(id);
        if (!data.getStatus().equals(PatrolCheckStatus.INIT.getCode())) {
            throw new ServiceException("巡检记录状态为" + PatrolCheckStatus.getNameByCode(data.getStatus()) + "不允许删除");
        }
        biz.delete(data.getId());
        // 删除巡检记录对应的疵点数据
        List<PatrolCheckBad> badList = badBiz.list(new LambdaQueryWrapper<PatrolCheckBad>()
                .eq(PatrolCheckBad::getCheckId, data.getId()));
        VOUtil.fillDeleteList(badList);
        return badBiz.removeBatchByIds(badList);
    }

    @Override
    public PatrolCheckGetVo queryById(String id) {
        PatrolCheck data = getPatrolCheck(id);
        PatrolCheckGetVo patrolCheckGetVo = PatrolCheckMapper.INSTANCE.entity2Vo(data);
        List<PatrolCheckBad> badList = badBiz.list(new LambdaQueryWrapper<PatrolCheckBad>()
                .eq(PatrolCheckBad::getCheckId, data.getId()));
        patrolCheckGetVo.setBadList(PatrolCheckBadMapper.INSTANCE.entityList2VoList(badList));
        return patrolCheckGetVo;
    }

    /**
     * 新增或删除疵点数据
     */
    private void addOrDeleteBadData(List<PatrolCheckBadAddDto> badAddDtoList, PatrolCheck data) {
        List<PatrolCheckBad> badList = badBiz.list(new LambdaQueryWrapper<PatrolCheckBad>()
                .eq(PatrolCheckBad::getCheckId, data.getId()));
        // 将 badList 转换为 Set，方便快速查找
        List<String> idList = badList.stream()
                .map(PatrolCheckBad::getDefectId)
                .toList();
        List<String> addIdList = badAddDtoList.stream()
                .map(PatrolCheckBadAddDto::getDefectId)
                .toList();

        //对比需要删除的
        List<String> deleteList = badList.stream()
                .filter(bad -> !addIdList.contains(bad.getDefectId()))
                .map(PatrolCheckBad::getId)
                .toList();
        if (!deleteList.isEmpty()) {
            badBiz.removeByIds(deleteList);
        }
        //对比需要新增的
        List<PatrolCheckBadAddDto> addList = badAddDtoList.stream()
                .filter(bad -> !idList.contains(bad.getDefectId()))
                .toList();
        for (PatrolCheckBadAddDto patrolCheckBadAddDto : badAddDtoList) {
            patrolCheckBadAddDto.setCheckId(data.getId());
        }
        if (CollUtil.isNotEmpty(badAddDtoList)) {
            badBiz.batchAdd(addList);
        }
    }
}
