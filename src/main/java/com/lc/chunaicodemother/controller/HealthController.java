package com.lc.chunaicodemother.controller;

import com.lc.chunaicodemother.common.BaseResponse;
import com.lc.chunaicodemother.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
* @author chun0
* @since 2026/4/26 16:19
* @version 1.0
*/
@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public BaseResponse<String> healthCheck() {
        return ResultUtils.success("ok");
    }
}
