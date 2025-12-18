package com.cnatii.mom.third.service.impl;

import com.cnatii.mom.common.account.client.AccountMenuClient;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.third.ThirdAppId;
import com.cnatii.mom.third.biz.ThirdSystemIntegratorBiz;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.cnatii.mom.third.service.GmomService;
import com.cnatii.mom.third.thirdparty.gmom.GmomClient;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 菜单同步第三方服务实现类（数据转发）
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@Slf4j
@Service
public class GmomServiceImpl implements GmomService {

    @Resource
    private GmomClient gmomClient;
    @Resource
    private AccountMenuClient accountMenuClient;
    @Resource
    private ThirdSystemIntegratorBiz systemIntegratorBiz;

    /**
     * 同步菜单配置（接收数据包并同步）
     * 转发到 account 模块处理
     *
     * @param postDto 同步请求DTO（包含数据包）
     * @return 同步结果
     */
    @Override
    public MenuSyncGetViewDto syncMenu(MenuSyncPostDto postDto) {
        // 调用 account 模块的菜单同步服务
        MenuSyncGetViewDto viewDto = accountMenuClient.syncMenu(postDto);
        // 转换为 third 模块的 VO
        return MenuSyncGetViewDto.builder()
                .message(viewDto.getMessage())
                .successCount(viewDto.getSuccessCount())
                .failCount(viewDto.getFailCount())
                .build();
    }

    /**
     * 调用目标环境菜单同步接口
     *
     * @param postDto 同步请求DTO
     * @return 同步结果
     */
    @Override
    public MenuSyncGetViewDto pushMenu(MenuSyncPostDto postDto) {
        // 1. 查询API密钥配置
        ThirdSystemIntegrator systemIntegrator = systemIntegratorBiz.queryByAppId(ThirdAppId.GMOM, null);
        if (systemIntegrator == null) {
            throw new ServiceException("找不到GMOM应用的系统集成信息，请先配置");
        }
        // 2. 调用MenuSyncClient进行HTTP调用
        RestResult<MenuSyncGetViewDto> result = gmomClient.post(systemIntegrator.getAppHost() + "/third" + GlobalConstants.INNER_API_ROUTE + "/syncGmom/syncMenuInfo",
                systemIntegrator.getAppKey(), systemIntegrator.getAppSecret(), postDto);
        return result.getBody();
    }
}
