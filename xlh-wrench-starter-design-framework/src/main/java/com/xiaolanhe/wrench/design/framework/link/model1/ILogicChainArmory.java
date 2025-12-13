package com.xiaolanhe.wrench.design.framework.link.model1;

/**
 * description: 责任链装配
 *
 * @author xiaolanhe
 * @date 2025/12/11 8:57
 */
public interface ILogicChainArmory<T, D, R> {
    ILogicLink<T, D, R> getNext();

    ILogicLink<T, D, R> appendNext(ILogicLink<T, D, R> next);
}
