package com.cnatii.mom.system.remote;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyUserSummaryQueryDto;
import com.cnatii.mom.common.system.dto.add.UserUsedDailyAddDto;
import com.cnatii.mom.system.biz.UserUsedDailyBiz;
import com.cnatii.mom.system.dao.UserUsedDailyDao;
import com.cnatii.mom.system.entity.UserUsedDaily;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 用户功能使用报表
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/userUsedDaily")
public class UserUsedDailyRemote {

    @Resource
    private UserUsedDailyBiz biz;
    @Resource
    private UserUsedDailyDao userUsedDailyDao;

    /**
     * @param
     * @return
     */
    @PostMapping("/queryUserListByDate")
    List<String> queryUserListByDate(@RequestBody UserUsedDailyUserSummaryQueryDto queryDto) {
        List<String> userList = userUsedDailyDao.queryUserListByDate(queryDto);
        return userList;
    }

    /**
     * @param list
     * @return
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<UserUsedDailyAddDto> list) {
        if (CollUtil.isEmpty(list)) {
            return true;
        }
        biz.remove(new LambdaQueryWrapper<UserUsedDaily>()
                .eq(UserUsedDaily::getUsedDate, list.get(0).getUsedDate()));
        return biz.batchAdd(list);
    }
}
