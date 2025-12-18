package com.cnatii.mom.common.system.dto.add;

import com.cnatii.mom.common.core.vo.EmailPutVo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 消息通知表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class EmailMessageParameter implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 收件人列表
     */
    private List<String> toEmailList;

    /**
     * 抄送人列表
     */
    private List<String> ccEmailList;

    /**
     * 主题
     */
    private String subject;

    /**
     * 正文
     */
    private String msg;

    /**
     * 附件列表
     */
    private List<EmailPutVo> courseList;
}
