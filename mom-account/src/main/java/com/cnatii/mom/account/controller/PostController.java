package com.cnatii.mom.account.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.account.biz.PostBiz;
import com.cnatii.mom.account.entity.Post;
import com.cnatii.mom.account.mapper.PageMapper;
import com.cnatii.mom.account.mapper.PostMapper;
import com.cnatii.mom.account.vo.input.PostPostVo;
import com.cnatii.mom.account.vo.input.PostPutVo;
import com.cnatii.mom.account.vo.output.PostGetVo;
import com.cnatii.mom.account.vo.query.PostQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountPostAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountPostModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountPostQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountPostViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.json.utils.JsonUtils;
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
 * 岗位 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/post")
@Tag(name = "岗位")
public class PostController {

    private final PostBiz biz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Autowired(required = false)
    public PostController(PostBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成岗位
     *
     * @param postAccountPostVo 生成岗位vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增岗位")
    public RestResult<String> add(@RequestBody @Valid PostPostVo postAccountPostVo) {
        log.info("AccountPostController#add,请求参数信息为postAccountPostVo:{}", JsonUtils.toJsonString(postAccountPostVo));

        // 1、新增处理
        AccountPostAddDto addDto = PostMapper.INSTANCE.postVo2Dto(postAccountPostVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新岗位
     *
     * @param putAccountPostVo 更新岗位vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新岗位")
    public RestResult<String> update(@RequestBody @Valid PostPutVo putAccountPostVo) {
        log.info("AccountPostController#update,请求参数信息为putAccountPostVo:{}", JsonUtils.toJsonString(putAccountPostVo));

        // 1、更新处理
        AccountPostModifyDto modifyDto = PostMapper.INSTANCE.putVo2Dto(putAccountPostVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除岗位
     *
     * @param id 岗位Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除岗位")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("AccountPostController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询岗位列表
     *
     * @param queryAccountPostVo 查询岗位vo
     * @return 岗位列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询岗位列表")
    public RestResult<List<PostGetVo>> queryPage(@RequestBody @Valid PostQueryVo queryAccountPostVo) {
        log.info("AccountPostController#queryPage,请求参数信息为queryAccountPostVo:{}", JsonUtils.toJsonString(queryAccountPostVo));

        //1、信息转换处理
        AccountPostQueryDto queryAccountPostDto = PostMapper.INSTANCE.queryVo2Dto(queryAccountPostVo);

        //2、查询处理
        PageInfo<AccountPostViewDto> pageInfo = biz.queryAccountPostPage(queryAccountPostDto);

        List<PostGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PostMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        if (CollUtil.isEmpty(getVoList)) {
            return RestResult.success(getVoList, page);
        }

        // 3.根据机构编码查询机构名称
        for (PostGetVo getVo : getVoList) {
            if (StrUtil.isBlank(getVo.getAgencyCode())) {
                continue;
            }

            // 查询机构对应数据字典内容
            DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder()
                    .dictCode(getVo.getAgencyCode())
                    .dictionaryCode(SelectDataSource.AGENCY_TYPE.getCode())
                    .build();
            DataDictionaryDetailViewDto dictDetailDto = dataDictionaryDetailClient.queryByModel(queryDto);

            if (dictDetailDto == null) {
                continue;
            }
            getVo.setAgencyName(dictDetailDto.getDictName());
        }

        // 4.返回处理后信息内容
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询岗位列表（不分页）
     *
     * @param queryAccountPostVo 查询岗位vo
     * @return 岗位列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询岗位列表")
    public RestResult<List<PostGetVo>> queryList(@RequestBody @Valid PostQueryVo queryAccountPostVo) {
        log.info("AccountPostController#queryList,请求参数信息为queryAccountPostVo:{}", JsonUtils.toJsonString(queryAccountPostVo));

        //1、信息转换处理
        AccountPostQueryDto queryAccountPostDto = PostMapper.INSTANCE.queryVo2Dto(queryAccountPostVo);

        //2、查询处理
        List<Post> viewDtoList = biz.queryList(queryAccountPostDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<PostGetVo> getVoList = PostMapper.INSTANCE.entityList2VoList(viewDtoList);

        // 3.根据机构编码查询机构名称
        for (PostGetVo postGetVo : getVoList) {
            if (StrUtil.isBlank(postGetVo.getAgencyCode())) {
                continue;
            }

            // 查询机构对应数据字典内容
            DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder()
                    .dictCode(postGetVo.getAgencyCode())
                    .dictionaryCode(SelectDataSource.AGENCY_TYPE.getCode())
                    .build();
            DataDictionaryDetailViewDto dictDetailDto = dataDictionaryDetailClient.queryByModel(queryDto);

            if (dictDetailDto == null) {
                continue;
            }
            postGetVo.setAgencyName(dictDetailDto.getDictName());
        }

        return RestResult.success(getVoList);
    }


    /**
     * 查询岗位详情
     *
     * @param id 岗位ID
     * @return 岗位信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据岗位ID查询岗位详情")
    public RestResult<PostGetVo> queryById(@PathVariable String id) {
        log.info("AccountPostController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        Post viewPostDto = biz.queryById(id);
        if (viewPostDto == null) {
            return RestResult.success(null);
        }

        PostGetVo getAccountPostVo = PostMapper.INSTANCE.entity2Vo(viewPostDto);

        // 2.根据机构编码查询机构名称
        if (StrUtil.isBlank(getAccountPostVo.getAgencyCode())) {
            return RestResult.success(getAccountPostVo);
        }

        // 查询机构对应数据字典内容
        DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder()
                .dictCode(getAccountPostVo.getAgencyCode())
                .dictionaryCode(SelectDataSource.AGENCY_TYPE.getCode())
                .build();
        DataDictionaryDetailViewDto dictDetailDto = dataDictionaryDetailClient.queryByModel(queryDto);

        if (dictDetailDto == null) {
            return RestResult.success(getAccountPostVo);
        }

        getAccountPostVo.setAgencyName(dictDetailDto.getDictName());
        return RestResult.success(getAccountPostVo);
    }
}