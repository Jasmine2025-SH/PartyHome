/**
 * Copyright 2017 Sun Jian
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.systop.party4.utils;

import android.util.Log;

/**
 * 原生版日志工具（替代 orhanobut/logger）
 * 完全使用系统 android.util.Log
 */
public class LoggerUtil {

    public static final String TAG = "（LoggerUtil）";
    public static final String MSG_HTTP = "HttpLog";
    public static final String MSG_TEST = "TestLog";

    private static boolean isLogEnable = true; // 默认开启

    /**
     * 初始化log工具，在app入口处调用
     *
     * @param isLogEnable 是否打印log
     */
    public static void init(final boolean isLogEnable) {
        LoggerUtil.isLogEnable = isLogEnable;
    }

    public static void d(String message) {
        if (!isLogEnable) return;
        Log.d(TAG, message);
    }

    public static void d(String tag, String message) {
        if (!isLogEnable) return;
        Log.d(TAG, "[" + tag + "]" + message);
    }

    public static void i(String message) {
        if (!isLogEnable) return;
        Log.i(TAG, message);
    }

    public static void i(String tag, String message) {
        if (!isLogEnable) return;
        Log.i(TAG, "[" + tag + "]" + message);
    }

    public static void e(String message) {
        if (!isLogEnable) return;
        Log.e(TAG, message);
    }

    public static void e(String tag, String message) {
        if (!isLogEnable) return;
        Log.e(TAG, "[" + tag + "]" + message);
    }

    public static void e(String tag, Throwable e) {
        if (!isLogEnable) return;
        Log.e(TAG, "[" + tag + "]" + (e != null ? e.getMessage() : "null"));
    }

    /**
     * 原生简单版 json 打印（系统 Log 输出）
     */
    public static void json(String json) {
        if (!isLogEnable || json == null) return;
        Log.d(TAG, "JSON: " + json);
    }
}