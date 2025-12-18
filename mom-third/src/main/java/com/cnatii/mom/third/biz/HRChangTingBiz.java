package com.cnatii.mom.third.biz;

import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import com.cnatii.mom.third.entity.RBMDA;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-22
 */
public interface HRChangTingBiz {
    /**
     * *
     * @param dayNum
     * @return
     */
    List<ThirdUserSyncDto> getUserList(Integer dayNum);

    /**
     * *
     * @param dayNum
     * @return
     */
    List<RBMDA> getDeptList(Integer dayNum);
}
