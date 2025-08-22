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

package com.mucute.qwq.editor.language.ecmascript

import com.mucute.qwq.editor.base.BaseToken
import com.mucute.qwq.editor.enums.CodeEditorColorToken

@Suppress("MemberVisibilityCanBePrivate")
class EcmaScriptToken private constructor(type: CodeEditorColorToken, value: String) :
    BaseToken(type, value) {

    companion object {

        val EOF = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "EOF")
        val REGEX = EcmaScriptToken(CodeEditorColorToken.Companion.SPECIAL_COLOR, "REGEX")
        val SINGLE_COMMENT = EcmaScriptToken(CodeEditorColorToken.Companion.COMMENT_COLOR, "SINGLE_COMMENT")
        val MULTI_COMMENT_START =
            EcmaScriptToken(CodeEditorColorToken.Companion.COMMENT_COLOR, "MULTI_COMMENT_START")
        val MULTI_COMMENT_PART =
            EcmaScriptToken(CodeEditorColorToken.Companion.COMMENT_COLOR, "MULTI_COMMENT_PART")
        val MULTI_COMMENT_END =
            EcmaScriptToken(CodeEditorColorToken.Companion.COMMENT_COLOR, "MULTI_COMMENT_END")

        val SINGLE_STRING = EcmaScriptToken(CodeEditorColorToken.Companion.STRING_COLOR, "SINGLE_STRING")
        val TEMPLATE_STRING = EcmaScriptToken(CodeEditorColorToken.Companion.STRING_COLOR, "TEMPLATE_STRING")

        val DIGIT_NUMBER =
            EcmaScriptToken(CodeEditorColorToken.Companion.NUMERICAL_VALUE_COLOR, "DIGIT_NUMBER")
        val IDENTIFIER = EcmaScriptToken(CodeEditorColorToken.Companion.IDENTIFIER_COLOR, "IDENTIFIER")

        val WHITESPACE = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "WHITESPACE")

        val FALSE = EcmaScriptToken(CodeEditorColorToken.Companion.SPECIAL_COLOR, "FALSE")
        val TRUE = EcmaScriptToken(CodeEditorColorToken.Companion.SPECIAL_COLOR, "TRUE")
        val NAN = EcmaScriptToken(CodeEditorColorToken.Companion.SPECIAL_COLOR, "NAN")
        val UNDEFINED = EcmaScriptToken(CodeEditorColorToken.Companion.SPECIAL_COLOR, "UNDEFINED")
        val NULL = EcmaScriptToken(CodeEditorColorToken.Companion.SPECIAL_COLOR, "NULL")

        val VAR = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "VAR")
        val LET = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "LET")
        val CONST = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "CONST")

        val IF = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "IF")
        val ELSE = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "ELSE")
        val SWITCH = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "SWITCH")
        val CASE = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "CASE")
        val DEFAULT = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "DEFAULT")

        val FOR = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "FOR")
        val WHILE = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "WHILE")
        val DO = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "DO")
        val BREAK = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "BREAK")
        val CONTINUE = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "CONTINUE")

        val FUNCTION = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "FUNCTION")
        val RETURN = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "RETURN")
        val YIELD = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "YIELD")
        val ASYNC = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "ASYNC")
        val AWAIT = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "AWAIT")

        val THROW = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "THROW")
        val TRY = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "TRY")
        val CATCH = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "CATCH")
        val FINALLY = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "FINALLY")

        val THIS = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "THIS")
        val WITH = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "WITH")
        val IN = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "IN")
        val OF = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "OF")
        val DELETE = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "DELETE")
        val INSTANCEOF = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "INSTANCEOF")
        val TYPEOF = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "TYPEOF")

        val NEW = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "NEW")
        val CLASS = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "CLASS")
        val EXTEND = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "EXTEND")
        val SET = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "SET")
        val GET = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "GET")

        val IMPORT = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "IMPORT")
        val AS = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "AS")
        val FROM = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "FROM")
        val EXPORT = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "EXPORT")

        val VOID = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "VOID")
        val DEBUGGER = EcmaScriptToken(CodeEditorColorToken.Companion.KEYWORD_COLOR, "DEBUGGER")

        val PLUS = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "PLUS") // '+'
        val MINUS = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "MINUS") // '-'
        val MULTI = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "MULTI") // '*'
        val DIV = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "DIV") // '/'
        val COLON = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "COLON") // ':'
        val NOT = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "NOT") // '!'
        val MOD = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "MOD") // '%'
        val XOR = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "XOR") // '^'
        val AND = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "AND") // '&'
        val QUESTION = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "QUESTION") // '?'
        val COMP = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "COMP") // '~'
        val DOT = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "DOT") // '.'
        val COMMA = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "COMMA") // ','
        val SEMICOLON = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "SEMICOLON") // ';'
        val EQUALS = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "EQUALS") // '='
        val LEFT_PARENTHESIS =
            EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "LEFT_PARENTHESIS") // '('
        val RIGHT_PARENTHESIS =
            EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "RIGHT_PARENTHESIS") // ')'
        val LEFT_BRACKET = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "LEFT_BRACKET") // '['
        val RIGHT_BRACKET =
            EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "RIGHT_BRACKET") // ']'
        val LEFT_BRACE = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "LEFT_BRACE") // '{'
        val RIGHT_BRACE = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "RIGHT_BRACE") // '}'
        val OR = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "OR") // '|'
        val LESS_THAN = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "LESS_THAN") // '<'
        val MORE_THAN = EcmaScriptToken(CodeEditorColorToken.Companion.SYMBOL_COLOR, "MORE_THAN") // '>'
    }

}