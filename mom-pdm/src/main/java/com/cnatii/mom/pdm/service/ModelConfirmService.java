package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelConfirmModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelConfirmViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式确认状态 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-27
 */
public interface ModelConfirmService {

    Boolean add(ModelConfirmAddDto addDto);
}
