package com.xiaolanhe.wrench.design.framework.link.model1;

/**
 * description: 策略规则责任链接口
 *
 * @author xiaolanhe
 * @date 2025/12/11 8:54
 */
public interface ILogicLink<T, D, R> extends ILogicChainArmory<T, D, R> {
    R apply(T requestParameter, D dynamicContext) throws Exception;
}
