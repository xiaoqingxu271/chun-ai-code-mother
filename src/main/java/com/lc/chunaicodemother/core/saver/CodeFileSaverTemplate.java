package com.lc.chunaicodemother.core.saver;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.lc.chunaicodemother.constant.AppConstant;
import com.lc.chunaicodemother.exception.BusinessException;
import com.lc.chunaicodemother.exception.ErrorCode;
import com.lc.chunaicodemother.model.enums.CodeGenTypeEnum;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * 代码文件保存
 */
public abstract class CodeFileSaverTemplate<T> {

    /**
     * 文件保存的根目录
     */
    public static final String FILE_SAVE_ROOT_DIR = AppConstant.CODE_OUTPUT_ROOT_DIR;

    /**
     * 模板方法，保存代码的标准流程
     * @param result 生成结果
     * @return 生成的文件
     */
    public final File saveCode(T result, Long appId) {
        // 1.验证输入
        validateInput(result);
        // 2.构建唯一目录
        String baseDirPath = buildUniquePath(appId);
        // 3.保存文件（具体实现有子类实现）
        saveFiles(result, baseDirPath);
        // 4.返回目标的文件对象
        return new File(baseDirPath);
    }

    /**
     * 校验输入参数 （可以由子类覆盖）
     * @param result 生成结果
     */
    protected void validateInput(T result) {
        if (result == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "生成结果对象为空");
        }
    }

    /**
     * 构建项目的唯一路径：tmp/code_output/bizType_雪花ID
     * return 项目路径
     */
    protected final String buildUniquePath(Long appId) {
        String bizType = getCodeType().getValue();
        // 生成项目路径
        String uniqueDirName = StrUtil.format("{}_{}", bizType, appId);
        String dirPath = FILE_SAVE_ROOT_DIR + File.separator + uniqueDirName;
        // 创建项目目录
        FileUtil.mkdir(dirPath);
        // 返回项目路径
        return dirPath;
    }

    /**
     * 写入单个文件的工具方法
     *
     * @param dirPath  目录路径
     * @param filename 文件名
     * @param content  文件内容
     */
    protected final void writeToFile(String dirPath, String filename, String content) {
        if (StrUtil.isNotBlank(content)) {
            String filePath = dirPath + File.separator + filename;
            FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
        }
    }

    /**
     * 保存文件 （由子类实现）
     * @param result 生成结果
     * @param baseDirPath 项目路径
     */
    protected abstract void saveFiles(T result, String baseDirPath);


    /**
     * 获取代码类型（由子类实现）
     *
     * @return 代码类型
     */
    protected abstract CodeGenTypeEnum getCodeType();
}
