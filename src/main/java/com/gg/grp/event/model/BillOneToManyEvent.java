package com.gg.grp.event.model;

import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.DocumentStatus;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 对于一个单据对应多个项目生命周期
 * 例如：论证阶段
 */
@Getter
public class BillOneToManyEvent extends ApplicationEvent {
    private final DocumentStatus status;
    private final BillEventType type;
    private final Long id;
    private final String bh;
    private final List<String> projectBhs;
    private final Map<String,Object> context;
    private final String parentStatusCode;

    /**
     *  创建事件参数说明
     * @param source 事件源 : this
     * @param status 单据描述
     * @param type   单据类型
     * @param id    单据id
     * @param bh    单据编号
     * @param projectBhs 项目编号
     * @param projectId 项目id
     * @param parentStatusCode 父级单据code --》添加时候绑定父节点的单据code
     */
    public BillOneToManyEvent(Object source, DocumentStatus status, BillEventType type, Long id, String bh, List<String> projectBhs, Long projectId, String parentStatusCode) {
        super(source);
        this.status = status;
        this.type = type;
        this.id = id;
        this.bh = bh;
        this.projectBhs = projectBhs;
        this.parentStatusCode = parentStatusCode;
        this.context = new HashMap<>();
    }

    public void addExtention(String key,Object value){
        this.context.put(key,value);
    }
}
