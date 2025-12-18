package com.cnatii.mom.third.controller.api;

import com.cnatii.mom.common.account.client.SyncUserClient;
import com.cnatii.mom.common.account.dto.add.SyncMenuPostDto;
import com.cnatii.mom.common.account.dto.add.SyncUserPostDto;
import com.cnatii.mom.common.account.dto.query.SyncUserParam;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.third.service.impl.CommonLogic;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 同步用户
 *
 * @author WangY
 * @date 2025/01/10
 */
@RestController
@RequestMapping(GlobalConstants.INNER_API_ROUTE + "/syncUser")
public class SyncUserController {

    @Resource
    private SyncUserClient syncUserClient;

    @Resource
    private CommonLogic commonLogic;

    @PostMapping("/getSyncUserInfo")
    public RestResult<SyncUserPostDto> getSyncUserInfo(HttpServletRequest request, @RequestBody SyncUserParam param){
        if (commonLogic.checkSign(request)){
            return RestResult.fail("验签错误");
        }
        return RestResult.success(syncUserClient.requestSyncUserInfo(param));
    }


    /**
     * 同步菜单
     *
     * @param request 请求
     * @param param   param
     * @return {@link RestResult }<{@link SyncMenuPostDto }>
     */
    @PostMapping("/getSyncMenuInfo")
    public RestResult<SyncMenuPostDto> getSyncMenuInfo(HttpServletRequest request, @RequestBody SyncUserParam param){
        if (commonLogic.checkSign(request)){
            return RestResult.fail("验签错误");
        }
        return RestResult.success(syncUserClient.requestSyncMenuInfo(param));
    }


}
