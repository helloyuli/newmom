package com.cnatii.mom.account.biz;

import com.cnatii.mom.account.entity.CommonButton;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.account.dto.add.CommonButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.CommonButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.CommonButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.CommonButtonViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 公共按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
public interface CommonButtonBiz extends IService<CommonButton> {

        /**
         * 新增公共按钮表信息
         *
         * @param addCommonButtonDto 新增公共按钮表信息
         * @return 新增公共按钮表信息
         */
        Boolean add(CommonButtonAddDto addCommonButtonDto);


        /**
         * 批量新增公共按钮表信息
         *
         * @param addCommonButtonDtoList 批量新增公共按钮表信息
         * @return 批量新增公共按钮表信息
         */
        Boolean batchAdd(List<CommonButtonAddDto> addCommonButtonDtoList);


        /**
         * 更新公共按钮表信息
         *
         * @param modifyCommonButtonDto 更新公共按钮表信息
         * @return 更新公共按钮表信息
         */
        Boolean update(CommonButtonModifyDto modifyCommonButtonDto);


        /**
         * 删除公共按钮表信息
         *
         * @param id 公共按钮表Id
         * @return 删除公共按钮表信息
         */
        Boolean delete(String id);


        /**
         * 根据公共按钮表ID查询公共按钮表信息
         *
         * @param id 公共按钮表ID
         * @return 根据公共按钮表ID查询公共按钮表信息
         */
    CommonButton queryById(String id);


        /**
         * 根据条件查询公共按钮表 信息
         *
         * @param queryCommonButtonDto 查询公共按钮表dto
         * @return 公共按钮表 信息
         */
    CommonButton queryByModel(CommonButtonQueryDto queryCommonButtonDto);


        /**
         * 查询公共按钮表列表（不分页）
         *
         * @param queryCommonButtonDto 查询公共按钮表dto
         * @return 公共按钮表列表
         */
        List<CommonButton> queryList(CommonButtonQueryDto queryCommonButtonDto);


        /**
         * 分页查询公共按钮表列表
         *
         * @param queryCommonButtonDto 查询公共按钮表dto
         * @return 公共按钮表列表
         */
        PageInfo<CommonButtonViewDto> queryCommonButtonPage(CommonButtonQueryDto queryCommonButtonDto);

        }
