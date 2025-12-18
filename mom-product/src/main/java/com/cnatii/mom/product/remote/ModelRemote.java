
package com.cnatii.mom.product.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.ProductFileNode;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.common.product.dto.view.other.ModelConditionDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.OrderDetailsBiz;
import com.cnatii.mom.product.biz.WorkFileBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.entity.WorkFile;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.service.ModelService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;


/**
 * <p>
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/productModel")
public class ModelRemote {

    private final ModelBiz modelBiz;

    private final ModelService modelService;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    public ModelRemote(ModelBiz modelBiz, ModelService modelService) {
        this.modelBiz = modelBiz;
        this.modelService = modelService;
    }

    /**
     * 同步赞助MES
     */
    @PostMapping(value = "/syncByZZMes")
    public String syncByZZMes(@RequestBody ThirdZZMesQueryOrderParam queryDto) {
        return modelService.syncByZZMes(queryDto);
    }


    /**
     * 查询款式条件项数据
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryModelConditionList")
    public ModelConditionDto queryModelConditionList(@RequestBody ModelQueryDto queryDto) {
        ModelConditionDto modelConditionDto = new ModelConditionDto();

        //查询款式中对应的选择数据
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().build());

        if (CollUtil.isEmpty(modelList)) {
            return null;
        }

        Set<String> quarCodeStrSet = new HashSet<>();
        Set<String> stagCodeStrSet = new HashSet<>();
        Set<String> styleClassIdSet = new HashSet<>();
        modelList.stream().peek(m -> {
            quarCodeStrSet.add(m.getQuarterDictionaryDetailCode());
            stagCodeStrSet.add(m.getStageDictionaryDetailCode());
            styleClassIdSet.add(m.getStyleClassifyId());
        }).collect(Collectors.toList());

        //字典表数据
        List<String> dictionaryCodeList = new ArrayList<>();
        dictionaryCodeList.add(SelectDataSource.QUARTER.getCode());
        dictionaryCodeList.add(SelectDataSource.DEVELOPMENT_PHASE.getCode());
        dictionaryCodeList.add(SelectDataSource.BOM_PART_CODE.getCode());
        List<DataDictionaryDetailViewDto> dataDictionaryDetailList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCodeList(dictionaryCodeList).build());


        //排序处理-保持字典顺序一致
        //字段数据
        if (CollUtil.isNotEmpty(dataDictionaryDetailList)) {
            Map<String, List<DataDictionaryDetailViewDto>> dictionaryCodeMap = dataDictionaryDetailList.stream().collect(Collectors.groupingBy(DataDictionaryDetailViewDto::getDictionaryCode));

            List<DataDictionaryDetailViewDto> querterList = dictionaryCodeMap.get(SelectDataSource.QUARTER.getCode());
            List<DataDictionaryDetailViewDto> stagList = dictionaryCodeMap.get(SelectDataSource.DEVELOPMENT_PHASE.getCode());
            List<DataDictionaryDetailViewDto> partCodeList = dictionaryCodeMap.get(SelectDataSource.BOM_PART_CODE.getCode());

            //季节
            if (querterList != null) {
                List<CommonSelectDto> commonSelectVos = querterList.stream().filter(f -> quarCodeStrSet.contains(f.getDictCode())).map(m -> {
                    CommonSelectDto commonSelectDto = new CommonSelectDto();
                    commonSelectDto.setCode(m.getDictCode());
                    commonSelectDto.setName(m.getDictName());
                    return commonSelectDto;
                }).toList();
                modelConditionDto.setQuarlist(commonSelectVos);
            }
            //阶段
            if (stagList != null) {
                List<CommonSelectDto> commonSelectVos = stagList.stream().filter(f -> stagCodeStrSet.contains(f.getDictCode())).map(m -> {
                    CommonSelectDto commonSelectDto = new CommonSelectDto();
                    commonSelectDto.setCode(m.getDictCode());
                    commonSelectDto.setName(m.getDictName());
                    return commonSelectDto;
                }).toList();
                modelConditionDto.setStaglist(commonSelectVos);
            }
            //bom-部位代码
            if (partCodeList != null) {
                List<CommonSelectDto> commonSelectVos = partCodeList.stream().map(m -> {
                    CommonSelectDto commonSelectDto = new CommonSelectDto();
                    commonSelectDto.setCode(m.getDictCode());
                    commonSelectDto.setName(m.getDictName());
                    return commonSelectDto;
                }).toList();
                modelConditionDto.setPartlist(commonSelectVos);
            }
        }
        //款式分类排序
        List<DataStyleClassifyViewDto> classifyViewDtoList = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().idList(new ArrayList<>(styleClassIdSet)).build());
        if (CollUtil.isNotEmpty(classifyViewDtoList)) {
            List<CommonSelectDto> commonSelectVos = classifyViewDtoList.stream().map(m -> {
                CommonSelectDto commonSelectDto = new CommonSelectDto();
                commonSelectDto.setCode(m.getCode());
                commonSelectDto.setName(m.getName());
                return commonSelectDto;
            }).toList();
            modelConditionDto.setClasslist(commonSelectVos);
        }

        return modelConditionDto;
    }

    /**
     * 查询所有款式
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/all-model")
    public List<ModelViewDto> queryAllModelList(@RequestBody ModelQueryDto queryDto) {
        List<Model> list = modelBiz.queryList(queryDto);
        return ModelMapper.INSTANCE.entityList2ViewDtoList(list);
    }


    /**
     * 按id查询
     *
     * @param id id
     * @return {@link ModelViewDto}
     */
    @GetMapping(value = "/queryById/{id}")
    public ModelViewDto queryById(@PathVariable("id") String id) {
        return modelService.queryById(id);
    }

    /**
     * 通过code查询款式信息
     *
     * @param code
     * @return {@link ModelViewDto}
     */
    @GetMapping(value = "/queryByCode/{code}")
    ModelViewDto queryByCode(@PathVariable("code") String code) {
        Model model = modelBiz.queryByModel(ModelQueryDto.builder().eqModelCode(code).build());
        return ModelMapper.INSTANCE.entity2ViewDto(model);
    }

    /**
     * 新增款式
     *
     * @param addDto
     * @return
     */
    @PostMapping("/create")
    boolean create(@RequestBody ModelAddDto addDto) {
        return modelService.insertModel(addDto);
    }

    /**
     * 根据条件查询款式列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    @PostMapping("/queryList")
    List<ModelViewDto> queryList(@RequestBody ModelQueryDto queryDto) {
        return modelService.queryModelList(queryDto);
    }
    /**
     * 根据条件查询款式列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    @PostMapping("/queryIdList")
    List<String> queryIdList(@RequestBody ModelQueryDto queryDto) {
        return modelBiz.queryIdList(queryDto);
    }


    @PostMapping("/page")
    PageInfo<ModelViewDto> page(@RequestBody ModelQueryDto queryDto) {
        return modelBiz.queryModelPage(queryDto);
    }

    /**
     * 更新款式数据
     *
     * @param modifyDto
     */
    @PostMapping("/update")
    Boolean update(@RequestBody ModelModifyDto modifyDto) {
        return modelBiz.update(modifyDto);
    }


    /**
     * 批量更新款式数据
     *
     * @param modifyDtos
     */
    @PostMapping("/updateBatch")
    Boolean updateBatch(@RequestBody List<ModelModifyDto> modifyDtos) {
        List<Model> models = ModelMapper.INSTANCE.modifyDtoList2EntityList(modifyDtos);
        return modelBiz.updateBatchById(models);
    }


    /**
     * 配套统计分页(其他方法别乱调用，这边会关联订单)
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/statisticsPage")
    PageInfo<ModelViewDto> statisticsPage(@RequestBody ModelQueryDto queryDto) {
        return modelBiz.statisticsPage(queryDto);
    }


    /**
     * 分页查询款式分页
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelViewDto }>
     */
    @PostMapping("/queryModelPage")
    PageInfo<ModelViewDto> queryModelPage(@RequestBody ModelQueryDto queryDto) {
        PageInfo<ModelViewDto> pageInfo = modelBiz.queryModelPage(queryDto);
        if (pageInfo == null) {
            return new PageInfo<>();
        }

        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 查询模型简单列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelViewDto }>
     */
    @PostMapping("/queryModelSimpleList")
    List<ModelViewDto> queryModelSimpleList(@RequestBody ModelQueryDto queryDto) {
        List<Model> models = modelBiz.queryList(queryDto);
        if (CollUtil.isEmpty(models)) {
            return new ArrayList<>();
        }
        List<ModelViewDto> modelViewDtoList = ModelMapper.INSTANCE.entityList2ViewDtoList(models);
        initListResult(modelViewDtoList);
        return modelViewDtoList;
    }

    private void initListResult(List<ModelViewDto> modelViewDtoList) {
        List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).distinct().toList();
        //写入图片
        List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(modelIdList).eqFileType(FileType.IMAGE.getCode()).eqFileNode(ProductFileNode.MODEL.getCode()).build());
        Map<String, List<WorkFile>> fileMap = null;
        if (CollUtil.isNotEmpty(workFiles)) {
            fileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
        }
        //写入数量
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().styleIdList(modelIdList).build());
        Map<String, List<OrderDetails>> orderDetailMap = null;
        if (CollUtil.isNotEmpty(orderDetails)) {
            orderDetailMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getStyleId));
        }
        for (ModelViewDto modelViewDto : modelViewDtoList) {
            if (CollUtil.isNotEmpty(fileMap) && fileMap.containsKey(modelViewDto.getId())) {
                modelViewDto.setImgUrlList(fileMap.get(modelViewDto.getId()).stream().map(WorkFile::getUrl).toList());
            }
            if (CollUtil.isNotEmpty(orderDetailMap) && orderDetailMap.containsKey(modelViewDto.getId())) {
                modelViewDto.setOrderNum(orderDetailMap.get(modelViewDto.getId()).stream().filter(i -> i.getNumber() != null).mapToInt(i-> Math.toIntExact(i.getNumber())).sum());
            }
        }
    }



}
