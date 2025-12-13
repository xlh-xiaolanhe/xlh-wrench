package com.xiaolanhe.wrench.design.framework.link.model1;

/**
 * @author xiaolanhe
 * @description:
 * @create 2025/12/11 9:03
 */
public abstract class AbstractLogicLink<T, D, R> implements ILogicLink<T, D, R> {
    private ILogicLink<T, D, R> next;

    @Override
    public ILogicLink<T, D, R> getNext() {
        return next;
    }

    @Override
    public ILogicLink<T, D, R> appendNext(ILogicLink<T, D, R> next) {
        this.next = next;
        return next;
    }

    protected R next(T requestParameter, D dynamicContext) throws Exception {
        return next.apply(requestParameter, dynamicContext);
    }
}
