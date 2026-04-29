package com.lc.chunaicodemother.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.lc.chunaicodemother.model.entity.App;
import com.lc.chunaicodemother.mapper.AppMapper;
import com.lc.chunaicodemother.service.AppService;
import org.springframework.stereotype.Service;

/**
 * 应用 服务层实现。
 *
 * @author <a href="https://github.com/xiaoqingxu271">程序员李春</a>
 */
@Service
public class AppServiceImpl extends ServiceImpl<AppMapper, App>  implements AppService{

}
