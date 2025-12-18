package com.cnatii.mom.pdm.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingLoanAddDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLoanQueryDto;
import com.cnatii.mom.pdm.mapper.SampleClothingLoanMapper;
import com.cnatii.mom.pdm.service.SampleClothingLoanService;
import com.cnatii.mom.pdm.vo.input.SampleClothingLoanPostVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLoanGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLoanQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 样衣借出表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/sample-clothing-loan")
@Tag(name = "样衣借出表")
public class OutSampleClothingLoanController {

    private final SampleClothingLoanService service;

    @Autowired(required = false)
    public OutSampleClothingLoanController(SampleClothingLoanService service) {
        this.service = service;
    }





    /**
     * 分页查询样衣库位表列表
     *
     * @param querySampleClothingLoanVo 查询样衣库位表vo
     * @return 样衣库位表列表
     */
    @PostMapping("/mySampleClothingPage")
    @Operation(summary = "我的样衣列表")
    public RestResult<List<SampleClothingLoanGetVo>> mySampleClothingPage(@RequestBody @Valid SampleClothingLoanQueryVo querySampleClothingLoanVo) {


        return service.mySampleClothingPage(querySampleClothingLoanVo);


    }


    /**
     * 生成样衣库位表
     *
     * @param postSampleClothingLoanVo 生成样衣库位表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "我要借出新增数据")
    public RestResult<String> add(@RequestBody @Valid SampleClothingLoanPostVo postSampleClothingLoanVo) {

        // 1、新增处理
        SampleClothingLoanAddDto addDto = SampleClothingLoanMapper.INSTANCE.postVo2Dto(postSampleClothingLoanVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("借出成功") : RestResult.fail("借出失败");
    }

    @PostMapping("/scanSubmit")
    @Operation(summary = "扫描提交转借")
    public RestResult<String> scanSubmit(@RequestBody String param) {

        Boolean addFlg = service.scanSubmit(param);

        return addFlg ? RestResult.success("借出成功") : RestResult.fail("借出失败");
    }


    @GetMapping("/queryById/{id}")
    @Operation(summary = "查询样衣借出详情")
    public RestResult<SampleClothingLoanGetVo> queryById(@PathVariable String id) {

        return RestResult.success(service.queryById(id));
    }

    /**
     * 借出样衣数
     *
     * @param queryVo 借出样衣数
     * @return 新增结果
     */
    @PostMapping("/queryBorrowedSampleQuantity")
    @Operation(summary = "借出样衣数")
    public RestResult<SampleClothingLoanGetVo> queryBorrowedSampleQuantity(@RequestBody @Valid SampleClothingLoanQueryVo queryVo) {
        SampleClothingLoanQueryDto queryDto = SampleClothingLoanMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryBorrowedSampleQuantity(queryDto));
    }

}
