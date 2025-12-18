package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.product.vo.input.ModelAnalysisPushVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisPutVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 款式工序法分析表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
public interface ModelAnalysisService {


    /**
     * 创建款式工序分析
     *
     * @param addDto 添加dto
     */
    void createAnalysis(ModelAnalysisAddDto addDto);

    Boolean createAnalysisToOrder(ModelAnalysisAddDto addDto);

    /**
     * 同安-创建款式工序分析
     *
     * @param addDto 添加dto
     */
    void taCreateAnalysis(ModelAnalysisAddDto addDto);

    /**
     * 创建款式工序分析 (款式同步使用)
     *
     * @param addDto 添加dto
     */
    void createSysModelAnalysis(ModelAnalysisAddDto addDto);


    /**
     * 分页查询款式工序分析
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ModelAnalysisViewDto}>
     */
    PageInfo<ModelAnalysisViewDto> queryPage(ModelAnalysisQueryDto queryDto);


    /**
     * 通过主键查询款式工序分析
     *
     * @param id id
     * @return {@link ModelAnalysisViewDto}
     */
    ModelAnalysisViewDto queryById(String id, Integer functionType);


    /**
     * 校验提交
     *
     * @param id 身份证件
     * @return {@link String}
     */
    String checkSubmit(String id);

    /**
     * 分页查询色组维度的款式工序分析列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ModelAnalysisViewDto}>
     */
    PageInfo<ModelAnalysisViewDto> queryArticleList(ModelAnalysisQueryDto queryDto);

    /**
     * 工价创建分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    PageInfo<ModelAnalysisViewDto> queryPriceCreatePage(ModelAnalysisQueryDto queryDto);

    /**
     * 款式工序分析审核
     *
     * @param modify 修改
     */
    void examine(ModelAnalysisModifyDto modify);

    /**
     * 提交款式工价
     *
     * @param putVo 修改
     * @return {@link Boolean}
     */
    Boolean submitWage(ModelAnalysisPushVo putVo);

    /**
     * 款式工序分析导出工序
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void exportExcel(ModelAnalysisQueryDto queryDto, HttpServletResponse response);

    /**
     * 款式工序分析导出工序
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void taExportExcel(ModelAnalysisQueryDto queryDto, HttpServletResponse response);

    /**
     * 工序编排导出
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void exportProcessArrange(ModelAnalysisQueryDto queryDto, HttpServletResponse response);

    /**
     * 修改款式中的宽放及订单系数
     *
     * @param modelAnalysisModifyDto 模型分析修改dto
     * @return {@link Boolean}
     */
    Boolean modifyModel(ModelAnalysisModifyDto modelAnalysisModifyDto);

    /**
     * 推送工序
     *
     * @param analysisId 分析id
     * @return {@link Boolean}
     */
    Boolean pushProcess(String analysisId);

    /**
     * 清空工价
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    Boolean clearWages(ModelAnalysisAddDto addDto);


    /**
     * 拷贝工价
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    Boolean copyWages(ModelAnalysisAddDto addDto);


    /**
     * 退回工序分析
     *
     * @param modifyDto 修改数据
     */
    void backProcessAnalysis(ModelAnalysisModifyDto modifyDto);

    /**
     * 工价预览
     *
     * @param modifyDto 修改数据
     * @author lifuhao
     * @date 2024/08/14 09:20:43
     */
    JSONObject pricePreview(ModelAnalysisModifyDto modifyDto);

    /**
     * 工序分析导入预估工价
     *
     * @param file 文件
     * @author lifuhao
     * @date 2025/06/03 11:17:55
     */
    Boolean importEstimateWages(MultipartFile file);
    /**
     * 工配工段序创建审核
     *
     * @param modify 修改
     * @return {@link Boolean}
     */
    Boolean cropExamine(ModelAnalysisModifyDto modify);

    /**
     * 配套工段工价创建分页查询
     *
     * @param queryModelAnalysisDto 查询模型分析dto
     * @return {@link PageInfo}<{@link ModelAnalysisViewDto}>
     */
    PageInfo<ModelAnalysisViewDto> queryCropPriceCreatePage(ModelAnalysisQueryDto queryModelAnalysisDto);

    /**
     * 配套工序推送
     *
     * @param putVo 工序推送vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/06/26 11:15:29
     */
    Boolean pushProcessCrop(ModelAnalysisPutVo putVo);

    /**
     * 同安-同步订单系数
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean taSyncOrderLevel(ModelAnalysisModifyDto modifyDto);

    /**
     * 同安-工价创建分页查询
     *
     * @param queryModelAnalysisDto 查询模型分析dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    PageInfo<ModelAnalysisViewDto> taQueryPriceCreatePage(ModelAnalysisQueryDto queryModelAnalysisDto);

    /**
     *  修改款式工序分析标志
     *
     * @param modifyDto 修改dto
     */
    void modifyAnalysisFlag(ModelAnalysisModifyDto modifyDto);

    /**
     *  款式工序分析版本审核(仅用于生成下一阶段的任务)
     *
     * @param modify 修改
     * @return {@link Boolean }
     */
    Boolean reviewVersion(ModelAnalysisModifyDto modify);

    /**
     *  工序版本退回
     *
     * @param modifyDto 修改数据
     */
    void backProcessVersion(ModelAnalysisModifyDto modifyDto);

    /**
     * 款式工序分析-已有款式复制查询列表接口（版本）
     *
     * @param queryModelAnalysisDto 查询模型分析dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    PageInfo<ModelAnalysisViewDto> queryVersionArticlePage(ModelAnalysisQueryDto queryModelAnalysisDto);

    /**
     * 拷贝工价-同安
     *
     * @param modelAnalysisAddDto 查询模型分析dto
     * @return {@link Boolean }
     */
    Boolean taCopyWages(ModelAnalysisAddDto modelAnalysisAddDto);

    /**
     *  查询款式工序法分析表详情
     *
     * @param queryDto 查询dto
     * @return {@link ModelAnalysisViewDto }
     */
    ModelAnalysisViewDto queryByCropModel(ModelAnalysisQueryDto queryDto);

    /**
     *  冻结工序编排
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     */
    Boolean freezeProcessArrange(ModelAnalysisModifyDto modifyDto);

    /**
     *  解冻工序编排
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     */
    Boolean unfreezeProcessArrange(ModelAnalysisModifyDto modifyDto);
}
