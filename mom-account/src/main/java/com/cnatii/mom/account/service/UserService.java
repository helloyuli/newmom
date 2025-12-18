package com.cnatii.mom.account.service;

import com.cnatii.mom.account.vo.input.UserPutPasswordVo;
import com.cnatii.mom.account.vo.input.UserRestPasswordVo;
import com.cnatii.mom.common.account.dto.add.AccountUserAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserFreezeDto;
import com.cnatii.mom.common.account.dto.modify.AccountUserModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
public interface UserService {

    /**
     * 添加
     *
     * @param userAddDto 用户添加dto
     * @return {@link Boolean }
     */
    Boolean add(AccountUserAddDto userAddDto);


    /**
     * 更新用户表信息
     *
     * @param modifyAccountUserDto 更新用户表信息
     * @return 更新用户表信息
     */
    Boolean update(AccountUserModifyDto modifyAccountUserDto);

    /**
     * 删除
     *
     * @param id      id
     * @param userId  用户id
     * @return {@link Boolean }
     */
    Boolean delete(String id, String userId);

    /**
     * 重置密码
     *
     * @param userModifyDto 更新用户VO
     * @return {@link Boolean}
     */
    Boolean updatePassword(UserRestPasswordVo userModifyDto);

    /**
     * 分页查询用户表列表
     *
     * @param queryAccountUserDto 查询用户表dto
     * @return 用户表列表
     */
    PageInfo<AccountUserViewDto> queryPage(AccountUserQueryDto queryAccountUserDto);


    /**
     * 查询用户列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AccountUserViewDto}>
     */
    List<AccountUserViewDto> queryList(AccountUserQueryDto queryDto);

    /**
     * 通过菜单主键查询所属员工
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AccountUserViewDto}>
     */
    PageInfo<AccountUserViewDto> queryByMenuIdPage(AccountUserQueryDto queryDto);


    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult }
     */
    RestResult<String> importExcel(MultipartFile file);


    /**
     * 通过部门导出用户的权限角色
     *
     * @param queryAccountUserDto 查询帐户用户dto
     * @param response            回答
     */
    void exportDeptUserRole(AccountUserQueryDto queryAccountUserDto, HttpServletResponse response);

    /**
     * 主数据下发用户数据
     */
    Boolean pushMdmUser(@RequestBody List<AccountUserViewDto> param);

    /**
     * 同步件资用户信息
     *
     * @param param 参数
     * @return {@link Integer }
     */
    Integer syncUser(getHrParam param);

    /**
     * 冻结用户
     *
     * @return {@link Long }
     */
    Long freezeUser(@RequestBody AccountUserFreezeDto param);

    /**
     * 更新pwd-mobile
     *
     * @param vo vo
     * @return {@link Boolean }
     */
    Boolean updatePwdMobile(UserPutPasswordVo vo);

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link AccountUserViewDto }
     */
    AccountUserViewDto queryById(String id);

    /**
     * 更新状态
     *
     * @param modifyDto 修改dto
     * @return boolean
     */
    boolean updateStatus(AccountUserModifyDto modifyDto);

    /**
     * 按当前数字查询
     *
     * @param tenantId   租户id
     * @param presentNum 当前数字
     * @return {@link AccountUserViewDto }
     */
    AccountUserViewDto queryByPresentNum(String tenantId, String presentNum);

    /**
     * 查询指定部门下的员工
     *
     * @param queryAccountUserDto 查询帐户用户dto
     * @return {@link List}<{@link AccountUserViewDto}>
     */
    List<AccountUserViewDto> queryListAppointDept(AccountUserQueryDto queryAccountUserDto);
}
