package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * 获取大伙诚意进度详情主节点
 *
 * @author WangY
 * @date 2025/06/29
 */
@Data
public class ThirdEscmBulkGarmentProgressDetailsDto {

    @JSONField(name = "EscmId")
    private String EscmId;

    @JSONField(name = "Season")
    private String Season;

    @JSONField(name = "Stage")
    private String Stage;

    @JSONField(name = "Brand")
    private String Brand;

    @JSONField(name = "OrderBatch")
    private String OrderBatch;

    @JSONField(name = "LarStyle_No")
    private String LarStyle_No;

    @JSONField(name = "LarStyle_Num")
    private String LarStyle_Num;

    @JSONField(name = "CountryCode")
    private String CountryCode;

    @JSONField(name = "ColorName")
    private String ColorName;

    @JSONField(name = "P_CutingDate")
    private String P_CutingDate;

    @JSONField(name = "FabAccMatchDate")
    private String FabAccMatchDate;

    @JSONField(name = "P_OnLineDate")
    private String P_OnLineDate;

    @JSONField(name = "P_EndStitchDate")
    private String P_EndStitchDate;

    @JSONField(name = "FabAccMatchNum")
    private String FabAccMatchNum;

    @JSONField(name = "PrePlateCheck")
    private String PrePlateCheck;

    @JSONField(name = "TotalCutNum")
    private String TotalCutNum;

    @JSONField(name = "N_TotalCutNum")
    private String N_TotalCutNum;

    @JSONField(name = "TotalStitchNum")
    private String TotalStitchNum;

    @JSONField(name = "N_TotalStitchNum")
    private String N_TotalStitchNum;

    @JSONField(name = "TotalPackingNum")
    private String TotalPackingNum;

    @JSONField(name = "N_InquiryNum")
    private String N_InquiryNum;

    @JSONField(name = "TotalInquiryNum")
    private String TotalInquiryNum;

    @JSONField(name = "Memo")
    private String Memo;

    @JSONField(name = "EUser")
    private String EUser;

    @JSONField(name = "SeasonalProp")
    private String SeasonalProp;

    @JSONField(name = "FacGroup")
    private String FacGroup;

    @JSONField(name = "PeopleNums")
    private String PeopleNums;

    @JSONField(name = "DayOutput")
    private String DayOutput;

    @JSONField(name = "P_PakageDate")
    private String P_PakageDate;

    @JSONField(name = "R_OnLineDate")
    private String R_OnLineDate;

    @JSONField(name = "R_EndStitchDate")
    private String R_EndStitchDate;

    @JSONField(name = "P_PakageDate")
    private String R_PakageDate;

    @JSONField(name = "P_MidChkdate")
    private String P_MidChkdate;

    @JSONField(name = "R_MidChkdate")
    private String R_MidChkdate;

    @JSONField(name = "P_TailChkDate")
    private String P_TailChkDate;

    @JSONField(name = "R_TailChkDate")
    private String R_TailChkDate;

    @JSONField(name = "TailTestDate")
    private String TailTestDate;

    @JSONField(name = "P_InboundDate")
    private String P_InboundDate;

    @JSONField(name = "R_InboundDate")
    private String R_InboundDate;

    @JSONField(name = "OverdueNums")
    private String OverdueNums;

    @JSONField(name = "LatentOverdueNums")
    private String LatentOverdueNums;

    @JSONField(name = "Question")
    private String Question;

    @JSONField(name = "Solution")
    private String Solution;

    @JSONField(name = "PersonLiable")
    private String PersonLiable;

    @JSONField(name = "Sign")
    private String Sign;

    @JSONField(name = "P_CutingDate")
    private String R_CutingDate;

    @JSONField(name = "P_PreSampleDate")
    private String P_PreSampleDate;

    @JSONField(name = "R_PreSampleDate")
    private String R_PreSampleDate;

    @JSONField(name = "R_FabAccMatchDate")
    private String R_FabAccMatchDate;

    @JSONField(name = "SecSupplierName")
    private String SecSupplierName;

    @JSONField(name = "YN_FBatchPrePlate")
    private String YN_FBatchPrePlate;

    @JSONField(name = "YXHPlateDate")
    private String YXHPlateDate;

    @JSONField(name = "YXHFloralPieceNum")
    private String YXHFloralPieceNum;

    @JSONField(name = "YXHRealGetDate")
    private String YXHRealGetDate;

    @JSONField(name = "YXHBackFloralPieceNum")
    private String YXHBackFloralPieceNum;

    @JSONField(name = "NodusQuestion")
    private String NodusQuestion;

    @JSONField(name = "ProductState")
    private String ProductState;

    @JSONField(name = "LatentOverDueDays")
    private String LatentOverDueDays;

    @JSONField(name = "MainBodyMatchNum")
    private String MainBodyMatchNum;

    @JSONField(name = "ExceptionWarning")
    private String ExceptionWarning;

    @JSONField(name = "ConfirmContractDate")
    private String ConfirmContractDate;

    @JSONField(name = "P_ClothesConfirmDate")
    private String P_ClothesConfirmDate;

    @JSONField(name = "TotalQuantity")
    private String TotalQuantity;

    @JSONField(name = "Business")
    private String Business;

    @JSONField(name = "ETime")
    private String ETime;

    @JSONField(name = "WareHouse")
    private String WareHouse;

    @JSONField(name = "OrderPO")
    private String OrderPO;

    @JSONField(name = "PackagePO")
    private String PackagePO;

    @JSONField(name = "SaleNumber")
    private String SaleNumber;

    @JSONField(name = "PackageSale")
    private String PackageSale;

    @JSONField(name = "TotalOnlineQuantity")
    private String TotalOnlineQuantity;

    @JSONField(name = "JinDu_Detail")
    private List<ThirdEscmJinDuDetailDto> JinDuDetail;
}
