package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.data.dto.add.WorkshopAccountAddDto;
import com.cnatii.mom.common.data.dto.modify.WorkshopAccountModifyDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.WorkshopAccountBiz;
import com.cnatii.mom.data.biz.WorkshopBiz;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.entity.WorkshopAccount;
import com.cnatii.mom.data.service.WorkshopAccountService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 工段用户关联表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@Service
public class WorkshopAccountServiceImpl implements WorkshopAccountService {

    private final WorkshopAccountBiz biz;
    private final WorkshopBiz workshopBiz;
    private final AccountUserClient accountUserClient;

    @Autowired
    public WorkshopAccountServiceImpl(WorkshopAccountBiz biz, WorkshopBiz workshopBiz, AccountUserClient accountUserClient) {
        this.biz = biz;
        this.workshopBiz = workshopBiz;
        this.accountUserClient = accountUserClient;
    }


    @Override
    public Boolean add(WorkshopAccountAddDto addDto) {

        Workshop workshop = workshopBiz.queryById(addDto.getDataWorkshopId());
        addDto.setDataWorkshopCode(workshop.getCode());
        addDto.setDataWorkshopName(workshop.getName());


        AccountUserViewDto userViewDto = accountUserClient.getUserById(addDto.getAccountUserId());
        addDto.setAccountUserName(userViewDto.getName());

        return biz.add(addDto);
    }

    @Override
    public Boolean update(WorkshopAccountModifyDto modifyDto) {

        Workshop workshop = workshopBiz.queryById(modifyDto.getDataWorkshopId());
        modifyDto.setDataWorkshopCode(workshop.getCode());
        modifyDto.setDataWorkshopName(workshop.getName());

        AccountUserViewDto userViewDto = accountUserClient.getUserById(modifyDto.getAccountUserId());
        modifyDto.setAccountUserName(userViewDto.getName());
        return biz.update(modifyDto);
    }


    /**
     * 查询用户信息
     * @param queryWorkshopAccountDto
     * @return
     */
    @Override
    public Object queryAccountList(WorkshopAccountQueryDto queryWorkshopAccountDto) {

        ArrayList<ObjectNode> accountList = new ArrayList<>();
        String dataWorkshopId = queryWorkshopAccountDto.getDataWorkshopId();
        if (StrUtil.isNotBlank(dataWorkshopId)){
            List<WorkshopAccount> workshopAccounts = biz.queryList(WorkshopAccountQueryDto.builder().eqDataWorkshopId(dataWorkshopId).build());
            if (CollUtil.isNotEmpty(workshopAccounts)){
                for (WorkshopAccount workshopAccount : workshopAccounts) {
                    ObjectNode accountNode = JsonUtils.createJson();
                    accountNode.put("id",workshopAccount.getAccountUserId());
                    accountNode.put("accountUserId",workshopAccount.getAccountUserId());
                    accountNode.put("name",workshopAccount.getAccountUserName());
                    accountList.add(accountNode);
                }
            }else {
                getAccountUserList(accountList);
            }
        }else {
            getAccountUserList(accountList);
        }

        return accountList;
    }

    private void getAccountUserList(ArrayList<ObjectNode> accountList) {
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().build());
        if (CollUtil.isNotEmpty(accountUserViewDtos)){

            for (AccountUserViewDto accountUserViewDto : accountUserViewDtos) {
                ObjectNode accountNode = JsonUtils.createJson();
                accountNode.put("id",accountUserViewDto.getId());
                accountNode.put("accountUserId",accountUserViewDto.getId());
                accountNode.put("name",accountUserViewDto.getName());
                accountList.add(accountNode);
            }
        }
    }
}
