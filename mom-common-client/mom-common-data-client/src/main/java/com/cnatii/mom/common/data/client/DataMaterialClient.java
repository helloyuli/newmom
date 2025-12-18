package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataMaterialClientFallback;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.add.DataSyncEScmMaterialDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 物料档案 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/material", contextId = "DataMaterialClient", fallback = DataMaterialClientFallback.class)
public interface DataMaterialClient {
    /**
     * 同步物料数据
     */
    @PostMapping("/addOrUpdate")
    void addOrUpdate(@RequestBody List<DataMaterialAddDto> list);

    /**
     * 同步escm物料数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncEscm")
    Boolean syncEscm(DataSyncEScmMaterialDto param);

    /**
     * 根据id查询物料信息
     *
     * @param id 物料档案id
     * @return 物料详情
     */
    @GetMapping(value = "/queryById")
    DataMaterialViewDto queryById(@RequestParam("id") String id);

    /**
     * 根据code查询物料信息
     *
     * @param codes 物料档案codes
     * @return 物料详情
     */
    @PostMapping(value = "/queryByCodes")
    List<DataMaterialViewDto> queryByCode(@RequestBody List<String> codes);


    /**
     * 通过主键列表获得
     *
     * @param ids ids
     * @return {@link List}<{@link DataMaterialViewDto}>
     */
    @PostMapping("/queryMapByIds")
    Map<String, DataMaterialViewDto> queryMapByIds(@RequestBody List<String> ids);

    /**
     * 根据条件查询列表
     *
     * @param queryDto 查询dto
     * @return 返回列表
     */
    @PostMapping("/queryList")
    List<DataMaterialViewDto> queryList(@RequestBody DataMaterialQueryDto queryDto);

    @PostMapping("/update")
    Boolean update(@RequestBody DataMaterialModifyDto modifyDto);
}
