package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.mapper.DataDictionaryDetailMapper;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.service.DataDictionaryDetailService;
import com.cnatii.mom.data.vo.input.DataDictionaryDetailPostVo;
import com.cnatii.mom.data.vo.input.DataDictionaryDetailPutVo;
import com.cnatii.mom.data.vo.output.CommonSelectVo;
import com.cnatii.mom.data.vo.output.DataDictionaryDetailGetVo;
import com.cnatii.mom.data.vo.query.DataDictionaryDetailQueryVo;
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
 * 数据字典详情表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/dataDictionaryDetail")
@Tag(name = "数据字典详情表")
public class DataDictionaryDetailController {

    private final DataDictionaryDetailBiz biz;

    private final DataDictionaryDetailService service;

    @Autowired(required = false)
    public DataDictionaryDetailController(DataDictionaryDetailBiz biz, DataDictionaryDetailService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成数据字典详情表
     *
     * @param postDataDictionaryDetailVo 生成数据字典详情表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增数据字典详情表")
    public RestResult<String> add(@RequestBody @Valid DataDictionaryDetailPostVo postDataDictionaryDetailVo) {
        log.info("OutDataDictionaryDetailController#add,请求参数信息为postDataDictionaryDetailVo:{}", JsonUtils.toJsonString(postDataDictionaryDetailVo));

        // 1、新增处理
        DataDictionaryDetailAddDto addDto = DataDictionaryDetailMapper.INSTANCE.postVo2Dto(postDataDictionaryDetailVo);
        addDto.setDefaultFlag(Boolean.FALSE);

        Boolean addFlg = service.insertDetail(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新数据字典详情表
     *
     * @param putDataDictionaryDetailVo 更新数据字典详情表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新数据字典详情表")
    public RestResult<String> update(@RequestBody @Valid DataDictionaryDetailPutVo putDataDictionaryDetailVo) {
        log.info("OutDataDictionaryDetailController#update,请求参数信息为putDataDictionaryDetailVo:{}", JsonUtils.toJsonString(putDataDictionaryDetailVo));

        // 1、更新处理
        DataDictionaryDetailModifyDto modifyDto = DataDictionaryDetailMapper.INSTANCE.putVo2Dto(putDataDictionaryDetailVo);

        Boolean updateFlg = service.updateDetail(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除数据字典详情表
     *
     * @param id 数据字典详情表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除数据字典详情表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("OutDataDictionaryDetailController#delete,请求参数信息为id:{}", id);

//        DpsUser user=SecurityUtils.getUser();
//        log.info("OutDataDictionaryDetailController#delete,操作用户信息,用户id:{},用户name:{},租户code",user.getAccountId(),user.getUserName(),user.getTenantId());

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询数据字典详情表列表
     *
     * @param queryDataDictionaryDetailVo 查询数据字典详情表vo
     * @return 数据字典详情表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询数据字典详情表列表")
    public RestResult<List<DataDictionaryDetailGetVo>> queryPage(@RequestBody @Valid DataDictionaryDetailQueryVo queryDataDictionaryDetailVo) {
        log.info("OutDataDictionaryDetailController#queryPage,请求参数信息为queryDataDictionaryDetailVo:{}", JsonUtils.toJsonString(queryDataDictionaryDetailVo));

        //1、信息转换处理
        DataDictionaryDetailQueryDto queryDataDictionaryDetailDto = DataDictionaryDetailMapper.INSTANCE.queryVo2Dto(queryDataDictionaryDetailVo);

        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryDataDictionaryDetailDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        PageInfo<DataDictionaryDetailViewDto> pageInfo = biz.queryDataDictionaryDetailPage(queryDataDictionaryDetailDto);

        List<DataDictionaryDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DataDictionaryDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询数据字典详情表列表（不分页）
     *
     * @param queryDataDictionaryDetailVo 查询数据字典详情表vo
     * @return 数据字典详情表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询数据字典详情表列表")
    public RestResult<List<DataDictionaryDetailGetVo>> queryList(@RequestBody @Valid DataDictionaryDetailQueryVo queryDataDictionaryDetailVo) {
        log.info("OutDataDictionaryDetailController#queryList,请求参数信息为queryDataDictionaryDetailVo:{}", JsonUtils.toJsonString(queryDataDictionaryDetailVo));

        //1、信息转换处理
        DataDictionaryDetailQueryDto queryDataDictionaryDetailDto = DataDictionaryDetailMapper.INSTANCE.queryVo2Dto(queryDataDictionaryDetailVo);
        //默认按照顺序字段正序排序
        queryDataDictionaryDetailDto.setSortColumn("+dictSort");
        //2、校验租户
//        DpsUser user=SecurityUtils.getUser();
//        if(user!=null){
//        queryDataDictionaryDetailDto.setTenantId(user.getTenantId());
//        }

        //3、查询处理
        List<DictionaryDetail> viewDtoList = biz.queryList(queryDataDictionaryDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DataDictionaryDetailGetVo> getVoList = DataDictionaryDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 通过字典主键查询字典详情列表
     *
     * @param dictId dict id
     * @return {@link RestResult}<{@link List}<{@link DataDictionaryDetailGetVo}>>
     */
    @GetMapping("/queryByDict/{dictId}")
    @Operation(summary = "根据字典主键查询字典详情列表")
    public RestResult<List<DataDictionaryDetailGetVo>> queryListByDictId(@PathVariable("dictId") String dictId) {
        log.info("OutDataDictionaryDetailController#queryListByDictId,请求参数信息为dictId:{}", dictId);
        List<DictionaryDetail> viewDtoList = getDictDetail(dictId, null);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DataDictionaryDetailGetVo> getVoList = DataDictionaryDetailMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 通过字典主键获取字典详情列表
     *
     * @param dictId     dict id
     * @param sortColumn 排序列
     * @return {@link List}<{@link DictionaryDetail}>
     */
    private List<DictionaryDetail> getDictDetail(String dictId, String sortColumn) {
        DataDictionaryDetailQueryDto queryDataDictionaryDetailDto = new DataDictionaryDetailQueryDto();
        queryDataDictionaryDetailDto.setDictionaryCode(dictId);
        if (StrUtil.isBlank(sortColumn)) {
            queryDataDictionaryDetailDto.setSortColumn("+dictSort");
        }else {
            queryDataDictionaryDetailDto.setSortColumn(sortColumn);
        }
        //3、查询处理
        return biz.queryList(queryDataDictionaryDetailDto);
    }

    /**
     * 根据字典主键查询字典详情并转换为下拉框指定格式
     *
     * @param queryVo dict id
     * @return {@link RestResult}<{@link List}<{@link CommonSelectVo}>>
     */
    @PostMapping({"/common/queryByDict"})
    @Operation(summary = "根据字段主键查询字典详情并转换为下拉指定格式")
    public RestResult<List<CommonSelectVo>> querySelectDict(@RequestBody DataDictionaryDetailQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getDictionaryCode())) {
            return RestResult.success(null);
        }
        List<DictionaryDetail> viewDtoList = getDictDetail(queryVo.getDictionaryCode(), queryVo.getSortColumn());

        List<CommonSelectVo> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DictionaryDetail detail : viewDtoList) {
                CommonSelectVo selectVo = new CommonSelectVo();
                selectVo.setCode(detail.getDictCode());
                selectVo.setName(detail.getDictName());
                returnList.add(selectVo);
            }
        }
        return RestResult.success(returnList);
    }


    /**
     *  查询字典详情并转换为下拉框指定格式(code+name拼接)
     *
     * @param queryVo 查询参数
     * @return {@link RestResult }<{@link List }<{@link CommonSelectVo }>>
     */
    @PostMapping("/common/queryDictList")
    @Operation(summary = "根据字段主键查询字典详情并转换为下拉指定格式(code+name拼接)")
    public RestResult<List<CommonSelectVo>> queryDictList(@RequestBody DataDictionaryDetailQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getDictionaryCode())) {
            return RestResult.success(null);
        }
        List<DictionaryDetail> viewDtoList = getDictDetail(queryVo.getDictionaryCode(), queryVo.getSortColumn());
        List<CommonSelectVo> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DictionaryDetail detail : viewDtoList) {
                CommonSelectVo selectVo = new CommonSelectVo();
                selectVo.setCode(detail.getDictCode());
                selectVo.setName(detail.getDictCode() + "-" + detail.getDictName());
                returnList.add(selectVo);
            }
        }
        return RestResult.success(returnList);
    }


    /**
     * 查询数据字典详情表详情
     *
     * @param id 数据字典详情表ID
     * @return 数据字典详情表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据数据字典详情表ID查询数据字典详情表详情")
    public RestResult<DataDictionaryDetailGetVo> queryById(@PathVariable String id) {
        log.info("OutDataDictionaryDetailController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DictionaryDetail viewDictionaryDetailDto = biz.queryById(id);
        if (viewDictionaryDetailDto == null) {
            return RestResult.success(null);
        }

        DataDictionaryDetailGetVo getDataDictionaryDetailVo = DataDictionaryDetailMapper.INSTANCE.entity2Vo(viewDictionaryDetailDto);
        return RestResult.success(getDataDictionaryDetailVo);
    }

    /**
     * 查询字典详情远程调用
     *
     * @param queryDto 查询dto
     * @return 字典详情数据
     */
    @PostMapping(value = "/queryHttpByModel")
    public RestResult<DataDictionaryDetailViewDto> queryHttpByModel(@RequestBody DataDictionaryDetailQueryDto queryDto) {
        DictionaryDetail dictionaryDetail = biz.queryByModel(queryDto);

        if (dictionaryDetail == null) {
            return null;
        }

        return RestResult.success(DataDictionaryDetailMapper.INSTANCE.entity2ViewDto(dictionaryDetail));
    }
}
