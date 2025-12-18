package com.cnatii.mom.data.controller;

/**
 * <p>
 * 工序库历史表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
//@Slf4j
//@RestController
//@Validated
//@RequestMapping("/process-lib-his")
//@Tag(name = "工序库历史表")
public class ProcessLibHisController {
//
//    private final ProcessLibHisBiz biz;
//
//    @Autowired(required = false)
//    public ProcessLibHisController(ProcessLibHisBiz biz) {
//        this.biz = biz;
//    }
//
//
//    /**
//     * 生成工序库历史表
//     *
//     * @param postProcessLibHisVo 生成工序库历史表vo
//     * @return 新增结果
//     */
//    @PostMapping("/create")
//    @Operation(summary = "新增工序库历史表")
//    public RestResult<?> add(@RequestBody @Valid ProcessLibHisPostVo postProcessLibHisVo) {
//        log.info("ProcessLibHisController#add,请求参数信息为postProcessLibHisVo:{}", JsonUtils.toJsonString(postProcessLibHisVo));
//
//        // 1、新增处理
//        ProcessLibHisAddDto addDto = ProcessLibHisMapper.INSTANCE.postVo2Dto(postProcessLibHisVo);
//
//
//        Boolean addFlg = biz.add(addDto);
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }
//
//
//    /**
//     * 更新工序库历史表
//     *
//     * @param putProcessLibHisVo 更新工序库历史表vo
//     * @return 更新结果
//     */
//    @PutMapping("/update")
//    @Operation(summary = "更新工序库历史表")
//    public RestResult<?> update(@RequestBody @Valid ProcessLibHisPutVo putProcessLibHisVo) {
//        log.info("ProcessLibHisController#update,请求参数信息为putProcessLibHisVo:{}", JsonUtils.toJsonString(putProcessLibHisVo));
//
//        // 1、更新处理
//        ProcessLibHisModifyDto modifyDto = ProcessLibHisMapper.INSTANCE.putVo2Dto(putProcessLibHisVo);
//
//
//        Boolean updateFlg = biz.update(modifyDto);
//
//        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//    }
//
//
//    /**
//     * 删除工序库历史表
//     *
//     * @param id 工序库历史表Id
//     * @return 删除结果
//     */
//    @DeleteMapping("/delete/{id}")
//    @Operation(summary = "删除工序库历史表")
//    public RestResult<?> delete(@PathVariable String id) {
//        log.info("ProcessLibHisController#delete,请求参数信息为id:{}", id);
//
//
//        Boolean deleteFlg = biz.delete(id);
//
//        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
//    }
//
//
//    /**
//     * 分页查询工序库历史表列表
//     *
//     * @param queryProcessLibHisVo 查询工序库历史表vo
//     * @return 工序库历史表列表
//     */
//    @PostMapping("/page")
//    @Operation(summary = "根据条件分页查询工序库历史表列表")
//    public RestResult<List<ProcessLibHisGetVo>> queryPage(@RequestBody @Valid ProcessLibHisQueryVo queryProcessLibHisVo) {
//        log.info("ProcessLibHisController#queryPage,请求参数信息为queryProcessLibHisVo:{}", JsonUtils.toJsonString(queryProcessLibHisVo));
//
//        //1、信息转换处理
//        ProcessLibHisQueryDto queryProcessLibHisDto = ProcessLibHisMapper.INSTANCE.queryVo2Dto(queryProcessLibHisVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        PageInfo<ProcessLibHisViewDto> pageInfo = biz.queryProcessLibHisPage(queryProcessLibHisDto);
//
//        List<ProcessLibHisGetVo> getVoList = new ArrayList<>();
//        if (pageInfo != null) {
//            getVoList = ProcessLibHisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
//        }
//
//        Page page = PageMapper.INSTANCE.mapping(pageInfo);
//        return RestResult.success(getVoList, page);
//    }
//
//
//    /**
//     * 查询工序库历史表列表（不分页）
//     *
//     * @param queryProcessLibHisVo 查询工序库历史表vo
//     * @return 工序库历史表列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询工序库历史表列表")
//    public RestResult<List<ProcessLibHisGetVo>> queryList(@RequestBody @Valid ProcessLibHisQueryVo queryProcessLibHisVo) {
//        log.info("ProcessLibHisController#queryList,请求参数信息为queryProcessLibHisVo:{}", JsonUtils.toJsonString(queryProcessLibHisVo));
//
//        //1、信息转换处理
//        ProcessLibHisQueryDto queryProcessLibHisDto = ProcessLibHisMapper.INSTANCE.queryVo2Dto(queryProcessLibHisVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        List<ProcessLibHis> viewDtoList = biz.queryList(queryProcessLibHisDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<ProcessLibHisGetVo> getVoList = ProcessLibHisMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }
//
//
//    /**
//     * 查询工序库历史表详情
//     *
//     * @param id 工序库历史表ID
//     * @return 工序库历史表信息
//     */
//    @GetMapping("/queryById/{id}")
//    @Operation(summary = "根据工序库历史表ID查询工序库历史表详情")
//    public RestResult<ProcessLibHisGetVo> queryById(@PathVariable String id) {
//        log.info("ProcessLibHisController#queryById,请求参数信息为id:{}", id);
//
//        //1、查询处理
//        ProcessLibHis viewProcessLibHisDto = biz.queryById(id);
//        if (viewProcessLibHisDto == null) {
//            return RestResult.success(null);
//        }
//
//        ProcessLibHisGetVo getProcessLibHisVo = ProcessLibHisMapper.INSTANCE.entity2Vo(viewProcessLibHisDto);
//        return RestResult.success(getProcessLibHisVo);
//    }

}
