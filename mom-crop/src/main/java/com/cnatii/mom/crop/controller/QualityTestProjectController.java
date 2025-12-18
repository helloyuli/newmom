package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.QualityTestProjectAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestProjectModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.crop.biz.QualityTestProjectBiz;
import com.cnatii.mom.crop.entity.QualityTestProject;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.QualityTestProjectMapper;
import com.cnatii.mom.crop.service.QualityTestProjectService;
import com.cnatii.mom.crop.vo.input.QualityTestProjectPostVo;
import com.cnatii.mom.crop.vo.input.QualityTestProjectPutVo;
import com.cnatii.mom.crop.vo.output.QualityTestProjectGetVo;
import com.cnatii.mom.crop.vo.query.QualityTestProjectQueryVo;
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
import java.util.Map;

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
@RequestMapping("/qualityTestProject")
@Tag(name = "检验项目")
public class QualityTestProjectController {

    private final QualityTestProjectBiz biz;

    private final QualityTestProjectService service;

    @Autowired(required = false)
    public QualityTestProjectController(QualityTestProjectBiz biz, QualityTestProjectService service) {
        this.biz = biz;
        this.service = service;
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
     * 更新检验项目
     *
     * @param putQualityTestProjectVo 更新检验项目vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新检验项目")
    public RestResult<String> update(@RequestBody @Valid QualityTestProjectPutVo putQualityTestProjectVo) {

        // 1、更新处理
        QualityTestProjectModifyDto modifyDto = QualityTestProjectMapper.INSTANCE.putVo2Dto(putQualityTestProjectVo);


        Boolean updateFlg = service.updateTestProject(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除检验项目
     *
     * @param id 检验项目Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除检验项目")
    public RestResult<String> delete(@PathVariable String id) {


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询检验项目列表
     *
     * @param queryQualityTestProjectVo 查询检验项目vo
     * @return 检验项目列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询检验项目列表")
    public RestResult<List<QualityTestProjectGetVo>> queryPage(@RequestBody @Valid QualityTestProjectQueryVo queryQualityTestProjectVo) {

        //1、信息转换处理
        QualityTestProjectQueryDto queryQualityTestProjectDto = QualityTestProjectMapper.INSTANCE.queryVo2Dto(queryQualityTestProjectVo);

        //2、校验租户

        //3、查询处理
        PageInfo<QualityTestProjectViewDto> pageInfo = biz.queryQualityTestProjectPage(queryQualityTestProjectDto);

        List<QualityTestProjectGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = QualityTestProjectMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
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
     * 查询检验项目详情
     *
     * @param id 检验项目ID
     * @return 检验项目信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据检验项目ID查询检验项目详情")
    public RestResult<QualityTestProjectGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        QualityTestProject viewQualityTestProjectDto = biz.queryById(id);
        if (viewQualityTestProjectDto == null) {
            return RestResult.success(null);
        }

        QualityTestProjectGetVo getQualityTestProjectVo = QualityTestProjectMapper.INSTANCE.entity2Vo(viewQualityTestProjectDto);
        return RestResult.success(getQualityTestProjectVo);
    }

    /**
     * 查询检验项目详情http远程访问
     *
     * @param id 检验项目ID
     * @return 检验项目信息
     */
    @GetMapping("/queryHttpById/{id}")
    public RestResult<QualityTestProjectViewDto> queryHttpById(@PathVariable String id) {

        QualityTestProject qualityTestProjectDto = biz.queryById(id);

        if (qualityTestProjectDto == null) {
            return RestResult.success(null);
        }

        return RestResult.success(QualityTestProjectMapper.INSTANCE.entity2ViewDto(qualityTestProjectDto));
    }

    @PostMapping("/queryByIdList")
    public RestResult<List<QualityTestProjectViewDto>> queryByIdList(@RequestBody Map<String, Object> param) {

        List<String> idList = (List<String>) param.get("idList");
        if (CollUtil.isEmpty(idList)) {
            return RestResult.success(null);
        }
        QualityTestProjectQueryDto queryQualityTestProjectDto = QualityTestProjectQueryDto.builder().idList(idList).build();

        //3、查询处理
        List<QualityTestProject> viewDtoList = biz.queryList(queryQualityTestProjectDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityTestProjectViewDto> getVoList = QualityTestProjectMapper.INSTANCE.entityList2ViewDtoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询样衣检验项目列表
     *
     * @param queryQualityTestProjectVo 查询样衣检验项目vo
     * @return 检验项目列表
     * (无请求参数)
     */
    @PostMapping({"/queryClothingCheckList"})
    @Operation(summary = "根据条件查询检验项目列表")
    public RestResult<List<QualityTestProjectGetVo>> queryClothingCheckList(@RequestBody QualityTestProjectQueryVo queryQualityTestProjectVo) {
        //1、信息转换处理
        QualityTestProjectQueryDto queryQualityTestProjectDto = QualityTestProjectMapper.INSTANCE.queryVo2Dto(queryQualityTestProjectVo);

        //3、查询处理
        List<QualityTestProject> viewDtoList = service.queryClothingCheckList(queryQualityTestProjectDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityTestProjectGetVo> getVoList = QualityTestProjectMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }
}
