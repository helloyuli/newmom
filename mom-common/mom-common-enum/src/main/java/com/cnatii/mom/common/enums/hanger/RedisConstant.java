package com.cnatii.mom.common.enums.hanger;

/**
 * Redis常量类
 *
 * @author liyang
 */
public class RedisConstant {
    /**
     * 初始化线外车缝报工数据
     */
    public static final String YIELDAPPROVEOFFLINESTITCHING_INIT = "yieldApproveOffLineStitching:Init";
    /**
     * 初始化吊挂报工数据
     */
    public static final String YIELDAPPROVEHANGER_INIT = "yieldApproveHanger:Init";

    /**
     * 长汀衣拿吊挂token
     */
    public static final String INA_TOKEN = "ina:token";

    /**
     * 同安圣瑞斯吊挂token
     */
    public static final String SUNRISE_TOKEN = "sunrise:token";

    /**
     * 初始化吊挂报工数据
     */
    public static final String OLDFACTORYYIELDAPPROVEHANGER_INIT = "oldFactoryYieldApproveInitJobHandler:Init";

    /**
     * 衣架目的站
     */
    public static final String INA_CARRIER_DESTINATION_STATION = "carrier:destination:station:";

    /**
     * KP 按工序返工 的所有站位
     */
    public static final String INA_CARRIER_KP_QUALITY_OPERATION = "carrier:kp:quality:operation:";

    /**
     * KP按站位返工 的所有站位
     */
    public static final String INA_CARRIER_KP_QUALITY_STATION = "carrier:kp:quality:station:";

    /**
     * KP按站位返工 后的 站位
     */
    public static final String INA_CARRIER_KP_QUALITY_STATION_BACK = "carrier:kp:quality:station:back:";

    /**
     * KP按站位返工 后的 检修id
     */
    public static final String INA_CARRIER_KP_QUALITY_STATION_OVERHAUL = "carrier:kp:quality:station:overhaul";

    /**
     * KP按站位返工 后的 质检子表信息
     */
    public static final String INA_CARRIER_KP_QUALITY_STATION_OVERHAUL_FLAW = "carrier:kp:quality:station:overhaul:flaw";

    /**
     * 当前站位将要做的工序
     */
    public static final String INA_STATION_TODO_PROCESS = "station:todo:process:";

    /**
     * 当前站位的衣架将要做的工序
     * 删除老的数据, 吊挂重构后,该key不再使用
     */
    @Deprecated
    public static final String INA_STATION_CARRIER_TODO_PROCESS = "station:todo:process:";

    /**
     * 当前站位的衣架将要做的工序code
     */
    public static final String INA_STATION_CARRIER_TODO_PROCESS_CODE = "station:todo:processCode:";

    /**
     * 指定打战的 衣架号
     * 老的指定打战衣架处理完后,该key不再使用
     */
    @Deprecated
    public static final String INA_CARRIER_SPECIFIED = "carrier:specified:";

    /**
     * 该衣架号 对应的 人机排位信息
     * 兼容老的数据, 吊挂重构后,该key不再使用
     */
    @Deprecated
    public static final String INA_CARRIER_RANK = "carrier:rank:";


    /**
     * 当前线体上裁站的下一站是哪站
     */
    public static final String LINE_SHANGCAI_NEXT_STATION = "line:station:next:";


    /**
     * 当前线体上裁站的下一站是否满站
     */
    public static final String LINE_SHANGCAI_NEXT_STATION_FULL_MARK = "line:station:full:";

    /**
     * 衣架流水id
     */
    public static final String CARRIER_LOG_ID = "carrier:log:id:";

    /**
     * 总检 衣架信息
     */
    public static final String CARRIER_FINAL_CHECK = "carrier:final:check:";

    /**
     * 组检 衣架信息
     */
    public static final String CARRIER_GROUP_CHECK = "carrier:group:check:";

    /**
     * 中检 衣架信息
     */
    public static final String CARRIER_MIDDLE_CHECK = "carrier:middle:check:";

    /**
     * 修改衣架目的站标识
     */
    public static final String CARRIER_CHANGE_DESTINATION_FLAG = "carrier:change:destination:flag:";

    /**
     * 防止ina重复请求out接口
     */
    public static final String CARRIER_OUT_REPEAT = "carrier:out:repeat:";

    /**
     * 该站位每日递增数
     */
    public static final String INA_STORAGE_STATION_SORT = "storage:station:sort:";


    /**
     * 产线信息
     */
    public static final String LINE_INFO = "line:";

    /**
     * 站位信息-stationCode
     */
    public static final String STATION_INFO = "hanger:station:";

    /**
     * 用户信息
     */
    public static final String USER_INFO = "hanger:user:info:";

    /**
     * 工序库信息
     */
    public static final String PROCESS_LIB_INFO = "data:processLib:";

    /**
     * 用户token
     */
    public static final String USER_INA_TOKEN = "hanger:station:user:token:";

    /**
     * 吊挂刷新周期
     */
    public static final String REFRESH_CYCLE_DAY = "ct:hanger:refresh:cycle:day";

    /**
     * 站位下一站是否满站标识
     */
    public static final String INA_STATION_CARRIER_NEXT_PROCESS_FLAG = "station:carrier:next:process:flag:";

    /**
     * 站位满站标识
     */
    public static final String STATION_FULLSTATION_LABEL = "station:fullstation:label:";

    /**
     * 下一站是从哪个站来的
     */
    public static final String STATION_TOSTATION_FROM = "station:tostation:from:";

    /**
     * 衣架报工日志
     */
    public static final String INA_CARRIER_DONE_LOG = "carrier:done:log:";
    /**
     * 装箱码
     */
    public static final String PACKING_CODE_NUM = "packing:code:num:";
    /**
     * 工段名称
     */
    public static final String DATA_WORKSHOP_NAME = "data:workshop:name:";

    /**
     * MODEL_ID
     */
    public static final String PRODUCT_MODEL_ID = "product:model:id:";
    /**
     * 用户角色
     */
    public static final String ACCOUNT_USER_ROLE = "account:user:role:";

    /**
     * 菜单按钮接口权限
     */
    public static final String ACCOUNT_USER_BUTTON_INTERFACEURL = "account:menu:buttonInterfaceUrl:";
    /**
     * 制单信息-制单号
     */
    public static final String PRODUCT_MAKINGORDER_MAKINGNUMBER = "product:MakingOrder:makingNumber:";
    /**
     * 用户信息 -工号
     */
    public static final String ACCOUNT_USER_INFO_WORKNO = "account:user:workNo:";
}
