package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.data.mapper.BusinessPieceMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.BusinessPieceService;
import com.cnatii.mom.data.vo.input.BusinessPiecePostVo;
import com.cnatii.mom.data.vo.input.BusinessPiecePutVo;
import com.cnatii.mom.data.vo.output.BusinessPieceGetVo;
import com.cnatii.mom.data.vo.output.CommonSelectVo;
import com.cnatii.mom.data.vo.query.BusinessPieceQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 业务板块库 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/businessPiece")
@Tag(name = "业务板块库")
public class BusinessPieceController {


    private final BusinessPieceService service;

    @Autowired(required = false)
    public BusinessPieceController(BusinessPieceService service) {
        this.service = service;
    }


    /**
     * 生成业务板块库
     *
     * @param postBusinessPieceVo 生成业务板块库vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增业务板块库")
    public RestResult<String> add(@RequestBody @Valid BusinessPiecePostVo postBusinessPieceVo) {
        log.info("BusinessPieceController#add,请求参数信息为postBusinessPieceVo:{}", JsonUtils.toJsonString(postBusinessPieceVo));

        // 1、新增处理
        DataBusinessPieceAddDto addDto = BusinessPieceMapper.INSTANCE.postVo2Dto(postBusinessPieceVo);
        addDto.setSource(Source.INSERT.getCode());

        Boolean addFlg = service.insertBusinessPiece(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新业务板块库
     *
     * @param putBusinessPieceVo 更新业务板块库vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新业务板块库")
    public RestResult<String> update(@RequestBody @Valid BusinessPiecePutVo putBusinessPieceVo) {
        log.info("BusinessPieceController#update,请求参数信息为putBusinessPieceVo:{}", JsonUtils.toJsonString(putBusinessPieceVo));

        // 1、更新处理
        DataBusinessPieceModifyDto modifyDto = BusinessPieceMapper.INSTANCE.putVo2Dto(putBusinessPieceVo);


        Boolean updateFlg = service.updateBusinessPiece(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除业务板块库
     *
     * @param id 业务板块库Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除业务板块库")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("BusinessPieceController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.deleteBusinessPiece(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询业务板块库列表
     *
     * @param queryBusinessPieceVo 查询业务板块库vo
     * @return 业务板块库列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询业务板块库列表")
    public RestResult<List<BusinessPieceGetVo>> queryPage(@RequestBody @Valid BusinessPieceQueryVo queryBusinessPieceVo) {
        log.info("BusinessPieceController#queryPage,请求参数信息为queryBusinessPieceVo:{}", JsonUtils.toJsonString(queryBusinessPieceVo));

        //1、信息转换处理
        DataBusinessPieceQueryDto queryBusinessPieceDto = BusinessPieceMapper.INSTANCE.queryVo2Dto(queryBusinessPieceVo);
        queryBusinessPieceDto.setSortColumn("+sort");
        //2、校验租户

        //3、查询处理
        PageInfo<DataBusinessPieceViewDto> pageInfo = service.queryPage(queryBusinessPieceDto);

        List<BusinessPieceGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BusinessPieceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询业务板块库列表（不分页）
     *
     * @param queryBusinessPieceVo 查询业务板块库vo
     * @return 业务板块库列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询业务板块库列表")
    public RestResult<List<BusinessPieceGetVo>> queryList(@RequestBody @Valid BusinessPieceQueryVo queryBusinessPieceVo) {
        log.info("BusinessPieceController#queryList,请求参数信息为queryBusinessPieceVo:{}", JsonUtils.toJsonString(queryBusinessPieceVo));

        //1、信息转换处理
        DataBusinessPieceQueryDto queryBusinessPieceDto = BusinessPieceMapper.INSTANCE.queryVo2Dto(queryBusinessPieceVo);
        queryBusinessPieceDto.setSortColumn("+sort");
        //2、校验租户

        //3、查询处理
        List<DataBusinessPieceViewDto> viewDtoList = service.queryList(queryBusinessPieceDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<BusinessPieceGetVo> getVoList = BusinessPieceMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询业务板块库详情
     *
     * @param id 业务板块库ID
     * @return 业务板块库信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据业务板块库ID查询业务板块库详情")
    public RestResult<BusinessPieceGetVo> queryById(@PathVariable String id) {
        log.info("BusinessPieceController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataBusinessPieceViewDto viewDto = service.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        BusinessPieceGetVo getBusinessPieceVo = BusinessPieceMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getBusinessPieceVo);
    }


    /**
     * 业务板块下拉接口
     *
     * @return {@link RestResult}<{@link CommonSelectVo}>
     */
    @PostMapping("/commonSelect/queryList")
    @Operation(summary = "业务板块下拉接口")
    public RestResult<List<CommonSelectVo>> querySelectList(@RequestBody @Valid BusinessPieceQueryVo queryBusinessPieceVo) {
        DataBusinessPieceQueryDto dataBusinessPieceQueryDto = BusinessPieceMapper.INSTANCE.queryVo2Dto(queryBusinessPieceVo);
        dataBusinessPieceQueryDto.setSortColumn("+sort");
        List<DataBusinessPieceViewDto> pieceViewDtoList = service.queryList(dataBusinessPieceQueryDto);
        List<CommonSelectVo> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(pieceViewDtoList)) {
            for (DataBusinessPieceViewDto viewDto : pieceViewDtoList) {
                CommonSelectVo tmpVo = new CommonSelectVo();
                tmpVo.setCode(viewDto.getId());
                tmpVo.setName(viewDto.getName());
                returnList.add(tmpVo);
            }
        }
        return RestResult.success(returnList);
    }

}
