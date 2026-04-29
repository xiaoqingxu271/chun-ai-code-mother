package com.lc.chunaicodemother.controller;

import com.lc.chunaicodemother.annotation.AuthCheck;
import com.lc.chunaicodemother.common.BaseResponse;
import com.lc.chunaicodemother.common.DeleteRequest;
import com.lc.chunaicodemother.common.ResultUtils;
import com.lc.chunaicodemother.constant.UserConstant;
import com.lc.chunaicodemother.exception.ErrorCode;
import com.lc.chunaicodemother.exception.ThrowUtils;
import com.lc.chunaicodemother.model.dto.app.AppAddRequest;
import com.lc.chunaicodemother.model.dto.app.AppAdminUpdateRequest;
import com.lc.chunaicodemother.model.dto.app.AppQueryRequest;
import com.lc.chunaicodemother.model.dto.app.AppUpdateRequest;
import com.lc.chunaicodemother.model.vo.AppVO;
import com.lc.chunaicodemother.service.AppService;
import com.mybatisflex.core.paginate.Page;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

/**
 * 应用 控制层。
 *
 * @author <a href="https://github.com/xiaoqingxu271">程序员李春</a>
 */
@RestController
@RequestMapping("/app")
public class AppController {

    @Resource
    private AppService appService;

    /**
     * 创建应用
     *
     * @param appAddRequest 应用添加请求
     * @param request       HTTP 请求
     * @return 应用ID
     */
    @PostMapping("/add")
    public BaseResponse<Long> addApp(@RequestBody AppAddRequest appAddRequest, HttpServletRequest request) {
        // 校验参数
        ThrowUtils.throwIf(appAddRequest == null, ErrorCode.PARAMS_ERROR, "初始化提示词为空");
        // 调用服务层保存应用
        Long appId = appService.addApp(appAddRequest.getInitPrompt(), request);
        return ResultUtils.success(appId);
    }

    @GetMapping("/get/vo")
    public BaseResponse<AppVO> getAppVOById(Long id) {
        // 校验参数
        ThrowUtils.throwIf(id == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层获取应用
        AppVO appVO = appService.getAppVOById(id);
        return ResultUtils.success(appVO);
    }

    /**
     * 更新应用
     *
     * @param appUpdateRequest 应用更新请求
     * @param request          HTTP 请求
     * @return 更新结果
     */
    @PostMapping("/update")
    public BaseResponse<Boolean> updateApp(@RequestBody AppUpdateRequest appUpdateRequest, HttpServletRequest request) {
        // 校验参数
        ThrowUtils.throwIf(appUpdateRequest == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层保存应用
        Boolean result = appService.updateApp(appUpdateRequest.getId(), appUpdateRequest.getAppName(), request);
        return ResultUtils.success(result);
    }

    /**
     * 删除应用
     *
     * @param request HTTP 请求
     * @return 删除结果
     */
    @PostMapping("/delete")
    public BaseResponse<Boolean> deleteApp(@RequestBody DeleteRequest deleteRequest, HttpServletRequest request) {
        // 校验参数
        ThrowUtils.throwIf(deleteRequest == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层删除应用
        Boolean result = appService.deleteApp(deleteRequest.getId(), request);
        return ResultUtils.success(result);
    }

    /**
     * 分页查询当前用户的所有应用
     *
     * @param appQueryRequest app分页查询请求
     * @param request         HTTP 请求
     * @return 应用分页列表
     */
    @PostMapping("/my/list/page/vo")
    public BaseResponse<Page<AppVO>> listMyAppVOByPage(@RequestBody AppQueryRequest appQueryRequest,
                                                       HttpServletRequest request) {
        // 校验参数
        ThrowUtils.throwIf(appQueryRequest == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层分页查询我的应用
        Page<AppVO> appVOPage = appService.listMyAppVOByPage(appQueryRequest, request);
        return ResultUtils.success(appVOPage);
    }

    /**
     * 分页查询精选应用
     *
     * @param appQueryRequest app分页查询请求
     * @return 精选应用分页列表
     */
    @PostMapping("/good/list/page/vo")
    public BaseResponse<Page<AppVO>> listGoodAppByPage(@RequestBody AppQueryRequest appQueryRequest) {
        // 校验参数
        ThrowUtils.throwIf(appQueryRequest == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层分页查询精选应用
        Page<AppVO> appVOPage = appService.listGoodAppByPage(appQueryRequest);
        return ResultUtils.success(appVOPage);
    }

    /**
     * 管理员删除应用
     *
     * @param deleteRequest 删除应用的请求
     * @return 删除结果
     */
    @PostMapping("/admin/delete")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Boolean> deleteAppByAdmin(@RequestBody DeleteRequest deleteRequest) {
        // 校验参数
        ThrowUtils.throwIf(deleteRequest == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层删除应用
        Boolean result = appService.deleteAppByAdmin(deleteRequest.getId());
        return ResultUtils.success(result);
    }

    /**
     * 管理员更新应用
     *
     * @param appAdminUpdateRequest 应用更新请求
     * @return 更新结果
     *
     */
    @PostMapping("/admin/update")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Boolean> updateAppByAdmin(@RequestBody AppAdminUpdateRequest appAdminUpdateRequest) {
        // 校验参数
        ThrowUtils.throwIf(appAdminUpdateRequest == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层更新应用
        Boolean result = appService.updateAppByAdmin(appAdminUpdateRequest.getId(),
                appAdminUpdateRequest.getAppName(), appAdminUpdateRequest.getCover(),
                appAdminUpdateRequest.getPriority());
        return ResultUtils.success(result);
    }

    /**
     * 管理员分页查询应用
     *
     * @param appQueryRequest app分页查询请求
     * @return 应用分页列表
     */
    @PostMapping("/admin/list/page/vo")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Page<AppVO>> listAppVOByPageByAdmin(@RequestBody AppQueryRequest appQueryRequest) {
        // 校验参数
        ThrowUtils.throwIf(appQueryRequest == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层分页查询应用
        Page<AppVO> appVOPage = appService.listAppVOByPageByAdmin(appQueryRequest);
        return ResultUtils.success(appVOPage);
    }

    /**
     * 管理员查询应用
     *
     * @param id 应用id
     * @return 应用
     */
    @GetMapping("/admin/get/vo")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<AppVO> getAppVOByIdByAdmin(Long id) {
        // 校验参数
        ThrowUtils.throwIf(id == null, ErrorCode.PARAMS_ERROR);
        // 调用服务层查询应用
        AppVO appVO = appService.getAppVOByIdByAdmin(id);
        return ResultUtils.success(appVO);
    }
}
