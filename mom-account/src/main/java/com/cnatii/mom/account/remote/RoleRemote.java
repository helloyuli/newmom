package com.cnatii.mom.account.remote;

import com.cnatii.mom.account.biz.RoleBiz;
import com.cnatii.mom.account.mapper.RoleMapper;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/role")
public class RoleRemote {

    private final RoleBiz biz;

    @PostMapping(value = "/queryList")
    List<AccountRoleViewDto> queryList(@RequestBody AccountRoleQueryDto queryDto){
        return RoleMapper.INSTANCE.entityList2ViewDtoList(biz.queryList(queryDto));
    }
}
