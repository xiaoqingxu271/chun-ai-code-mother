package com.lc.chunaicodemother.service;

import com.lc.chunaicodemother.model.dto.user.UserAddRequest;
import com.lc.chunaicodemother.model.dto.user.UserQueryRequest;
import com.lc.chunaicodemother.model.dto.user.UserUpdateRequest;
import com.lc.chunaicodemother.model.entity.User;
import com.lc.chunaicodemother.model.vo.LoginUserVO;
import com.lc.chunaicodemother.model.vo.UserVO;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

/**
 * 用户 服务层。
 *
 * @author <a href="https://github.com/xiaoqingxu271">程序员李春</a>
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     * @param userAccount 用户账号
     * @param userPassword 用户密码
     * @param checkPassword 确认密码
     * @return 用户id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 用户登录
     * @param userAccount 用户账号
     * @param password 用户密码
     * @param request 请求
     * @return 登录用户信息
     */
    LoginUserVO userLogin(String userAccount, String password, HttpServletRequest request);

    /**
     * 获取当前登录用户
     *
     * @param request 请求
     * @return 当前登录用户
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 用户注销
     * @param request 请求
     * @return 是否注销成功
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 添加用户（仅管理员）
     * @param userAddRequest 用户添加请求
     * @return 用户id
     */
    long addUser(UserAddRequest userAddRequest);

    /**
     * 根据id获取用户信息（仅管理员）
     * @param id 用户id
     * @return 用户信息
     */
    User getUserById(long id);

    /**
     * 根据id获取用户信息包装类
     * @param id 用户id
     * @return 用户信息包装类
     */
    UserVO getUserVOById(long id);

    /**
     * 删除用户（仅管理员）
     * @param id 用户id
     * @return 是否删除成功
     */
    boolean deleteUser(long id);

    /**
     * 更新用户信息（仅管理员）
     * @param userUpdateRequest 用户更新请求
     * @return 更新是否成功
     */
    boolean updateUser(UserUpdateRequest userUpdateRequest);

    /**
     * 分页查询用户信息（仅管理员）
     * @param userQueryRequest 用户查询请求
     * @return 用户信息分页列表
     */
    Page<UserVO> listUserVOByPage(UserQueryRequest userQueryRequest);

    /**
     * 获取加密后的密码
     * @param userPassword 用户密码
     * @return 加密后的密码
     */
    String getEncryptPassword(String userPassword);

    /**
     * 获取脱敏后的用户信息
     * @param user 用户信息
     * @return 脱敏后的用户信息
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 获取脱敏的用户信息
     * @param user 用户信息
     * @return 脱敏后的用户信息
     */
    UserVO getUserVO(User user);

    /**
     * 获取托名后的用户列表
     * @param userList 用户列表
     * @return 用户列表
     */
    List<UserVO> getUserVOList(List<User> userList);

    /**
     * 根据查询条件构造数据访问对象
     * @param userQueryRequest 查询条件
     * @return 数据访问对象
     */
    QueryWrapper getQueryWrapper(UserQueryRequest userQueryRequest);
}
