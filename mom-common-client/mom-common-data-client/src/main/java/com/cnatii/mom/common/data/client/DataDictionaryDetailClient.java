package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataDictionaryDetailClientFallback;
import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 数据字典详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/dictionaryDetail", contextId = "DataDictionaryDetailClient", fallback = DataDictionaryDetailClientFallback.class)
public interface DataDictionaryDetailClient {


    /**
     * 通过字典MAP获取指定key对应的数据
     *
     * @param dictDetailList dict详细列表
     * @param selectCode     选择代码
     * @param paramName      param名称
     * @return {@link DataDictionaryDetailViewDto}
     */
    static DataDictionaryDetailViewDto useDictMapByNameGetData(List<DataDictionaryDetailViewDto> dictDetailList, String selectCode, String paramName) {
        return dictDetailList.stream().filter(i -> i.getDictionaryCode().equals(selectCode) && i.getDictName().equals(paramName))
                .findFirst().orElse(null);
    }

    /**
     * 根据条件查询字段详情
     *
     * @param queryDto 查询dto
     * @return 字段详情
     */
    @PostMapping(value = "queryByModel")
    DataDictionaryDetailViewDto queryByModel(@RequestBody DataDictionaryDetailQueryDto queryDto);

    /**
     * 添加字典详情
     *
     * @param addDto 查询dto
     * @return 字典详情数据
     */
    @PostMapping(value = "/add")
    DataDictionaryDetailViewDto add(@RequestBody DataDictionaryDetailAddDto addDto);

    /**
     * 根据条件查询字典列表
     *
     * @param queryDto 查询dto
     * @return 字典列表
     */
    @PostMapping(value = "queryList")
    List<DataDictionaryDetailViewDto> queryList(@RequestBody DataDictionaryDetailQueryDto queryDto);

    /**
     * 根据条件查询字典列表
     *
     * @param queryDto 查询dto
     * @return 字典列表
     */
    @PostMapping(value = "queryList")
    List<DataDictionaryDetailViewDto> queryList(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody DataDictionaryDetailQueryDto queryDto);

    /**
     * 根据条件查询字典列表
     *
     * @param queryDto 查询dto
     * @return 字典列表
     */
    @PostMapping("/queryDict")
    List<DataDictionaryViewDto> queryDict(@RequestBody DataDictionaryDetailQueryDto queryDto);
}
