package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.third.service.GmomService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 菜单同步远程接口
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@RestController
@RequestMapping("/remote/third/gmom")
public class GmomRemote {

    @Resource
    private GmomService gmomService;

    /**
     * 调用目标环境菜单同步接口
     *
     * @param postDto 同步请求DTO
     * @return 同步结果
     */
    @PostMapping("/pushMenu")
    public MenuSyncGetViewDto pushMenu(@RequestBody MenuSyncPostDto postDto) {
        return gmomService.pushMenu(postDto);
    }
}

