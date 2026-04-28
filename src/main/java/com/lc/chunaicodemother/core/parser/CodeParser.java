package com.lc.chunaicodemother.core.parser;

/**
 * 代码解析器接口
 */
public interface CodeParser<T> {

    /**
     * 解析代码
     *
     * @param codeContent 代码内容
     * @return 解析后返回的对象
     */
    T parseCode(String codeContent);
}
