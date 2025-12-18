package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.product.biz.ModelPartBiz;
import com.cnatii.mom.product.biz.ModelWorkSchemeBiz;
import com.cnatii.mom.product.entity.ModelPart;
import com.cnatii.mom.product.entity.ModelWorkScheme;
import com.cnatii.mom.product.service.ModelWorkshopCourseService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@Service
public class ModelWorkshopCourseServiceImpl implements ModelWorkshopCourseService {
    private final ModelPartBiz modelPartBiz;
    private final ModelWorkSchemeBiz modelWorkSchemeBiz;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Autowired
    public ModelWorkshopCourseServiceImpl(ModelPartBiz modelPartBiz, ModelWorkSchemeBiz modelWorkSchemeBiz) {
        this.modelWorkSchemeBiz = modelWorkSchemeBiz;
        this.modelPartBiz = modelPartBiz;
    }

    /**
     * 返回模板:
     * {
     *     "column": [
     *       {
     *         "title": "裁片名称",
     *         "dataIndex": "partName"
     *       },
     *       {
     *         "title": "布种名称",
     *         "dataIndex": "partCode"
     *       },
     *       {
     *         "title": "包装备注",
     *         "dataIndex": "packageMemo"
     *       },
     *       {
     *         "title": "裁剪",
     *         "dataIndex": "cj001",
     *         "dataWorkshopId": "1722509913799729153"
     *       },
     *       {
     *         "title": "吊挂上线",
     *         "dataIndex": "1126",
     *         "dataWorkshopId": "1722143301309505537"
     *       },
     *       {
     *         "title": "缝制线外组",
     *         "dataIndex": "1125",
     *         "dataWorkshopId": "1722143258573742081"
     *       },
     *       {
     *         "title": "充绒房",
     *         "dataIndex": "1124",
     *         "dataWorkshopId": "1722143217926742018"
     *       },
     *       {
     *         "title": "模版车间",
     *         "dataIndex": "1123",
     *         "dataWorkshopId": "1722143178038910977"
     *       },
     *       {
     *         "title": "烫画组烫膜",
     *         "dataIndex": "1122",
     *         "dataWorkshopId": "1722143128424488962"
     *       },
     *       {
     *         "title": "仓库线外组",
     *         "dataIndex": "1121",
     *         "dataWorkshopId": "1722143064209694721"
     *       },
     *       {
     *         "title": "激/切胶冲孔",
     *         "dataIndex": "1120",
     *         "dataWorkshopId": "1722143024279920642"
     *       },
     *       {
     *         "title": "烫画组烫胶",
     *         "dataIndex": "1119",
     *         "dataWorkshopId": "1722142971641405442"
     *       },
     *       {
     *         "title": "验烫画",
     *         "dataIndex": "1118",
     *         "dataWorkshopId": "1722142920764497922"
     *       },
     *       {
     *         "title": "烫画",
     *         "dataIndex": "1117",
     *         "dataWorkshopId": "1722142883812679682"
     *       },
     *       {
     *         "title": "印绣花验片",
     *         "dataIndex": "1116",
     *         "dataWorkshopId": "1722142844931481602"
     *       },
     *       {
     *         "title": "外发印绣花",
     *         "dataIndex": "1115",
     *         "dataWorkshopId": "1722142788954300417"
     *       },
     *       {
     *         "title": "裁片超市",
     *         "dataIndex": "1114",
     *         "dataWorkshopId": "1722142743840366594"
     *       },
     *       {
     *         "title": "裁剪车间验片",
     *         "dataIndex": "1113",
     *         "dataWorkshopId": "1722142699137474562"
     *       },
     *       {
     *         "title": "员工培训配置",
     *         "dataIndex": "1112",
     *         "dataWorkshopId": "1722142655386689538"
     *       },
     *       {
     *         "title": "设备需求配套",
     *         "dataIndex": "1111",
     *         "dataWorkshopId": "1722142594380537858"
     *       }
     *     ],
     *     "dateTime": [
     *       {
     *         "title": "裁剪",
     *         "cj001": ""
     *       },
     *       {
     *         "1126": "",
     *         "title": "吊挂上线"
     *       },
     *       {
     *         "1125": "",
     *         "title": "缝制线外组"
     *       },
     *       {
     *         "1124": "",
     *         "title": "充绒房"
     *       },
     *       {
     *         "1123": "",
     *         "title": "模版车间"
     *       },
     *       {
     *         "1122": "",
     *         "title": "烫画组烫膜"
     *       },
     *       {
     *         "1121": "",
     *         "title": "仓库线外组"
     *       },
     *       {
     *         "1120": "",
     *         "title": "激/切胶冲孔"
     *       },
     *       {
     *         "1119": "",
     *         "title": "烫画组烫胶"
     *       },
     *       {
     *         "1118": "",
     *         "title": "验烫画"
     *       },
     *       {
     *         "1117": "",
     *         "title": "烫画"
     *       },
     *       {
     *         "1116": "",
     *         "title": "印绣花验片"
     *       },
     *       {
     *         "1115": "",
     *         "title": "外发印绣花"
     *       },
     *       {
     *         "1114": "",
     *         "title": "裁片超市"
     *       },
     *       {
     *         "1113": "",
     *         "title": "裁剪车间验片"
     *       },
     *       {
     *         "1112": "",
     *         "title": "员工培训配置"
     *       },
     *       {
     *         "1111": "",
     *         "title": "设备需求配套"
     *       }
     *     ],
     *     "partCourseList": [
     *       {
     *         "1111": false,
     *         "1112": false,
     *         "1113": false,
     *         "1114": false,
     *         "1115": false,
     *         "1116": false,
     *         "1117": false,
     *         "1118": false,
     *         "1119": false,
     *         "1120": false,
     *         "1121": false,
     *         "1122": false,
     *         "1123": false,
     *         "1124": false,
     *         "1125": false,
     *         "1126": false,
     *         "partName": "衣袖",
     *         "partCode": "B",
     *         "packageMemo": "",
     *         "modelPartId": "1724717142326013954",
     *         "cj001": false
     *       },
     *       {
     *         "1111": false,
     *         "1112": false,
     *         "1113": false,
     *         "1114": false,
     *         "1115": false,
     *         "1116": false,
     *         "1117": false,
     *         "1118": false,
     *         "1119": false,
     *         "1120": false,
     *         "1121": false,
     *         "1122": false,
     *         "1123": false,
     *         "1124": false,
     *         "1125": false,
     *         "1126": false,
     *         "partName": "主身",
     *         "partCode": "A",
     *         "packageMemo": "",
     *         "modelPartId": "1724717021651693569",
     *         "cj001": false
     *       }
     *     ]
     *   }
     *
     * 据modelId-查询-加工方案模板
     * @param modelId 款式id
     * @return 返回列表
     */
    @Override
    public Object courseTemplateByModelId(String modelId) {

        List<DataWorkshopViewDto> workshopViewList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().currencyStatus(Boolean.TRUE).build());

        if (CollUtil.isEmpty(workshopViewList)){
            throw new ServiceException("没有维护对应工段");
        }

        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelPartList)){
            throw new ServiceException("款式没有维护裁片信息");
        }

        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().eqModelId(modelId).build());
        if (ObjectUtil.isNotEmpty(modelWorkScheme)){
            throw new ServiceException("当前款式已被选择过不可重复选择");
        }

        //表头
        List<ObjectNode> columns = new ArrayList<>();
        ObjectNode columnNode = JsonUtils.createJson();
        columnNode.put("title","裁片名称");
        columnNode.put("dataIndex","partName");
        columns.add(columnNode);
        columnNode = JsonUtils.createJson();
        columnNode.put("title","布种名称");
        columnNode.put("dataIndex","partCode");
        columns.add(columnNode);
        columnNode = JsonUtils.createJson();
        columnNode.put("title","包装备注");
        columnNode.put("dataIndex","packageMemo");
        columns.add(columnNode);

        //时间
//        List<ObjectNode> dateTime = new ArrayList<>();
        ObjectNode dateTimeNode = JsonUtils.createJson();

        //工段编码
        List<String> workshopCodeList = new ArrayList<>();

        for (DataWorkshopViewDto workshopViewDto : workshopViewList) {
            columnNode = JsonUtils.createJson();
            columnNode.put("title",workshopViewDto.getName());
            columnNode.put("dataIndex",workshopViewDto.getCode());
            columnNode.put("dataWorkshopId",workshopViewDto.getId());
            columns.add(columnNode);

            //时间根据工段走
//            ObjectNode date = JsonUtils.createJson();
//            date.put("title",workshopViewDto.getName());
//            date.put(workshopViewDto.getCode(),"");
//            dateTime.add(date);

            dateTimeNode.put(workshopViewDto.getCode(),"");

            //工段编码
            workshopCodeList.add(workshopViewDto.getCode());
        }

        //裁片
        List<ObjectNode> partCourseList = new ArrayList<>();
        for (ModelPart modelPart : modelPartList) {
            ObjectNode partNode = JsonUtils.createJson();
            partNode.put("partName",modelPart.getPartName());
            partNode.put("partCode",modelPart.getPartCode());
            partNode.put("packageMemo","");
            partNode.put("modelPartId",modelPart.getId());
            workshopCodeList.forEach(f -> {
                partNode.put(f,false);
            });
            partCourseList.add(partNode);
        }

        ObjectNode result = JsonUtils.createJson();
        result.putPOJO("column",columns);
        result.putPOJO("dateTime", Collections.singletonList(dateTimeNode));
        result.putPOJO("partCourseList",partCourseList);

        return result;
    }
}
