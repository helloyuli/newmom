package com.cnatii.mom.data.controller;

/**
 * <p>
 * 业务板块品牌关联表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
//@Slf4j
//@RestController
//@Validated
//@RequestMapping("/brand-business-piece")
//@Tag(name = "业务板块品牌关联表")
public class BrandBusinessPieceController {

//    private final BrandBusinessPieceBiz biz;
//
//    @Autowired(required = false)
//    public BrandBusinessPieceController(BrandBusinessPieceBiz biz) {
//        this.biz = biz;
//    }
//
//
//    /**
//     * 生成业务板块品牌关联表
//     *
//     * @param postBrandBusinessPieceVo 生成业务板块品牌关联表vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增业务板块品牌关联表")
//    public RestResult<?> add(@RequestBody @Valid BrandBusinessPiecePostVo postBrandBusinessPieceVo) {
//        log.info("BrandBusinessPieceController#add,请求参数信息为postBrandBusinessPieceVo:{}", JsonUtils.toJsonString(postBrandBusinessPieceVo));
//
//        // 1、新增处理
//        BrandBusinessPieceAddDto addDto = BrandBusinessPieceMapper.INSTANCE.postVo2Dto(postBrandBusinessPieceVo);
//
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//
//
//    /**
//     * 更新业务板块品牌关联表
//     *
//     * @param putBrandBusinessPieceVo 更新业务板块品牌关联表vo
//     * @return 更新结果
//     */
//    @PutMapping("/update")
//    @Operation(summary = "更新业务板块品牌关联表")
//    public RestResult<?> update(@RequestBody @Valid BrandBusinessPiecePutVo putBrandBusinessPieceVo) {
//        log.info("BrandBusinessPieceController#update,请求参数信息为putBrandBusinessPieceVo:{}", JsonUtils.toJsonString(putBrandBusinessPieceVo));
//
//        // 1、更新处理
//        BrandBusinessPieceModifyDto modifyDto = BrandBusinessPieceMapper.INSTANCE.putVo2Dto(putBrandBusinessPieceVo);
//
//
//        Boolean updateFlg = biz.update(modifyDto);
//
//        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//    }
//
//
//    /**
//     * 删除业务板块品牌关联表
//     *
//     * @param id 业务板块品牌关联表Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除业务板块品牌关联表")
//    public RestResult<?> delete(@PathVariable String id) {
//        log.info("BrandBusinessPieceController#delete,请求参数信息为id:{}", id);
//
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }
//
//
//    /**
//     * 分页查询业务板块品牌关联表列表
//     *
//     * @param queryBrandBusinessPieceVo 查询业务板块品牌关联表vo
//     * @return 业务板块品牌关联表列表
//     */
//    @PostMapping("/page")
//    @Operation(summary = "根据条件分页查询业务板块品牌关联表列表")
//    public RestResult<List<BrandBusinessPieceGetVo>> queryPage(@RequestBody @Valid BrandBusinessPieceQueryVo queryBrandBusinessPieceVo) {
//        log.info("BrandBusinessPieceController#queryPage,请求参数信息为queryBrandBusinessPieceVo:{}", JsonUtils.toJsonString(queryBrandBusinessPieceVo));
//
//        //1、信息转换处理
//        BrandBusinessPieceQueryDto queryBrandBusinessPieceDto = BrandBusinessPieceMapper.INSTANCE.queryVo2Dto(queryBrandBusinessPieceVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        PageInfo<BrandBusinessPieceViewDto> pageInfo = biz.queryBrandBusinessPiecePage(queryBrandBusinessPieceDto);
//
//        List<BrandBusinessPieceGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = BrandBusinessPieceMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }
//
//
//    /**
//     * 查询业务板块品牌关联表列表（不分页）
//     *
//     * @param queryBrandBusinessPieceVo 查询业务板块品牌关联表vo
//     * @return 业务板块品牌关联表列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询业务板块品牌关联表列表")
//    public RestResult<List<BrandBusinessPieceGetVo>> queryList(@RequestBody @Valid BrandBusinessPieceQueryVo queryBrandBusinessPieceVo) {
//        log.info("BrandBusinessPieceController#queryList,请求参数信息为queryBrandBusinessPieceVo:{}", JsonUtils.toJsonString(queryBrandBusinessPieceVo));
//
//        //1、信息转换处理
//        BrandBusinessPieceQueryDto queryBrandBusinessPieceDto = BrandBusinessPieceMapper.INSTANCE.queryVo2Dto(queryBrandBusinessPieceVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        List<BrandBusinessPiece> viewDtoList = biz.queryList(queryBrandBusinessPieceDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<BrandBusinessPieceGetVo> getVoList = BrandBusinessPieceMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }
//
//
//    /**
//     * 查询业务板块品牌关联表详情
//     *
//     * @param id 业务板块品牌关联表ID
//     * @return 业务板块品牌关联表信息
//     */
//    @GetMapping("/queryById/{id}")
//    @Operation(summary = "根据业务板块品牌关联表ID查询业务板块品牌关联表详情")
//    public RestResult<BrandBusinessPieceGetVo> queryById(@PathVariable String id) {
//        log.info("BrandBusinessPieceController#queryById,请求参数信息为id:{}", id);
//
//        //1、查询处理
//        BrandBusinessPiece viewBrandBusinessPieceDto = biz.queryById(id);
//        if (viewBrandBusinessPieceDto == null) {
//            return RestResult.success(null);
//        }
//
//        BrandBusinessPieceGetVo getBrandBusinessPieceVo = BrandBusinessPieceMapper.INSTANCE.entity2Vo(viewBrandBusinessPieceDto);
//        return RestResult.success(getBrandBusinessPieceVo);
//    }

}
