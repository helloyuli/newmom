package com.cnatii.mom.account.remote;


import com.cnatii.mom.account.biz.UserRoleBiz;
import com.cnatii.mom.account.mapper.UserRoleMapper;
import com.cnatii.mom.account.service.UserRoleService;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/userRole")
public class UserRoleRemote {

    private final UserRoleBiz biz;

    @Resource
    private UserRoleService service;

    @PostMapping(value = "/queryList")
    List<AccountUserRoleViewDto> queryList(@RequestBody AccountUserRoleQueryDto queryDto){
        return service.queryList(queryDto);
    }


    /**
     * 查询用户列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AccountUserViewDto }>
     */
    @PostMapping("/queryUserList")
    List<AccountUserViewDto> queryUserList(@RequestBody AccountUserRoleQueryDto queryDto){
        return biz.queryUserList(queryDto);
    }
}
