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

package com.mucute.qwq.editor.text

class LineContent(content: String) : CharSequence {

    private val buffer = StringBuilder(content)

    private var value: CharArray? = null

    override val length: Int
        get() = buffer.length

    override fun get(index: Int): Char {
        return buffer[index]
    }

    override fun subSequence(startIndex: Int, endIndex: Int): CharSequence {
        return buffer.subSequence(startIndex, endIndex)
    }

    fun accessCharArray(): CharArray {
        return toString().toCharArray()
    }

    override fun toString(): String {
        return buffer.toString()
    }

    fun insert(index: Int, text: CharSequence) {
        buffer.insert(index, text)
    }

    fun append(text: CharSequence) {
        buffer.append(text)
    }

    fun deleteCharAt(index: Int) {
        buffer.deleteCharAt(index)
    }

    fun delete(startIndex: Int, endIndex: Int) {
        buffer.delete(startIndex, endIndex)
    }

}