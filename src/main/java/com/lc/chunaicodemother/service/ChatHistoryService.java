package com.lc.chunaicodemother.service;

import com.lc.chunaicodemother.model.dto.chathistory.ChatHistoryQueryRequest;
import com.lc.chunaicodemother.model.entity.ChatHistory;
import com.lc.chunaicodemother.model.entity.User;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;

import java.time.LocalDateTime;

/**
 * 对话历史 服务层。
 *
 * @author <a href="https://github.com/xiaoqingxu271">程序员李春</a>
 */
public interface ChatHistoryService extends IService<ChatHistory> {

    /**
     * 从数据库中加载对话历史到对话记忆中
     * @param appId 应用Id
     * @param chatMemory 对话记忆
     * @param maxCount 最大数量
     * @return 加载的数量
     */
    int loadChatHistoryToMemory(Long appId, MessageWindowChatMemory chatMemory, int maxCount);

    /**
     * 添加对话消息
     * @param appId 应用Id
     * @param message 消息
     * @param messageType 消息类型
     * @param userId 用户Id
     * @return 是否添加成功
     */
    boolean addChatMessage(Long appId, String message, String messageType, Long userId);

    /**
     * 根据应用Id删除对话历史
     * @param appId 应用Id
     * @return 是否删除成功
     */
    boolean deleteByAppId(Long appId);

    /**
     * 根据应用Id分页查询对话历史
     * @param appId 应用Id
     * @param pageSize 每页大小
     * @param lastCreateTime 最后创建时间
     * @param loginUser 登录用户
     * @return 对话历史分页结果
     */
    Page<ChatHistory> listAppChatHistoryByPage(Long appId, int pageSize, LocalDateTime lastCreateTime, User loginUser);


    /**
     * 根据查询条件获取查询包装器
     * @param chatHistoryQueryRequest 对话历史查询请求
     * @return 查询包装器
     */
    QueryWrapper getQueryWrapper(ChatHistoryQueryRequest chatHistoryQueryRequest);
}
