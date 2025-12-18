package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.PdmSampleMakingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.PdmSampleMakingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.PdmSampleMakingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.PdmSampleMakingViewDto;
import com.cnatii.mom.pdm.biz.PdmSampleMakingBiz;
import com.cnatii.mom.pdm.entity.PdmSampleMaking;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.PdmSampleMakingMapper;
import com.cnatii.mom.pdm.vo.input.PdmSampleMakingPostVo;
import com.cnatii.mom.pdm.vo.input.PdmSampleMakingPutVo;
import com.cnatii.mom.pdm.vo.output.PdmSampleMakingGetVo;
import com.cnatii.mom.pdm.vo.query.PdmSampleMakingQueryVo;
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
 * 样衣打样管理 前端控制器
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pdm-sample-making")
@Tag(name = "样衣打样管理")
public class PdmSampleMakingController {

    private final PdmSampleMakingBiz biz;

    @Autowired(required = false)
    public PdmSampleMakingController(PdmSampleMakingBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成样衣打样管理
     *
     * @param postPdmSampleMakingVo 生成样衣打样管理vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增样衣打样管理")
    public RestResult<String> add(@RequestBody @Valid PdmSampleMakingPostVo postPdmSampleMakingVo) {

        // 1、新增处理
        PdmSampleMakingAddDto addDto = PdmSampleMakingMapper.INSTANCE.postVo2Dto(postPdmSampleMakingVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新样衣打样管理
     *
     * @param putPdmSampleMakingVo 更新样衣打样管理vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新样衣打样管理")
    public RestResult<String> update(@RequestBody @Valid PdmSampleMakingPutVo putPdmSampleMakingVo) {

        // 1、更新处理
        PdmSampleMakingModifyDto modifyDto = PdmSampleMakingMapper.INSTANCE.putVo2Dto(putPdmSampleMakingVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除样衣打样管理
     *
     * @param id 样衣打样管理Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除样衣打样管理")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询样衣打样管理列表
     *
     * @param queryPdmSampleMakingVo 查询样衣打样管理vo
     * @return 样衣打样管理列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询样衣打样管理列表")
    public RestResult<List<PdmSampleMakingGetVo>> queryPage(@RequestBody @Valid PdmSampleMakingQueryVo queryPdmSampleMakingVo) {

        //1、信息转换处理
        PdmSampleMakingQueryDto queryPdmSampleMakingDto = PdmSampleMakingMapper.INSTANCE.queryVo2Dto(queryPdmSampleMakingVo);

        //2、查询处理
        PageInfo<PdmSampleMakingViewDto> pageInfo = biz.queryPdmSampleMakingPage(queryPdmSampleMakingDto);

        List<PdmSampleMakingGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PdmSampleMakingMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询样衣打样管理列表（不分页）
     *
     * @param queryPdmSampleMakingVo 查询样衣打样管理vo
     * @return 样衣打样管理列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询样衣打样管理列表")
    public RestResult<List<PdmSampleMakingGetVo>> queryList(@RequestBody @Valid PdmSampleMakingQueryVo queryPdmSampleMakingVo) {

        //1、信息转换处理
        PdmSampleMakingQueryDto queryPdmSampleMakingDto = PdmSampleMakingMapper.INSTANCE.queryVo2Dto(queryPdmSampleMakingVo);

        //2、查询处理
        List<PdmSampleMaking> viewDtoList = biz.queryList(queryPdmSampleMakingDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PdmSampleMakingGetVo> getVoList = PdmSampleMakingMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询样衣打样管理详情
     *
     * @param id 样衣打样管理ID
     * @return 样衣打样管理信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据样衣打样管理ID查询样衣打样管理详情")
    public RestResult<PdmSampleMakingGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PdmSampleMaking viewPdmSampleMakingDto = biz.queryById(id);
        if (viewPdmSampleMakingDto == null) {
            return RestResult.success(null);
        }

        PdmSampleMakingGetVo getPdmSampleMakingVo = PdmSampleMakingMapper.INSTANCE.entity2Vo(viewPdmSampleMakingDto);
        return RestResult.success(getPdmSampleMakingVo);
    }

}
