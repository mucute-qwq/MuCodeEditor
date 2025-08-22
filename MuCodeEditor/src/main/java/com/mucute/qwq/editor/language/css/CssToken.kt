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

package com.mucute.qwq.editor.language.css

import com.mucute.qwq.editor.base.BaseToken
import com.mucute.qwq.editor.enums.CodeEditorColorToken

open class CssToken(type: CodeEditorColorToken?, value: String) : BaseToken(type, value) {

    companion object {
        val WHITESPACE = CssToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "WHITESPACE")
        val COMMENT = CssToken(CodeEditorColorToken.Companion.COMMENT_COLOR, "COMMENT")
        val STRING = CssToken(CodeEditorColorToken.Companion.STRING_COLOR, "STRING")
        val DIGIT = CssToken(CodeEditorColorToken.Companion.NUMERICAL_VALUE_COLOR, "DIGIT")
        val ATTRIBUTE = CssToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "ATTRIBUTE")
        val IDENTIFIER = CssToken(CodeEditorColorToken.Companion.IDENTIFIER_COLOR, "IDENTIFIER")

        val PLUS = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "PLUS") // '+'
        val MULTI = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "MULTI") // '*'
        val DIV = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "DIV") // '/'
        val COLON = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "COLON") // ':'
        val NOT = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "NOT") // '!'
        val MOD = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "MOD") // '%'
        val XOR = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "XOR") // '^'
        val AND = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "AND") // '&'
        val QUESTION = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "QUESTION") // '?'
        val COMP = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "COMP") // '~'
        val DOT = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "DOT") // '.'
        val COMMA = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "COMMA") // ','
        val SEMICOLON = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "SEMICOLON") // ';'
        val EQUALS = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "EQUALS") // '='
        val LEFT_PARENTHESIS =
            CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "LEFT_PARENTHESIS") // '('
        val RIGHT_PARENTHESIS =
            CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "RIGHT_PARENTHESIS") // ')'
        val LEFT_BRACKET = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "LEFT_BRACKET") // '['
        val RIGHT_BRACKET =
            CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "RIGHT_BRACKET") // ']'
        val LEFT_BRACE = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "LEFT_BRACE") // '{'
        val RIGHT_BRACE = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "RIGHT_BRACE") // '}'
        val OR = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "OR") // '|'
        val LESS_THAN = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "LESS_THAN") // '<'
        val MORE_THAN = CssToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "MORE_THAN") // '>'

    }

}