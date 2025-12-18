package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailClothAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailClothModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructSpreaderDetailClothMapper;
import com.cnatii.mom.crop.service.InstructSpreaderDetailClothService;
import com.cnatii.mom.crop.vo.output.InstructSpreaderDetailClothGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * <p>
 * 拉布记录卷包明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@Service
public class InstructSpreaderDetailClothServiceImpl implements InstructSpreaderDetailClothService {

    @Resource
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;
    @Resource
    private InstructSpreaderDetailClothBiz biz;

    @Resource
    private InstructFormAllocationBiz instructFormAllocationBiz;

    @Resource
    private InstructFormBedBiz instructFormBedBiz;

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;

    @Resource
    private InstructFormMarkerPropBiz instructFormMarkerPropBiz;

    @Resource
    private ProductModelColourGroupClient modelColourGroupClient;

    @Override
    public List<Object> queryMarkerClothList(InstructSpreaderDetailClothQueryDto queryDto) {

        List<InstructSpreaderDetailCloth> spreaderDetailCloths = biz.queryList(queryDto);
        if (CollUtil.isEmpty(spreaderDetailCloths)){
            return null;
        }

        InstructSpreaderDetail instructSpreaderDetail = instructSpreaderDetailBiz.queryById(queryDto.getInstructSpreaderDetailId());

        int sizeMarker = 0;
        String measures = instructSpreaderDetail.getMeasures();
        String[] split = measures.split("/");
        //过滤出唛架数据
        for (String measureAndMarker : split) {
            String[] measureAndMarkerStr = measureAndMarker.split("-");
            String measure = measureAndMarkerStr[0];
            String sizeMarkerStr = measureAndMarkerStr[1];
            if (queryDto.getMeasures().equals(measure)){
                sizeMarker = Integer.parseInt(sizeMarkerStr);
                break;
            }
        }
        if (sizeMarker <= 0){
            throw new ServiceException("当前尺码找不到唛架");
        }



        //表头
        List<ObjectNode> columns = new ArrayList<>();
        ObjectNode column1 = JsonUtils.createJson();
        column1.put("title","卷号");
        column1.put("dataIndex","rollsNumber");
        column1.put("align","center");
        column1.put("key","rollsNumber");
        columns.add(column1);

        ObjectNode column2 = JsonUtils.createJson();
        column2.put("title","层数");
        column2.put("dataIndex","clothSpreaderStorey");
        column2.put("align","center");
        column2.put("key","clothSpreaderStorey");
        columns.add(column2);


        List<Object> returnList = new ArrayList<>();

        for (int i = 0; i < sizeMarker; i++) {
            List<ObjectNode> dataSource = new ArrayList<>();
            for (InstructSpreaderDetailCloth spreaderDetailCloth : spreaderDetailCloths) {
                ObjectNode dataSourceNode = JsonUtils.createJson();
                dataSourceNode.put("key",spreaderDetailCloth.getId() + i);
                dataSourceNode.put("rollsNumber",spreaderDetailCloth.getRollsNumber());
                dataSourceNode.put("clothSpreaderStorey",spreaderDetailCloth.getClothSpreaderStorey());
                dataSource.add(dataSourceNode);
            }
            //列表返回数据
            ObjectNode jsonNodes = JsonUtils.createJson();
            //尺码
            jsonNodes.put("title",queryDto.getMeasures());
            jsonNodes.putPOJO("columns",columns);
            jsonNodes.putPOJO("dataSource",dataSource);
            returnList.add(jsonNodes);
        }

        return returnList;

    }

    @Override
    public Boolean splitCloth(List<InstructSpreaderDetailClothAddDto> addDtoList) {

        String detailClothId = addDtoList.get(0).getId();

        InstructSpreaderDetailCloth spreaderDetailCloth = biz.queryById(detailClothId);

        int sum = addDtoList.stream().mapToInt(InstructSpreaderDetailClothAddDto::getClothSpreaderStorey).sum();
        if (!spreaderDetailCloth.getClothSpreaderStorey().equals(sum)){
            throw new ServiceException("卷包拆分数据,原来:"+spreaderDetailCloth.getClothSpreaderStorey()+",拆分合计:"+sum+",不一致");
        }

        addDtoList.forEach(f -> {
            f.setId(null);
            f.setRollsNumber(spreaderDetailCloth.getRollsNumber());
            f.setInstructSpreaderDetailId(spreaderDetailCloth.getInstructSpreaderDetailId());
            f.setInstructFormId(spreaderDetailCloth.getInstructFormId());
            f.setCropPlanTimesId(spreaderDetailCloth.getCropPlanTimesId());
        });

        Boolean addBoolean = biz.batchAdd(addDtoList);

        if(!addBoolean){
            throw new ServiceException("拆分失败");
        }

        boolean removeBoolean = biz.delete(detailClothId);
        if (!removeBoolean){
            throw new ServiceException("拆分失败");
        }
        return true;
    }

    @Override
    public List<InstructSpreaderDetailClothViewDto> querySpreaderDetailClothList(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto) {

        //todo 顺序号拆分兼容(做兼容，后面删除)
        String cropInstructFormAllocationId = queryInstructSpreaderDetailClothDto.getCropInstructFormAllocationId();
        InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(cropInstructFormAllocationId);
        if (ObjectUtil.isEmpty(instructFormAllocation)){
            return null;
        }
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(instructFormAllocation.getCropInstructFormAllId()).build());
        List<String> instructFormIdList = instructFormAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList();
        queryInstructSpreaderDetailClothDto.setInstructFormIdList(instructFormIdList);



        //查询处理数据
        if (queryInstructSpreaderDetailClothDto.getBedNumber() != null && CollUtil.isEmpty(queryInstructSpreaderDetailClothDto.getInstructFormIdList())){
            throw new ServiceException(" bedNumber 不为空,instructFormIdList 不能为空");
        }
        List<InstructSpreaderDetail> spreaderDetailList = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().instructFormIdList(queryInstructSpreaderDetailClothDto.getInstructFormIdList()).bedNum(queryInstructSpreaderDetailClothDto.getBedNumber()).build());
        if (CollUtil.isEmpty(spreaderDetailList)){
            throw new ServiceException("查询不到拉布记录");
        }

        //防止前端乱带数据
        InstructSpreaderDetailClothQueryDto detailClothQueryDto = InstructSpreaderDetailClothQueryDto.builder().build();
        detailClothQueryDto.setInstructSpreaderDetailIdList(spreaderDetailList.stream().map(InstructSpreaderDetail::getId).collect(Collectors.toList()));
        detailClothQueryDto.setSortColumn("+instructFormId,+RollsNumber");

        //2、查询处理
        List<InstructSpreaderDetailCloth> viewDtoList = biz.queryList(detailClothQueryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            throw new ServiceException("当前床次没查到卷包菲票数据");
        }
        List<InstructSpreaderDetailClothViewDto> detailClothViewDtos = InstructSpreaderDetailClothMapper.INSTANCE.entityList2ViewDtoList(viewDtoList);
        Map<String, Integer> detailIdAndFlowingIdMap = spreaderDetailList.stream().collect(Collectors.toMap(InstructSpreaderDetail::getId, InstructSpreaderDetail::getFlowingId));
        detailClothViewDtos.forEach(f -> f.setFlowingId(detailIdAndFlowingIdMap.get(f.getInstructSpreaderDetailId())));


        return detailClothViewDtos;
    }

    /**
     * 根据条件查询唛架床次任务->拉布记录卷包明细表列表
     * @param queryDto
     * @return
     */
    @Override
    public List<InstructSpreaderDetailClothViewDto> markerPropBedQueryList(InstructSpreaderDetailClothQueryDto queryDto) {

        //校验参数
        if (StrUtil.isBlank(queryDto.getCropInstructFormBedId())) {
            throw new ServiceException("唛架床次主键未传:cropInstructFormBedId");
        }
        //查询主键信息
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(queryDto.getCropInstructFormBedId());
        if (instructFormBed == null) {
            throw new ServiceException("床次主键查询不到床次信息");
        }

        //查询转换卷包数据
        InstructSpreaderDetailClothQueryDto detailClothQueryDto = InstructSpreaderDetailClothQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build();
        detailClothQueryDto.setSortColumn("+rollsNumber");
        List<InstructSpreaderDetailCloth> spreaderDetailCloths = biz.queryList(detailClothQueryDto);
        if (CollUtil.isEmpty(spreaderDetailCloths)) {
            return List.of();
        }

        //转换数据
        List<InstructSpreaderDetailClothViewDto> clothViewDtos = InstructSpreaderDetailClothMapper.INSTANCE.entityList2ViewDtoList(spreaderDetailCloths);
        clothViewDtos.forEach(f -> {
            f.setKey(f.getId());
        });

        return clothViewDtos;
    }

    /**
     * 床次卷包详情新增、编辑保存
     * @param detailClothModifyDto
     * @return
     */
    @Override
    public Boolean saveOrUpdate(InstructSpreaderDetailClothModifyDto detailClothModifyDto) {

        //校验床次主键
        if (StrUtil.isBlank(detailClothModifyDto.getCropInstructFormBedId())){
            throw new ServiceException("床次主键未传:cropInstructFormBedId");
        }
        //查询床次主数据校验
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(detailClothModifyDto.getCropInstructFormBedId());
        if(instructFormBed == null){
            throw new ServiceException("当前床次主键查询不到床次数据");
        }

        //校验是否生成菲票
        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryByModel(InstructFormPrintQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build());
        if (ObjectUtil.isNotEmpty(instructFormPrint)){
            throw new ServiceException("当前床次已生成菲票，请勿更新卷包明细");
        }



        //查询对应颜色的卷包数据
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormBed.getCropInstructFormMarkerPropId());
        //查询该任务对应的货号和颜色
        List<String> articleNoList = Arrays.stream(markerProp.getArticleNo().split("/")).toList();
        List<ModelColourGroupViewDto> colourGroupViewDtos = modelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().oldArticleNoList(articleNoList).build());
        Map<String, String> colorMap = colourGroupViewDtos.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getOldArticleNo, ModelColourGroupViewDto::getColourDetails, (k1, k2) -> k2));


        //卷包颜色设置
        if (StrUtil.isBlank(detailClothModifyDto.getArticleNoItem())){
            detailClothModifyDto.setArticleNoItem(markerProp.getArticleNo());
            detailClothModifyDto.setColourItem(markerProp.getColourDetails());
        }else {
            detailClothModifyDto.setColourItem(colorMap.get(detailClothModifyDto.getArticleNoItem()));
        }


        Boolean result = true;
        //1、新增则后面新增即可  2、如果是编辑的，需要判断是否编辑了层数，如果编辑层数，编码需要变更
        if (StrUtil.isNotBlank(detailClothModifyDto.getId())){

            //查询该行原始数据

            InstructSpreaderDetailCloth instructSpreaderDetailCloth = biz.queryById(detailClothModifyDto.getId());
            //1、先更新所有层数编码
            result= biz.update(detailClothModifyDto);
            //校验层数是否更新过
            if (!instructSpreaderDetailCloth.getClothSpreaderStorey().equals(detailClothModifyDto.getClothSpreaderStorey())){
                //2、查询所有的包次，过滤大于等于当前行id的数据
                //查询床次下所有的卷包数据
                InstructSpreaderDetailClothQueryDto detailClothQueryDto = InstructSpreaderDetailClothQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build();
                //需要按照id递增顺序排序
                detailClothQueryDto.setSortColumn("+rollsNumber");
                List<InstructSpreaderDetailCloth> instructSpreaderDetailCloths = biz.queryList(detailClothQueryDto);

                String clothModifyDtoId = detailClothModifyDto.getId();
                //修改卷包编码数据
                handleUpdateClothCode(instructSpreaderDetailCloths, instructSpreaderDetailCloth);
            }
        }else {
            //查询床次下所有的卷包数据
            InstructSpreaderDetailClothQueryDto detailClothQueryDto = InstructSpreaderDetailClothQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).build();
            //需要按照id递增顺序排序
            detailClothQueryDto.setSortColumn("+rollsNumber");
            List<InstructSpreaderDetailCloth> instructSpreaderDetailCloths = biz.queryList(detailClothQueryDto);

            //直接新增
            //编号递增
            int clothCodeStartNum = 0;
            int rollsNumber = 1;
            if (CollUtil.isNotEmpty(instructSpreaderDetailCloths)){
                //编号
                clothCodeStartNum = instructSpreaderDetailCloths.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum();
                //包次
                rollsNumber = instructSpreaderDetailCloths.size()+1;
            }
            InstructSpreaderDetailClothAddDto clothAddDto = BeanUtil.copyProperties(detailClothModifyDto, InstructSpreaderDetailClothAddDto.class);
            //编号起始为历史总数量+自身层次数据
            String clothCode = (clothCodeStartNum + 1) + "-" + (clothCodeStartNum + clothAddDto.getClothSpreaderStorey());
            clothAddDto.setClothCode(clothCode);
            //其他字段设置
            clothAddDto.setCropInstructFormMarkerPropId(instructFormBed.getCropInstructFormMarkerPropId());
            clothAddDto.setCropInstructFormBedId(instructFormBed.getId());
            clothAddDto.setBedNum(instructFormBed.getMarkerBedNum());
            //拉布详情
            InstructSpreaderDetail spreaderDetail = instructSpreaderDetailBiz.queryByModel(InstructSpreaderDetailQueryDto.builder().cropInstructFormBedId(instructFormBed.getId()).bedNum(instructFormBed.getMarkerBedNum()).build());
            if (spreaderDetail != null) {
                clothAddDto.setInstructSpreaderDetailId(spreaderDetail.getId());
            }

            //包次递增
            clothAddDto.setRollsNumber(rollsNumber);
            //新增数据
            result = biz.add(clothAddDto);
        }

        return result;
    }

    private void handleUpdateClothCode(List<InstructSpreaderDetailCloth> instructSpreaderDetailCloths, InstructSpreaderDetailCloth instructSpreaderDetailCloth/*,String clothModifyDtoId*/) {
        //过滤前置数据
        //小于当前id的数据
        List<InstructSpreaderDetailCloth> ltSpreaderDetailClothList = instructSpreaderDetailCloths.stream().filter(f -> Long.parseLong(f.getId()) < Long.parseLong(instructSpreaderDetailCloth.getId())).toList();
        int clothCodeStartNum = 0;
        if (CollUtil.isNotEmpty(ltSpreaderDetailClothList)){
            clothCodeStartNum = ltSpreaderDetailClothList.stream().mapToInt(InstructSpreaderDetailCloth::getClothSpreaderStorey).sum();
        }

        //大于或等于当前id的数据
        List<InstructSpreaderDetailCloth> geSpreaderDetailClothList = instructSpreaderDetailCloths.stream().filter(f -> Long.parseLong(f.getId()) >= Long.parseLong(instructSpreaderDetailCloth.getId())).toList();
        AtomicInteger clothCodeStartNumAto = new AtomicInteger(clothCodeStartNum);

        //更新包次数据
        AtomicInteger rollsNumberAtomic = new AtomicInteger(instructSpreaderDetailCloth.getRollsNumber());
        for (InstructSpreaderDetailCloth spreaderDetailCloth : geSpreaderDetailClothList) {
            String clothCode = (clothCodeStartNumAto.get() + 1) + "-" + (clothCodeStartNumAto.get() + spreaderDetailCloth.getClothSpreaderStorey());
            spreaderDetailCloth.setClothCode(clothCode);
            //
            spreaderDetailCloth.setRollsNumber(rollsNumberAtomic.getAndIncrement());
            //设置下一个编号赋值
            clothCodeStartNumAto.set(clothCodeStartNumAto.get() + spreaderDetailCloth.getClothSpreaderStorey());
        }


        biz.updateBatchById(geSpreaderDetailClothList);
    }

    /**
     * 移除数据
     * @param id 行id
     * @return
     */
    @Override
    public Boolean taDelete(String id) {


        //查询行数据
        InstructSpreaderDetailCloth spreaderDetailCloth = biz.queryById(id);

        //校验是否生成菲票
        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryByModel(InstructFormPrintQueryDto.builder().cropInstructFormBedId(spreaderDetailCloth.getCropInstructFormBedId()).build());
        if (ObjectUtil.isNotEmpty(instructFormPrint)){
            throw new ServiceException("当前床次已生成菲票，请勿更新卷包明细");
        }

        //删除行数据
        biz.delete(id);

        //查询床次下所有的卷包数据
        InstructSpreaderDetailClothQueryDto detailClothQueryDto = InstructSpreaderDetailClothQueryDto.builder().cropInstructFormBedId(spreaderDetailCloth.getCropInstructFormBedId()).build();
        //需要按照id递增顺序排序
        detailClothQueryDto.setSortColumn("+rollsNumber");
        List<InstructSpreaderDetailCloth> instructSpreaderDetailCloths = biz.queryList(detailClothQueryDto);

        //更新其他行编码数据
        if (CollUtil.isNotEmpty(instructSpreaderDetailCloths)){
            handleUpdateClothCode(instructSpreaderDetailCloths,spreaderDetailCloth);
        }

        return true;
    }


}
