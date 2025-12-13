package com.xiaolanhe.wrench.design.framework.link.model2.chain;

/**
 * description: 链接口
 *
 * @author xiaolanhe
 * @date 2025/12/13 16:50
 */
public interface ILink<E> {
    boolean add(E e);

    boolean addFirst(E e);

    boolean addLast(E e);

    boolean remove(Object o);

    E get(int index);

    void printLinkList();
}
