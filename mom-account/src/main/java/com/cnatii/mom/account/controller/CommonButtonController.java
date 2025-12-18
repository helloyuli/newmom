package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.account.biz.CommonButtonBiz;
import com.cnatii.mom.account.entity.CommonButton;
import com.cnatii.mom.account.mapper.CommonButtonMapper;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.service.CommonButtonService;
import com.cnatii.mom.account.vo.input.CommonButtonPostVo;
import com.cnatii.mom.account.vo.input.CommonButtonPutVo;
import com.cnatii.mom.account.vo.output.CommonButtonGetVo;
import com.cnatii.mom.account.vo.query.CommonButtonQueryVo;
import com.cnatii.mom.common.account.dto.add.CommonButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.CommonButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.CommonButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.CommonButtonViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
 * 公共按钮表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/commonButton")
@Tag(name = "公共按钮表")
public class CommonButtonController {

    private final CommonButtonBiz biz;

    private final CommonButtonService commonButtonService;

    @Autowired(required = false)
    public CommonButtonController(CommonButtonBiz biz, CommonButtonService commonButtonService) {
        this.biz = biz;
        this.commonButtonService = commonButtonService;
    }


    /**
     * 生成公共按钮表
     *
     * @param postCommonButtonVo 生成公共按钮表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增公共按钮表")
    public RestResult<String> add(@RequestBody @Valid CommonButtonPostVo postCommonButtonVo) {

        // 1、新增处理
        CommonButtonAddDto addDto = CommonButtonMapper.INSTANCE.postVo2Dto(postCommonButtonVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新公共按钮表
     *
     * @param putCommonButtonVo 更新公共按钮表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新公共按钮表")
    public RestResult<String> update(@RequestBody @Valid CommonButtonPutVo putCommonButtonVo) {

        // 1、更新处理
        CommonButtonModifyDto modifyDto = CommonButtonMapper.INSTANCE.putVo2Dto(putCommonButtonVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除公共按钮表
     *
     * @param requestVo 请求vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除公共按钮表")
    public RestResult<String> delete(@RequestBody CommonButtonPutVo requestVo) {

        Boolean deleteFlg = biz.delete(requestVo.getId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询公共按钮表列表
     *
     * @param queryCommonButtonVo 查询公共按钮表vo
     * @return 公共按钮表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询公共按钮表列表")
    public RestResult<List<CommonButtonGetVo>> queryPage(@RequestBody @Valid CommonButtonQueryVo queryCommonButtonVo) {

        //1、信息转换处理
        CommonButtonQueryDto queryCommonButtonDto = CommonButtonMapper.INSTANCE.queryVo2Dto(queryCommonButtonVo);

        //2、查询处理
        PageInfo<CommonButtonViewDto> pageInfo = commonButtonService.queryPage(queryCommonButtonDto);

        List<CommonButtonGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CommonButtonMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询公共按钮表列表（不分页）
     *
     * @param queryCommonButtonVo 查询公共按钮表vo
     * @return 公共按钮表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询公共按钮表列表")
    public RestResult<List<CommonButtonGetVo>> queryList(@RequestBody @Valid CommonButtonQueryVo queryCommonButtonVo) {

        //1、信息转换处理
        CommonButtonQueryDto queryCommonButtonDto = CommonButtonMapper.INSTANCE.queryVo2Dto(queryCommonButtonVo);

        //2、查询处理
        List<CommonButton> viewDtoList = biz.queryList(queryCommonButtonDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<CommonButtonGetVo> getVoList = CommonButtonMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "批量导入公共按钮")
    @RepeatSubmit
    public RestResult<String> importExcel(@RequestParam(name = "file") MultipartFile file) {
        Boolean importFlag = commonButtonService.importExcel(file);
        return importFlag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


}
