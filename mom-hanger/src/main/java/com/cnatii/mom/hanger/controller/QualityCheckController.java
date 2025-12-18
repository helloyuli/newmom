package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckAddDto;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.add.QualityCheckSizeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityCheckModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityCheckQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityCheckViewDto;
import com.cnatii.mom.hanger.biz.QualityCheckBiz;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.QualityCheckBadMapper;
import com.cnatii.mom.hanger.mapper.QualityCheckMapper;
import com.cnatii.mom.hanger.mapper.QualityCheckSizeMapper;
import com.cnatii.mom.hanger.service.QualityCheckService;
import com.cnatii.mom.hanger.vo.input.PatrolCheckAuditVo;
import com.cnatii.mom.hanger.vo.input.QualityCheckPostVo;
import com.cnatii.mom.hanger.vo.input.QualityCheckPutVo;
import com.cnatii.mom.hanger.vo.output.QualityCheckDetailVo;
import com.cnatii.mom.hanger.vo.output.QualityCheckGetVo;
import com.cnatii.mom.hanger.vo.query.QualityCheckQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/quality-check")
@Tag(name = "车缝质检")
public class QualityCheckController {
    @Resource
    private QualityCheckService service;
    @Resource
    private QualityCheckBiz biz;

    /**
     * 生成
     *
     * @param postQualityCheckVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid QualityCheckPostVo postQualityCheckVo) {
        // 1、新增处理
        QualityCheckAddDto addDto = QualityCheckMapper.INSTANCE.postVo2Dto(postQualityCheckVo);
        List<QualityCheckBadAddDto> badAddDtoList = QualityCheckBadMapper.INSTANCE.postListVo2Dto(postQualityCheckVo.getBadList());
        List<QualityCheckSizeAddDto> sizeAddDtoList = QualityCheckSizeMapper.INSTANCE.postListVo2Dto(postQualityCheckVo.getSizeList());

        service.add(addDto, badAddDtoList, sizeAddDtoList);
        return RestResult.success("新增成功");
    }


    /**
     * 更新
     *
     * @param putQualityCheckVo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新")
    public RestResult<String> update(@RequestBody @Valid QualityCheckPutVo putQualityCheckVo) {
        // 1、更新处理
        QualityCheckModifyDto modifyDto = QualityCheckMapper.INSTANCE.putVo2Dto(putQualityCheckVo);
        List<QualityCheckBadAddDto> badAddDtoList = QualityCheckBadMapper.INSTANCE.postListVo2Dto(putQualityCheckVo.getBadList());
        List<QualityCheckSizeAddDto> sizeAddDtoList = QualityCheckSizeMapper.INSTANCE.postListVo2Dto(putQualityCheckVo.getSizeList());

        service.update(modifyDto, badAddDtoList, sizeAddDtoList);
        return RestResult.success("更新成功");
    }

    /**
     * 修改状态
     */
    @PutMapping("/updateStatus")
    @Operation(summary = "修改状态")
    public RestResult<String> updateStatus(@RequestBody @Valid PatrolCheckAuditVo patrolCheckAuditVo) {

        Boolean updateFlg = service.updateStatus(patrolCheckAuditVo);

        return updateFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }

    /**
     * 删除
     *
     * @param id Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询列表
     *
     * @param queryQualityCheckVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<QualityCheckGetVo>> queryPage(@RequestBody @Valid QualityCheckQueryVo queryQualityCheckVo) {

        //1、信息转换处理
        QualityCheckQueryDto queryQualityCheckDto = QualityCheckMapper.INSTANCE.queryVo2Dto(queryQualityCheckVo);

        //2、查询处理
        PageInfo<QualityCheckViewDto> pageInfo = biz.queryQualityCheckPage(queryQualityCheckDto);

        List<QualityCheckGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = QualityCheckMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            for (QualityCheckGetVo qualityCheckGetVo : getVoList) {
                qualityCheckGetVo.setPassRateName(qualityCheckGetVo.getPassRate() + "%");
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询详情
     *
     * @param id ID
     * @return 信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据ID查询详情")
    public RestResult<QualityCheckDetailVo> queryById(@PathVariable String id) {
        return RestResult.success(service.queryById(id));
    }

}
