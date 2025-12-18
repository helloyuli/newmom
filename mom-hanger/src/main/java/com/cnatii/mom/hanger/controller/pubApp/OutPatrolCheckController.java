package com.cnatii.mom.hanger.controller.pubApp;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckAddDto;
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckBadAddDto;
import com.cnatii.mom.common.hanger.dto.modify.PatrolCheckModifyDto;
import com.cnatii.mom.common.hanger.dto.query.PatrolCheckQueryDto;
import com.cnatii.mom.common.hanger.dto.view.PatrolCheckViewDto;
import com.cnatii.mom.hanger.biz.PatrolCheckBadBiz;
import com.cnatii.mom.hanger.biz.PatrolCheckBiz;
import com.cnatii.mom.hanger.entity.PatrolCheckBad;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.PatrolCheckBadMapper;
import com.cnatii.mom.hanger.mapper.PatrolCheckMapper;
import com.cnatii.mom.hanger.service.PatrolCheckService;
import com.cnatii.mom.hanger.vo.input.PatrolCheckAuditVo;
import com.cnatii.mom.hanger.vo.input.PatrolCheckPostVo;
import com.cnatii.mom.hanger.vo.input.PatrolCheckPutVo;
import com.cnatii.mom.hanger.vo.output.PatrolCheckBadGetVo;
import com.cnatii.mom.hanger.vo.output.PatrolCheckGetVo;
import com.cnatii.mom.hanger.vo.query.PatrolCheckQueryVo;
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

/**
 * <p>
 * 车缝巡检前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/patrol-check")
@Tag(name = "车缝巡检")
public class OutPatrolCheckController {

    @Resource
    private PatrolCheckService patrolCheckService;
    @Resource
    private PatrolCheckBadBiz badBiz;
    private final PatrolCheckBiz biz;

    @Autowired(required = false)
    public OutPatrolCheckController(PatrolCheckBiz biz) {
        this.biz = biz;
    }

    /**
     * 生成
     *
     * @param postPatrolCheckVo 生成vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增")
    public RestResult<String> add(@RequestBody @Valid PatrolCheckPostVo postPatrolCheckVo) {
        // 1、新增处理
        PatrolCheckAddDto addDto = PatrolCheckMapper.INSTANCE.postVo2Dto(postPatrolCheckVo);
        List<PatrolCheckBadAddDto> badAddDtoList = PatrolCheckBadMapper.INSTANCE.postListVo2Dto(postPatrolCheckVo.getBadList());
        patrolCheckService.add(addDto, badAddDtoList);
        return RestResult.success("新增成功");
    }


    /**
     * 更新
     *
     * @param putPatrolCheckVo 更新vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新")
    public RestResult<String> update(@RequestBody @Valid PatrolCheckPutVo putPatrolCheckVo) {

        // 1、更新处理
        PatrolCheckModifyDto modifyDto = PatrolCheckMapper.INSTANCE.putVo2Dto(putPatrolCheckVo);
        List<PatrolCheckBadAddDto> badAddDtoList = PatrolCheckBadMapper.INSTANCE.postListVo2Dto(putPatrolCheckVo.getBadList());
        patrolCheckService.update(modifyDto, badAddDtoList);
        return RestResult.success("更新成功");
    }

    /**
     * 修改状态
     */
    @PutMapping("/updateStatus")
    @Operation(summary = "修改状态")
    public RestResult<String> updateStatus(@RequestBody @Valid PatrolCheckAuditVo patrolCheckAuditVo) {

        Boolean updateFlg = patrolCheckService.updateStatus(patrolCheckAuditVo);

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

        Boolean deleteFlg = patrolCheckService.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询列表
     *
     * @param queryPatrolCheckVo 查询vo
     * @return 列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询列表")
    public RestResult<List<PatrolCheckGetVo>> queryPage(@RequestBody @Valid PatrolCheckQueryVo queryPatrolCheckVo) {

        //1、信息转换处理
        PatrolCheckQueryDto queryPatrolCheckDto = PatrolCheckMapper.INSTANCE.queryVo2Dto(queryPatrolCheckVo);

        //2、查询处理
        PageInfo<PatrolCheckViewDto> pageInfo = biz.queryPatrolCheckPage(queryPatrolCheckDto);

        List<PatrolCheckGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PatrolCheckMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            List<String> idList = getVoList.stream().map(PatrolCheckGetVo::getId).toList();
            List<PatrolCheckBad> badList = badBiz.list(new LambdaQueryWrapper<PatrolCheckBad>()
                    .in(PatrolCheckBad::getCheckId, idList));
            List<PatrolCheckBadGetVo> badGetVos = PatrolCheckBadMapper.INSTANCE.entityList2VoList(badList);
            for (PatrolCheckGetVo patrolCheckGetVo : getVoList) {
                patrolCheckGetVo.setBadList(badGetVos.stream().filter(s -> s.getCheckId().equals(patrolCheckGetVo.getId())).toList());
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
