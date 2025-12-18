package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountUserClientFallback;
import com.cnatii.mom.common.account.dto.add.getHrParam;
import com.cnatii.mom.common.account.dto.modify.AccountUserFreezeDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.GetLoginUserDto;
import com.cnatii.mom.common.account.dto.query.GetUserDeptInfoDto;
import com.cnatii.mom.common.account.dto.view.AccountUserCountDto;
import com.cnatii.mom.common.account.dto.view.AccountUserDeptInfoDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/user", contextId = "AccountUserClient", fallback = AccountUserClientFallback.class)
public interface AccountUserClient {

    /**
     * 获取租户用户总数
     */
    @GetMapping("/getUserCount")
    List<AccountUserCountDto> getUserCount(@RequestParam(value = "tenantId") String tenantId);

    /**
     * 获取登录用户
     *
     * @return
     */
    @PostMapping(value = "/getLoginUserByUserId")
    LoginUser getLoginUserByUserId(@RequestBody GetLoginUserDto param);

    /**
     * 获取登录用户
     *
     * @return
     */
    @PostMapping(value = "/getLoginUser")
    LoginUser getLoginUser(@RequestBody GetLoginUserDto param);

    /**
     * 根据id查询名字
     *
     * @param idList
     * @return
     */
    @PostMapping(value = "/getAllInfo")
    List<AccountUserViewDto> getAllInfo(@RequestBody List<String> idList);

    /**
     * 用户登录成功
     *
     * @param userId
     * @return
     */
    @PostMapping(value = "/userLogin")
    void userLogin(@RequestBody String userId);

    /**
     * 冻结用户
     *
     * @return
     */
    @PostMapping(value = "/freezeUser")
    Long freezeUser(@RequestBody AccountUserFreezeDto param);

    /**
     * 根据id查询名字
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryList")
    List<AccountUserViewDto> queryList(@RequestBody AccountUserQueryDto queryDto);


    /**
     * 同步件资系统用户信息
     *
     * @param param 参数
     * @return {@link Integer }
     */
    @PostMapping("/syncUser")
    Integer syncUser(@RequestBody getHrParam param);

    /**
     * 同步主数据账号
     *
     * @param param 参数
     * @return {@link Integer }
     */
    @PostMapping("/syncMdpAccount")
    Integer syncMdpAccount(@RequestBody getHrParam param);

    /**
     * 按当前数量获取一个
     *
     * @param presentNum 当前数字
     * @param tenantId   租户id
     * @return {@link LoginUser }
     */
    /**
     * 主数据下发用户数据
     */
    @PostMapping("/pushMdmUser")
    Boolean pushMdmUser(@RequestBody List<AccountUserViewDto> param);

    @GetMapping(value = "/getOneByPresentNum")
    LoginUser getOneByPresentNum(@RequestParam("presentNum") String presentNum, @RequestParam("tenantId") String tenantId);

    /**
     * 按id获取用户
     *
     * @param id 身份证件
     * @return {@link AccountUserViewDto }
     */
    @GetMapping(value = "/getUserById/{id}")
    AccountUserViewDto getUserById(@PathVariable("id") String id);


    /**
     * 获取登录用户角色
     *
     * @param param 参数
     * @return {@link LoginUser }
     */
    @PostMapping(value = "/getLoginUserRole")
    LoginUser getLoginUserRole(@RequestBody GetLoginUserDto param);

    /**
     * 获取用户部门信息
     *
     * @param param 查询参数
     * @return 用户部门信息列表
     */
    @PostMapping("/getUserDeptInfo")
    List<AccountUserDeptInfoDto> getUserDeptInfo(@RequestBody GetUserDeptInfoDto param);
}
