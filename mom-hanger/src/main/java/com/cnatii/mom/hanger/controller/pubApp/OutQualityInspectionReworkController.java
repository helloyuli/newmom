package com.cnatii.mom.hanger.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.QualityInspectionReworkAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityInspectionReworkModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityInspectionReworkQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityInspectionReworkViewDto;
import com.cnatii.mom.hanger.biz.QualityInspectionReworkBiz;
import com.cnatii.mom.hanger.mapper.QualityInspectionReworkMapper;
import com.cnatii.mom.hanger.service.QualityInspectionReworkService;
import com.cnatii.mom.hanger.vo.input.QualityInspectionReworkPostVo;
import com.cnatii.mom.hanger.vo.input.QualityInspectionReworkPutVo;
import com.cnatii.mom.hanger.vo.output.QualityInspectionReworkGetVo;
import com.cnatii.mom.hanger.vo.query.QualityInspectionReworkQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * app-线外质检返工表
 *
 * @author WangY
 * @date 2025/03/22
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/quality-inspection-rework")
@Tag(name = "app-线外质检返工表")
public class OutQualityInspectionReworkController {

    @Resource
    private QualityInspectionReworkBiz biz;

    @Resource
    private QualityInspectionReworkService service;

    /**
     * 生成线外质检返工表
     *
     * @param postQualityInspectionReworkVo 生成线外质检返工表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增线外质检返工表")
    public RestResult<String> add(@RequestBody @Valid QualityInspectionReworkPostVo postQualityInspectionReworkVo) {
        // 1、新增处理
        QualityInspectionReworkAddDto addDto = QualityInspectionReworkMapper.INSTANCE.postVo2Dto(postQualityInspectionReworkVo);
        service.add(addDto);
        return RestResult.success("新增成功");
    }


    /**
     * 更新线外质检返工表
     *
     * @param putQualityInspectionReworkVo 更新线外质检返工表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新线外质检返工表")
    public RestResult<String> update(@RequestBody @Valid QualityInspectionReworkPutVo putQualityInspectionReworkVo) {
        // 1、更新处理
        QualityInspectionReworkModifyDto modifyDto = QualityInspectionReworkMapper.INSTANCE.putVo2Dto(putQualityInspectionReworkVo);
        service.modify(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 删除线外质检返工表
     *
     * @param id 线外质检返工表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除线外质检返工表")
    public RestResult<String> delete(@PathVariable String id) {
        biz.delete(id);
        return RestResult.success("删除成功");
    }



    /**
     * 查询线外质检返工表列表（不分页）
     *
     * @param queryQualityInspectionReworkVo 查询线外质检返工表vo
     * @return 线外质检返工表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询线外质检返工表列表")
    public RestResult<List<QualityInspectionReworkGetVo>> queryList(@RequestBody @Valid QualityInspectionReworkQueryVo queryQualityInspectionReworkVo) {

        //1、信息转换处理
        QualityInspectionReworkQueryDto queryQualityInspectionReworkDto = QualityInspectionReworkMapper.INSTANCE.queryVo2Dto(queryQualityInspectionReworkVo);

        //2、查询处理
        List<QualityInspectionReworkViewDto> viewDtoList = service.queryList(queryQualityInspectionReworkDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QualityInspectionReworkGetVo> getVoList = QualityInspectionReworkMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询线外质检返工表详情
     *
     * @param id 线外质检返工表ID
     * @return 线外质检返工表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据线外质检返工表ID查询线外质检返工表详情")
    public RestResult<QualityInspectionReworkGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        QualityInspectionReworkViewDto viewQualityInspectionReworkDto = service.queryById(id);
        if (viewQualityInspectionReworkDto == null) {
            return RestResult.success(null);
        }

        QualityInspectionReworkGetVo getQualityInspectionReworkVo = QualityInspectionReworkMapper.INSTANCE.viewDto2Vo(viewQualityInspectionReworkDto);
        return RestResult.success(getQualityInspectionReworkVo);
    }

}
