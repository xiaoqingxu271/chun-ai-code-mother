package com.lc.chunaicodemother.core;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.lc.chunaicodemother.ai.model.HtmlCodeResult;
import com.lc.chunaicodemother.ai.model.MultiFileCodeResult;
import com.lc.chunaicodemother.model.enums.CodeGenTypeEnum;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * 代码文件保存
 */
@Deprecated
public class CodeFileSave {

    /**
     * 文件保存的根目录
     */
    public static final String FILE_SAVE_ROOT_DIR = System.getProperty("user.dir") + "/tmp/code_output";

    /**
     * 保存HtmlCodeResult文件
     *
     * @param result 生成结果
     * return 生成的文件
     */
    public static File saveHtmlCodeResult(HtmlCodeResult result) {
        // 生成项目路径
        String baseDirPath = buildUniquePath(CodeGenTypeEnum.HTML.getValue());
        // 保存文件
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
        // 返回生成的文件
        return new File(baseDirPath);
    }

    /**
     * 保存MutilFileCodeResult文件
     *
     * @param result 生成结果
     * return 生成的文件
     */
    public static File saveMultiFileCodeResult(MultiFileCodeResult result) {
        // 生成项目路径
        String baseDirPath = buildUniquePath(CodeGenTypeEnum.MULTI_FILE.getValue());
        // 保存文件
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
        writeToFile(baseDirPath, "style.css", result.getCssCode());
        writeToFile(baseDirPath, "script.js", result.getJsCode());
        // 返回生成的文件
        return new File(baseDirPath);
    }

    /**
     * 构建项目的唯一路径：tmp/code_output/bizType_雪花ID
     *
     * @param bizType 业务类型
     * return 项目路径
     */
    private static String buildUniquePath(String bizType) {
        // 生成项目路径
        String uniqueDirName = StrUtil.format("{}_{}", bizType, IdUtil.getSnowflakeNextIdStr());
        String dirPath = FILE_SAVE_ROOT_DIR + File.separator + uniqueDirName;
        // 创建项目目录
        FileUtil.mkdir(dirPath);
        // 返回项目路径
        return dirPath;
    }

    /**
     * 保存单个文件
     *
     * @param dirPath 文件夹路径
     * @param fileName 文件名
     * @param content 文件内容
     */
    private static void writeToFile(String dirPath, String fileName, String content) {
        // 文件保存的路径
        String filePath = dirPath + File.separator + fileName;
        // 写入文件
        FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
    }

}
