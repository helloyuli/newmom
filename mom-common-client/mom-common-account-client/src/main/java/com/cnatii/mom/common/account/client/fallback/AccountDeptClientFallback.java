package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.OrgTreeNode;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.add.getHrParam;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 部门表
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Component
public class AccountDeptClientFallback implements AccountDeptClient {

    @Override
    public List<AccountDeptViewDto> getAll(AccountDeptQueryDto queryAccountDeptDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean syncDept(getHrParam param) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean syncMdpDept(getHrParam param) {
        return false;
    }

    @Override
    public AccountDeptViewDto getAccountDept(AccountDeptQueryDto queryAccountDeptDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<AccountDeptViewDto> queryDeptTree(AccountDeptQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 通过主键查询部门记录
     *
     * @param queryDto 查询dto
     * @return {@link AccountDeptViewDto }
     */
    @Override
    public AccountDeptViewDto queryById(AccountDeptQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<AccountDeptViewDto> queryListByLineId(AccountDeptQueryDto queryAccountDeptVo) {
        throw new RuntimeException();
    }

    /**
     * 查询部门树状数据数据
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<AccountDeptViewDto> queryDeptOneList(AccountDeptQueryDto queryDto) {
        return List.of();
    }

    @Override
    public Boolean add(AccountDeptAddDto addDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean update(AccountDeptModifyDto modifyDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean syncMdmOrgToDept(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, List<OrgTreeNode> orgList) {
        throw new RuntimeException("访问接口异常");
    }
}
