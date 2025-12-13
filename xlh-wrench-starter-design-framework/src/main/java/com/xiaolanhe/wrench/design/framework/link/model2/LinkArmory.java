package com.xiaolanhe.wrench.design.framework.link.model2;

import com.xiaolanhe.wrench.design.framework.link.model2.chain.BusinessLinkedList;
import com.xiaolanhe.wrench.design.framework.link.model2.handler.ILogicHandler;

/**
 * @author xiaolanhe
 * @description: 链路装配
 * @create 2025/12/13 18:01
 */
public class LinkArmory<T, D extends DynamicContext, R> {
    private final BusinessLinkedList<T, D, R> logicLink;

    @SafeVarargs
    public LinkArmory(String linkName, ILogicHandler<T, D, R>... logicHandlers) {
        logicLink = new BusinessLinkedList<>(linkName);
        for (ILogicHandler<T, D, R> logicHandler: logicHandlers){
            logicLink.add(logicHandler);
        }
    }

    public BusinessLinkedList<T, D, R> getLogicLink() {
        return logicLink;
    }
}
