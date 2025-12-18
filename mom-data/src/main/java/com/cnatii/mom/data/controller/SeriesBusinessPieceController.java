package com.cnatii.mom.data.controller;

/**
 * <p>
 * 系列业务板块关联表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
//@Slf4j
//@RestController
//@Validated
//@RequestMapping("/series-business-piece")
//@Tag(name = "系列业务板块关联表")
public class SeriesBusinessPieceController {
//
//    private final SeriesBusinessPieceBiz biz;
//
//    @Autowired(required = false)
//    public SeriesBusinessPieceController(SeriesBusinessPieceBiz biz) {
//        this.biz = biz;
//    }
//
//
//    /**
//     * 生成系列业务板块关联表
//     *
//     * @param postSeriesBusinessPieceVo 生成系列业务板块关联表vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增系列业务板块关联表")
//    public RestResult<?> add(@RequestBody @Valid SeriesBusinessPiecePostVo postSeriesBusinessPieceVo) {
//        log.info("SeriesBusinessPieceController#add,请求参数信息为postSeriesBusinessPieceVo:{}", JsonUtils.toJsonString(postSeriesBusinessPieceVo));
//
//        // 1、新增处理
//        SeriesBusinessPieceAddDto addDto = SeriesBusinessPieceMapper.INSTANCE.postVo2Dto(postSeriesBusinessPieceVo);
//
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//
//
//    /**
//     * 更新系列业务板块关联表
//     *
//     * @param putSeriesBusinessPieceVo 更新系列业务板块关联表vo
//     * @return 更新结果
//     */
//    @PutMapping("/update")
//    @Operation(summary = "更新系列业务板块关联表")
//    public RestResult<?> update(@RequestBody @Valid SeriesBusinessPiecePutVo putSeriesBusinessPieceVo) {
//        log.info("SeriesBusinessPieceController#update,请求参数信息为putSeriesBusinessPieceVo:{}", JsonUtils.toJsonString(putSeriesBusinessPieceVo));
//
//        // 1、更新处理
//        SeriesBusinessPieceModifyDto modifyDto = SeriesBusinessPieceMapper.INSTANCE.putVo2Dto(putSeriesBusinessPieceVo);
//
//
//        Boolean updateFlg = biz.update(modifyDto);
//
//        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//    }
//
//
//    /**
//     * 删除系列业务板块关联表
//     *
//     * @param id 系列业务板块关联表Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除系列业务板块关联表")
//    public RestResult<?> delete(@PathVariable String id) {
//        log.info("SeriesBusinessPieceController#delete,请求参数信息为id:{}", id);
//
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }
//
//
//    /**
//     * 分页查询系列业务板块关联表列表
//     *
//     * @param querySeriesBusinessPieceVo 查询系列业务板块关联表vo
//     * @return 系列业务板块关联表列表
//     */
//    @PostMapping("/page")
//    @Operation(summary = "根据条件分页查询系列业务板块关联表列表")
//    public RestResult<List<SeriesBusinessPieceGetVo>> queryPage(@RequestBody @Valid SeriesBusinessPieceQueryVo querySeriesBusinessPieceVo) {
//        log.info("SeriesBusinessPieceController#queryPage,请求参数信息为querySeriesBusinessPieceVo:{}", JsonUtils.toJsonString(querySeriesBusinessPieceVo));
//
//        //1、信息转换处理
//        SeriesBusinessPieceQueryDto querySeriesBusinessPieceDto = SeriesBusinessPieceMapper.INSTANCE.queryVo2Dto(querySeriesBusinessPieceVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        PageInfo<SeriesBusinessPieceViewDto> pageInfo = biz.querySeriesBusinessPiecePage(querySeriesBusinessPieceDto);
//
//        List<SeriesBusinessPieceGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = SeriesBusinessPieceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }
//
//
//    /**
//     * 查询系列业务板块关联表列表（不分页）
//     *
//     * @param querySeriesBusinessPieceVo 查询系列业务板块关联表vo
//     * @return 系列业务板块关联表列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询系列业务板块关联表列表")
//    public RestResult<List<SeriesBusinessPieceGetVo>> queryList(@RequestBody @Valid SeriesBusinessPieceQueryVo querySeriesBusinessPieceVo) {
//        log.info("SeriesBusinessPieceController#queryList,请求参数信息为querySeriesBusinessPieceVo:{}", JsonUtils.toJsonString(querySeriesBusinessPieceVo));
//
//        //1、信息转换处理
//        SeriesBusinessPieceQueryDto querySeriesBusinessPieceDto = SeriesBusinessPieceMapper.INSTANCE.queryVo2Dto(querySeriesBusinessPieceVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        List<SeriesBusinessPiece> viewDtoList = biz.queryList(querySeriesBusinessPieceDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<SeriesBusinessPieceGetVo> getVoList = SeriesBusinessPieceMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }
//
//
//    /**
//     * 查询系列业务板块关联表详情
//     *
//     * @param id 系列业务板块关联表ID
//     * @return 系列业务板块关联表信息
//     */
//    @GetMapping("/queryById/{id}")
//    @Operation(summary = "根据系列业务板块关联表ID查询系列业务板块关联表详情")
//    public RestResult<SeriesBusinessPieceGetVo> queryById(@PathVariable String id) {
//        log.info("SeriesBusinessPieceController#queryById,请求参数信息为id:{}", id);
//
//        //1、查询处理
//        SeriesBusinessPiece viewSeriesBusinessPieceDto = biz.queryById(id);
//        if (viewSeriesBusinessPieceDto == null) {
//            return RestResult.success(null);
//        }
//
//        SeriesBusinessPieceGetVo getSeriesBusinessPieceVo = SeriesBusinessPieceMapper.INSTANCE.entity2Vo(viewSeriesBusinessPieceDto);
//        return RestResult.success(getSeriesBusinessPieceVo);
//    }

}
