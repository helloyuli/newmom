package com.cnatii.mom.third.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.enums.third.ThirdAppId;
import com.cnatii.mom.third.dto.add.ThirdSystemIntegratorAddDto;
import com.cnatii.mom.third.dto.modify.ThirdSystemIntegratorModifyDto;
import com.cnatii.mom.third.dto.query.ThirdSystemIntegratorQueryDto;
import com.cnatii.mom.third.dto.view.ThirdAppinfoViewDto;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 三方接口应用信息 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-21
 */
public interface ThirdSystemIntegratorBiz extends IService<ThirdSystemIntegrator> {

    /**
     * 新增三方接口应用信息信息
     *
     * @param addThirdAppinfoDto 新增三方接口应用信息信息
     * @return 新增三方接口应用信息信息
     */
    Boolean add(ThirdSystemIntegratorAddDto addThirdAppinfoDto);


    /**
     */
//    ThirdSystemIntegrator queryByAppId(ThirdAppId appId, String tenantId);

    /**
     * 批量新增三方接口应用信息信息
     *
     * @param addThirdAppinfoDtoList 批量新增三方接口应用信息信息
     * @return 批量新增三方接口应用信息信息
     */
    Boolean batchAdd(List<ThirdSystemIntegratorAddDto> addThirdAppinfoDtoList);


    /**
     * 更新三方接口应用信息信息
     *
     * @param modifyThirdAppinfoDto 更新三方接口应用信息信息
     * @return 更新三方接口应用信息信息
     */
    Boolean update(ThirdSystemIntegratorModifyDto modifyThirdAppinfoDto);


    /**
     * 删除三方接口应用信息信息
     *
     * @param id 三方接口应用信息Id
     * @return 删除三方接口应用信息信息
     */
    Boolean delete(String id);


    /**
     * 根据三方接口应用信息ID查询三方接口应用信息信息
     *
     * @param id 三方接口应用信息ID
     * @return 根据三方接口应用信息ID查询三方接口应用信息信息
     */
    ThirdSystemIntegrator queryById(String id);


    /**
     * 根据条件查询三方接口应用信息 信息
     *
     * @param queryThirdAppinfoDto 查询三方接口应用信息dto
     * @return 三方接口应用信息 信息
     */
    ThirdSystemIntegrator queryByModel(ThirdSystemIntegratorQueryDto queryThirdAppinfoDto);


    /**
     * 查询三方接口应用信息列表（不分页）
     *
     * @param queryThirdAppinfoDto 查询三方接口应用信息dto
     * @return 三方接口应用信息列表
     */
    List<ThirdSystemIntegrator> queryList(ThirdSystemIntegratorQueryDto queryThirdAppinfoDto);


    /**
     * 分页查询三方接口应用信息列表
     *
     * @param queryThirdAppinfoDto 查询三方接口应用信息dto
     * @return 三方接口应用信息列表
     */
    PageInfo<ThirdAppinfoViewDto> queryThirdAppinfoPage(ThirdSystemIntegratorQueryDto queryThirdAppinfoDto);

    /**
     * 应用信息配置
     *
     * @param appId    应用ID
     * @param tenantId 租户ID
     * @return 应用信息
     */
    ThirdSystemIntegrator queryByAppId(ThirdAppId appId, String tenantId);
}
