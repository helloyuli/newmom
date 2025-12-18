package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.hanger.ChangeType;
import com.cnatii.mom.common.enums.hanger.OperationType;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ModelProcessSortDeleteLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowShowViewDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowToAddDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.hanger.annotation.FlowLog;
import com.cnatii.mom.hanger.biz.ProcessFlowBiz;
import com.cnatii.mom.hanger.entity.ProcessFlow;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.ProcessFlowMapper;
import com.cnatii.mom.hanger.service.ProcessFlowService;
import com.cnatii.mom.hanger.vo.input.ModelProcessSortDeleteLinePostVo;
import com.cnatii.mom.hanger.vo.input.ProcessFlowPostVo;
import com.cnatii.mom.hanger.vo.input.ProcessFlowPutVo;
import com.cnatii.mom.hanger.vo.input.ProcessFlowToPostVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowResultVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowShowGetVo;
import com.cnatii.mom.hanger.vo.query.ProcessFlowQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式信息-款式工序流 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/processFlow")
@Tag(name = "款式信息-款式工序流")
public class ProcessFlowController {

    private final ProcessFlowBiz biz;

    private final ProcessFlowService service;

    @Autowired(required = false)
    public ProcessFlowController(ProcessFlowBiz biz, ProcessFlowService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成款式信息-款式工序流
     *
     * @param postProcessFlowVo 生成款式信息-款式工序流vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式信息-款式工序流")
    public RestResult<String> add(@RequestBody @Valid ProcessFlowPostVo postProcessFlowVo) {
        log.info("ProcessFlowController#add,请求参数信息为postProcessFlowVo:{}", JsonUtils.toJsonString(postProcessFlowVo));

        // 1、新增处理
        ProcessFlowAddDto addDto = ProcessFlowMapper.INSTANCE.postVo2Dto(postProcessFlowVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式信息-款式工序流
     *
     * @param putProcessFlowVo 更新款式信息-款式工序流vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式信息-款式工序流")
    public RestResult<String> update(@RequestBody @Valid ProcessFlowPutVo putProcessFlowVo) {
        log.info("ProcessFlowController#update,请求参数信息为putProcessFlowVo:{}", JsonUtils.toJsonString(putProcessFlowVo));

        // 1、更新处理
        ProcessFlowModifyDto modifyDto = ProcessFlowMapper.INSTANCE.putVo2Dto(putProcessFlowVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式信息-款式工序流
     *
     * @param id 款式信息-款式工序流Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式信息-款式工序流")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ProcessFlowController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式信息-款式工序流列表
     *
     * @param queryProcessFlowVo 查询款式信息-款式工序流vo
     * @return 款式信息-款式工序流列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式信息-款式工序流列表")
    public RestResult<List<ProcessFlowGetVo>> queryPage(@RequestBody @Valid ProcessFlowQueryVo queryProcessFlowVo) {
        log.info("ProcessFlowController#queryPage,请求参数信息为queryProcessFlowVo:{}", JsonUtils.toJsonString(queryProcessFlowVo));

        //1、信息转换处理
        ProcessFlowQueryDto queryProcessFlowDto = ProcessFlowMapper.INSTANCE.queryVo2Dto(queryProcessFlowVo);
        queryProcessFlowDto.setSortColumn("+sortNum");
        //2、查询处理
        PageInfo<ProcessFlowViewDto> pageInfo = service.queryPage(queryProcessFlowDto);

        List<ProcessFlowGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcessFlowMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式信息-款式工序流列表（不分页）
     *
     * @param queryProcessFlowVo 查询款式信息-款式工序流vo
     * @return 款式信息-款式工序流列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式信息-款式工序流列表")
    public RestResult<List<ProcessFlowGetVo>> queryList(@RequestBody @Valid ProcessFlowQueryVo queryProcessFlowVo) {
        log.info("ProcessFlowController#queryList,请求参数信息为queryProcessFlowVo:{}", JsonUtils.toJsonString(queryProcessFlowVo));

        //1、信息转换处理
        ProcessFlowQueryDto queryProcessFlowDto = ProcessFlowMapper.INSTANCE.queryVo2Dto(queryProcessFlowVo);
        queryProcessFlowDto.setSortColumn("+sortNum");

        //2、查询处理
        List<ProcessFlowViewDto> processFlowViewDtoList = service.queryList(queryProcessFlowDto);

        if (CollUtil.isEmpty(processFlowViewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessFlowGetVo> getVoList = ProcessFlowMapper.INSTANCE.viewDtoList2Vo(processFlowViewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式信息-款式工序流详情
     *
     * @param id 款式信息-款式工序流ID
     * @return 款式信息-款式工序流信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式信息-款式工序流ID查询款式信息-款式工序流详情")
    public RestResult<ProcessFlowGetVo> queryById(@PathVariable String id) {
        log.info("ProcessFlowController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ProcessFlow viewProcessFlowDto = biz.queryById(id);
        if (viewProcessFlowDto == null) {
            return RestResult.success(null);
        }

        ProcessFlowGetVo getProcessFlowVo = ProcessFlowMapper.INSTANCE.entity2Vo(viewProcessFlowDto);
        return RestResult.success(getProcessFlowVo);
    }


    /**
     * 拷贝其他款式货号下的工序顺序
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/copyOtherModelProcessLib")
    @Operation(summary = "拷贝其他款式货号下的工序顺序")
    public RestResult<String> copyOtherModelProcessLib(@RequestBody ProcessFlowPutVo putVo) {
        log.info("ModelProcessLibController#queryById,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));
        ProcessFlowModifyDto modifyDto = ProcessFlowMapper.INSTANCE.putVo2Dto(putVo);
        Boolean copyFlag = service.copyOtherModelProcessLib(modifyDto);
        return copyFlag ? RestResult.success("复制成功") : RestResult.fail("复制失败");
    }


    /**
     * 加载款式工序流
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/queryProcessLibFlow")
    @Operation(summary = "加载款式工序流")
    public RestResult<List<ProcessFlowShowGetVo>> queryProcessLibFlow(@RequestBody ProcessFlowQueryVo queryVo) {
        log.info("ModelProcessLibController#queryProcessLibFlow,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));
        ProcessFlowQueryDto modelProcessLibQueryDto = ProcessFlowMapper.INSTANCE.queryVo2Dto(queryVo);

        List<ProcessFlowShowViewDto> showViewDtoList = service.queryProcessLibFlow(modelProcessLibQueryDto);
        if (CollUtil.isEmpty(showViewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessFlowShowGetVo> getVoList = ProcessFlowMapper.INSTANCE.showView2ShowVo(showViewDtoList);

        return RestResult.success(getVoList);
    }


    /**
     * 款式工序流连线方法
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/lineTo")
    @Operation(summary = "款式工序流连线")
    @FlowLog(changetype = ChangeType.USER_UPDATE, operationType = OperationType.LINE)
    public RestResult<ProcessFlowResultVo> lineTo(@RequestBody ProcessFlowToPostVo postVo) {
        log.info("ModelProcessLibController#lineTo,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        ProcessFlowToAddDto addDto = ProcessFlowMapper.INSTANCE.lineToVo2Dto(postVo);

        List<ProcessFlowShowViewDto> showViewDtoList = service.lineTo(addDto);
        if (CollUtil.isEmpty(showViewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessFlowShowGetVo> getVoList = ProcessFlowMapper.INSTANCE.showView2ShowVo(showViewDtoList);
        ProcessFlowResultVo resultVo = ProcessFlowResultVo.builder().processFlowShowGetVoList(getVoList).build();
        return RestResult.success(resultVo);
    }


    /**
     * 款式工序流删除连线方法
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link List}<{@link ProcessFlowShowGetVo}>>
     */
    @PostMapping("/deleteLine")
    @Operation(summary = "款式工序流删除连线")
    @FlowLog(changetype = ChangeType.USER_UPDATE, operationType = OperationType.DELETE_LINE)
    public RestResult<ProcessFlowResultVo> deleteLine(@RequestBody ModelProcessSortDeleteLinePostVo postVo) {
        log.info("ModelProcessLibController#deleteLine,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        ModelProcessSortDeleteLineViewDto deleteDto = ProcessFlowMapper.INSTANCE.deleteVo2Dto(postVo);

        List<ProcessFlowShowViewDto> showViewDtoList = service.deleteLine(deleteDto);
        if (CollUtil.isEmpty(showViewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessFlowShowGetVo> getVoList = ProcessFlowMapper.INSTANCE.showView2ShowVo(showViewDtoList);
        ProcessFlowResultVo resultVo = ProcessFlowResultVo.builder().processFlowShowGetVoList(getVoList).build();
        return RestResult.success(resultVo);
    }

    /**
     * 修改节点并计算
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link List}<{@link ProcessFlowShowGetVo}>>
     */
    @PostMapping("/changePoint")
    @Operation(summary = "修改款式工序流节点")
    @FlowLog(changetype = ChangeType.USER_UPDATE, operationType = OperationType.CHANGE)
    public RestResult<ProcessFlowResultVo> changePoint(@RequestBody ProcessFlowToPostVo postVo) {
        log.info("ModelProcessLibController#changePoint,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        ProcessFlowToAddDto addDto = ProcessFlowMapper.INSTANCE.lineToVo2Dto(postVo);

        List<ProcessFlowShowViewDto> processFlowShowViewDtoList = service.modifyPoint(addDto);
        if (CollUtil.isEmpty(processFlowShowViewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessFlowShowGetVo> getVoList = ProcessFlowMapper.INSTANCE.showView2ShowVo(processFlowShowViewDtoList);
        ProcessFlowResultVo resultVo = ProcessFlowResultVo.builder().processFlowShowGetVoList(getVoList).build();
        return RestResult.success(resultVo);
    }


    /**
     * 款式工序流保存接口
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/allSave")
    @Operation(summary = "款式工序流保存接口")
    public RestResult<String> allSave(@RequestBody ProcessFlowToPostVo postVo) {
        log.info("ModelProcessLibController#allSave,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        ProcessFlowToAddDto addDto = ProcessFlowMapper.INSTANCE.lineToVo2Dto(postVo);

        Boolean saveFlag = service.allSave(addDto);

        return saveFlag ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 款式工序流导出
     *
     * @param requestVo 请求vo
     * @param response  回答
     */
    @PostMapping("/exportFlow")
    @Operation(summary = "款式工序流导出")
    public void exportFlow(@RequestBody @Valid ProcessFlowQueryVo requestVo, HttpServletResponse response){
        log.info("ModelProcessLibController#exportFlow,请求参数信息为postVo:{}", JSONUtil.toJsonStr(requestVo));
        ProcessFlowQueryDto queryDto = ProcessFlowMapper.INSTANCE.queryVo2Dto(requestVo);
        service.exportExcel(queryDto, response);
    }


    /**
     * @Description: 款式工序流导入（仅更新顺序号）
     * @Author: sxm
     * @Date: 2024/4/2 11:08
     */
    @PostMapping("/importExcel")
    @Operation(summary = "款式工序流导入（仅更新顺序号）")
    public RestResult<String> importExcel(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId, @RequestParam("articleNo") String articleNo) {
        Boolean bool = service.importExcel(file, modelId, articleNo);
        return bool ? RestResult.success("更新工序流顺序号成功") : RestResult.fail("更新工序流顺序号失败");
    }

}
