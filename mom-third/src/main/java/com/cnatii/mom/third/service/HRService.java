package com.cnatii.mom.third.service;

import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.cnatii.mom.common.third.dto.wage.ThirdDeptSyncDto;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface HRService {
    /**
     * *
     *
     * @param param
     * @return
     */
    List<ThirdUserSyncDto> getUserList(getHrParam param);

    /**
     * *
     *
     * @param param
     * @return
     */
    List<ThirdDeptSyncDto> getDeptList(getHrParam param);
}
