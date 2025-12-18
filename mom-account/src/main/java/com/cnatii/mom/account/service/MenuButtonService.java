package com.cnatii.mom.account.service;


import com.cnatii.mom.common.account.dto.add.MenuButtonAddDto;
import com.cnatii.mom.common.account.dto.modify.MenuButtonModifyDto;
import com.cnatii.mom.common.account.dto.query.MenuButtonQueryDto;
import com.cnatii.mom.common.account.dto.view.MenuButtonViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 菜单按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
public interface MenuButtonService {

    /**
     * 创建菜单按钮记录
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean create(MenuButtonAddDto addDto);

    Boolean update(MenuButtonModifyDto putMenuButtonVo);

    /**
     * 删除菜单按钮记录
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    Boolean delete(String id);

    /**
     * 分页查询菜单按钮记录
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link MenuButtonViewDto}>
     */
    PageInfo<MenuButtonViewDto> queryPage(MenuButtonQueryDto queryDto);


    /**
     * 导入excel
     *
     * @param file   文件
     */
    Integer importExcel(MultipartFile file);
}
