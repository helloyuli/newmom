package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupDetailViewDto;
import com.cnatii.mom.pdm.vo.query.SizeGroupDetailQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式尺寸库详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SizeGroupDetailService {

    /**
     * 根据尺寸库条件查询列表数据
     * @param detailQueryDto
     * @param modelSelect
     * @return
     */
    Object queryDetailByModel(SizeGroupDetailQueryDto detailQueryDto, Boolean modelSelect);


    /**
     * 新增或者修改尺寸
     * @param param
     * @return
     */
    Boolean saveOrUpdate(String param);

    /**
     * 删除尺寸库详情表
     * @param id
     * @return
     */
    Boolean delete(String id);

    /**
     * 批量编辑或者批量保存
     * @param param
     * @return
     */
    Boolean batchSaveOrUpdate(String param);

    /**
     * 导入款式尺寸表详情
     * @param file
     * @param sizeGroupId
     */
    void importDetail(MultipartFile file, String sizeGroupId);

    /**
     * 导出款式尺寸表详情
     * @param querySizeGroupDetailVo
     * @param response
     */
    void export(SizeGroupDetailQueryVo querySizeGroupDetailVo, HttpServletResponse response);

}
