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

import android.annotation.SuppressLint
import android.content.Context
import android.util.TypedValue

@SuppressLint("StaticFieldLeak")
private lateinit var mContext: Context
fun initUnitContext(context: Context) {
    mContext = context
}

fun isInitUnitContext(): Boolean {
    return ::mContext.isInitialized
}

fun getDp(context: Context, dp: Number): Int {
    return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
        dp.toFloat(),
        context.resources.displayMetrics).toInt()
}

object UnitUtil {

    private val cacheDp: MutableMap<Number, Float> = HashMap()

    private val cacheSp: MutableMap<Number, Float> = HashMap()

    fun putDp(value: Number, result: Float) {
        cacheDp[value] = result
    }

    fun getDp(value: Number): Float {
        return cacheDp[value]!!
    }

    fun hasDp(value: Number): Boolean {
        return cacheDp.containsKey(value)
    }

    fun putSp(value: Number, result: Float) {
        cacheSp[value] = result
    }

    fun getSp(value: Number): Float {
        return cacheSp[value]!!
    }

    fun hasSp(value: Number): Boolean {
        return cacheSp.containsKey(value)
    }

}

val Number.sp
    get(): Float {
        if (UnitUtil.hasSp(this)) {
            return UnitUtil.getSp(this)
        }

        val value = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_SP,
            this.toFloat(),
            mContext.resources.displayMetrics
        )
        UnitUtil.putSp(this, value)
        return value
    }

val Number.dp
    get(): Float {
        if (UnitUtil.hasDp(this)) {
            return UnitUtil.getDp(this)
        }

        val value = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            this.toFloat(),
            mContext.resources.displayMetrics
        )
        UnitUtil.putDp(this, value)
        return value
    }