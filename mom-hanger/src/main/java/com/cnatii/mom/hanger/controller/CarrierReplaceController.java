package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.CarrierReplaceAddDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierReplaceQueryDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCarrierQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierReplaceViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCarrierViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.hanger.mapper.CarrierMapper;
import com.cnatii.mom.hanger.mapper.CarrierReplaceMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.CarrierReplaceService;
import com.cnatii.mom.hanger.vo.input.CarrierReplacePostVo;
import com.cnatii.mom.hanger.vo.input.StationPostVo;
import com.cnatii.mom.hanger.vo.output.CarrierGetVo;
import com.cnatii.mom.hanger.vo.output.CarrierReplaceGetVo;
import com.cnatii.mom.hanger.vo.query.CarrierQueryVo;
import com.cnatii.mom.hanger.vo.query.CarrierReplaceQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 吊挂衣架更换流水表 前端控制器
 * </p>
 *
 * @author zhangyu
 * @since 2024-04-20
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/carrier-replace")
@Tag(name = "吊挂衣架更换流水表")
public class CarrierReplaceController {

    private final CarrierReplaceService service;

    @Autowired(required = false)
    public CarrierReplaceController(CarrierReplaceService service) {
        this.service = service;
    }

    /**
     * 分页查询吊挂衣架信息列表
     *
     * @param queryCarrierReplaceVo 查询吊挂衣架信息vo
     * @return 吊挂衣架信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂衣架信息列表")
    public RestResult<List<CarrierReplaceGetVo>> queryPage(@RequestBody @Valid CarrierReplaceQueryVo queryCarrierReplaceVo) {
        //1、信息转换处理
        CarrierReplaceQueryDto queryCarrierReplaceDto = CarrierReplaceMapper.INSTANCE.queryVo2Dto(queryCarrierReplaceVo);
        //2、校验租户
        //3、查询处理
        PageInfo<CarrierReplaceViewDto> pageInfo = service.queryPage(queryCarrierReplaceDto);

        List<CarrierReplaceGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CarrierReplaceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/batchChange")
    @Operation(summary = "衣架替换更新相关表")
    public RestResult<String> batchChange(@RequestBody @Valid CarrierReplacePostVo carrierReplaceVo) {
        log.info("CarrierReplaceController#batchChange,postVo:{}", JsonUtils.toJsonString(carrierReplaceVo));
        CarrierReplaceAddDto addCarrierReplaceDto=CarrierReplaceMapper.INSTANCE.postVo2Dto(carrierReplaceVo);
        addCarrierReplaceDto.setOldCarrierCode(carrierReplaceVo.getCode());
        Boolean addFlg = service.replaceCarrier(addCarrierReplaceDto);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

}
