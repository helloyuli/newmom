package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.AgencyNatureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyNatureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import com.cnatii.mom.pdm.entity.AgencyNature;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 研发机构属性库 服务类
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
public interface AgencyNatureService {
    /**
     * 新增研发机构属性库
     *
     * @param addDto 研发机构属性库
     * @return Boolean
     */
    Boolean add(AgencyNatureAddDto addDto);

    /**
     * 更新研发机构属性库
     *
     * @param modifyDto 研发机构属性库
     * @return Boolean
     */
    Boolean update(AgencyNatureModifyDto modifyDto);

    /**
     * 删除研发机构属性库
     *
     * @param id 研发机构属性库ID
     * @return Boolean
     */
    Boolean delete(String id);

    /**
     * 根据条件分页查询研发机构属性库列表
     *
     * @param queryAgencyNatureDto 研发机构属性库
     * @return PageInfo<AgencyNatureViewDto>
     */
    PageInfo<AgencyNatureViewDto> queryAgencyNaturePage(AgencyNatureQueryDto queryAgencyNatureDto);

    /**
     * 根据条件查询研发机构属性库列表
     *
     * @param queryAgencyNatureDto 研发机构属性库
     * @return List<AgencyNatureViewDto>
     */
    List<AgencyNatureViewDto> queryList(AgencyNatureQueryDto queryAgencyNatureDto);

    /**
     * 根据研发机构属性库ID查询研发机构属性库详情
     *
     * @param id 研发机构属性库ID
     * @return AgencyNatureViewDto
     */
    AgencyNatureViewDto queryById(String id);

    /**
     * 批量新增研发机构属性库
     *
     * @param addDto 研发机构属性库
     * @return Boolean
     */
    Boolean bathAdd(AgencyNatureAddDto addDto);
}
