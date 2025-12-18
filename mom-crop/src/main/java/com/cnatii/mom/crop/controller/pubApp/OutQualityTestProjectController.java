package com.cnatii.mom.crop.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.QualityTestProjectAddDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.common.enums.crop.QualityTypeCode;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.crop.biz.QualityTestProjectBiz;
import com.cnatii.mom.crop.entity.QualityTestProject;
import com.cnatii.mom.crop.mapper.QualityTestProjectMapper;
import com.cnatii.mom.crop.service.QualityTestProjectService;
import com.cnatii.mom.crop.vo.input.QualityTestProjectPostVo;
import com.cnatii.mom.crop.vo.output.QualityTestProjectGetVo;
import com.cnatii.mom.crop.vo.query.QualityTestProjectQueryVo;
import com.cnatii.mom.crop.vo.query.QualityTestTypeQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 检验项目 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/qualityTestProject")
@Tag(name = "APP-检验项目")
public class OutQualityTestProjectController {

    private final QualityTestProjectBiz biz;
    @Resource
    private QualityTestProjectService service;

    @Autowired(required = false)
    public OutQualityTestProjectController(QualityTestProjectBiz biz) {
        this.biz = biz;
    }

    /**
     * 生成检验项目
     *
     * @param postQualityTestProjectVo 生成检验项目vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增检验项目")
    public RestResult<String> add(@RequestBody @Valid QualityTestProjectPostVo postQualityTestProjectVo) {
        // 1、新增处理
        QualityTestProjectAddDto addDto = QualityTestProjectMapper.INSTANCE.postVo2Dto(postQualityTestProjectVo);
        Boolean addFlg = service.createTestProject(addDto);
        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 查询检验项目列表（不分页）
     *
     * @param queryQualityTestProjectVo 查询检验项目vo
     * @return 检验项目列表
     */
    @PostMapping({"/queryList"})
    @Operation(summary = "根据条件查询检验项目列表")
    public RestResult<List<QualityTestProjectGetVo>> queryList(@RequestBody @Valid QualityTestProjectQueryVo queryQualityTestProjectVo) {
        log.info("OutQualityTestProjectController#queryList,请求参数信息为queryQualityTestProjectVo:{}", JsonUtils.toJsonString(queryQualityTestProjectVo));

        //1、信息转换处理
        QualityTestProjectQueryDto queryQualityTestProjectDto = QualityTestProjectMapper.INSTANCE.queryVo2Dto(queryQualityTestProjectVo);
        //2、校验租户
        //3、查询处理
        List<QualityTestProject> viewDtoList = biz.queryList(queryQualityTestProjectDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityTestProjectGetVo> getVoList = QualityTestProjectMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 根据检验项目代码查询检验项目列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link QualityTestProjectGetVo }>>
     */
    @PostMapping("/queryListByCode")
    @Operation(summary = "根据检验项目代码查询检验项目列表")
    public RestResult<List<QualityTestProjectGetVo>> queryListByCode(@RequestBody @Valid QualityTestProjectQueryVo queryVo) {

        //1、信息转换处理
        QualityTestProjectQueryDto queryDto = QualityTestProjectMapper.INSTANCE.queryVo2Dto(queryVo);
        //2、校验租户
        //3、查询处理
        List<QualityTestProjectViewDto> viewDtoList = biz.queryListByCode(queryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityTestProjectGetVo> getVoList = QualityTestProjectMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping({"/queryListByCp"})
    @Operation(summary = "获取裁片检验项目")
    public RestResult<List<QualityTestProjectGetVo>> queryListByCp(@RequestBody @Valid QualityTestTypeQueryVo queryVo) {

        //3、查询处理
        List<QualityTestProjectViewDto> viewDtoList = biz.queryListByCode(QualityTestProjectQueryDto.builder().typeCode(QualityTypeCode.CROP_CP.getCode()).build());
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityTestProjectGetVo> getVoList = QualityTestProjectMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @PostMapping({"/queryListByYxh"})
    @Operation(summary = "获取印绣花检验项目")
    public RestResult<List<QualityTestProjectGetVo>> queryListByYxh(@RequestBody @Valid QualityTestTypeQueryVo queryVo) {

        //3、查询处理
        List<QualityTestProjectViewDto> viewDtoList = biz.queryListByCode(QualityTestProjectQueryDto.builder().typeCode(QualityTypeCode.CROP_YXH.getCode()).build());
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityTestProjectGetVo> getVoList = QualityTestProjectMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
