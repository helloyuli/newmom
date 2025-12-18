package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupViewDto;
import com.cnatii.mom.pdm.vo.output.SizeGroupGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式尺寸库 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SizeGroupService {

    /**
     * 删除尺寸库
     * @param id
     * @return
     */
    Boolean delete(String id);

    /**
     * 新增尺寸库
     * @param addDto
     * @return
     */
    Boolean add(SizeGroupAddDto addDto);

    /**
     * 修改尺寸库
     * @param modifyDto
     * @return
     */
    Boolean update(SizeGroupModifyDto modifyDto);

    /**
     * 根据款式尺寸库ID查询款式尺寸库详情
     * @param id
     * @return
     */
    SizeGroupGetVo queryById(String id);

    RestResult<List<SizeGroupGetVo>> querySizeGroupPage(SizeGroupQueryDto querySizeGroupDto);

    /**
     * 不分页查询列表
     * @param querySizeGroupDto
     * @return
     */
    RestResult<List<SizeGroupGetVo>> queryList(SizeGroupQueryDto querySizeGroupDto);
}
