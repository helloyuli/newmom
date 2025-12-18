package com.cnatii.mom.hanger.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.QualityProjectAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityProjectModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityProjectQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityProjectViewDto;
import com.cnatii.mom.hanger.biz.QualityProjectBiz;
import com.cnatii.mom.hanger.entity.QualityProject;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.QualityProjectMapper;
import com.cnatii.mom.hanger.vo.input.QualityProjectPostVo;
import com.cnatii.mom.hanger.vo.input.QualityProjectPutVo;
import com.cnatii.mom.hanger.vo.output.QualityProjectGetVo;
import com.cnatii.mom.hanger.vo.query.QualityProjectQueryVo;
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
 * 吊挂检验项目 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2024-04-28
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/quality-project")
@Tag(name = "吊挂检验项目")
public class QualityProjectController {

    private final QualityProjectBiz biz;

    @Autowired(required = false)
    public QualityProjectController(QualityProjectBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成吊挂检验项目
     *
     * @param postQualityProjectVo 生成吊挂检验项目vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增吊挂检验项目")
    public RestResult<String> add(@RequestBody @Valid QualityProjectPostVo postQualityProjectVo) {

        // 1、新增处理
        QualityProjectAddDto addDto = QualityProjectMapper.INSTANCE.postVo2Dto(postQualityProjectVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新吊挂检验项目
     *
     * @param putQualityProjectVo 更新吊挂检验项目vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新吊挂检验项目")
    public RestResult<String> update(@RequestBody @Valid QualityProjectPutVo putQualityProjectVo) {

        // 1、更新处理
        QualityProjectModifyDto modifyDto = QualityProjectMapper.INSTANCE.putVo2Dto(putQualityProjectVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除吊挂检验项目
     *
     * @param id 吊挂检验项目Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除吊挂检验项目")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询吊挂检验项目列表
     *
     * @param queryQualityProjectVo 查询吊挂检验项目vo
     * @return 吊挂检验项目列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂检验项目列表")
    public RestResult<List<QualityProjectGetVo>> queryPage(@RequestBody @Valid QualityProjectQueryVo queryQualityProjectVo) {

        //1、信息转换处理
        QualityProjectQueryDto queryQualityProjectDto = QualityProjectMapper.INSTANCE.queryVo2Dto(queryQualityProjectVo);

        //2、查询处理
        PageInfo<QualityProjectViewDto> pageInfo = biz.queryQualityProjectPage(queryQualityProjectDto);

        List<QualityProjectGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = QualityProjectMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询吊挂检验项目列表（不分页）
     *
     * @param queryQualityProjectVo 查询吊挂检验项目vo
     * @return 吊挂检验项目列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询吊挂检验项目列表")
    public RestResult<List<QualityProjectGetVo>> queryList(@RequestBody @Valid QualityProjectQueryVo queryQualityProjectVo) {

        //1、信息转换处理
        QualityProjectQueryDto queryQualityProjectDto = QualityProjectMapper.INSTANCE.queryVo2Dto(queryQualityProjectVo);

        //2、查询处理
        List<QualityProject> viewDtoList = biz.queryList(queryQualityProjectDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityProjectGetVo> getVoList = QualityProjectMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询吊挂检验项目详情
     *
     * @param id 吊挂检验项目ID
     * @return 吊挂检验项目信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据吊挂检验项目ID查询吊挂检验项目详情")
    public RestResult<QualityProjectGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        QualityProject viewQualityProjectDto = biz.queryById(id);
        if (viewQualityProjectDto == null) {
            return RestResult.success(null);
        }

        QualityProjectGetVo getQualityProjectVo = QualityProjectMapper.INSTANCE.entity2Vo(viewQualityProjectDto);
        return RestResult.success(getQualityProjectVo);
    }

}
