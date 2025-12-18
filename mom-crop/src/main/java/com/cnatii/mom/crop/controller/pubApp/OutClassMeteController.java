package com.cnatii.mom.crop.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/class-mete")
@Tag(name = "APP-裁剪班组分配")
public class OutClassMeteController {

    private final ClassMeteBiz biz;
    private final CropInstructFormBiz cropInstructFormBiz;
    @Resource
    private ClassMeteService classMeteService;


    @Autowired(required = false)
    public OutClassMeteController(ClassMeteBiz biz, CropInstructFormBiz cropInstructFormBiz) {
        this.biz = biz;
        this.cropInstructFormBiz = cropInstructFormBiz;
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
        log.info("OutClassMeteController#queryPage,请求参数信息为queryClassMeteVo:{}", JsonUtils.toJsonString(queryClassMeteVo));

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
