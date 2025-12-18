package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.add.getHrParam;
import com.cnatii.mom.common.account.dto.modify.AccountUserFreezeDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.GetLoginUserDto;
import com.cnatii.mom.common.account.dto.query.GetUserDeptInfoDto;
import com.cnatii.mom.common.account.dto.view.AccountUserCountDto;
import com.cnatii.mom.common.account.dto.view.AccountUserDeptInfoDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 用户表
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@Component
public class AccountUserClientFallback implements AccountUserClient {


    @Override
    public List<AccountUserCountDto> getUserCount(String tenantId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public LoginUser getLoginUserByUserId(GetLoginUserDto param) {
        return null;
    }

    @Override
    public LoginUser getLoginUser(GetLoginUserDto param) {
        return null;
    }

    @Override
    public List<AccountUserViewDto> getAllInfo(List<String> idList) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void userLogin(String userId) {
        throw new RuntimeException();
    }

    @Override
    public Long freezeUser(@RequestBody AccountUserFreezeDto param) {
        throw new RuntimeException();
    }

    @Override
    public List<AccountUserViewDto> queryList(AccountUserQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Integer syncUser(getHrParam param) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Integer syncMdpAccount(getHrParam param) {
        return 0;
    }

    @Override
    public Boolean pushMdmUser(List<AccountUserViewDto> param) {
        throw new RuntimeException();
    }

    @Override
    public LoginUser getOneByPresentNum(String presentNum, String tenantId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public AccountUserViewDto getUserById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public LoginUser getLoginUserRole(GetLoginUserDto param) {
        throw new RuntimeException();
    }

    @Override
    public List<AccountUserDeptInfoDto> getUserDeptInfo(GetUserDeptInfoDto param) {
        throw new RuntimeException("访问接口异常");
    }
}
