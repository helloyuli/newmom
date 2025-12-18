package com.cnatii.mom.third.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.third.biz.ThirdSystemIntegratorBiz;
import com.cnatii.mom.third.dto.add.ThirdSystemIntegratorAddDto;
import com.cnatii.mom.third.dto.query.ThirdSystemIntegratorQueryDto;
import com.cnatii.mom.third.dto.view.ThirdAppinfoViewDto;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.cnatii.mom.third.mapper.PageMapper;
import com.cnatii.mom.third.mapper.ThirdSystemIntegratorMapper;
import com.cnatii.mom.third.vo.input.ThirdSystemIntegratorPostVo;
import com.cnatii.mom.third.vo.output.ThirdSystemIntegratorGetVo;
import com.cnatii.mom.third.vo.query.ThirdSystemIntegratorQueryVo;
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
 * 系统集成应用信息 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/systemIntegrator")
@Tag(name = "系统集成应用信息")
public class ThirdSystemIntegratorController {

    private final ThirdSystemIntegratorBiz biz;

    @Autowired(required = false)
    public ThirdSystemIntegratorController(ThirdSystemIntegratorBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成三方接口应用信息
     *
     * @param postThirdAppinfoVo 生成三方接口应用信息vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增三方接口应用信息")
    public RestResult<String> add(@RequestBody @Valid ThirdSystemIntegratorPostVo postThirdAppinfoVo) {

        // 1、新增处理
        ThirdSystemIntegratorAddDto addDto = ThirdSystemIntegratorMapper.INSTANCE.postVo2Dto(postThirdAppinfoVo);

        long count = biz.count(new LambdaQueryWrapper<ThirdSystemIntegrator>()
                .eq(ThirdSystemIntegrator::getAppId, addDto.getAppId()));
        if (count > 0) {
            return RestResult.fail("应用ID已存在");
        }

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 删除三方接口应用信息
     *
     * @param id 三方接口应用信息Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除三方接口应用信息")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = biz.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询三方接口应用信息列表
     *
     * @param queryThirdAppinfoVo 查询三方接口应用信息vo
     * @return 三方接口应用信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询三方接口应用信息列表")
    public RestResult<List<ThirdSystemIntegratorGetVo>> queryPage(@RequestBody @Valid ThirdSystemIntegratorQueryVo queryThirdAppinfoVo) {

        //1、信息转换处理
        ThirdSystemIntegratorQueryDto queryThirdAppinfoDto = ThirdSystemIntegratorMapper.INSTANCE.queryVo2Dto(queryThirdAppinfoVo);

        //2、校验租户

        //3、查询处理
        PageInfo<ThirdAppinfoViewDto> pageInfo = biz.queryThirdAppinfoPage(queryThirdAppinfoDto);

        List<ThirdSystemIntegratorGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ThirdSystemIntegratorMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
