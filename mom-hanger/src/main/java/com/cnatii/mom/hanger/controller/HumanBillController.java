package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HumanBillModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HumanBillQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HumanBillViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.hanger.biz.HumanBillBiz;
import com.cnatii.mom.hanger.entity.HumanBill;
import com.cnatii.mom.hanger.mapper.HumanBillMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.service.HumanBillService;
import com.cnatii.mom.hanger.vo.input.HumanBillPostVo;
import com.cnatii.mom.hanger.vo.input.HumanBillPutVo;
import com.cnatii.mom.hanger.vo.output.HumanBillGetVo;
import com.cnatii.mom.hanger.vo.query.HumanBillQueryVo;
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
 * 手工打菲 前端控制器
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/human-bill")
@Tag(name = "手工打菲")
public class HumanBillController {

    private final HumanBillBiz biz;

    private final HumanBillService humanBillService;

    @Autowired(required = false)
    public HumanBillController(HumanBillBiz biz, HumanBillService humanBillService) {
        this.biz = biz;
        this.humanBillService = humanBillService;
    }


    /**
     * 生成手工打菲
     *
     * @param postHumanBillVo 生成手工打菲vo
     * @return 新增结果
     */
    @RepeatSubmit
    @PostMapping("/create")
    @Operation(summary = "新增手工打菲")
    public RestResult<String> add(@RequestBody @Valid HumanBillPostVo postHumanBillVo) {

        // 1、新增处理
        HumanBillAddDto addDto = HumanBillMapper.INSTANCE.postVo2Dto(postHumanBillVo);

        Boolean addFlg = humanBillService.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping("/updateLine")
    @Operation(summary = "编辑手工打菲产线信息")
    public RestResult<String> updateLine(@RequestBody @Valid HumanBillPutVo putHumanBillVo) {

        // 1、新增处理
        HumanBillModifyDto humanBillModifyDto =  HumanBillMapper.INSTANCE.putVo2Dto(putHumanBillVo);

        Boolean updateFlg = humanBillService.updateLine(humanBillModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 更新手工打菲
     *
     * @param putHumanBillVo 更新手工打菲vo
     * @return 更新结果
     */
    @RepeatSubmit
    @PutMapping("/update")
    @Operation(summary = "更新手工打菲")
    public RestResult<String> update(@RequestBody @Valid HumanBillPutVo putHumanBillVo) {

        // 1、更新处理
        HumanBillModifyDto modifyDto = HumanBillMapper.INSTANCE.putVo2Dto(putHumanBillVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除手工打菲
     *
     * @param id 手工打菲Id
     * @return 删除结果
     */
    @RepeatSubmit
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除手工打菲")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 手工校准菲票信息
     *
     * @param putHumanBillVo 手工打菲
     * @return 校准结果
     */
    @RepeatSubmit
    @PutMapping("/align")
    @Operation(summary = "手工校准菲票信息")
    public RestResult<String> alignBill(@RequestBody @Valid HumanBillPutVo putHumanBillVo) {
        Boolean deleteFlg = humanBillService.alignBill(putHumanBillVo.getId());

        return deleteFlg ? RestResult.success("校准成功") : RestResult.fail("校准失败");
    }

    /**
     * 生成单件流
     *
     * @param putHumanBillVo 手工打菲
     * @return 生成结果
     */
    @RepeatSubmit
    @PutMapping("/makeSingleFlow")
    @Operation(summary = "生成单件流")
    public RestResult<String> makeSingleFlow(@RequestBody @Valid HumanBillPutVo putHumanBillVo) {
        Boolean deleteFlg = humanBillService.makeSingleFlow(putHumanBillVo.getId());

        return deleteFlg ? RestResult.success("生成成功") : RestResult.fail("生成失败");
    }

    /**
     * 分页查询手工打菲列表
     *
     * @param queryHumanBillVo 查询手工打菲vo
     * @return 手工打菲列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询手工打菲列表")
    public RestResult<List<HumanBillGetVo>> queryPage(@RequestBody @Valid HumanBillQueryVo queryHumanBillVo) {

        //1、信息转换处理
        HumanBillQueryDto queryHumanBillDto = HumanBillMapper.INSTANCE.queryVo2Dto(queryHumanBillVo);

        //2、查询处理
        PageInfo<HumanBillViewDto> pageInfo = biz.queryHumanBillPage(queryHumanBillDto);

        List<HumanBillGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = HumanBillMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        // 3.处理前端返回结果
        if (CollUtil.isNotEmpty(getVoList)) {
            for (HumanBillGetVo humanBillGetVo : getVoList) {
                humanBillGetVo.setHumanBillId(ScanCodeType.FP.getCode() + humanBillGetVo.getId());
                humanBillGetVo.setAlignStatusName(humanBillGetVo.getAlignStatus() ? "已同步" : "未同步");
                humanBillGetVo.setMakeStatusName(humanBillGetVo.getMakeStatus() ? "已生成" : "未生成");

                // 处理按钮显隐
                if (!humanBillGetVo.getMakeStatus() && !humanBillGetVo.getAlignStatus()) {
                    humanBillGetVo.setBtnsStatus(0);
                } else if (humanBillGetVo.getMakeStatus() && !humanBillGetVo.getAlignStatus()) {
                    humanBillGetVo.setBtnsStatus(1);
                } else if (humanBillGetVo.getMakeStatus() && humanBillGetVo.getAlignStatus()) {
                    humanBillGetVo.setBtnsStatus(2);
                }
            }
        }

        // 4.返回结果
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询手工打菲列表（不分页）
     *
     * @param queryHumanBillVo 查询手工打菲vo
     * @return 手工打菲列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询手工打菲列表")
    public RestResult<List<HumanBillGetVo>> queryList(@RequestBody @Valid HumanBillQueryVo queryHumanBillVo) {

        //1、信息转换处理
        HumanBillQueryDto queryHumanBillDto = HumanBillMapper.INSTANCE.queryVo2Dto(queryHumanBillVo);

        //2、查询处理
        List<HumanBill> viewDtoList = biz.queryList(queryHumanBillDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        // 3.处理前端返回结果
        List<HumanBillGetVo> getVoList = HumanBillMapper.INSTANCE.entityList2VoList(viewDtoList);
        for (HumanBillGetVo humanBillGetVo : getVoList) {
            humanBillGetVo.setHumanBillId(humanBillGetVo.getId());
            humanBillGetVo.setAlignStatusName(humanBillGetVo.getAlignStatus() ? "已同步" : "未同步");
        }

        // 4.返回结果
        return RestResult.success(getVoList);
    }


    /**
     * 查询手工打菲详情
     *
     * @param id 手工打菲ID
     * @return 手工打菲信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据手工打菲ID查询手工打菲详情")
    public RestResult<HumanBillGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        HumanBill viewHumanBillDto = biz.queryById(id);
        if (viewHumanBillDto == null) {
            return RestResult.success(null);
        }

        HumanBillGetVo getHumanBillVo = HumanBillMapper.INSTANCE.entity2Vo(viewHumanBillDto);
        return RestResult.success(getHumanBillVo);
    }
}
