package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.AgencyNatureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyNatureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import com.cnatii.mom.pdm.mapper.AgencyNatureMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.AgencyNatureService;
import com.cnatii.mom.pdm.vo.input.AgencyNaturePostVo;
import com.cnatii.mom.pdm.vo.input.AgencyNaturePutVo;
import com.cnatii.mom.pdm.vo.output.AgencyNatureGetVo;
import com.cnatii.mom.pdm.vo.query.AgencyNatureQueryVo;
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
 * 研发机构属性库 前端控制器
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/agency-nature")
@Tag(name = "研发机构属性库")
public class AgencyNatureController {

    private final AgencyNatureService service;

    @Autowired(required = false)
    public AgencyNatureController(AgencyNatureService service) {
        this.service = service;
    }


    /**
     * 生成研发机构属性库
     *
     * @param postAgencyNatureVo 生成研发机构属性库vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增研发机构属性库")
    public RestResult<String> add(@RequestBody @Valid AgencyNaturePostVo postAgencyNatureVo) {
        AgencyNatureAddDto addDto = AgencyNatureMapper.INSTANCE.postVo2Dto(postAgencyNatureVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 批量新增研发机构属性库
     *
     * @param postAgencyNatureVo
     * @return
     */
    @PostMapping("/bathCreate")
    @Operation(summary = "批量新增研发机构属性库")
    public RestResult<String> bathAdd(@RequestBody @Valid AgencyNaturePostVo postAgencyNatureVo) {
        if (postAgencyNatureVo.getUserIdList() == null || CollUtil.isEmpty(postAgencyNatureVo.getUserIdList())) {
            return RestResult.success("请选择需要添加的员工");
        }

        AgencyNatureAddDto addDto = AgencyNatureMapper.INSTANCE.postVo2Dto(postAgencyNatureVo);

        Boolean addFlg = service.bathAdd(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 更新研发机构属性库
     *
     * @param putAgencyNatureVo 更新研发机构属性库vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新研发机构属性库")
    public RestResult<String> update(@RequestBody @Valid AgencyNaturePutVo putAgencyNatureVo) {

        // 1、更新处理
        AgencyNatureModifyDto modifyDto = AgencyNatureMapper.INSTANCE.putVo2Dto(putAgencyNatureVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除研发机构属性库
     *
     * @param id 研发机构属性库Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除研发机构属性库")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询研发机构属性库列表
     *
     * @param queryAgencyNatureVo 查询研发机构属性库vo
     * @return 研发机构属性库列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询研发机构属性库列表")
    public RestResult<List<AgencyNatureGetVo>> queryPage(@RequestBody @Valid AgencyNatureQueryVo queryAgencyNatureVo) {
        //1、信息转换处理
        AgencyNatureQueryDto queryAgencyNatureDto = AgencyNatureMapper.INSTANCE.queryVo2Dto(queryAgencyNatureVo);

        //2、查询处理
        PageInfo<AgencyNatureViewDto> pageInfo = service.queryAgencyNaturePage(queryAgencyNatureDto);
        List<AgencyNatureGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AgencyNatureMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询研发机构属性库列表（不分页）
     *
     * @param queryAgencyNatureVo 查询研发机构属性库vo
     * @return 研发机构属性库列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询研发机构属性库列表")
    public RestResult<List<AgencyNatureGetVo>> queryList(@RequestBody @Valid AgencyNatureQueryVo queryAgencyNatureVo) {
        if (queryAgencyNatureVo == null) {
            return RestResult.success(null);
        }

        //1、信息转换处理
        AgencyNatureQueryDto queryAgencyNatureDto = AgencyNatureMapper.INSTANCE.queryVo2Dto(queryAgencyNatureVo);

        //2、查询处理
        List<AgencyNatureViewDto> viewDtoList = service.queryList(queryAgencyNatureDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        return RestResult.success(AgencyNatureMapper.INSTANCE.viewDtoList2Vo(viewDtoList));
    }


    /**
     * 查询研发机构属性库详情
     *
     * @param id 研发机构属性库ID
     * @return 研发机构属性库信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据研发机构属性库ID查询研发机构属性库详情")
    public RestResult<AgencyNatureGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AgencyNatureViewDto viewAgencyNatureDto = service.queryById(id);
        if (viewAgencyNatureDto == null) {
            return RestResult.success(null);
        }

        AgencyNatureGetVo getAgencyNatureVo = AgencyNatureMapper.INSTANCE.viewDto2Vo(viewAgencyNatureDto);
        return RestResult.success(getAgencyNatureVo);
    }

}
