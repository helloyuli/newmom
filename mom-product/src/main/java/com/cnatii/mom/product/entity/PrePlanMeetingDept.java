package com.cnatii.mom.product.entity;

        import com.baomidou.mybatisplus.annotation.TableField;
        import com.baomidou.mybatisplus.annotation.TableId;
                import java.io.Serializable;
        import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
    import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
@NoArgsConstructor
@AllArgsConstructor
    @Data
        @EqualsAndHashCode(callSuper = false)
        @Accessors(chain = true)
    @Builder
                    public class PrePlanMeetingDept extends TenantEntity implements Serializable{

private static final long serialVersionUID=1L;

    /**
     * 主键
     */
                @TableId(value = "id", type = IdType.ASSIGN_ID)
        private String id;
                                                    
    

    
    


    /**
     * 会议ID
     */
    private String meetingId;
    
    


    /**
     * 部门ID
     */
    private String deptId;
    
    


    /**
     * 部门名称
     */
    private String deptName;
    
    


    /**
     * 部门负责人ID
     */
    private String deptUserId;
    
    


    /**
     * 部门负责人名称
     */
    private String deptUserName;
    
    

    
    

    
    

    
    

    
    

    
    

    
    

    
    


        }
