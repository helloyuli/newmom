package com.cnatii.mom.account.service;

import com.cnatii.mom.account.vo.output.UserInfoGetVo;
import com.cnatii.mom.account.vo.query.UserInfoQueryVo;
import com.cnatii.mom.common.account.dto.add.UserInfoAddDto;
import com.cnatii.mom.common.account.dto.modify.UserInfoModifyDto;
import com.cnatii.mom.common.account.dto.query.UserInfoQueryDto;
import com.cnatii.mom.common.account.dto.view.UserInfoViewDto;
import com.cnatii.mom.common.core.http.RestResult;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
public interface UserInfoService {
    /**
     * 分页查询
     *
     * @param queryUserInfoDto
     * @return
     */
    PageInfo<UserInfoViewDto> queryUserInfoPage(UserInfoQueryDto queryUserInfoDto);

    /**
     * 根据条件导出数据
     *
     * @param param
     * @return
     */
    void export(UserInfoQueryDto param, HttpServletResponse response);
}
