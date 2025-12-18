
package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.product.biz.ModelBomItemBiz;
import com.cnatii.mom.product.entity.ModelBomItem;
import com.cnatii.mom.product.mapper.ModelBomItemMapper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * <p>
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/product_model_bom_item")
public class ModelBomItemRemote {

    private final ModelBomItemBiz modelBomItemBiz;

    public ModelBomItemRemote(ModelBomItemBiz modelBomItemBiz) {
        this.modelBomItemBiz = modelBomItemBiz;
    }



    /**
     * 根据条件查询款式bomItem列表
     * @param queryDto 查询dto
     * @return bom集合
     */
    @PostMapping(value = "/queryList")
    public List<ModelBomItemViewDto> queryList(@RequestBody ModelBomItemQueryDto queryDto) {

        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(queryDto);
        if (modelBomItems == null){
            return null;
        }

        return ModelBomItemMapper.INSTANCE.entityList2ViewDtoList(modelBomItems);
    }

}
