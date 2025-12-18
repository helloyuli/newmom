package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.ClassMeteAddDto;
import com.cnatii.mom.common.crop.dto.modify.ClassMeteModifyDto;
import com.cnatii.mom.common.crop.dto.query.ClassMeteQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.ClassMeteViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.crop.biz.ClassMeteBiz;
import com.cnatii.mom.crop.biz.CropInstructFormBiz;
import com.cnatii.mom.crop.entity.ClassMete;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.mapper.ClassMeteMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.ClassMeteService;
import com.cnatii.mom.crop.vo.input.ClassMeteBatchPostVo;
import com.cnatii.mom.crop.vo.input.ClassMetePostVo;
import com.cnatii.mom.crop.vo.input.ClassMetePutVo;
import com.cnatii.mom.crop.vo.output.ClassMeteGetVo;
import com.cnatii.mom.crop.vo.query.ClassMeteQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪班组分配 前端控制器
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/class-mete")
@Tag(name = "裁剪班组分配")
public class ClassMeteController {

    private final ClassMeteBiz biz;
    private final CropInstructFormBiz cropInstructFormBiz;
    @Resource
    private ClassMeteService classMeteService;


    @Autowired(required = false)
    public ClassMeteController(ClassMeteBiz biz, CropInstructFormBiz cropInstructFormBiz) {
        this.biz = biz;
        this.cropInstructFormBiz = cropInstructFormBiz;
    }


    /**
     * 生成裁剪班组分配
     *
     * @param postClassMeteVo 生成裁剪班组分配vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁剪班组分配")
    public RestResult<String> add(@RequestBody @Valid ClassMetePostVo postClassMeteVo) {
        log.info("OutClassMeteController#add,请求参数信息为postClassMeteVo:{}", JsonUtils.toJsonString(postClassMeteVo));

        // 1、新增处理
        ClassMeteAddDto addDto = ClassMeteMapper.INSTANCE.postVo2Dto(postClassMeteVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁剪班组分配
     *
     * @param putClassMeteVo 更新裁剪班组分配vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁剪班组分配")
    public RestResult<String> update(@RequestBody @Valid ClassMetePutVo putClassMeteVo) {
        log.info("OutClassMeteController#update,请求参数信息为putClassMeteVo:{}", JsonUtils.toJsonString(putClassMeteVo));

        // 1、更新处理
        ClassMeteModifyDto modifyDto = ClassMeteMapper.INSTANCE.putVo2Dto(putClassMeteVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪班组分配
     *
     * @param id 裁剪班组分配Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪班组分配")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("OutClassMeteController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪班组分配列表
     *
     * @param queryClassMeteVo 查询裁剪班组分配vo
     * @return 裁剪班组分配列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪班组分配列表")
    public RestResult<List<ClassMeteGetVo>> queryPage(@RequestBody @Valid ClassMeteQueryVo queryClassMeteVo) {

        //1、信息转换处理
        ClassMeteQueryDto queryClassMeteDto = ClassMeteMapper.INSTANCE.queryVo2Dto(queryClassMeteVo);

        //3、查询处理
        PageInfo<ClassMeteViewDto> pageInfo = classMeteService.queryClassMetePage(queryClassMeteDto);

        List<ClassMeteGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ClassMeteMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        if (CollUtil.isEmpty(getVoList)) {
            return RestResult.success(getVoList, page);
        }

        //4、处理根据分配状态控制前端按钮显隐(不能二次分配)
        /*for (ClassMeteGetVo classMeteGetVo : getVoList) {
            //状态:0待分配显示按钮,1已分配隐藏按钮
            if (Objects.equals(classMeteGetVo.getStatus(), Byte.valueOf("1"))) {
                classMeteGetVo.setBtnsStatus(1);
            } else {
                classMeteGetVo.setBtnsStatus(0);
            }
        }*/
        /**
         * 车间分配按钮的展示通过下面条件来判断
         * 1、裁剪车间分配后，如果未下达裁剪任务单，可以重新分配。 2、当前已分配任务完成后，仍可以重新分配
         */
        checkBtnStatus(getVoList);

        return RestResult.success(getVoList, page);
    }

    private void checkBtnStatus(List<ClassMeteGetVo> getVoList) {
        for (ClassMeteGetVo vo : getVoList) {
            if (Objects.equals(vo.getStatus(), Byte.valueOf("0"))) {
                vo.setBtnsStatus(0);
                continue;
            }
            List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().productCropPlanId(vo.getCropPlanId()).articleNo(vo.getArticleNo()).build());
            // 没有裁剪任务 -> 展示
            if (CollUtil.isEmpty(instructFormList)) {
                vo.setBtnsStatus(0);
                continue;
            }
            // 有裁剪任务,但已完成 -> 展示
            if (instructFormList.stream().allMatch(instructForm -> instructForm.getCropStatus() != null && instructForm.getCropStatus() == 1)) {
                vo.setBtnsStatus(0);
                continue;
            }
            vo.setBtnsStatus(1);
        }
    }


    /**
     * 查询裁剪班组分配列表（不分页）
     *
     * @param queryClassMeteVo 查询裁剪班组分配vo
     * @return 裁剪班组分配列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪班组分配列表")
    public RestResult<List<ClassMeteGetVo>> queryList(@RequestBody @Valid ClassMeteQueryVo queryClassMeteVo) {
        log.info("OutClassMeteController#queryList,请求参数信息为queryClassMeteVo:{}", JsonUtils.toJsonString(queryClassMeteVo));

        //1、信息转换处理
        ClassMeteQueryDto queryClassMeteDto = ClassMeteMapper.INSTANCE.queryVo2Dto(queryClassMeteVo);

        //2、校验租户

        //3、查询处理
        List<ClassMete> viewDtoList = biz.queryList(queryClassMeteDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ClassMeteGetVo> getVoList = ClassMeteMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪班组分配详情
     *
     * @param id 裁剪班组分配ID
     * @return 裁剪班组分配信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪班组分配ID查询裁剪班组分配详情")
    public RestResult<ClassMeteGetVo> queryById(@PathVariable String id) {
        log.info("OutClassMeteController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ClassMete viewClassMeteDto = biz.queryById(id);
        if (viewClassMeteDto == null) {
            return RestResult.success(null);
        }

        ClassMeteGetVo getClassMeteVo = ClassMeteMapper.INSTANCE.entity2Vo(viewClassMeteDto);
        return RestResult.success(getClassMeteVo);
    }

    /**
     * 裁剪班组批量分配
     *
     * @param vo
     * @return
     */
    @PostMapping("/batch-mete")
    @Operation(summary = "裁剪班组批量分配")
    public RestResult<String> batchMete(@RequestBody @Valid ClassMeteBatchPostVo vo) {

        List<ClassMete> classMeteList = biz.queryList(ClassMeteQueryDto.builder().idList(vo.getIdList()).build());
        List<ClassMeteGetVo> classMeteGetVos = ClassMeteMapper.INSTANCE.entityList2VoList(classMeteList);
        checkBtnStatus(classMeteGetVos);
        List<ClassMeteGetVo> checkMeteGetVoList = classMeteGetVos.stream().filter(item -> item.getBtnsStatus() == null || item.getBtnsStatus() != 0).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(checkMeteGetVoList)) {
            return RestResult.fail("分配失败:裁剪计划单号为" + CollUtil.join(checkMeteGetVoList.stream().map(ClassMeteGetVo::getCropPlanNo).collect(Collectors.toList()), ";") + "有未完成的裁剪任务");
        }
        Boolean addFlg = classMeteService.batchMete(vo);
        return addFlg ? RestResult.success("分配成功") : RestResult.fail("分配失败");
    }


}
