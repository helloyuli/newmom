package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.DevelopProblemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 开发问题汇总主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
public interface DevelopProblemService {

    /**
     * 新增开发问题汇总主表
     * @param addDto
     * @return
     */
    Boolean add(DevelopProblemAddDto addDto);

    /**
     * 更新开发问题汇总主表
     * @param modifyDto
     * @return
     */
    Boolean update(DevelopProblemModifyDto modifyDto);

    /**
     * 删除开发问题汇总主表
     * @param id
     * @return
     */
    Boolean delete(String id);

    /**
     * 分页查询开发问题汇总主表
     * @param queryDevelopProblemDto
     * @return
     */
    PageInfo<DevelopProblemViewDto> queryDevelopProblemPage(DevelopProblemQueryDto queryDevelopProblemDto);
}
