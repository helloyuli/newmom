package com.cnatii.mom.account.service;

import com.cnatii.mom.common.account.dto.add.SyncMenuPostDto;
import com.cnatii.mom.common.account.dto.add.SyncUserPostDto;

/**
 * 同步用户以及用户相关信息接口
 *
 * @author WangY
 * @date 2024/07/31
 */
public interface SyncUserInfoService {

    /**
     * 同步用户
     *
     * @param postVo 邮政信箱
     */

    void syncUser(SyncUserPostDto postVo);



    /**
     * 同步菜单
     *
     * @param postVo 邮政信箱
     */
    void syncMenu(SyncMenuPostDto postVo);
}
