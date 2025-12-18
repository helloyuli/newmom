package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelTemplateLend;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelTemplateLendAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateLendModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateLendQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 模板管理出借记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
public interface ModelTemplateLendBiz extends IService<ModelTemplateLend> {

        /**
         * 新增模板管理出借记录表信息
         *
         * @param addModelTemplateLendDto 新增模板管理出借记录表信息
         * @return 新增模板管理出借记录表信息
         */
        Boolean add(ModelTemplateLendAddDto addModelTemplateLendDto);


        /**
         * 批量新增模板管理出借记录表信息
         *
         * @param addModelTemplateLendDtoList 批量新增模板管理出借记录表信息
         * @return 批量新增模板管理出借记录表信息
         */
        Boolean batchAdd(List<ModelTemplateLendAddDto> addModelTemplateLendDtoList);


        /**
         * 更新模板管理出借记录表信息
         *
         * @param modifyModelTemplateLendDto 更新模板管理出借记录表信息
         * @return 更新模板管理出借记录表信息
         */
        Boolean update(ModelTemplateLendModifyDto modifyModelTemplateLendDto);


        /**
         * 删除模板管理出借记录表信息
         *
         * @param id 模板管理出借记录表Id
         * @return 删除模板管理出借记录表信息
         */
        Boolean delete(String id);


        /**
         * 根据模板管理出借记录表ID查询模板管理出借记录表信息
         *
         * @param id 模板管理出借记录表ID
         * @return 根据模板管理出借记录表ID查询模板管理出借记录表信息
         */
    ModelTemplateLend queryById(String id);


        /**
         * 根据条件查询模板管理出借记录表 信息
         *
         * @param queryModelTemplateLendDto 查询模板管理出借记录表dto
         * @return 模板管理出借记录表 信息
         */
    ModelTemplateLend queryByModel(ModelTemplateLendQueryDto queryModelTemplateLendDto);


        /**
         * 查询模板管理出借记录表列表（不分页）
         *
         * @param queryModelTemplateLendDto 查询模板管理出借记录表dto
         * @return 模板管理出借记录表列表
         */
        List<ModelTemplateLend> queryList(ModelTemplateLendQueryDto queryModelTemplateLendDto);


        /**
         * 分页查询模板管理出借记录表列表
         *
         * @param queryModelTemplateLendDto 查询模板管理出借记录表dto
         * @return 模板管理出借记录表列表
         */
        PageInfo<ModelTemplateLendViewDto> queryModelTemplateLendPage(ModelTemplateLendQueryDto queryModelTemplateLendDto);

        }
