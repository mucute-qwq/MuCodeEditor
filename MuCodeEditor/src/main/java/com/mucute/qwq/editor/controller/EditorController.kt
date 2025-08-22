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

package com.mucute.qwq.editor.controller

import com.mucute.qwq.editor.base.BaseAutoCompletionPanel
import com.mucute.qwq.editor.base.BaseController
import com.mucute.qwq.editor.base.BaseLanguage
import com.mucute.qwq.editor.base.BaseSymbolTablePanel
import com.mucute.qwq.editor.base.BaseToolOptionsPanel
import com.mucute.qwq.editor.colorful.AbstractTheme
import com.mucute.qwq.editor.language.text.TextLanguage
import com.mucute.qwq.editor.simple.CodeAutoCompletionPanel
import com.mucute.qwq.editor.simple.DefaultSymbolTablePanel
import com.mucute.qwq.editor.simple.DefaultTheme
import com.mucute.qwq.editor.simple.DefaultToolOptionsPanel
import com.mucute.qwq.editor.views.MuCodeEditor

@Suppress("unused", "LeakingThis", "MemberVisibilityCanBePrivate")
open class EditorController(private val editor: MuCodeEditor) : BaseController() {

    var theme: AbstractTheme = DefaultTheme()
        private set

    var isEnabled = true
        private set

    var displayLineNumber = true
        private set

    var displayDividingLine = true
        private set

    var isEnabledAutoCompletion = true
        private set

    var isEnabledSymbolTable = true
        private set

    var style = EditorStyleController(this)
        private set

    var state = EditorStateController(this)
        private set

    var action = EditorActionController(this)
        private set

    var language: BaseLanguage = TextLanguage(this)
        private set

    var autoCompletionPanel: BaseAutoCompletionPanel? =
        CodeAutoCompletionPanel(editor.context, this)
        private set

    var toolOptionsPanel: BaseToolOptionsPanel = DefaultToolOptionsPanel(editor.context, this)
        private set

    var symbolTablePanel: BaseSymbolTablePanel? = DefaultSymbolTablePanel(editor.context, this)
        private set

    fun setEnabled(isEnabled: Boolean) {
        execBlockIfNeeded(this.isEnabled != isEnabled) {
            this.isEnabled = isEnabled
            editor.postInvalidate()
        }
    }

    fun setDisplayLineNumber(isEnabled: Boolean) {
        execBlockIfNeeded(this.displayLineNumber != isEnabled) {
            this.displayLineNumber = isEnabled
            editor.postInvalidate()
        }
    }

    fun setDisplayDividingLine(isEnabled: Boolean) {
        execBlockIfNeeded(this.displayDividingLine != isEnabled) {
            this.displayDividingLine = isEnabled
            editor.postInvalidate()
        }
    }

    fun setEnabledAutoCompletion(isEnabled: Boolean) {
        execBlockIfNeeded(this.isEnabledAutoCompletion != isEnabled) {
            this.isEnabledAutoCompletion = isEnabled
        }
    }

    fun setEnabledSymbolTable(isEnabled: Boolean) {
        execBlockIfNeeded(this.isEnabledSymbolTable != isEnabled) {
            this.isEnabledSymbolTable = isEnabled
            if (!isEnabled) {
                symbolTablePanel?.dismiss()
            } else {
                symbolTablePanel?.show()
            }
        }
    }

    fun setLanguage(language: BaseLanguage) {
        execBlockIfNeeded(this.language != language) {
            this.language = language
            if (autoCompletionPanel != null) {
                autoCompletionPanel!!.setLanguage(language)
                autoCompletionPanel!!.setAutoCompleteHelper(language.getAutoCompleteHelper())
                autoCompletionPanel!!.dismiss()
            }
            editor.relex()
        }
    }

    fun setAutoCompletionPanel(autoCompletionPanel: BaseAutoCompletionPanel?) {
        execBlockIfNeeded(this.autoCompletionPanel != autoCompletionPanel) {
            this.autoCompletionPanel = autoCompletionPanel
            editor.postInvalidate()
        }
    }

    fun setToolOptionsPanel(toolOptionsPanel: BaseToolOptionsPanel) {
        execBlockIfNeeded(this.toolOptionsPanel != toolOptionsPanel) {
            this.toolOptionsPanel = toolOptionsPanel
            editor.postInvalidate()
        }
    }

    fun setSymbolTablePanel(symbolTablePanel: BaseSymbolTablePanel) {
        execBlockIfNeeded(this.symbolTablePanel != symbolTablePanel) {
            this.symbolTablePanel = symbolTablePanel
            editor.postInvalidate()
        }
    }

    override fun getEditor(): MuCodeEditor {
        return editor
    }

}