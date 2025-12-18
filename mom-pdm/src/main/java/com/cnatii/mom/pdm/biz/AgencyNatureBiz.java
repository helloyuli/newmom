package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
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
public interface AgencyNatureBiz extends IService<AgencyNature> {

    /**
     * 新增研发机构属性库信息
     *
     * @param addAgencyNatureDto 新增研发机构属性库信息
     * @return 新增研发机构属性库信息
     */
    Boolean add(AgencyNatureAddDto addAgencyNatureDto);


    /**
     * 批量新增研发机构属性库信息
     *
     * @param addAgencyNatureDtoList 批量新增研发机构属性库信息
     * @return 批量新增研发机构属性库信息
     */
    Boolean batchAdd(List<AgencyNatureAddDto> addAgencyNatureDtoList);


    /**
     * 更新研发机构属性库信息
     *
     * @param modifyAgencyNatureDto 更新研发机构属性库信息
     * @return 更新研发机构属性库信息
     */
    Boolean update(AgencyNatureModifyDto modifyAgencyNatureDto);


    /**
     * 删除研发机构属性库信息
     *
     * @param id 研发机构属性库Id
     * @return 删除研发机构属性库信息
     */
    Boolean delete(String id);


    /**
     * 根据研发机构属性库ID查询研发机构属性库信息
     *
     * @param id 研发机构属性库ID
     * @return 根据研发机构属性库ID查询研发机构属性库信息
     */
    AgencyNature queryById(String id);


    /**
     * 根据条件查询研发机构属性库 信息
     *
     * @param queryAgencyNatureDto 查询研发机构属性库dto
     * @return 研发机构属性库 信息
     */
    AgencyNature queryByModel(AgencyNatureQueryDto queryAgencyNatureDto);


    /**
     * 查询研发机构属性库列表（不分页）
     *
     * @param queryAgencyNatureDto 查询研发机构属性库dto
     * @return 研发机构属性库列表
     */
    List<AgencyNature> queryList(AgencyNatureQueryDto queryAgencyNatureDto);


    /**
     * 分页查询研发机构属性库列表
     *
     * @param queryAgencyNatureDto 查询研发机构属性库dto
     * @return 研发机构属性库列表
     */
    PageInfo<AgencyNatureViewDto> queryAgencyNaturePage(AgencyNatureQueryDto queryAgencyNatureDto);

}
