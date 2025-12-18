package com.cnatii.mom.common.enums.hanger;

/**
 * The type Url constant.
 *
 * @author liyang
 */
public class UrlConstant {

    /**
     * 查询用户信息
     * <p>
     * 对应mom-account服务
     * get方式
     * 返回单个实体信息
     */
    public static final String MES_QUERY_USER_INFO = "/account/user/queryByPresentNum/";

    /**
     * 根据条件查询目录信息
     * <p>
     * 对应mom-account服务
     * post方式
     * 返回单个实体信息
     */
    public static final String MES_QUERY_MENU_INFO = "/account/menu/queryMenuByModel";

    /**
     * 根据ID查询部门信息
     * <p>
     * 对应mom-account服务
     * get方式
     * 返回单个实体信息
     */
    public static final String MES_QUERY_DEPT_INFO = "/account/dept/queryHttpById/";

    /**
     * 根据ID查询疵点信息
     * <p>
     * 对应mom-crop服务
     * get方式
     * 返回单个实体信息
     */
    public static final String MES_QUERY_QUALITYTESTPROJECT_INFO = "/crop/qualityTestProject/queryHttpById/";


    /**
     * mes通过idlist查询qualitytestproject
     */
    /**
     * 根据ID列表查询疵点信息
     * <p>
     * 对应mom-crop服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_QUALITYTESTPROJECT_BYIDLIST = "/crop/qualityTestProject/queryByIdList";

    /**
     * 获取款式下配置的工序(拼装过数据的)
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_PROCESSLIB_INFO = "/product/model-process-lib/queryHttpAllList";


    /**
     * mes查询分析过程信息
     */
    /**
     * 根据ID查询分析工序信息
     * <p>
     * 对应mom-product服务
     * get方式
     * 返回单个实体信息
     */
    public static final String MES_QUERY_ANALYSIS_PROCESS_INFO = "/product/modelAnalysisProcess/queryHttpAnalysisProcess";

    /**
     * 查询所有款式
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_MODEL_INFO = "/product/model/queryHttpAllModel";

    /**
     * 根据ID查询款式信息
     * <p>
     * 对应mom-product服务
     * get方式
     * 返回单个实体信息
     */
    public static final String MES_QUERY_MODEL_ID_INFO = "/product/model/queryHttpById/";

    /**
     * 根据条件查询款式基础信息-关联色域列表
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_MODEL_COLOUR_INFO = "/product/model-colour-group/queryHttpList";

    /**
     * 根据用户ID集合查询用户信息
     * <p>
     * 对应mom-account服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_USER_ALL_INFO = "/account/user/getHttpAllInfo";

    /**
     * 根据条件查询字典信息
     * <p>
     * 对应mom-data服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_DATA_DICTION_INFO = "/data/dataDictionaryDetail/queryHttpByModel";

    /**
     * 根据ID查询设备类型信息
     * <p>
     * 对应mom-data服务
     * get方式
     * 返回单个实体信息
     */
    public static final String MES_QUERY_DATA_DEVICE_TYPE_INFO = "/data/device-type/queryHttpById/";

    /**
     * 根据ID查询菲票打印信息
     * <p>
     * 对应mom-crop服务
     * get方式
     * 返回单个实体信息
     */
    public static final String MES_QUERY_INSTRUCTFORMPRINT = "/crop/instruct-form-print/queryHttpById/";

    /**
     * 根据条件查询线外报工信息
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_REPORT_RECORD_INFO = "/product/report-record/queryRrHttpList";

    /**
     * 根据条件查询销售订单详情
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_ORDER_DETAILS_INFO = "/product/orderDetails/queryRrHttpList";

    /**
     * 根据条件查询班组部门日历设置表
     * <p>
     * 对应mom-product服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_CALENDAR_SETTING_DEPT_INFO = "/product/calendar-setting-dept/queryList";

    /**
     * 根据吊挂领裁汇总信息
     * <p>
     * 对应mom-report服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_HANGER_RECEIVE_SUMMARY_INFO = "/report/hanger-receive-summary/queryList";

    /**
     * 根据吊挂领裁日志信息
     * <p>
     * 对应mom-report服务
     * post方式
     * 返回多个实体信息
     */
    public static final String MES_QUERY_RECEIVE_LOG_INFO = "/report/receiveLog/queryList";
}
