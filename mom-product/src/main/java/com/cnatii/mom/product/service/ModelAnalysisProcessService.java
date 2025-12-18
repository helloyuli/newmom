package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisComponentViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessByArticleNoViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWorkshopViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.vo.input.ModelAnalysisProcessByWorkshopPostVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisProcessMatchRatioVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
public interface ModelAnalysisProcessService {


    /**
     * 添加工序
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean addProcess(ModelAnalysisProcessAddDto addDto);


    /**
     * 款式工序分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link ModelAnalysisProcessViewDto}>
     */
    PageInfo<ModelAnalysisProcessViewDto> queryPage(ModelAnalysisProcessQueryDto queryDto);


    /**
     * 更新工序
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateProcess(ModelAnalysisProcessModifyDto modifyDto);

    /**
     * 更新单个工序
     *
     * @param modifyDto 修改数据
     */
    void updateSingleProcess(ModelAnalysisProcessModifyDto modifyDto);

    /**
     * 批量更新工序
     *
     * @param processList 进程列表
     */
    void batchUpdateProcess(String analysisId, String articleNo, List<ModelAnalysisProcess> processList);


    /**
     * 复制款式工序分析的工序
     *
     * @param modelAnalysisProcessAddDto 参数
     * @return {@link Boolean}
     */
    Boolean copyAnalysis(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto);


    /**
     * 工序编排复制工序
     *
     * @param modelAnalysisProcessAddDto 添加dto模型分析过程
     * @return {@link Boolean }
     */
    void copyAnalysisArrange(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto);

    /**
     * 批量导入工价
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析编号
     * @return {@link Boolean}
     */
    Boolean importExistProcessWages(MultipartFile file, String articleNo, String analysisId, Integer versionNumber);


    /**
     * 批量导入工序
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析id
     * @return {@link Boolean}
     */
    Boolean importProcess(MultipartFile file, String articleNo, String analysisId);

    /**
     * 工序编排批量导入工序
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析id
     * @return {@link Boolean}
     */
    Boolean importProcessArrange(MultipartFile file, String articleNo, String analysisId);

    /**
     * 查询列表
     *
     * @param queryModelAnalysisProcessDto 查询模型分析过程dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    List<ModelAnalysisProcessViewDto> queryList(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto);


    /**
     * 计算工价总额
     *
     * @param viewDtoList 查看dto列表
     * @return {@link List }<{@link TotalVO }>
     */
    List<TotalVO> querySumWages(List<ModelAnalysisProcessViewDto> viewDtoList);


    /**
     * 查询款式工序分析第二阶段的工序
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisProcessViewDto}>
     */
    List<ModelAnalysisProcessViewDto> queryHttpList(ModelAnalysisProcessQueryDto queryDto);

    /**
     * @Description: 通过主键对工序进行禁用
     * @Author: sxm
     * @Date: 2024/3/22 11:49
     */
    Boolean deleteById(String id);

    /**
     * @Description: 通过主键列表对工序进行批量禁用
     * @Author: sxm
     * @Date: 2024/4/8 15:43
     */
    Boolean batchDelete(List<String> processIdList);


    /**
     * 按id对工序进行删除
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    void removeById(String id);


    /**
     * 通过主键列表对工序进行批量删除
     *
     * @param processIdList 进程id列表
     * @return {@link Boolean}
     */
    void batchRemove(List<String> processIdList);

    /**
     * @Description: 查询款式工序分析下的工段
     * @Author: sxm
     * @Date: 2024/3/22 15:31
     */
    List<ModelAnalysisWorkshopViewDto> queryAnalysisWorkshop(ModelAnalysisProcessQueryDto modelAnalysisProcessQueryDto);

    /**
     * @Description: 查询款式工序分析工段下的工序
     * @Author: sxm
     * @Date: 2024/3/22 15:31
     */
    List<ModelAnalysisProcessByArticleNoViewDto> queryProcessByWorkshop(ModelAnalysisProcessByWorkshopPostVo postVo);

    List<ModelAnalysisProcessViewDto> queryAudited(ModelAnalysisProcessQueryDto queryDto);

    /**
     * 批量保存工序
     *
     * @param modelAnalysisAddDto 添加dto模型分析
     * @return {@link Boolean }
     */
    Boolean batchSaveProcess(ModelAnalysisAddDto modelAnalysisAddDto);


    /**
     * 查询款式工序分析部件
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisComponentViewDto }>
     */
    List<ModelAnalysisComponentViewDto> queryComponent(ModelAnalysisQueryDto queryDto);


    /**
     * 导出工价创建的表格
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void exportProcessWages(ModelAnalysisQueryDto queryDto, HttpServletResponse response);

    /**
     * 清空基准时间，异常事件，测定事件，异常单价，工序等级等
     *
     * @param addDto 添加dto
     */
    void clearData(ModelAnalysisProcessAddDto addDto);

    /**
     * 批量修改工序等级
     *
     * @param addDto 添加dto
     */
    void batchUpdateProcessLevel(ModelAnalysisProcessAddDto addDto);


    /**
     * 根据标识对需要计算的数据进行计算
     *
     * @param getVo 获取vo
     * @return {@link ModelAnalysisProcessGetVo }
     */
    ModelAnalysisProcessGetVo computeData(ModelAnalysisProcessGetVo getVo);


    /**
     * 工序编排一键添加默认工序
     *
     * @param addDto 添加dto
     */
    void simpleAddProcess(ModelAnalysisAddDto addDto);


    /**
     * 配套工序维护
     *
     * @param addDto 添加dto
     */
    void mobileAddProcess(ModelAnalysisAddDto addDto);


    /**
     * 工序维护查询
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    List<ModelAnalysisProcessViewDto> queryProcessList(ModelAnalysisProcessQueryDto queryDto);


    void fixNewProcessTableData();

    RestResult<String> fixNewProcessTableDataRemain();


    /**
     * 工序匹配订单比例
     *
     * @param matchRatioVo
     * @return
     */
    Boolean matchOrderRatio(ModelAnalysisProcessMatchRatioVo matchRatioVo);

    /**
     *  工序编排复制工序-同安
     *
     * @param modelAnalysisProcessAddDto 添加工序
     */
    void taCopyAnalysisArrange(ModelAnalysisProcessAddDto modelAnalysisProcessAddDto);

    /**
     *  工序修改-同安
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean taUpdate(ModelAnalysisProcessModifyDto modifyDto);

    /**
     *  工序导出-同安
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    void exportVersionProcessWages(ModelAnalysisQueryDto queryDto, HttpServletResponse response);

    /**
     *  默认查询工序分析阶段的工序信息
     * @param queryModelAnalysisProcessDto
     * @return
     */
    List<ModelAnalysisProcessViewDto> queryDefaultStageProcessList(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto);

    /**
     * 更新款式工序法分析工序顺序号(支持顺延)
     * @param modifyDto 更新款式工序法分析工序表dto
     * @return
     */
    Boolean taUpdateSortNumber(ModelAnalysisProcessModifyDto modifyDto);
}
