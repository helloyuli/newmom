package com.cnatii.mom.account.service;


import com.cnatii.mom.common.account.dto.query.CommonButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.CommonButtonViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 公共按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
public interface CommonButtonService {


    /**
     * 分页查询公共按钮列表
     *
     * @param queryCommonButtonDto 查询常用按钮dto
     * @return {@link PageInfo}<{@link CommonButtonViewDto}>
     */
    PageInfo<CommonButtonViewDto> queryPage(CommonButtonQueryDto queryCommonButtonDto);


    /**
     * 导入excel
     *
     * @param file 文件
     * @return {@link Boolean}
     */
    Boolean importExcel(MultipartFile file);
}
