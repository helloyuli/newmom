package com.cnatii.mom.account.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.UserInfoBiz;
import com.cnatii.mom.account.entity.UserInfo;
import com.cnatii.mom.account.mapper.UserInfoMapper;
import com.cnatii.mom.account.service.UserInfoService;
import com.cnatii.mom.account.vo.output.UserInfoGetVo;
import com.cnatii.mom.common.account.dto.query.UserInfoQueryDto;
import com.cnatii.mom.common.account.dto.view.UserInfoViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.account.UserInfoLeavingTypeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
@Service
public class UserInfoServiceImpl implements UserInfoService {
    @Resource
    private UserInfoBiz biz;

    @Override
    public PageInfo<UserInfoViewDto> queryUserInfoPage(UserInfoQueryDto queryUserInfoDto) {
        PageInfo<UserInfoViewDto> userInfoViewDtoPageInfo = biz.queryUserInfoPage(queryUserInfoDto);
        if (userInfoViewDtoPageInfo == null) {
            return null;
        }
        for (UserInfoViewDto userInfoViewDto : userInfoViewDtoPageInfo.getList()) {
            userInfoViewDto.setLeavingTypeName(UserInfoLeavingTypeEnum.getNameByCode(userInfoViewDto.getLeavingType()));
        }
        return userInfoViewDtoPageInfo;
    }

    /**
     * 导出
     *
     * @param param    param
     * @param response 响应
     * @author lifuhao
     * @date 2024/09/26 09:08:37
     */
    @Override
    public void export(UserInfoQueryDto param, HttpServletResponse response) {
        //查询数据
        List<UserInfo> dataList = biz.queryList(param);
        if (CollUtil.isEmpty(dataList)) {
            throw new CheckedException("无数据导出");
        }
        List<UserInfoGetVo> list = UserInfoMapper.INSTANCE.entityList2VoList(dataList);

        // 离职类型名称重组
        list.forEach(item -> {
            item.setLeavingTypeName(UserInfoLeavingTypeEnum.getNameByCode(item.getLeavingType()));
        });

        //导出数据
        ExcelUtil.exportExcel(list, "员工档案", UserInfoGetVo.class, response);
    }
}
