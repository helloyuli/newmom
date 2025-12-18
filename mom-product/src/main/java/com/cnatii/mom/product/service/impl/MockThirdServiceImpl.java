//package com.cnatii.mom.product.service.impl;
//
//import com.alibaba.fastjson2.JSON;
//import com.alibaba.fastjson2.JSONArray;
//import com.alibaba.fastjson2.JSONObject;
//import com.cnatii.mom.common.third.dto.aisc.ThirdAiscOrderDto;
//import com.cnatii.mom.common.third.dto.escm.ThirdEScmAccessoriesDto;
//import com.cnatii.mom.common.third.dto.escm.ThirdEScmFabricDto;
//import com.cnatii.mom.common.third.dto.escm.ThirdEScmOrderDto;
//import com.cnatii.mom.product.service.MockThirdService;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
///**
// * 模拟第三服务实现类
// *
// * @author WangY
// * @date 2024/05/20
// */
//@Service
//public class MockThirdServiceImpl implements MockThirdService {
//
//    @Override
//    public List<ThirdEScmOrderDto> getOrderInfo() {
//        return null;
//    }
//
//    /**
//     * mock获取asic订单信息
//     *
//     * @return {@link List}<{@link ThirdAiscOrderDto}>
//     */
//    @Override
//    public List<ThirdAiscOrderDto> getAsicOrderInfo() {
//        JSONArray array = JSON.parseArray(finalOrderInfo);
//        JSONObject root = array.getJSONObject(0);
//        JSONArray msg = root.getJSONArray("Msg");
//        return JSON.parseArray(msg.toJSONString(), ThirdAiscOrderDto.class);
//    }
//
//    /**
//     * 获取面料信息
//     *
//     * @return {@link List}<{@link ThirdEScmFabricDto}>
//     */
//    @Override
//    public List<ThirdEScmFabricDto> getFabricInfo() {
//        JSONArray array = JSON.parseArray(json);
//        JSONObject root = array.getJSONObject(0);
//        JSONArray msg = root.getJSONArray("Msg");
//        return JSON.parseArray(msg.toJSONString(), ThirdEScmFabricDto.class);
//    }
//
//    /**
//     * 获取辅料信息
//     *
//     * @return {@link List }<{@link ThirdEScmAccessoriesDto }>
//     */
//    @Override
//    public List<ThirdEScmAccessoriesDto> getAccessoriesInfo() {
//        JSONArray array = JSON.parseArray(accessoriesInfo);
//        JSONObject root = array.getJSONObject(0);
//        JSONArray msg = root.getJSONArray("Msg");
//        return JSON.parseArray(msg.toJSONString(), ThirdEScmAccessoriesDto.class);
//    }
//
//    private String accessoriesInfo = """
//            [
//                {
//                    "Success": true,
//                    "Msg": [
//                     {
//                                     "PreStyle_No": "152410602",
//
//                                     "Rowid": 18,
//
//                                     "PreStyle_Num": "3",
//
//                                     "PreSeason": "24Q1",
//
//                                     "Stage": "大货",
//
//                                     "ProductName": "男丝光绒茄克",
//
//                                     "Series": "篮球",
//
//                                     "Dev_factory": "长汀",
//
//                                     "Lar_factory": "长汀",
//
//                                     "PreStyle_NoNum": "152410602-3",
//
//                                     "Acc_No": "ICNC008",
//
//                                     "Acc_Name": "针棉160G",
//
//                                     "PreColor": "黄棉",
//
//                                     "PurWaiMaterial": 0.2574,
//
//                                     "QuoWaiMaterial": 0.2585,
//
//                                     "PartName": "前后里料",
//
//                                     "LSupplier":"长汀",
//
//                                     "PriceX": 1.0
//
//                                 },
//
//                                 {
//
//                                     "PreStyle_No": "152410602",
//
//                                     "Rowid": 18,
//
//                                     "PreStyle_Num": "5",
//
//                                     "PreSeason": "24Q1",
//
//                                     "Stage": "大货",
//
//                                     "ProductName": "男丝光绒茄克",
//
//                                     "Series": "篮球",
//
//                                     "Dev_factory": "长汀",
//
//                                     "Lar_factory": "长汀",
//
//                                     "PreStyle_NoNum": "152410602-5",
//
//                                     "Acc_No": "ICNC008",
//
//                                     "Acc_Name": "针棉160G",
//
//                                     "PreColor": "黄棉",
//
//                                     "PurWaiMaterial": 0.2574,
//
//                                     "QuoWaiMaterial": 0.2585,
//
//                                     "PartName": "后前里料",
//
//                                     "LSupplier": "长汀",
//
//                                     "PriceX": 1.0
//
//                                 },
//                    ]
//                    }
//                    ]
//            """;
//
//
//
//    private String finalOrderInfo = """
//            [
//                {
//                    "Success": true,
//                    "Msg": [
//                     {
//                                   				"yxhBackFloralPieceNum": 0,
//                                   				"colorName": "",
//                                   				"totalInquiryNum": 0,
//                                   				"BUSINESS_EXT_CODE": "QH",
//                                   				"packagePo": "1010",
//                                   				"wareHouse": "",
//                                   				"escmId": "1044649259081703424",
//                                   				"pMatCode": "162447941",
//                                   				"mainBodyMatchNum": 0,
//                                   				"totalQuantity": 725.0000,
//                                   				"countryCode": "",
//                                   				"larStyleNo": "162447941",
//                                   				"season": "24Q4",
//                                   				"id": "1044649259081703424",
//                                   				"fabAccMatchNum": 0,
//                                   				"totalStitchNum": 0,
//                                   				"brand": "安踏大货",
//                                   				"pOnLineDate": "",
//                                   				"totalPackingNum": 0,
//                                   				"BRAND_EXT_CODE": "",
//                                   				"jinDuDetail": [
//                                   					{
//                                   						"styleNum": "162447941-2",
//                                   						"cheFengNums": 0,
//                                   						"hId": "1044649259081703424",
//                                   						"sizeCaption": "2XL",
//                                   						"kaiCaiNums": 0,
//                                   						"eTime": "2024-10-18 13:43:53",
//                                   						"qty": 47,
//                                   						"id": "1044649259081703424",
//                                   						"baoZhuangNums": 0,
//                                   						"sizeNo": "2XL",
//                                   						"escmId": "1044649259081703424"
//                                   					},
//                                   					{
//                                   						"styleNum": "162447941-2",
//                                   						"cheFengNums": 0,
//                                   						"hId": "1044649259081703424",
//                                   						"sizeCaption": "3XL",
//                                   						"kaiCaiNums": 0,
//                                   						"eTime": "2024-10-18 13:43:53",
//                                   						"qty": 6,
//                                   						"id": "1044649259081703424",
//                                   						"baoZhuangNums": 0,
//                                   						"sizeNo": "3XL",
//                                   						"escmId": "1044649259081703424"
//                                   					},
//                                   					{
//                                   						"styleNum": "162447941-2",
//                                   						"cheFengNums": 0,
//                                   						"hId": "1044649259081703424",
//                                   						"sizeCaption": "L",
//                                   						"kaiCaiNums": 0,
//                                   						"eTime": "2024-10-18 13:43:53",
//                                   						"qty": 215,
//                                   						"id": "1044649259081703424",
//                                   						"baoZhuangNums": 0,
//                                   						"sizeNo": "L",
//                                   						"escmId": "1044649259081703424"
//                                   					},
//                                   					{
//                                   						"styleNum": "162447941-2",
//                                   						"cheFengNums": 0,
//                                   						"hId": "1044649259081703424",
//                                   						"sizeCaption": "M",
//                                   						"kaiCaiNums": 0,
//                                   						"eTime": "2024-10-18 13:43:53",
//                                   						"qty": 214,
//                                   						"id": "1044649259081703424",
//                                   						"baoZhuangNums": 0,
//                                   						"sizeNo": "M",
//                                   						"escmId": "1044649259081703424"
//                                   					},
//                                   					{
//                                   						"styleNum": "162447941-2",
//                                   						"cheFengNums": 0,
//                                   						"hId": "1044649259081703424",
//                                   						"sizeCaption": "S",
//                                   						"kaiCaiNums": 0,
//                                   						"eTime": "2024-10-18 13:43:53",
//                                   						"qty": 101,
//                                   						"id": "1044649259081703424",
//                                   						"baoZhuangNums": 0,
//                                   						"sizeNo": "S",
//                                   						"escmId": "1044649259081703424"
//                                   					},
//                                   					{
//                                   						"styleNum": "162447941-2",
//                                   						"cheFengNums": 0,
//                                   						"hId": "1044649259081703424",
//                                   						"sizeCaption": "XL",
//                                   						"kaiCaiNums": 0,
//                                   						"eTime": "2024-10-18 13:43:53",
//                                   						"qty": 140,
//                                   						"id": "1044649259081703424",
//                                   						"baoZhuangNums": 0,
//                                   						"sizeNo": "XL",
//                                   						"escmId": "1044649259081703424"
//                                   					},
//                                   					{
//                                   						"styleNum": "162447941-2",
//                                   						"cheFengNums": 0,
//                                   						"hId": "1044649259081703424",
//                                   						"sizeCaption": "XS",
//                                   						"kaiCaiNums": 0,
//                                   						"eTime": "2024-10-18 13:43:53",
//                                   						"qty": 2,
//                                   						"id": "1044649259081703424",
//                                   						"baoZhuangNums": 0,
//                                   						"sizeNo": "XS",
//                                   						"escmId": "1044649259081703424"
//                                   					}
//                                   				],
//                                   				"orderPo": "2000000952",
//                                   				"totalCutNum": 0,
//                                   				"hId": "1044649259081703424",
//                                   				"yxhFloralPieceNum": 0,
//                                   				"business": "期货",
//                                   				"eTime": "2024-10-18 13:44:36",
//                                   				"larStyleNum": "162447941-2",
//                                   				"vendorName": "长汀",
//                                   				"stage": "大货",
//                                   				"yxhRealGetDate": "",
//                                   				"subName": "",
//                                   				"secSupplierName": "",
//                                   				"orderBatch": "期货",
//                                   				"confirmContractDate": "2024-10-15",
//                                   				"pCutingDate": "",
//                                   				"yxhPlateDate": "",
//                                   				"ORDER_BATCH_EXT_CODE": "",
//                                   				"COUNTRY_CODE": ""
//                                   			},
//                    ]
//                    }
//                    ]
//            """;
//
//    private String json = """
//            [
//                {
//                    "Success": true,
//                    "Msg": [
//                    {
//                                                               "Brand": "安踏",
//                                                               "Season": "24Q1",
//                                                               "Stage": "大货",
//                                                               "PreStyle_NoNum": "152410602-3",
//                                                               "PreFactory": "长汀",
//                                                               "Fabric_factory": "东进",
//                                                               "MaterialsType": "面料",
//                                                               "Fabric_No": "AG241MLSZ4741G06I03",
//                                                               "Fabric_Name": "50D锦氨平纹SZ4741",
//                                                               "texture_No": "AG241MLSZ4741",
//                                                               "PreColorName": "AC1601基础黑(面)/AC1601基础黑(底)",
//                                                               "PartNo": "A",
//                                                               "PartName": "捆条",
//                                                               "Quality_Sta": "无;耐皂洗皂液沾色≥3级;其他项目按安踏内控一等品;",
//                                                               "Yarn_proportion": "面层：84%锦纶16%氨纶，底层：95%聚酯纤维5%氨纶",
//                                                               "Yarn_period": "Face：50D/48F+20D*50D/48F+20D，Back：75D/144F+54D/24F+40D,32G",
//                                                               "Width": "139.00",
//                                                               "Weight": "370.00",
//                                                               "Functional": "三防/轻暖绒",
//                                                               "FabricQty": "8621.275536",
//                                                               "Urate": "1.77524",
//                                                               "PriceUnit": "元/码",
//                                                               "FabricColor_Sta": "对样衣色",
//                                                               "MaterialDes": "",
//                                                               "DyeColor": "",
//                                                               "Finishing_way": "复合短毛绒（含膜）",
//                                                               "MemoPriceDl": "",
//                                                               "FMatchColor": "",
//                                                               "PlanFabricDate": "",
//                                                               "Price": "55.00",
//                                                               "GroupView_ML": "7-5 OK",
//                                                               "Density": "172*124",
//                                                               "IndEmpDlPro":"印绣花性质",
//                                                               "PrintedOvertem":"130",
//                                                               "MaterialType": "针织里料"
//                                                           },
//                                                           {
//                                                               "Brand": "安踏",
//                                                               "Season": "24Q1",
//                                                               "Stage": "大货",
//                                                               "PreStyle_NoNum": "152410602-3",
//                                                               "PreFactory": "长汀",
//                                                               "Fabric_factory": "振兴",
//                                                               "MaterialsType": "面料",
//                                                               "Fabric_No": "AT000MLKD0023AAA001",
//                                                               "Fabric_Name": "全涤经编细密平纹KD0023",
//                                                               "texture_No": "AT000MLKD0023",
//                                                               "PreColorName": "AC1601基础黑",
//                                                               "PartNo": "B",
//                                                               "PartName": "袖里机绗",
//                                                               "Quality_Sta": "无;无;其他项目按安踏内控一等品;",
//                                                               "Yarn_proportion": "100%聚酯纤维",
//                                                               "Yarn_period": "20D",
//                                                               "Width": "71.00",
//                                                               "Weight": "80.00",
//                                                               "Functional": "无",
//                                                               "FabricQty": "91.203192",
//                                                               "Urate": "0.01878",
//                                                               "PriceUnit": "元/公斤",
//                                                               "FabricColor_Sta": "对标准色",
//                                                               "MaterialDes": "",
//                                                               "DyeColor": "",
//                                                               "Finishing_way": "无",
//                                                               "MemoPriceDl": "",
//                                                               "FMatchColor": "",
//                                                               "PlanFabricDate": "",
//                                                               "Price": "77.00",
//                                                               "GroupView_ML": "7-5 OK",
//                                                               "Density": ""
//                                                               "IndEmpDlPro":"印绣花性质",
//                                                               "PrintedOvertem":"130",
//                                                               "MaterialType": "针织里料"
//                                                           },
//                                                           {
//                                                                                                                          "Brand": "安踏",
//                                                                                                                          "Season": "24Q1",
//                                                                                                                          "Stage": "大货",
//                                                                                                                          "PreStyle_NoNum": "152410602-3",
//                                                                                                                          "PreFactory": "长汀",
//                                                                                                                          "Fabric_factory": "振兴",
//                                                                                                                          "MaterialsType": "面料",
//                                                                                                                          "Fabric_No": "AT000MLKD0023AAA001",
//                                                                                                                          "Fabric_Name": "全涤经编细密平纹KD0023",
//                                                                                                                          "texture_No": "AT000MLKD0023",
//                                                                                                                          "PreColorName": "AC1601基础黑",
//                                                                                                                          "PartNo": "C",
//                                                                                                                          "PartName": "捆条",
//                                                                                                                          "Quality_Sta": "无;无;其他项目按安踏内控一等品;",
//                                                                                                                          "Yarn_proportion": "100%聚酯纤维",
//                                                                                                                          "Yarn_period": "20D",
//                                                                                                                          "Width": "71.00",
//                                                                                                                          "Weight": "80.00",
//                                                                                                                          "Functional": "无",
//                                                                                                                          "FabricQty": "158.901408",
//                                                                                                                          "Urate": "0.03272",
//                                                                                                                          "PriceUnit": "元/公斤",
//                                                                                                                          "FabricColor_Sta": "对标准色",
//                                                                                                                          "MaterialDes": "",
//                                                                                                                          "DyeColor": "",
//                                                                                                                          "Finishing_way": "无",
//                                                                                                                          "MemoPriceDl": "",
//                                                                                                                          "FMatchColor": "",
//                                                                                                                          "PlanFabricDate": "",
//                                                                                                                          "Price": "77.00",
//                                                                                                                          "GroupView_ML": "7-5 OK",
//                                                                                                                          "Density": ""
//                                                                                                                          "IndEmpDlPro":"印绣花性质",
//                                                                                                                          "PrintedOvertem":"130",
//                                                                                                                          "MaterialType": "针织面料"
//                                                                                                                      },
//                                                                                                                      {
//                                                                                                                          "Brand": "安踏",
//                                                                                                                          "Season": "24Q1",
//                                                                                                                          "Stage": "大货",
//                                                                                                                          "PreStyle_NoNum": "152410602-3",
//                                                                                                                          "PreFactory": "长汀",
//                                                                                                                          "Fabric_factory": "东进",
//                                                                                                                          "MaterialsType": "面料",
//                                                                                                                          "Fabric_No": "AG241MLSZ4741P05393",
//                                                                                                                          "Fabric_Name": "50D锦氨平纹SZ4741",
//                                                                                                                          "texture_No": "AG241MLSZ4741",
//                                                                                                                          "PreColorName": "AC1601基础黑",
//                                                                                                                          "PartNo": "D",
//                                                                                                                          "PartName": "帽沿贴、下摆贴、袖口贴、后龟背",
//                                                                                                                          "Quality_Sta": "无;无;其他项目按安踏内控一等品;",
//                                                                                                                          "Yarn_proportion": "84%锦纶16%氨纶",
//                                                                                                                          "Yarn_period": "50D/48F+20D*50D/48F+20D",
//                                                                                                                          "Width": "139.00",
//                                                                                                                          "Weight": "126.00",
//                                                                                                                          "Functional": "三防",
//                                                                                                                          "FabricQty": "1077.683724",
//                                                                                                                          "Urate": "0.22191",
//                                                                                                                          "PriceUnit": "元/码",
//                                                                                                                          "FabricColor_Sta": "对标准色",
//                                                                                                                          "MaterialDes": "",
//                                                                                                                          "DyeColor": "",
//                                                                                                                          "Finishing_way": "PU透明膜",
//                                                                                                                          "MemoPriceDl": "",
//                                                                                                                          "FMatchColor": "",
//                                                                                                                          "PlanFabricDate": "",
//                                                                                                                          "Price": "33.00",
//                                                                                                                          "GroupView_ML": "7-5 OK",
//                                                                                                                          "Density": "172*124"
//                                                                                                                          "IndEmpDlPro":"印绣花性质",
//                                                                                                                          "PrintedOvertem":"130",
//                                                                                                                          "MaterialType": "针织面料"
//                                                                                                                      },
//                                                           {
//                                                                           "Brand": "安踏",
//                                                                           "Season": "24Q1",
//                                                                           "Stage": "大货",
//                                                                           "PreStyle_NoNum": "152410602-5",
//                                                                           "PreFactory": "长汀",
//                                                                           "Fabric_factory": "东进",
//                                                                           "MaterialsType": "面料",
//                                                                           "Fabric_No": "AG241MLSZ4741G06I03",
//                                                                           "Fabric_Name": "50D锦氨平纹SZ4741",
//                                                                           "texture_No": "AG241MLSZ4741",
//                                                                           "PreColorName": "AC4502云雾灰(面)/AC4502云雾灰(底)",
//                                                                           "PartNo": "A",
//                                                                           "PartName": "捆条",
//                                                                           "Quality_Sta": "无;耐光色牢度≥3-4;其他项目按安踏内控一等品;",
//                                                                           "Yarn_proportion": "面层：84%锦纶16%氨纶，底层：95%聚酯纤维5%氨纶",
//                                                                           "Yarn_period": "Face：50D/48F+20D*50D/48F+20D，Back：75D/144F+54D/24F+40D,32G",
//                                                                           "Width": "139.00",
//                                                                           "Weight": "370.00",
//                                                                           "Functional": "三防/轻暖绒",
//                                                                           "FabricQty": "3757.472984",
//                                                                           "Urate": "1.77524",
//                                                                           "PriceUnit": "元/码",
//                                                                           "FabricColor_Sta": "对样衣色",
//                                                                           "MaterialDes": "",
//                                                                           "DyeColor": "",
//                                                                           "Finishing_way": "复合短毛绒（含膜）",
//                                                                           "MemoPriceDl": "",
//                                                                           "FMatchColor": "",
//                                                                           "PlanFabricDate": "",
//                                                                           "Price": "55.00",
//                                                                           "GroupView_ML": "7-5 OK",
//                                                                           "Density": "172*124"
//                                                                           "IndEmpDlPro":"印绣花性质",
//                                                                           "PrintedOvertem":"130",
//                                                                           "MaterialType": "针织面料"
//                                                                       },
//                                                                       {
//                                                                           "Brand": "安踏",
//                                                                           "Season": "24Q1",
//                                                                           "Stage": "大货",
//                                                                           "PreStyle_NoNum": "152410602-5",
//                                                                           "PreFactory": "长汀",
//                                                                           "Fabric_factory": "振兴",
//                                                                           "MaterialsType": "面料",
//                                                                           "Fabric_No": "AT000MLKD0023AAA001",
//                                                                           "Fabric_Name": "全涤经编细密平纹KD0023",
//                                                                           "texture_No": "AT000MLKD0023",
//                                                                           "PreColorName": "AC4502云雾灰",
//                                                                           "PartNo": "B",
//                                                                           "PartName": "手背袋布",
//                                                                           "Quality_Sta": "无;无;其他项目按安踏内控一等品;",
//                                                                           "Yarn_proportion": "100%聚酯纤维",
//                                                                           "Yarn_period": "20D",
//                                                                           "Width": "71.00",
//                                                                           "Weight": "80.00",
//                                                                           "Functional": "无",
//                                                                           "FabricQty": "39.749748",
//                                                                           "Urate": "0.01878",
//                                                                           "PriceUnit": "元/公斤",
//                                                                           "FabricColor_Sta": "对标准色",
//                                                                           "MaterialDes": "",
//                                                                           "DyeColor": "",
//                                                                           "Finishing_way": "无",
//                                                                           "MemoPriceDl": "",
//                                                                           "FMatchColor": "",
//                                                                           "PlanFabricDate": "",
//                                                                           "Price": "77.00",
//                                                                           "GroupView_ML": "7-5 OK",
//                                                                           "Density": ""
//                                                                            "IndEmpDlPro":"印绣花性质",
//                                                                            "PrintedOvertem":"130",
//                                                                            "MaterialType": "梭织面料"
//                                                                       },
//                                                                       {
//                                                                                                                                                  "Brand": "安踏",
//                                                                                                                                                  "Season": "24Q1",
//                                                                                                                                                  "Stage": "大货",
//                                                                                                                                                  "PreStyle_NoNum": "152410602-5",
//                                                                                                                                                  "PreFactory": "长汀",
//                                                                                                                                                  "Fabric_factory": "振兴",
//                                                                                                                                                  "MaterialsType": "面料",
//                                                                                                                                                  "Fabric_No": "AT000MLKD0023AAA001",
//                                                                                                                                                  "Fabric_Name": "全涤经编细密平纹KD0023",
//                                                                                                                                                  "texture_No": "AT000MLKD0023",
//                                                                                                                                                  "PreColorName": "AC4502云雾灰",
//                                                                                                                                                  "PartNo": "C",
//                                                                                                                                                  "PartName": "袖里机绗（防水衬双层）",
//                                                                                                                                                  "Quality_Sta": "无;无;其他项目按安踏内控一等品;",
//                                                                                                                                                  "Yarn_proportion": "100%聚酯纤维",
//                                                                                                                                                  "Yarn_period": "20D",
//                                                                                                                                                  "Width": "71.00",
//                                                                                                                                                  "Weight": "80.00",
//                                                                                                                                                  "Functional": "无",
//                                                                                                                                                  "FabricQty": "69.255152",
//                                                                                                                                                  "Urate": "0.03272",
//                                                                                                                                                  "PriceUnit": "元/公斤",
//                                                                                                                                                  "FabricColor_Sta": "对标准色",
//                                                                                                                                                  "MaterialDes": "",
//                                                                                                                                                  "DyeColor": "",
//                                                                                                                                                  "Finishing_way": "无",
//                                                                                                                                                  "MemoPriceDl": "",
//                                                                                                                                                  "FMatchColor": "",
//                                                                                                                                                  "PlanFabricDate": "",
//                                                                                                                                                  "Price": "77.00",
//                                                                                                                                                  "GroupView_ML": "7-5 OK",
//                                                                                                                                                  "Density": ""
//                                                                                                                                                   "IndEmpDlPro":"印绣花性质",
//                                                                                                                                                   "PrintedOvertem":"130",
//                                                                                                                                                   "MaterialType": "梭织面料"
//                                                                                                                                              },
//                                                                                                                                              {
//                                                                                                                                                  "Brand": "安踏",
//                                                                                                                                                  "Season": "24Q1",
//                                                                                                                                                  "Stage": "大货",
//                                                                                                                                                  "PreStyle_NoNum": "152410602-5",
//                                                                                                                                                  "PreFactory": "长汀",
//                                                                                                                                                  "Fabric_factory": "东进",
//                                                                                                                                                  "MaterialsType": "面料",
//                                                                                                                                                  "Fabric_No": "AG241MLSZ4741P05393",
//                                                                                                                                                  "Fabric_Name": "50D锦氨平纹SZ4741",
//                                                                                                                                                  "texture_No": "AG241MLSZ4741",
//                                                                                                                                                  "PreColorName": "AC4502云雾灰",
//                                                                                                                                                  "PartNo": "D",
//                                                                                                                                                  "PartName": "帽沿贴、下摆贴、袖口贴、后龟背",
//                                                                                                                                                  "Quality_Sta": "无;无;其他项目按安踏内控一等品;",
//                                                                                                                                                  "Yarn_proportion": "84%锦纶16%氨纶",
//                                                                                                                                                  "Yarn_period": "50D/48F+20D*50D/48F+20D",
//                                                                                                                                                  "Width": "139.00",
//                                                                                                                                                  "Weight": "126.00",
//                                                                                                                                                  "Functional": "三防",
//                                                                                                                                                  "FabricQty": "469.694706",
//                                                                                                                                                  "Urate": "0.22191",
//                                                                                                                                                  "PriceUnit": "元/码",
//                                                                                                                                                  "FabricColor_Sta": "对标准色",
//                                                                                                                                                  "MaterialDes": "",
//                                                                                                                                                  "DyeColor": "",
//                                                                                                                                                  "Finishing_way": "PU透明膜",
//                                                                                                                                                  "MemoPriceDl": "",
//                                                                                                                                                  "FMatchColor": "",
//                                                                                                                                                  "PlanFabricDate": "",
//                                                                                                                                                  "Price": "33.00",
//                                                                                                                                                  "GroupView_ML": "7-5 OK",
//                                                                                                                                                  "Density": "172*124",
//                                                                                                                                                  "MaterialType": "梭织里料"
//                                                                                                                                              }
//                    ]
//                    }
//                    ]
//            """;
//
//
//}
