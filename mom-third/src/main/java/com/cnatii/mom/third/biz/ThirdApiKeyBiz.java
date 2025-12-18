package com.cnatii.mom.third.biz;

import com.cnatii.mom.third.entity.ThirdApiKey;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.third.dto.add.ThirdApiKeyAddDto;
import com.cnatii.mom.common.third.dto.modify.ThirdApiKeyModifyDto;
import com.cnatii.mom.common.third.dto.query.ThirdApiKeyQueryDto;
import com.cnatii.mom.common.third.dto.view.ThirdApiKeyViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 三方API密钥表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
public interface ThirdApiKeyBiz extends IService<ThirdApiKey> {

        /**
         * 新增三方API密钥表信息
         *
         * @param addThirdApiKeyDto 新增三方API密钥表信息
         * @return 新增三方API密钥表信息
         */
        Boolean add(ThirdApiKeyAddDto addThirdApiKeyDto);


        /**
         * 批量新增三方API密钥表信息
         *
         * @param addThirdApiKeyDtoList 批量新增三方API密钥表信息
         * @return 批量新增三方API密钥表信息
         */
        Boolean batchAdd(List<ThirdApiKeyAddDto> addThirdApiKeyDtoList);


        /**
         * 更新三方API密钥表信息
         *
         * @param modifyThirdApiKeyDto 更新三方API密钥表信息
         * @return 更新三方API密钥表信息
         */
        Boolean update(ThirdApiKeyModifyDto modifyThirdApiKeyDto);


        /**
         * 删除三方API密钥表信息
         *
         * @param id 三方API密钥表Id
         * @return 删除三方API密钥表信息
         */
        Boolean delete(String id);


        /**
         * 根据三方API密钥表ID查询三方API密钥表信息
         *
         * @param id 三方API密钥表ID
         * @return 根据三方API密钥表ID查询三方API密钥表信息
         */
    ThirdApiKey queryById(String id);


        /**
         * 根据条件查询三方API密钥表 信息
         *
         * @param queryThirdApiKeyDto 查询三方API密钥表dto
         * @return 三方API密钥表 信息
         */
    ThirdApiKey queryByModel(ThirdApiKeyQueryDto queryThirdApiKeyDto);


        /**
         * 查询三方API密钥表列表（不分页）
         *
         * @param queryThirdApiKeyDto 查询三方API密钥表dto
         * @return 三方API密钥表列表
         */
        List<ThirdApiKey> queryList(ThirdApiKeyQueryDto queryThirdApiKeyDto);


        /**
         * 分页查询三方API密钥表列表
         *
         * @param queryThirdApiKeyDto 查询三方API密钥表dto
         * @return 三方API密钥表列表
         */
        PageInfo<ThirdApiKeyViewDto> queryThirdApiKeyPage(ThirdApiKeyQueryDto queryThirdApiKeyDto);

        }
