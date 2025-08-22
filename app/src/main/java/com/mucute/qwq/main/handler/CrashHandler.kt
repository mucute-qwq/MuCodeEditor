/*
 * Copyright (c) 2022-2025 mucute-qwq
 *
 * CN:
 * 作者：mucute-qwq (一剪沐橙)
 * Github 主页：https://github.com/mucute-qwq
 *
 * 你可以免费使用、商用以下代码，也可以基于以下代码做出修改，但是必须在你的项目中标注出处
 * 例如：在你 APP 的设置中添加 “关于编辑器” 一栏，其中标注作者以及此编辑器的 Github 主页
 *
 * 此代码使用 MPL 2.0 开源许可证，你必须标注作者信息
 * 若你要修改文件，请勿删除此注释
 *
 * EN:
 * Author: mucute-qwq (一剪沐橙)
 * Github Homepage: https://github.com/mucute-qwq
 *
 * You can use the following code for free, commercial use, or make modifications based on the following code, but you must mark the source in your project.
 * For example: add an "About Editor" column in your app's settings, which identifies the author and the Github home page of this editor.
 *
 * This code uses the MPL 2.0 open source license, you must mark the author information
 * Do not delete this comment if you want to modify the file.
 *
 */

package com.mucute.qwq.main.handler

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Process
import com.mucute.qwq.main.CrashHandlerActivity
import java.io.PrintWriter
import java.io.StringWriter

@SuppressLint("StaticFieldLeak")
object CrashHandler : Thread.UncaughtExceptionHandler {

    private lateinit var context: Context

    override fun uncaughtException(t: Thread, e: Throwable) {
        e.printStackTrace()
        // 处理异常
        val errorMessage = getErrorReport(t, e)
        // 启动异常捕获的 Activity
        context.startActivity(Intent(context, CrashHandlerActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
            putExtra("Error", errorMessage)
        })
        // 杀死进程
        Process.killProcess(Process.myPid())
    }

    private fun getErrorReport(t: Thread, e: Throwable): String {
        val builder = StringBuilder()
        val newLine = "\n"
        builder.append("An not expect error happened!!!").append(newLine)
        builder.append("On ThreadGroup: ${t.threadGroup?.name}").append(newLine)
        builder.append("On Thread: ${t.name}").append(newLine)
        builder.append("Device Info: ").append(newLine)
        builder.append(fetchDeviceInfo()).append(newLine)
        builder.append("Exceptions: ").append(newLine)
        builder.append(fetchError(e))
        return builder.toString()
    }

    private fun fetchError(e: Throwable): StringBuilder {
        val builder = StringBuilder()
        val newLine = '\n'
        builder.append("All Stack Trees: ").append(newLine)
        builder.append(e.stackTraceToString()).append(newLine)
        builder.append("Mainly StackTrace: ").append(newLine)
        var cause = e.cause
        val stringWriter = StringWriter()
        val printer = PrintWriter(stringWriter)
        printer.use {
            stringWriter.use {
                while (cause != null) {
                    cause!!.printStackTrace(printer)
                    cause = cause!!.cause
                }
            }
        }
        builder.append(stringWriter.buffer).append(newLine)
        return builder
    }

    private fun fetchDeviceInfo(): StringBuilder {
        val builder = StringBuilder()

        try {
            val buildJavaClass = Build::class.java
            val fields = buildJavaClass.declaredFields
            for (field in fields) {
                field.isAccessible = true
                builder.append("   ")
                builder.append(field.name)
                builder.append(" -> ")
                when (val value = field.get(null)) {
                    is Array<*> -> {
                        builder.append(value.contentToString())
                    }

                    else -> {
                        builder.append(value)
                    }
                }

                builder.append('\n')
            }
        } catch (e: Throwable) {
            e.printStackTrace()
        }

        return builder
    }

    fun init(context: Context) {
        CrashHandler.context = context
        Thread.setDefaultUncaughtExceptionHandler(this)
    }

}