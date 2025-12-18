package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.add.DataSapSyncDto;
import com.cnatii.mom.common.data.dto.add.DataSyncEScmMaterialDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.data.biz.MaterialBiz;
import com.cnatii.mom.data.biz.MaterialClassifyBiz;
import com.cnatii.mom.data.entity.Material;
import com.cnatii.mom.data.entity.MaterialClassify;
import com.cnatii.mom.data.mapper.MaterialMapper;
import com.cnatii.mom.data.service.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 物料档案 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/material")
public class MaterialRemote {

    private final MaterialBiz materialBiz;
    private final MaterialClassifyBiz materialClassifyBiz;
    private final MaterialService service;

    @Autowired
    public MaterialRemote(MaterialBiz materialBiz, MaterialClassifyBiz materialClassifyBiz, MaterialService service) {
        this.materialBiz = materialBiz;
        this.materialClassifyBiz = materialClassifyBiz;
        this.service = service;
    }

    /**
     * 同步物料数据
     *
     * @return 新增结果
     */
    @PostMapping("/syncEscm")
    public Boolean syncEscm(@RequestBody DataSyncEScmMaterialDto param) {
        return service.syncEscm(param);
    }

    /**
     * 同步物料数据
     *
     * @return 新增结果
     */
    @PostMapping("/addOrUpdate")
    public void addOrUpdate(@RequestBody List<DataMaterialAddDto> list) {
        service.addOrUpdate(list);
    }

    /**
     * 根据主键查询物料档案    实现方法
     *
     * @param id id
     * @return {@link DataMaterialViewDto}
     */
    @GetMapping(value = "/queryById")
    public DataMaterialViewDto queryById(@RequestParam("id") String id) {

        Material material = materialBiz.queryById(id);
        if (material == null) {
            return null;
        }


        return MaterialMapper.INSTANCE.entity2ViewDto(material);
    }


    /**
     * 根据code查询物料档案    实现方法
     *
     * @param codes
     * @return {@link DataMaterialViewDto}
     */
    @PostMapping(value = "/queryByCodes")
    List<DataMaterialViewDto> queryByCode(@RequestBody List<String> codes) {


        if (codes.isEmpty()) {
            return null;
        }


        List<Material> materialList = materialBiz.queryList(DataMaterialQueryDto.builder().codeList(codes).build());
        if (CollUtil.isEmpty(materialList)) {
            return null;
        }


        return MaterialMapper.INSTANCE.entityList2ViewDtoList(materialList);
    }


    /**
     * 通过主键列表获得
     *
     * @param ids ids
     * @return {@link List}<{@link DataMaterialViewDto}>
     */
    @PostMapping("/queryMapByIds")
    Map<String, DataMaterialViewDto> queryMapByIds(@RequestBody List<String> ids) {
        if (CollUtil.isEmpty(ids)){
            return new HashMap<>();
        }
        List<Material> materials = materialBiz.queryList(DataMaterialQueryDto.builder().idList(ids).build());

        Map<String, DataMaterialViewDto> returnMap = null;
        if (CollUtil.isNotEmpty(materials)) {
            List<DataMaterialViewDto> dataMaterialViewDtoList = MaterialMapper.INSTANCE.entityList2ViewDtoList(materials);

            returnMap = dataMaterialViewDtoList.stream().collect(Collectors.toMap(DataMaterialViewDto::getId, Function.identity()));
        }
        return returnMap;
    }

    @PostMapping("/queryList")
    public List<DataMaterialViewDto> queryList(@RequestBody DataMaterialQueryDto queryDto) {
        List<Material> materials = materialBiz.queryList(queryDto);
        if (CollUtil.isEmpty(materials)) {
            return null;
        }

        return MaterialMapper.INSTANCE.entityList2ViewDtoList(materials);
    }


    /**
     * 同步物料数据
     *
     * @return 新增结果
     */
    @PostMapping("/update")
    public Boolean update(@RequestBody DataMaterialModifyDto modifyDto) {
        return materialBiz.update(modifyDto);
    }

}
