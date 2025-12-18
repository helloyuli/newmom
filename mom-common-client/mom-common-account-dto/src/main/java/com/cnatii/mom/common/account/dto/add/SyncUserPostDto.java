package com.cnatii.mom.common.account.dto.add;

import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import lombok.Data;

import java.util.List;

/**
 * 同步角色发布数据
 *
 * @author WangY
 * @date 2024/07/31
 */
@Data
public class SyncUserPostDto {


    /**
     * 用户新增列表
     */
    private List<AccountUserViewDto> userAddList;

    /**
     * 用户更新列表
     */
    private List<AccountUserViewDto> userUpdateList;


    /**
     * 用户删除id列表
     */
    private List<String> userDeleteIdList;

    /**
     * 角色新增列表
     * */
    private List<AccountRoleViewDto> roleAddList;

    /**
     * 角色更新列表
     * */
    private List<AccountRoleViewDto> roleUpdateList;


    /**
     * 角色删除id列表
     */
    private List<String> roleDeleteIdList;
}
