package com.cnatii.mom.crop.remote;

import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.crop.biz.SupermarketBiz;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.mapper.SupermarketMapper;
import com.cnatii.mom.crop.service.SupermarketService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/remote/supermarket")
public class SupermarketRemote {

    @Resource
    private SupermarketBiz supermarketBiz;
    @Resource
    private SupermarketService service;


    /**
     * 裁片超市列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link CropSupermarketViewDto}>
     */
    @PostMapping("/queryList")
    List<CropSupermarketViewDto> queryList(@RequestBody CropSupermarketQueryDto queryDto){
        List<Supermarket> supermarkets = supermarketBiz.queryList(queryDto);
        return SupermarketMapper.INSTANCE.entityList2ViewDtoList(supermarkets);
    }


    /**
     * 裁片批量自动入库
     * @param cropSupermarketAddDtos
     * @return
     */
    @PostMapping("/batchAddStore")
    Boolean batchAddStore(@RequestBody List<CropSupermarketAddDto> cropSupermarketAddDtos){
        return service.batchAddStore(cropSupermarketAddDtos);
    }

    @PostMapping("/deleteByModel")
    Boolean deleteByModel(@RequestBody CropSupermarketQueryDto cropSupermarketQueryDto){
        return service.deleteByModel(cropSupermarketQueryDto);
    }


    /**
     *  裁片批量出库
     *
     * @param modifyDtoList 修改参数
     */
    @PostMapping("/batchOutStock")
    void batchOutStock(@RequestBody List<CropSupermarketModifyDto> modifyDtoList){
        service.batchOutStock(modifyDtoList);
    }

    /**
     * 校验裁片是否入库
     */
    @PostMapping("/checkWarehouse")
    String checkWarehouse(@RequestBody List<CropSupermarketViewDto> viewDtoList){
        return service.checkWarehouse(viewDtoList);
    }
}
