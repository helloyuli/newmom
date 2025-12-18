package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.client.fallback.ThirdHRClientFallback;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.cnatii.mom.common.third.dto.wage.ThirdDeptSyncDto;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * HR系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/hr", contextId = "ThirdHRClient", fallback = ThirdHRClientFallback.class)
public interface ThirdHRClient {

    /**
     * 获取工资用户
     *
     * @param param
     * @return
     */
    @PostMapping("/getWageUser")
    List<ThirdUserSyncDto> getWageUser(@RequestBody getHrParam param);

    /**
     * 获取部门列表
     *
     * @param param
     * @return
     */
    @PostMapping("/getDeptList")
    List<ThirdDeptSyncDto> getDeptList(@RequestBody getHrParam param);
}
