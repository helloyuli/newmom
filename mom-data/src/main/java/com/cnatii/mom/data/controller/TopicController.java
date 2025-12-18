package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.TopicMapper;
import com.cnatii.mom.data.service.TopicService;
import com.cnatii.mom.data.vo.input.TopicPostVo;
import com.cnatii.mom.data.vo.input.TopicPutVo;
import com.cnatii.mom.data.vo.output.CommonSelectVo;
import com.cnatii.mom.data.vo.output.TopicGetVo;
import com.cnatii.mom.data.vo.query.TopicQueryVo;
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
 * 业务板块库 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/topic")
@Tag(name = "主题")
public class TopicController {


    private final TopicService service;

    @Autowired(required = false)
    public TopicController(TopicService service) {
        this.service = service;
    }


    /**
     * 生成业务板块库
     *
     * @param postTopicVo 生成业务板块库vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增主题")
    public RestResult<String> add(@RequestBody @Valid TopicPostVo postTopicVo) {
        log.info("TopicController#add,请求参数信息为postTopicVo:{}", JsonUtils.toJsonString(postTopicVo));

        // 1、新增处理
        DataTopicAddDto addDto = TopicMapper.INSTANCE.postVo2Dto(postTopicVo);
        addDto.setSource(Source.INSERT.getCode());

        Boolean addFlg = service.insertTopic(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新业务板块库
     *
     * @param putTopicVo 更新业务板块库vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "修改主题")
    public RestResult<String> update(@RequestBody @Valid TopicPutVo putTopicVo) {
        log.info("TopicController#update,请求参数信息为putTopicVo:{}", JsonUtils.toJsonString(putTopicVo));

        // 1、更新处理
        DataTopicModifyDto modifyDto = TopicMapper.INSTANCE.putVo2Dto(putTopicVo);


        Boolean updateFlg = service.updateTopic(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除业务板块库
     *
     * @param id 业务板块库Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除主题")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("TopicController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.deleteTopic(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询业务板块库列表
     *
     * @param queryTopicVo 查询业务板块库vo
     * @return 业务板块库列表
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询主题")
    public RestResult<List<TopicGetVo>> queryPage(@RequestBody @Valid TopicQueryVo queryTopicVo) {
        log.info("TopicController#queryPage,请求参数信息为queryTopicVo:{}", JsonUtils.toJsonString(queryTopicVo));

        //1、信息转换处理
        DataTopicQueryDto queryTopicDto = TopicMapper.INSTANCE.queryVo2Dto(queryTopicVo);
        queryTopicDto.setSortColumn("+sort");
        //2、校验租户

        //3、查询处理
        PageInfo<DataTopicViewDto> pageInfo = service.queryPage(queryTopicDto);

        List<TopicGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = TopicMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询业务板块库列表（不分页）
     *
     * @param queryTopicVo 查询业务板块库vo
     * @return 业务板块库列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "列表查询主题")
    public RestResult<List<TopicGetVo>> queryList(@RequestBody @Valid TopicQueryVo queryTopicVo) {
        log.info("TopicController#queryList,请求参数信息为queryTopicVo:{}", JsonUtils.toJsonString(queryTopicVo));

        //1、信息转换处理
        DataTopicQueryDto queryTopicDto = TopicMapper.INSTANCE.queryVo2Dto(queryTopicVo);
        queryTopicDto.setSortColumn("+sort");
        //2、校验租户

        //3、查询处理
        List<DataTopicViewDto> viewDtoList = service.queryList(queryTopicDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<TopicGetVo> getVoList = TopicMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询业务板块库详情
     *
     * @param id 业务板块库ID
     * @return 业务板块库信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据主键查询主题")
    public RestResult<TopicGetVo> queryById(@PathVariable String id) {
        log.info("TopicController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        DataTopicViewDto dataTopicViewDto = service.queryById(id);
        if (dataTopicViewDto == null) {
            return RestResult.success(null);
        }

        TopicGetVo getTopicVo = TopicMapper.INSTANCE.viewDto2Vo(dataTopicViewDto);
        return RestResult.success(getTopicVo);
    }

    /**
     * 主题下拉框接口
     *
     * @return {@link RestResult}<{@link CommonSelectVo}>
     */
    @PostMapping("/commonSelect/queryList")
    @Operation(summary = "主题下拉框接口")
    public RestResult<List<CommonSelectVo>> querySelectList(@RequestBody @Valid TopicQueryVo queryTopicVo) {
        DataTopicQueryDto dataTopicQueryDto = TopicMapper.INSTANCE.queryVo2Dto(queryTopicVo);
        dataTopicQueryDto.setSortColumn("+sort");
        List<DataTopicViewDto> viewDtoList = service.queryList(dataTopicQueryDto);
        List<CommonSelectVo> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DataTopicViewDto viewDto : viewDtoList) {
                CommonSelectVo tmpVo = new CommonSelectVo();
                tmpVo.setCode(viewDto.getId());
                tmpVo.setName(viewDto.getName());
                returnList.add(tmpVo);
            }
        }
        return RestResult.success(returnList);
    }

}
