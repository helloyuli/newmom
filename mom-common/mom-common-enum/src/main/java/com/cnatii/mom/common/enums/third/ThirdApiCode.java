package com.cnatii.mom.common.enums.third;

import lombok.Getter;

/**
 * 三方接口code
 *
 * @author fyname
 * @date 2023 /09/22
 */
@Getter
public enum ThirdApiCode {
    /**
     * Receiveorderdatabyaisc third api code.
     */
    MDMUSERDATAPUSH("mdmUserDataPush", "MDM用户主数据推送"),
    /**
     * Getbomstyleno third api code.
     */
    GETBOMSTYLENO("GetBomStyleNo", "ESCM获取BOM信息"),
    /**
     * Getsizeinfo third api code.
     */
    GETSIZEINFO("GetSizeInfo", "ESCM获取尺码信息"),
    /**
     * Getfabricinfo third api code.
     */
    GETFABRICINFO("GetFabricInfo", "ESCM获取面料信息"),

    /**
     * ESCM获取样衣数量数据
     */
    GETYYGLQDCPYY("GetYYGLQD_CPYY", "ESCM获取样衣数量数据"),
    /**
     * ESCM获取安踏开发辅料进度
     */
    GETKJDCPFL("GetKFJD_CPFL", "获取安踏开发辅料进度"),

    /**
     * ESCM获取斐乐开发面料进度
     */
    GETKFJDCPML("GetKFJD_CPML", "获取斐乐开发面料进度"),
    /**
     * ESCM获取安踏统筹跟单进度
     */
    GETTCGDJDCPML("GetTCGDJD_CPML", "获取安踏统筹跟单进度"),
    /**
     * escm 获取款式复版任务进度
     */
    GETYYFBJDCPYY("GetYYFBJD_CPYY", "获取款式复版任务进度"),
    /**
     * ESCM获取调BI调转汇总
     */
    DEVFACTOBI("DevFacToBI", "ESCM获取调BI调转汇总"),
    /**
     * Getaccessoriesinfo third api code.
     */
    GETACCESSORIESINFO("GetAccessoriesInfo", "ESCM获取辅料信息"),
    /**
     * Getorderinfo third api code.
     */
    GETORDERINFO("GetOrderInfo", "ESCM获取订单信息"),

    GETDHJD_CP_DETAIL("GetDHJD_CP_Detail", "获取大货成衣进度详情"),

    GET_CRAFT_REVIE("GetCRAFT_REVIE", "获取大货阶段工艺审核"),

    GETCONTRACTFOB("GetContractFOB", "获取合同成本"),

    /**
     * Getorderinfobyaisc third api code.
     */
    GETORDERINFOBYAISC("400AT-1048", "AISC获取订单信息"),
    /**
     * Receiveorderdatabyaisc third api code.
     */
    RECEIVEORDERDATABYAISC("400AT-1049", "AISC反写订单进度信息"),

    /**
     * Getfactorypreorderinfo third api code.
     */
    FACTORYPREORDERDATABYAISC("400AT-1102", "AISC 自营工厂获取订单（预下单、最终订单）"),
    /**
     * IOT实时总耗电量
     */

    IOTPOWERCONSUMPTION("iot_power_consumption", "IOT实时总耗电量"),
    /**
     * AISC获取订单Fob信息
     */
    GETORDERFOB("400AT-1105", "AISC获取订单Fob信息"),
    /**
     * 同安吊挂获取Token
     */
    TAHANGERGETTOKEN("TAHangerGetToken", "同安吊挂获取Token"),
    /**
     * 同安吊挂验证Token
     */
    TAHANGERTOKENVALIDATE("SunriseTokenValidate", "同安吊挂验证Token"),
    /**
     * 同安吊挂产量信息
     */
    TAHANGERGETWORKDETAIL("TAHangeretWorkDetail", "同安吊挂产量信息"),
    /**
     * 同安吊挂新增制单
     */
    TAHANGERADDMOM("TAHangerAddMom", "同安吊挂新增制单");

    private final String code;
    private final String value;

    ThirdApiCode(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
