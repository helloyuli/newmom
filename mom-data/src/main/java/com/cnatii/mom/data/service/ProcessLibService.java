package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.data.vo.output.Column;
import com.cnatii.mom.data.vo.query.ProcessLibQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 工序库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */

public interface ProcessLibService {

    /**
     * 新增工序库
     *
     * @param addDto 添加dto
     * @param front  ture为页面新增，false为导入插入
     * @param isTag  是否同安逻辑
     * @return {@link Boolean}
     */
    Boolean insertProcessLib(DataProcessLibAddDto addDto, Boolean front, Boolean isTag);

    /**
     * xls 文件导入
     *
     * @return
     */
    List<String> importXls(MultipartFile file);

    /**
     * xls 文件导入
     *
     * @return
     */
    Boolean importGstXls(MultipartFile file);

    /**
     * xls 文件导入
     *
     * @return
     */
    List<DataProcessLibViewDto> importXlsReturn(MultipartFile file);

    /**
     * xls 文件导出
     *
     * @return
     */
    void exportXls(HttpServletResponse response, ProcessLibQueryVo processLibQueryVo);

    /**
     * 修改工序库，并做数据备份
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateProcessLib(DataProcessLibModifyDto modifyDto);


    /**
     * 删除工序及关联数据
     *
     * @param processId 进程id
     * @return {@link Boolean}
     */
    Boolean deleteProcessLib(String processId);

    /**
     * 通过主键查询工序库详情
     *
     * @param processId 进程id
     * @return {@link DataProcessLibViewDto}
     */
    DataProcessLibViewDto queryById(String processId);

    /**
     * 通过条件查询工序库列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataProcessLibViewDto}>
     */
    List<DataProcessLibViewDto> queryList(DataProcessLibQueryDto queryDto);

    /**
     * 分页查询工序库列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataProcessLibViewDto}>
     */
    PageInfo<DataProcessLibViewDto> queryPage(DataProcessLibQueryDto queryDto);


    /**
     * 匹配工序代码
     *
     * @param addDto 添加dto
     * @return {@link String }
     */
    List<DataProcessLibViewDto> matchProcessCode(DataProcessLibAddDto addDto);

    /**
     * 导入标准工序库
     *
     * @param file 文件
     * @return {@link String }
     */
    List<String> taImportXls(MultipartFile file);

    /**
     * 标准工序库导出
     *
     * @param response
     * @param queryProcessLibVo
     */
    void taExportXls(HttpServletResponse response, @Valid ProcessLibQueryVo queryProcessLibVo);

    /**
     * 查询工序库列表-匹配工序代码
     * @param queryProcessLibDto 查询dto
     * @return {@link List }<{@link Column }>
     */
    List<Column> queryCodeList(DataProcessLibQueryDto queryProcessLibDto);
}
