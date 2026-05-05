package com.lc.chunaicodemother.service;

import jakarta.servlet.http.HttpServletResponse;

public interface ProjectDownloadService {

    /**
     * 下载压缩包
     * @param projectPath 项目路径
     * @param downloadFileName 下载的文件名称
     * @param response 响应
     */
    void downloadProjectAsZip(String projectPath, String downloadFileName, HttpServletResponse response);
}
