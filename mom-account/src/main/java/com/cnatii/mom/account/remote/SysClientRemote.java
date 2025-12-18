package com.cnatii.mom.account.remote;

import com.cnatii.mom.account.biz.SysClientBiz;
import com.cnatii.mom.account.entity.SysClient;
import com.cnatii.mom.account.mapper.SysClientMapper;
import com.cnatii.mom.common.account.dto.query.AccountSysClientQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/sysClient")
public class SysClientRemote {

    private final SysClientBiz biz;

    @GetMapping("/{id}")
    AccountSysClientViewDto queryByClientId(@PathVariable("id") String clientId) {
        SysClient sysClient = biz.queryByModel(AccountSysClientQueryDto.builder().eqClientId(clientId).build());
        return SysClientMapper.INSTANCE.entity2ViewDto(sysClient);
    }

    @PostMapping("/queryByModel")
    AccountSysClientViewDto queryByModel(@RequestBody AccountSysClientQueryDto queryDto) {
        SysClient sysClient = biz.queryByModel(queryDto);
        return SysClientMapper.INSTANCE.entity2ViewDto(sysClient);
    }
}
