package com.cnatii.mom.data.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.AuditProcessAppointAddDto;
import com.cnatii.mom.data.biz.AuditProcessAppointBiz;
import com.cnatii.mom.data.service.AuditProcessAppointService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 审核流程配置指定表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
@Service
public class AuditProcessAppointServiceImpl implements AuditProcessAppointService {
    @Resource
    private AuditProcessAppointBiz biz;

    @Resource
    private AccountUserClient userClient;


    /**
     * 生成审核流程配置指定表
     *
     * @param processAppointAddDtoList 审核流程配置指定表
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchAdd(List<AuditProcessAppointAddDto> processAppointAddDtoList) {
        if (CollUtil.isEmpty(processAppointAddDtoList)) {
            throw new ServiceException("新增数据不能为空");
        }
        // 查询对应的用户
        List<String> userIdList = processAppointAddDtoList.stream()
                .map(AuditProcessAppointAddDto::getAuditUserIdList)
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .distinct().toList();
        List<AccountUserViewDto> userViewDtoList = userClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());

        if (CollUtil.isEmpty(userViewDtoList)) {
            throw new ServiceException("查询不到对应的审核人");
        }
        Map<String, String> userViewDtoMap = userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));

        for (AuditProcessAppointAddDto appointAddDto : processAppointAddDtoList) {
            if (CollUtil.isEmpty(appointAddDto.getAuditUserIdList())) {
                continue;
            }
            List<String> auditUserIdList = new ArrayList<>();
            List<String> auditUserNameList = new ArrayList<>();

            for (String auditUserId : appointAddDto.getAuditUserIdList()) {
                String auditUserName = userViewDtoMap.get(auditUserId);
                auditUserIdList.add(auditUserId);
                auditUserNameList.add(auditUserName);
            }

            appointAddDto.setAuditUserId(String.join(",", auditUserIdList));
            appointAddDto.setAuditUserName(String.join(",", auditUserNameList));

        }

        return biz.batchAdd(processAppointAddDtoList);
    }
}
