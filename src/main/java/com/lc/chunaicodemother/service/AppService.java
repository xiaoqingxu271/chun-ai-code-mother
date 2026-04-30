package com.lc.chunaicodemother.service;

import com.lc.chunaicodemother.model.dto.app.AppQueryRequest;
import com.lc.chunaicodemother.model.entity.App;
import com.lc.chunaicodemother.model.vo.AppVO;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import jakarta.servlet.http.HttpServletRequest;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * 应用 服务层。
 *
 * @author <a href="https://github.com/xiaoqingxu271">程序员李春</a>
 */
public interface AppService extends IService<App> {

    /**
     * 应用聊天生成接口（流式SSE）
     * @param appId 应用id
     * @param userMessage 用户消息
     * @param request HTTP请求对象
     * @return 返回生成代码的流式数据
     */
    Flux<String> chatToGenCode(Long appId, String userMessage, HttpServletRequest request);

    /**
     * 部署应用
     * @param appId 应用id
     * @param request HTTP请求对象
     * @return 返回可以访问的 URL
     */
    String deployApp(Long appId, HttpServletRequest request);

    /**
     * 创建应用
     * @param initPrompt 初始化提示
     * @param request 请求
     * @return 应用id
     */
    Long addApp(String initPrompt, HttpServletRequest request);

    /**
     * 新应用（用户只能更新自己的应用名称）
     * @param appId 应用id
     * @param appName  应用名称
     * @param request 请求
     * @return  更新结果
     */
    Boolean updateApp(Long appId, String appName, HttpServletRequest request);

    /**
     * 删除应用
     * @param appId 应用id
     * @param request 请求
     * @return 删除结果
     */
    Boolean deleteApp(Long appId, HttpServletRequest request);


    /**
     * 根据应用id获取AppVO视图对象
     * @param id 应用id
     * @return AppVO视图对象，如果应用不存在则返回null
     */
    AppVO getAppVOById(Long id);

    /**
     *   分页查询当前用户的APP列表

     * @param appQueryRequest APP查询请求参数
     * @param request HTTP请求对象
     * @return 返回分页结果
     */
    Page<AppVO> listMyAppVOByPage(AppQueryRequest appQueryRequest, HttpServletRequest request);

    /**
     * 分页查询精选应用列表
     * @param appQueryRequest 应用分页查询请求
     * @return 分页结果
     */
    Page<AppVO> listGoodAppByPage(AppQueryRequest appQueryRequest);

    /**
     * 将App实体对象转换为AppVO视图对象
     * @param app App实体对象
     * @return 转换后的AppVO视图对象，如果输入为null则返回null
     */
    AppVO getAppVO(App app);

    /**
     * 将App实体对象列表转换为AppVO视图对象列表
     * @param appList App实体对象列表
     * @return 转换后的AppVO视图对象列表，如果输入为空列表则返回空列表
     */
    List<AppVO> getAppVOList(List<App> appList);

    /**
     * 构造分页查询的条件
     * @param appQueryRequest 应用分页查询请求
     * @return 分页查询的条件
     */
    QueryWrapper getQueryWrapper(AppQueryRequest appQueryRequest);

    /**
     * 根据应用id删除应用（管理员权限）
     * @param appId 应用id
     * @return 删除结果
     */
    Boolean deleteAppByAdmin(Long appId);

    /**
     * 根据应用id更新应用（管理员权限）
     * @param id 应用id
     * @param appName 应用名称
     * @param cover 应用封面
     * @param priority 应用优先级
     * @return 更新结果
     */
    Boolean updateAppByAdmin(Long id, String appName, String cover, Integer priority);

    /**
     * 分页查询管理员权限下的应用列表
     * @param appQueryRequest 应用分页查询请求
     * @return 分页结果
     */
    Page<AppVO> listAppVOByPageByAdmin(AppQueryRequest appQueryRequest);

    /**
     * 根据应用id获取AppVO视图对象（管理员权限）
     * @param id 应用id
     * @return AppVO视图对象
     */
    AppVO getAppVOByIdByAdmin(Long id);
}
