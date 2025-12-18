package com.cnatii.mom.product.service;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.product.dto.add.ModelColourGroupCopyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 款式基础信息-关联色域 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelColourGroupService {

    /**
     * 按照条件查询款式色域集合
     *
     * @param queryDto 查询dto
     * @return 款式色域集合
     */
    List<ModelColourGroupViewDto> queryList(ModelColourGroupQueryDto queryDto);


    /**
     * 按条件查询货号的主身布种
     * @param queryDto
     */
    Map<String, String> queryArticleNoIndexPartCode(ModelColourGroupQueryDto queryDto);

    /**
     * 款式货号维护for价格查询页面 分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelColourGroupViewDto }>
     * @author lifuhao
     * @date 2025/03/20 16:15:27
     */
    PageInfo<ModelColourGroupViewDto> queryFobPricePageList(ModelColourGroupQueryDto queryDto);

    /**
     * 款式货号维护for价格查询页面 不分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelColourGroupViewDto }>
     * @author lifuhao
     * @date 2025/03/20 16:15:27
     */
    List<ModelColourGroupViewDto> queryFobPriceList(ModelColourGroupQueryDto queryDto);

    /**
     * 款式货号for价格导出报表
     *
     * @param queryDto 查询dto
     * @param response 响应
     * @author lifuhao
     * @date 2025/04/03 10:01:22
     */
    void fobPriceExportReport(ModelColourGroupQueryDto queryDto, HttpServletResponse response);

    /**
     * 款式货号for价格导入
     *
     * @param file 文件
     * @return boolean
     * @author lifuhao
     * @date 2025/04/03 10:38:55
     */
    Boolean importValue(MultipartFile file);

    /**
     *  查询款式货号列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelColourGroup }>
     */
    List<JSONObject> getColourArticleNoList(ModelColourGroupQueryDto queryDto);

    /**
     * 批量复制款式色域
     *
     * @param bomCopyDto
     * @return
     */
    void copyModelColourGroup(ModelColourGroupCopyDto bomCopyDto);
}
