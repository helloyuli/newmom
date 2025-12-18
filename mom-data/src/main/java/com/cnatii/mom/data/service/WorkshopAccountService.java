package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.WorkshopAccountAddDto;
import com.cnatii.mom.common.data.dto.modify.WorkshopAccountModifyDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 工段用户关联表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
public interface WorkshopAccountService {

    Boolean add(WorkshopAccountAddDto addDto);

    Boolean update(WorkshopAccountModifyDto modifyDto);

    /**
     * 查询用户信息
     * @param queryWorkshopAccountDto
     * @return
     */
    Object queryAccountList(WorkshopAccountQueryDto queryWorkshopAccountDto);

}
