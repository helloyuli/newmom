package com.cnatii.mom.account.remote;

import com.cnatii.mom.account.biz.TenantBiz;
import com.cnatii.mom.account.entity.Tenant;
import com.cnatii.mom.account.mapper.TenantMapper;
import com.cnatii.mom.common.account.dto.query.AccountTenantQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import com.cnatii.mom.common.core.enums.TenantStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/tenant")
public class TenantRemote {

    private final TenantBiz biz;

    /**
     * 根据租户id获取租户详情
     * @param tenantId 租户id
     * @return 结果
     */
    @GetMapping("/{tenantId}")
    public AccountTenantViewDto queryByTenantId(@PathVariable("tenantId") String tenantId) {
        Tenant tenant = biz.queryById(tenantId);
        return TenantMapper.INSTANCE.entity2ViewDto(tenant);
    }

    /**
     * 获取租户列表
     *
     * @return 结果
     */
    @GetMapping("/list-all")
    public List<AccountTenantViewDto> queryList() {
        List<Tenant> list = biz.queryList(AccountTenantQueryDto.builder().status(TenantStatus.OK.getCode()).build());
        return TenantMapper.INSTANCE.entityList2ViewDtoList(list);
    }

}
