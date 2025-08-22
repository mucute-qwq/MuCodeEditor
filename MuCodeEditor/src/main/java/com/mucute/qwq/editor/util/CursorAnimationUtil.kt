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

package com.mucute.qwq.editor.util

import android.view.View
import com.mucute.qwq.editor.annotation.Inline
import com.mucute.qwq.editor.component.animation.base.CursorAnimation

@Inline
inline fun execCursorAnimationIfNeeded(
    cursorAnimation: CursorAnimation?,
    targetView: View,
    block: () -> Unit,
) {
    if (cursorAnimation != null) {
        cursorAnimation.time(120)
        cursorAnimation.markCursorStartPosition()
        block()
        cursorAnimation.markCursorEndPosition()
        cursorAnimation.start()
    } else {
        block()
        targetView.invalidate()
    }
}

@Inline
inline fun execCursorAnimationNow(
    cursorAnimation: CursorAnimation?,
    targetView: View,
    block: () -> Unit,
) {
    if (cursorAnimation != null) {
        cursorAnimation.time(0)
        cursorAnimation.markCursorStartPosition()
        block()
        cursorAnimation.markCursorEndPosition()
        cursorAnimation.start()
    } else {
        block()
        targetView.invalidate()
    }
}