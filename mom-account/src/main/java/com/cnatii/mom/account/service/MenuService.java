package com.cnatii.mom.account.service;

import com.cnatii.mom.account.vo.output.QueryMenuInfoVo;
import com.cnatii.mom.account.vo.query.MenuQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountMenuAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountMenuModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 菜单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
public interface MenuService {

    /**
     *
     * @param queryDto
     * @return
     */
    QueryMenuInfoVo queryMenuInfo(String clientId);
    /**
     * 添加菜单
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean addMenu(AccountMenuAddDto addDto);


    /**
     * 批量添加菜单
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean batchAddMenu(AccountMenuAddDto addDto);


    /**
     * 更新数据
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean update(AccountMenuModifyDto modifyDto);



    /**
     * 删除菜单
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    Boolean delete(String id);

    /**
     * 查询菜单列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AccountMenuViewDto}>
     */
    List<AccountMenuViewDto> queryMenuList(AccountMenuQueryDto queryDto);

    /**
     * 查询菜单树
     *
     * @return
     */
    List<AccountMenuViewDto> queryMenuListTree();


    /**
     * 通过JSON，初始化菜单
     *
     * @param clientId 客户端id
     * @param json     json
     */
    void resolveStr(String clientId, String json);


    /**
     * 初始化按钮权限
     *
     * @param modifyDto 修改数据
     */
    void initButton(AccountMenuModifyDto modifyDto);

    /**
     * 根据用户id获取菜单url开启数量
     * @param userId
     * @return
     */
    long getMenuUrlByMenuId(String userId,Integer minRoleUploadFlag);
}
