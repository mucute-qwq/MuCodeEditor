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

package com.mucute.qwq.main

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import com.permissionx.guolindev.PermissionX

@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        applyWindowInsets(findViewById(R.id.root))

        val permissions: MutableList<String> = ArrayList()
        if (Build.VERSION.SDK_INT >= 30) {
            permissions.add(Manifest.permission.MANAGE_EXTERNAL_STORAGE)
        }
        permissions.add(Manifest.permission.READ_EXTERNAL_STORAGE)
        permissions.add(Manifest.permission.WRITE_EXTERNAL_STORAGE)

        PermissionX.init(this)
            .permissions(permissions)
            .onExplainRequestReason { scope, _, _ ->
                scope.showRequestReasonDialog(permissions, "以下权限为核心权限", "确定", "取消")
            }
            .request { allAllow, _, _ ->
                if (!allAllow) {
                    Toast.makeText(this, "无核心权限无法使用此软件！", Toast.LENGTH_LONG).show()
                    finish()
                    return@request
                }

                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
    }

}