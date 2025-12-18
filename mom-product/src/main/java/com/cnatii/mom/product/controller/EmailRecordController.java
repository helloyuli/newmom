package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.product.biz.EmailRecordBiz;
import com.cnatii.mom.common.product.dto.add.EmailRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.EmailRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.EmailRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.EmailRecordViewDto;
import com.cnatii.mom.product.entity.EmailRecord;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.EmailRecordMapper;
import com.cnatii.mom.product.service.EmailRecordService;
import com.cnatii.mom.product.vo.input.EmailRecordPostVo;
import com.cnatii.mom.product.vo.input.EmailRecordPutVo;
import com.cnatii.mom.product.vo.output.EmailRecordGetVo;
import com.cnatii.mom.product.vo.query.EmailRecordQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 采购订单邮件记录表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/email-record")
@Tag(name = "采购订单邮件记录表")
public class EmailRecordController {

    private final EmailRecordBiz biz;

    private final EmailRecordService service;

    @Autowired(required = false)
    public EmailRecordController(EmailRecordBiz biz, EmailRecordService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成采购订单邮件记录表
     *
     * @param postEmailRecordVo 生成采购订单邮件记录表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增采购订单邮件记录表")
    public RestResult<String> add(@RequestBody @Valid EmailRecordPostVo postEmailRecordVo) {

        // 1、新增处理
        EmailRecordAddDto addDto = EmailRecordMapper.INSTANCE.postVo2Dto(postEmailRecordVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新采购订单邮件记录表
     *
     * @param putEmailRecordVo 更新采购订单邮件记录表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新采购订单邮件记录表")
    public RestResult<String> update(@RequestBody @Valid EmailRecordPutVo putEmailRecordVo) {

        // 1、更新处理
        EmailRecordModifyDto modifyDto = EmailRecordMapper.INSTANCE.putVo2Dto(putEmailRecordVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除采购订单邮件记录表
     *
     * @param id 采购订单邮件记录表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除采购订单邮件记录表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询采购订单邮件记录表列表
     *
     * @param queryEmailRecordVo 查询采购订单邮件记录表vo
     * @return 采购订单邮件记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询采购订单邮件记录表列表")
    public RestResult<List<EmailRecordGetVo>> queryPage(@RequestBody @Valid EmailRecordQueryVo queryEmailRecordVo) {

        //1、信息转换处理
        EmailRecordQueryDto queryEmailRecordDto = EmailRecordMapper.INSTANCE.queryVo2Dto(queryEmailRecordVo);

        //2、查询处理
        PageInfo<EmailRecordViewDto> pageInfo = biz.queryEmailRecordPage(queryEmailRecordDto);

        List<EmailRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = EmailRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询采购订单邮件记录表列表（不分页）
     *
     * @param queryEmailRecordVo 查询采购订单邮件记录表vo
     * @return 采购订单邮件记录表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询采购订单邮件记录表列表")
    public RestResult<List<EmailRecordGetVo>> queryList(@RequestBody @Valid EmailRecordQueryVo queryEmailRecordVo) {

        //1、信息转换处理
        EmailRecordQueryDto queryEmailRecordDto = EmailRecordMapper.INSTANCE.queryVo2Dto(queryEmailRecordVo);

        //2、查询处理
        List<EmailRecord> viewDtoList = service.queryList(queryEmailRecordDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<EmailRecordGetVo> getVoList = EmailRecordMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询采购订单邮件记录表详情
     *
     * @param id 采购订单邮件记录表ID
     * @return 采购订单邮件记录表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据采购订单邮件记录表ID查询采购订单邮件记录表详情")
    public RestResult<EmailRecordGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        EmailRecord viewEmailRecordDto = biz.queryById(id);
        if (viewEmailRecordDto == null) {
            return RestResult.success(null);
        }

        EmailRecordGetVo getEmailRecordVo = EmailRecordMapper.INSTANCE.entity2Vo(viewEmailRecordDto);
        return RestResult.success(getEmailRecordVo);
    }

    /**
     * 导出采购订单邮件记录表详情
     *
     * @param param 导出采购订单邮件记录表详情
     *
     */
    @PostMapping("/export")
    @Operation(summary = "导出采购订单邮件记录表详情")
    public void export(@RequestBody @Valid EmailRecordQueryVo param, HttpServletResponse response) {
        service.export( EmailRecordMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 最近联系人查询
     *
     * @param queryEmailRecordVo 查询采购订单邮件记录表vo
     * @return 采购订单邮件记录表列表
     */
    @PostMapping("/queryRecentContacts")
    @Operation(summary = "最近联系人查询")
    public RestResult<List<EmailRecordGetVo>> queryRecentContacts(@RequestBody @Valid EmailRecordQueryVo queryEmailRecordVo) {

        //1、信息转换处理
        EmailRecordQueryDto queryEmailRecordDto = EmailRecordMapper.INSTANCE.queryVo2Dto(queryEmailRecordVo);

        //2、查询处理
        PageInfo<EmailRecordViewDto> pageInfo = service.queryRecentContacts(queryEmailRecordDto);

        List<EmailRecordGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = EmailRecordMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 发送电子邮件确认
     *
     * @param postEmailRecordVo 邮件信息Vo
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/05/16 17:15:43
     */
    @RepeatSubmit
    @PutMapping("/sendingEmailConfirm")
    @Operation(summary = "发送电子邮件确认")
    public RestResult<String> sendingEmailConfirm(@RequestBody @Valid EmailRecordPostVo postEmailRecordVo) {
        log.info("EmailRecordControllerAdd##sendingEmailConfirm{}", postEmailRecordVo);
        // 1、新增处理
        EmailRecordAddDto addDto = EmailRecordMapper.INSTANCE.postVo2Dto(postEmailRecordVo);

        Boolean addFlg = service.sendingEmailConfirm(addDto);

        return addFlg ? RestResult.success("发送成功") : RestResult.fail("发送失败");
    }

}
