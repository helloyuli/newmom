package com.cnatii.mom.common.third.client.fallback;

import com.cnatii.mom.common.third.client.ThirdHRClient;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.cnatii.mom.common.third.dto.wage.ThirdDeptSyncDto;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 工资系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@Component
public class ThirdHRClientFallback implements ThirdHRClient {


    @Override
    public List<ThirdUserSyncDto> getWageUser(getHrParam param) {
        throw new RuntimeException();
    }

    @Override
    public List<ThirdDeptSyncDto> getDeptList(getHrParam param) {
        throw new RuntimeException();
    }
}
