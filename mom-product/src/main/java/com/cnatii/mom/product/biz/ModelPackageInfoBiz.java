package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelPackageInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelPackageInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPackageInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPackageInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPackageInfoViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式包装表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
public interface ModelPackageInfoBiz extends IService<ModelPackageInfo> {

        /**
         * 新增款式包装表信息
         *
         * @param addModelPackageInfoDto 新增款式包装表信息
         * @return 新增款式包装表信息
         */
        Boolean add(ModelPackageInfoAddDto addModelPackageInfoDto);


        /**
         * 批量新增款式包装表信息
         *
         * @param addModelPackageInfoDtoList 批量新增款式包装表信息
         * @return 批量新增款式包装表信息
         */
        Boolean batchAdd(List<ModelPackageInfoAddDto> addModelPackageInfoDtoList);


        /**
         * 更新款式包装表信息
         *
         * @param modifyModelPackageInfoDto 更新款式包装表信息
         * @return 更新款式包装表信息
         */
        Boolean update(ModelPackageInfoModifyDto modifyModelPackageInfoDto);


        /**
         * 删除款式包装表信息
         *
         * @param id 款式包装表Id
         * @return 删除款式包装表信息
         */
        Boolean delete(String id);


        /**
         * 根据款式包装表ID查询款式包装表信息
         *
         * @param id 款式包装表ID
         * @return 根据款式包装表ID查询款式包装表信息
         */
    ModelPackageInfo queryById(String id);


        /**
         * 根据条件查询款式包装表 信息
         *
         * @param queryModelPackageInfoDto 查询款式包装表dto
         * @return 款式包装表 信息
         */
    ModelPackageInfo queryByModel(ModelPackageInfoQueryDto queryModelPackageInfoDto);


        /**
         * 查询款式包装表列表（不分页）
         *
         * @param queryModelPackageInfoDto 查询款式包装表dto
         * @return 款式包装表列表
         */
        List<ModelPackageInfo> queryList(ModelPackageInfoQueryDto queryModelPackageInfoDto);


        /**
         * 分页查询款式包装表列表
         *
         * @param queryModelPackageInfoDto 查询款式包装表dto
         * @return 款式包装表列表
         */
        PageInfo<ModelPackageInfoViewDto> queryModelPackageInfoPage(ModelPackageInfoQueryDto queryModelPackageInfoDto);

        }
