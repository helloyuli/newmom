package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.SewingPickMaterialQueryDto;
import com.cnatii.mom.pdm.biz.SewingPickMaterialBiz;
import com.cnatii.mom.pdm.entity.SewingPickMaterial;
import com.cnatii.mom.pdm.mapper.SewingPickMaterialMapper;
import com.cnatii.mom.pdm.service.SewingPickMaterialService;
import com.cnatii.mom.pdm.vo.input.SewingPickMaterialPostVo;
import com.cnatii.mom.pdm.vo.output.SewingPickMaterialGetVo;
import com.cnatii.mom.pdm.vo.output.SewingPickTaskGetVo;
import com.cnatii.mom.pdm.vo.query.SewingPickMaterialQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 领料缝制表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/sewing-pick-material")
@Tag(name = "领料缝制表")
public class OutSewingPickMaterialController {

    private final SewingPickMaterialBiz biz;
    private final SewingPickMaterialService service;

    @Autowired(required = false)
    public OutSewingPickMaterialController(SewingPickMaterialBiz biz, SewingPickMaterialService service) {
        this.biz = biz;
        this.service = service;
    }





    /**
     * 生成领料缝制表
     *
     * @param postSewingPickMaterialVoList 生成领料缝制表voList
     * @return 新增结果
     */
    @PostMapping("/receive")
    @Operation(summary = "领料缝制领取额-领料缝制表")
    public RestResult<String> receive(@RequestBody @Valid List<SewingPickMaterialPostVo> postSewingPickMaterialVoList) {

        Boolean addFlg = service.receive(postSewingPickMaterialVoList);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 根据条件查询领料缝制表列表
     *
     * @param querySewingPickMaterialVo 查询领料缝制表vo
     * @return 领料缝制表列表
     */
    @PostMapping("/queryListByBarcodeId")
    @Operation(summary = "根据条件查询领料缝制表列表")
    public RestResult<List<SewingPickMaterialGetVo>> queryListByBarcodeId(@RequestBody @Valid SewingPickMaterialQueryVo querySewingPickMaterialVo) {

        if (StrUtil.isBlank(querySewingPickMaterialVo.getModelBarcodeId())){
            throw new ServiceException("款条码主键不能为空");
        }

        //2、查询处理
        List<SewingPickMaterial> viewDtoList = biz.queryList(SewingPickMaterialQueryDto.builder().modelBarcodeId(querySewingPickMaterialVo.getModelBarcodeId()).build());

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SewingPickMaterialGetVo> getVoList = SewingPickMaterialMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 扫码款条码-查询当前条码状态数据
     *
     * @param queryVo 查询VO
     * @return 新增结果
     */
    @PostMapping("/queryTaskPickDetailByBarCodeId")
    @Operation(summary = "扫码款条码-查询当前条码状态数据")
    public RestResult<List<SewingPickTaskGetVo>> queryTaskPickDetailByBarCodeId(@RequestBody @Valid SewingPickMaterialQueryVo queryVo) {
        //校验id是否为空字符串
//        if (StrUtil.isBlank(queryVo.getModelBarcodeId())){
//            throw new ServiceException("款条码主键未传");
//        }

        return RestResult.success(service.queryTaskPickDetailByBarcodeId(queryVo));
    }


    /**
     * 分配员工
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/12/03 08:56:32
     */
    @PostMapping("/assignEmployees")
    @Operation(summary = "缝制领料-分配员工(支持批量)")
    public RestResult<String> assignEmployees(@RequestBody @Valid SewingPickMaterialQueryVo queryVo) {
        //校验id是否为空字符串
        if (StrUtil.isBlank(queryVo.getModelBarcodeId()) && CollUtil.isEmpty(queryVo.getModelBarcodeIdList())){
            throw new ServiceException("款条码主键未传");
        }
        return RestResult.success(service.assignEmployees(queryVo)? "分配成功" : "分配失败");
    }

    /**
     * 分配员工
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/12/03 08:56:32
     */
    @PostMapping("/batchClearing")
    @Operation(summary = "批量清空员工分配")
    public RestResult<String> batchClearing(@RequestBody @Valid SewingPickMaterialQueryVo queryVo) {
        //校验id是否为空字符串
        if (StrUtil.isBlank(queryVo.getModelBarcodeId()) && CollUtil.isEmpty(queryVo.getModelBarcodeIdList())){
            throw new ServiceException("款条码主键未传");
        }
        return RestResult.success(service.batchClearing(queryVo)? "操作成功" : "操作失败");
    }

}
