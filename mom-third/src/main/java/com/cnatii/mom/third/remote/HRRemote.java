package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.cnatii.mom.common.third.dto.wage.ThirdDeptSyncDto;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import com.cnatii.mom.third.service.HRService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 工资系统调度器
 *
 * @author zhuangwj
 * @date 2023/09/27
 */
@RestController
@RequestMapping("/remote/third/hr")
public class HRRemote {
    private final HRService hrService;

    @Autowired
    public HRRemote(HRService hrService) {
        this.hrService = hrService;
    }

    /**
     * @param param
     * @return
     */
    @PostMapping("/getWageUser")
    public List<ThirdUserSyncDto> getWageUser(@RequestBody getHrParam param) {
        return hrService.getUserList(param);
    }

    /**
     * @param param
     * @return
     */
    @PostMapping("/getDeptList")
    public List<ThirdDeptSyncDto> getDeptList(@RequestBody getHrParam param) {
        return hrService.getDeptList(param);
    }

}
