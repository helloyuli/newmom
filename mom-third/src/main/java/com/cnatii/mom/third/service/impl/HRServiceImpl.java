package com.cnatii.mom.third.service.impl;

import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.third.dto.hr.getHrParam;
import com.cnatii.mom.common.third.dto.wage.ThirdDeptSyncDto;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import com.cnatii.mom.third.biz.HRChangTingBiz;
import com.cnatii.mom.third.biz.HRTongAnBiz;
import com.cnatii.mom.third.entity.RBMDA;
import com.cnatii.mom.third.service.HRService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Service
public class HRServiceImpl implements HRService {
    @Resource
    private HRChangTingBiz changTingBiz;
    @Resource
    private HRTongAnBiz tongAnBiz;

    @Override
    public List<ThirdUserSyncDto> getUserList(getHrParam param) {
        List<ThirdUserSyncDto> list = new ArrayList<>();
        if (CommonStringUtils.isBlank(param.getTenantId())) {
            list.addAll(changTingBiz.getUserList(param.getDayNum()));
            list.addAll(tongAnBiz.getUserList(param.getDayNum()));
        } else if (TenantEnum.TONGAN.getCode().equals(param.getTenantId())) {
            list = tongAnBiz.getUserList(param.getDayNum());
        } else if (TenantEnum.CHANGTING.getCode().equals(param.getTenantId())) {
            list = changTingBiz.getUserList(param.getDayNum());
        }
        return list;
    }

    @Override
    public List<ThirdDeptSyncDto> getDeptList(getHrParam param) {
        List<ThirdDeptSyncDto> result = new ArrayList<>();
        if (CommonStringUtils.isBlank(param.getTenantId())) {
            List<RBMDA> list3 = changTingBiz.getDeptList(param.getDayNum());
            result.addAll(getThirdDeptSyncDtos(list3));

            List<RBMDA> list4 = tongAnBiz.getDeptList(param.getDayNum());
            result.addAll(getThirdDeptSyncDtos(list4));
        } else if (TenantEnum.TONGAN.getCode().equals(param.getTenantId())) {
            List<RBMDA> list2 = tongAnBiz.getDeptList(param.getDayNum());
            result = getThirdDeptSyncDtos(list2);
        } else if (TenantEnum.CHANGTING.getCode().equals(param.getTenantId())) {
            List<RBMDA> list = changTingBiz.getDeptList(param.getDayNum());
            result = getThirdDeptSyncDtos(list);
        }
        return result;
    }

    private static List<ThirdDeptSyncDto> getThirdDeptSyncDtos(List<RBMDA> list) {
        List<ThirdDeptSyncDto> result = new ArrayList<>();
        for (RBMDA data : list) {
            ThirdDeptSyncDto thirdDeptSyncDto = new ThirdDeptSyncDto();
            thirdDeptSyncDto.setDeptCode(data.getDm());
            thirdDeptSyncDto.setName(data.getMc());
            thirdDeptSyncDto.setDeptLevel((byte) (data.getHigherHIdSt().split("/").length));
            if (thirdDeptSyncDto.getDeptLevel() < 1) {
                thirdDeptSyncDto.setDeptLevel((byte) 1);
            }
            if (data.getIsqy().equals(1)) {
                thirdDeptSyncDto.setStatus("0");
            } else {
                thirdDeptSyncDto.setStatus("1");
            }
            //填充父级信息
            if (!data.getHigherHIdSt().equals("/")) {
                String[] split = data.getAllmc().split("→");
                RBMDA parent = list.stream().filter(s -> s.getMc().equals(split[split.length - 2])).findFirst().orElse(null);
                if (parent != null) {
                    thirdDeptSyncDto.setParentCode(parent.getDm());
                    thirdDeptSyncDto.setParentName(parent.getMc());
                }

            }
            thirdDeptSyncDto.setTenantId(data.getTenantId());
            result.add(thirdDeptSyncDto);
        }
        return result;
    }
}
