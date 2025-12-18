package com.cnatii.mom.product.service;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PurchaseOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.product.vo.input.PurchaseOrderDetailPostVo;
import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.output.PurchaseOrderDetailFileVo;

import com.cnatii.mom.product.vo.output.ThirdEScmAccessoriesGetVo;
import com.cnatii.mom.product.vo.query.PurchaseOrderDetailQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 采购订单明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
public interface PurchaseOrderDetailService {


    /**
     * 更新物料详情中的预下单数
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateProQuantity(PurchaseOrderDetailModifyDto modifyDto);

    /**
     * 材料详情导出表格
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void materialDetailExportExcel(PurchaseOrderDetailQueryDto queryDto, HttpServletResponse response);


    /**
     * mrp计算详情excel导出
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void mrpDetailExportExcel(PurchaseOrderDetailQueryDto queryDto, HttpServletResponse response);

    /**
     * 物料明细导入excel
     *
     * @param file     文件
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    Boolean materialDetailImportExcel(MultipartFile file, PurchaseOrderDetailQueryDto queryDto);


    /**
     * mrp计算详情页导入料率
     *
     * @param file     文件
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    Boolean mrpDetailImportExcel(MultipartFile file, PurchaseOrderDetailQueryDto queryDto);

    /**
     * 待采订单列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link PurchaseOrderDetailViewDto}>
     */
    List<PurchaseOrderDetailViewDto> queryList(PurchaseOrderDetailQueryDto queryDto);

    /**
     * 待采订单列表查询(动态)
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray}
     */
    JSONArray queryOrderDetailList(PurchaseOrderDetailQueryDto queryDto);


    /**
     * 根据条件查询采购订单MRP计算列表查询
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray}
     */
    JSONObject queryMrpDetailList(PurchaseOrderDetailQueryDto queryDto);

    /**
     * 同步面料信息
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean syncFabric(PurchaseOrderDetailAddDto addDto);


    /**
     * 同步配件列表
     *
     * @param addDto 添加dto
     */
    List<ThirdEScmAccessoriesGetVo> syncAccessoriesList(PurchaseOrderDetailAddDto addDto);


    /**
     * 提交配件清单
     *
     * @param postVo 邮政信箱
     */
    void submitAccessoriesList(PurchaseOrderDetailPostVo postVo);


    /**
     * 辅料(衬)列表
     *
     * @param addDto 添加dto
     * @return {@link List }<{@link ModelBomGetVo }>
     */
    List<ModelBomGetVo> syncBomList(PurchaseOrderDetailAddDto addDto);


    /**
     * 提交辅料(衬)列表
     *
     * @param postVo 邮政信箱
     */
    void submitBomList(PurchaseOrderDetailPostVo postVo);

    /**
     * 发送邮件弹窗文件地址接口
     * @param queryVo
     * @return
     */
    PurchaseOrderDetailFileVo emailSendingFileUrl(PurchaseOrderDetailQueryVo queryVo);

    /**
     * 采购订单导出表格
     * @param purchaseOrderDetailQueryDto
     * @param response
     */
    void orderInquiryExportExcel(PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto, HttpServletResponse response);


    /**
     * 采购订单导出excel
     *
     * @param purchaseOrderDetailQueryDto 采购订单明细查询dto
     * @param response                    回答
     * @author lifuhao
     * @date 2024/05/18 14:29:56
     */
    void purchaseOrderExportExcel(PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto, HttpServletResponse response);

    /**
     * 计算mrp
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    Boolean computeMrp(PurchaseOrderDetailQueryDto queryDto);


    /**
     * 提交申请
     *
     * @param param 参数
     * @return {@link Boolean}
     */
    Boolean submitApply(String param);


    /**
     * 查询采购订单详细信息页面
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单详细信息dto
     * @return {@link PageInfo }<{@link PurchaseOrderDetailViewDto }>
     * @author lifuhao
     * @date 2024/05/21 16:45:11
     */
    PageInfo<PurchaseOrderDetailViewDto> queryPurchaseOrderDetailPage(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto);

    /**
     * 供应商采购订单详细信息页面 根据当前用户供应商限制查询
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单详细信息dto
     * @return {@link PageInfo }<{@link PurchaseOrderDetailViewDto }>
     * @author lifuhao
     * @date 2024/06/14 15:34:49
     */
    PageInfo<PurchaseOrderDetailViewDto> queryOutPurchaseOrderDetailPage(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto);

    /**
     * 同步面料价格
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/01 14:51:26
     */
    Boolean syncFabricPrice(PurchaseOrderDetailAddDto addDto);

    /**
     * 损失更新导入
     *
     * @param file     文件
     * @param queryDto 查询dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/15 15:22:56
     */
    Boolean lossUpdateImport(MultipartFile file, PurchaseOrderDetailQueryDto queryDto);

    /**
     * 删除
     *
     * @param id 身份证件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/15 16:40:56
     */
    Boolean delete(String id);

    /**
     * 更新损耗
     *
     * @param purchaseOrderDetailQueryDto 采购订单明细查询dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/15 19:12:13
     */
    Boolean updateLoss(PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto);

    /**
     * 更新料率
     *
     * @param objectNode 对象节点
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/18 10:21:48
     */
    Boolean updatePurchaseRate(String objectNode);

    /**
     * 动态表头导入
     *
     * @param file     文件
     * @param queryDto 查询dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/05/07 11:00:58
     */
    Boolean dynamicHeaderImport(MultipartFile file, PurchaseOrderDetailQueryDto queryDto);

    /**
     * 将采购订单详细信息同步到sap
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2025/05/09 17:00:26
     */
    RestResult<String> syncPurchaseOrderDetailToSap(PurchaseOrderDetailQueryDto queryVo);
}
