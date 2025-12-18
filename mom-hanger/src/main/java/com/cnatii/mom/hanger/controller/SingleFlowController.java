package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.hanger.dto.add.HangerSingleFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerSingleFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import com.cnatii.mom.hanger.biz.SingleFlowBiz;
import com.cnatii.mom.hanger.entity.SingleFlow;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.SingleFlowMapper;
import com.cnatii.mom.hanger.service.SingleFlowService;
import com.cnatii.mom.hanger.vo.input.SingleFlowPostVo;
import com.cnatii.mom.hanger.vo.input.SingleFlowPutVo;
import com.cnatii.mom.hanger.vo.output.SingleFlowGetVo;
import com.cnatii.mom.hanger.vo.query.SingleFlowQueryVo;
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
 * 裁片上架单件流表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/single-flow")
@Tag(name = "裁片上架单件流表")
public class SingleFlowController {

    private final SingleFlowBiz biz;

    @Autowired(required = false)
    public SingleFlowController(SingleFlowBiz biz, SingleFlowService service) {
        this.biz = biz;
    }


    /**
     * 生成裁片上架单件流表
     *
     * @param postSingleFlowVo 生成裁片上架单件流表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁片上架单件流表")
    public RestResult<String> add(@RequestBody @Valid SingleFlowPostVo postSingleFlowVo) {
        log.info("SingleFlowController#add,请求参数信息为postSingleFlowVo:{}", JsonUtils.toJsonString(postSingleFlowVo));

        // 1、新增处理
        HangerSingleFlowAddDto addDto = SingleFlowMapper.INSTANCE.postVo2Dto(postSingleFlowVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁片上架单件流表
     *
     * @param putSingleFlowVo 更新裁片上架单件流表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁片上架单件流表")
    public RestResult<String> update(@RequestBody @Valid SingleFlowPutVo putSingleFlowVo) {
        log.info("SingleFlowController#update,请求参数信息为putSingleFlowVo:{}", JsonUtils.toJsonString(putSingleFlowVo));

        // 1、更新处理
        HangerSingleFlowModifyDto modifyDto = SingleFlowMapper.INSTANCE.putVo2Dto(putSingleFlowVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁片上架单件流表
     *
     * @param id 裁片上架单件流表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁片上架单件流表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("SingleFlowController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁片上架单件流表列表
     *
     * @param querySingleFlowVo 查询裁片上架单件流表vo
     * @return 裁片上架单件流表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片上架单件流表列表")
    public RestResult<List<SingleFlowGetVo>> queryPage(@RequestBody @Valid SingleFlowQueryVo querySingleFlowVo) {
        log.info("SingleFlowController#queryPage,请求参数信息为querySingleFlowVo:{}", JsonUtils.toJsonString(querySingleFlowVo));

        //1、信息转换处理
        HangerSingleFlowQueryDto querySingleFlowDto = SingleFlowMapper.INSTANCE.queryVo2Dto(querySingleFlowVo);

        //2、查询处理
        PageInfo<HangerSingleFlowViewDto> pageInfo = biz.querySingleFlowPage(querySingleFlowDto);

        List<SingleFlowGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SingleFlowMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁片上架单件流表列表（不分页）
     *
     * @param querySingleFlowVo 查询裁片上架单件流表vo
     * @return 裁片上架单件流表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片上架单件流表列表")
    public RestResult<List<SingleFlowGetVo>> queryList(@RequestBody @Valid SingleFlowQueryVo querySingleFlowVo) {
        log.info("SingleFlowController#queryList,请求参数信息为querySingleFlowVo:{}", JsonUtils.toJsonString(querySingleFlowVo));

        //1、信息转换处理
        HangerSingleFlowQueryDto querySingleFlowDto = SingleFlowMapper.INSTANCE.queryVo2Dto(querySingleFlowVo);

        //2、查询处理
        List<SingleFlow> viewDtoList = biz.queryList(querySingleFlowDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SingleFlowGetVo> getVoList = SingleFlowMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁片上架单件流表详情
     *
     * @param id 裁片上架单件流表ID
     * @return 裁片上架单件流表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片上架单件流表ID查询裁片上架单件流表详情")
    public RestResult<SingleFlowGetVo> queryById(@PathVariable String id) {
        log.info("SingleFlowController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        SingleFlow viewSingleFlowDto = biz.queryById(id);
        if (viewSingleFlowDto == null) {
            return RestResult.success(null);
        }

        SingleFlowGetVo getSingleFlowVo = SingleFlowMapper.INSTANCE.entity2Vo(viewSingleFlowDto);
        return RestResult.success(getSingleFlowVo);
    }
}
