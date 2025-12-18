package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 工序库
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Component
public class DataProcessLibClientFallback implements DataProcessLibClient {

    @Override
    public List<DataProcessLibViewDto> importNewExcel(MultipartFile file) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataProcessLibViewDto> queryList(DataProcessLibQueryDto dto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<String> queryIdList(DataProcessLibQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataProcessLibViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean updateProcessLib(DataProcessLibModifyDto dataProcessLibModifyDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean batchUpdateProcessLib(List<DataProcessLibModifyDto> updateDto) {
        throw new RuntimeException();
    }

    /**
     * 批量新增临时工序库
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public List<DataProcessLibViewDto> batchAddProcessLib(List<DataProcessLibAddDto> addDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 查询单条
     *
     * @param queryDto
     * @return {@link DataProcessLibViewDto}
     */
    @Override
    public DataProcessLibViewDto queryModel(DataProcessLibQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 校验代码
     *
     * @param checkCodeList 检查代码列表
     * @return {@link List }<{@link AnalysisProcessDraftsViewDto }>
     */
    @Override
    public List<AnalysisProcessDraftsViewDto> checkCode(List<AnalysisProcessDraftsViewDto> checkCodeList) {
        throw new RuntimeException();
    }

    /**
     * 草稿箱保存
     *
     * @param addDto 添加dto
     * @return {@link DataProcessLibViewDto }
     */
    @Override
    public DataProcessLibViewDto draftsSave(DataProcessLibAddDto addDto) {
        throw new RuntimeException();
    }
}
