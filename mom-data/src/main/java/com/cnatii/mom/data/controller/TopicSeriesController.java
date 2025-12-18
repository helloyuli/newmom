package com.cnatii.mom.data.controller;

/**
 * <p>
 * 主题系列关联表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
//@Slf4j
//@RestController
//@Validated
//@RequestMapping("/topic-series")
//@Tag(name = "主题系列关联表")
public class TopicSeriesController {
//
//    private final TopicSeriesBiz biz;
//
//    @Autowired(required = false)
//    public TopicSeriesController(TopicSeriesBiz biz) {
//        this.biz = biz;
//    }
//
//
//    /**
//     * 生成主题系列关联表
//     *
//     * @param postTopicSeriesVo 生成主题系列关联表vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增主题系列关联表")
//    public RestResult<?> add(@RequestBody @Valid TopicSeriesPostVo postTopicSeriesVo) {
//        log.info("TopicSeriesController#add,请求参数信息为postTopicSeriesVo:{}", JsonUtils.toJsonString(postTopicSeriesVo));
//
//        // 1、新增处理
//        TopicSeriesAddDto addDto = TopicSeriesMapper.INSTANCE.postVo2Dto(postTopicSeriesVo);
//
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//
//
//    /**
//     * 更新主题系列关联表
//     *
//     * @param putTopicSeriesVo 更新主题系列关联表vo
//     * @return 更新结果
//     */
//    @PutMapping("/update")
//    @Operation(summary = "更新主题系列关联表")
//    public RestResult<?> update(@RequestBody @Valid TopicSeriesPutVo putTopicSeriesVo) {
//        log.info("TopicSeriesController#update,请求参数信息为putTopicSeriesVo:{}", JsonUtils.toJsonString(putTopicSeriesVo));
//
//        // 1、更新处理
//        TopicSeriesModifyDto modifyDto = TopicSeriesMapper.INSTANCE.putVo2Dto(putTopicSeriesVo);
//
//
//        Boolean updateFlg = biz.update(modifyDto);
//
//        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//    }
//
//
//    /**
//     * 删除主题系列关联表
//     *
//     * @param id 主题系列关联表Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除主题系列关联表")
//    public RestResult<?> delete(@PathVariable String id) {
//        log.info("TopicSeriesController#delete,请求参数信息为id:{}", id);
//
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }
//
//
//    /**
//     * 分页查询主题系列关联表列表
//     *
//     * @param queryTopicSeriesVo 查询主题系列关联表vo
//     * @return 主题系列关联表列表
//     */
//    @PostMapping("/page")
//    @Operation(summary = "根据条件分页查询主题系列关联表列表")
//    public RestResult<List<TopicSeriesGetVo>> queryPage(@RequestBody @Valid TopicSeriesQueryVo queryTopicSeriesVo) {
//        log.info("TopicSeriesController#queryPage,请求参数信息为queryTopicSeriesVo:{}", JsonUtils.toJsonString(queryTopicSeriesVo));
//
//        //1、信息转换处理
//        TopicSeriesQueryDto queryTopicSeriesDto = TopicSeriesMapper.INSTANCE.queryVo2Dto(queryTopicSeriesVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        PageInfo<TopicSeriesViewDto> pageInfo = biz.queryTopicSeriesPage(queryTopicSeriesDto);
//
//        List<TopicSeriesGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = TopicSeriesMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }
//
//
//    /**
//     * 查询主题系列关联表列表（不分页）
//     *
//     * @param queryTopicSeriesVo 查询主题系列关联表vo
//     * @return 主题系列关联表列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询主题系列关联表列表")
//    public RestResult<List<TopicSeriesGetVo>> queryList(@RequestBody @Valid TopicSeriesQueryVo queryTopicSeriesVo) {
//        log.info("TopicSeriesController#queryList,请求参数信息为queryTopicSeriesVo:{}", JsonUtils.toJsonString(queryTopicSeriesVo));
//
//        //1、信息转换处理
//        TopicSeriesQueryDto queryTopicSeriesDto = TopicSeriesMapper.INSTANCE.queryVo2Dto(queryTopicSeriesVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        List<TopicSeries> viewDtoList = biz.queryList(queryTopicSeriesDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<TopicSeriesGetVo> getVoList = TopicSeriesMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }
//
//
//    /**
//     * 查询主题系列关联表详情
//     *
//     * @param id 主题系列关联表ID
//     * @return 主题系列关联表信息
//     */
//    @GetMapping("/queryById/{id}")
//    @Operation(summary = "根据主题系列关联表ID查询主题系列关联表详情")
//    public RestResult<TopicSeriesGetVo> queryById(@PathVariable String id) {
//        log.info("TopicSeriesController#queryById,请求参数信息为id:{}", id);
//
//        //1、查询处理
//        TopicSeries viewTopicSeriesDto = biz.queryById(id);
//        if (viewTopicSeriesDto == null) {
//            return RestResult.success(null);
//        }
//
//        TopicSeriesGetVo getTopicSeriesVo = TopicSeriesMapper.INSTANCE.entity2Vo(viewTopicSeriesDto);
//        return RestResult.success(getTopicSeriesVo);
//    }

}
