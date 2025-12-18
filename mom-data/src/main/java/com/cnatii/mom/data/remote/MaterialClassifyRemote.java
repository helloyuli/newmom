package com.cnatii.mom.data.remote;

import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import com.cnatii.mom.data.biz.MaterialClassifyBiz;
import com.cnatii.mom.data.entity.MaterialClassify;
import com.cnatii.mom.data.mapper.MaterialClassifyMapper;
import com.cnatii.mom.data.service.MaterialClassifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 面辅料分类 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/materialClassify")
public class MaterialClassifyRemote {

    private final MaterialClassifyBiz materialClassifyBiz;
    private final MaterialClassifyService materialClassifyService;

    @Autowired
    public MaterialClassifyRemote(MaterialClassifyBiz materialClassifyBiz, MaterialClassifyService materialClassifyService) {
        this.materialClassifyBiz = materialClassifyBiz;
        this.materialClassifyService = materialClassifyService;
    }

    /**
     * 同步SAP数据
     */
    @PostMapping("/syncSap")
    public void syncSap() {
        materialClassifyService.syncSap();
    }

    /**
     * 通过主键查询面辅料分类    实现方法
     *
     * @param id id
     * @return {@link DataMaterialClassifyViewDto}
     */
    @GetMapping(value = "/queryById")
    public DataMaterialClassifyViewDto queryById(@RequestParam("id") String id) {
        MaterialClassify materialClassify = materialClassifyBiz.queryById(id);
        if (materialClassify == null) {
            return null;
        }
        DataMaterialClassifyViewDto dataMaterialClassifyViewDto = MaterialClassifyMapper.INSTANCE.entity2ViewDto(materialClassify);


        return dataMaterialClassifyViewDto;
    }


    @PostMapping(value = "/queryByModel")
    public DataMaterialClassifyViewDto queryByModel(@RequestBody DataMaterialClassifyQueryDto queryDto) {
        MaterialClassify materialClassify = materialClassifyBiz.queryByModel(queryDto);
        if (ObjectUtil.isEmpty(materialClassify)) {
            return null;
        }
        return MaterialClassifyMapper.INSTANCE.entity2ViewDto(materialClassify);
    }
}
