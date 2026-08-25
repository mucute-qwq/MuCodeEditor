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

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.core.graphics.toColorInt
import com.google.android.material.appbar.MaterialToolbar
import com.mucute.qwq.colorpicker.ColorPickerDialog
import com.mucute.qwq.editor.component.animation.CursorMovingAnimation
import com.mucute.qwq.editor.language.css.CssLanguage
import com.mucute.qwq.editor.language.ecmascript.EcmaScriptLanguage
import com.mucute.qwq.editor.language.html.HtmlLanguage
import com.mucute.qwq.editor.views.MuCodeEditor
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : BaseActivity() {

    companion object {

        private const val REQUEST_SELECT_FILE: Int = 200

    }

    private var language = "es"
    private lateinit var ecmaScriptLanguage: EcmaScriptLanguage
    private lateinit var htmlLanguage: HtmlLanguage
    private lateinit var cssLanguage: CssLanguage

    private var path: String? = null
    private lateinit var editor: MuCodeEditor
    private var dark = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        editor = findViewById(R.id.editor)

        editor.getController().apply {
            setEnabled(true)
            ecmaScriptLanguage = EcmaScriptLanguage(this)
            setLanguage(ecmaScriptLanguage)
            setDisplayDividingLine(false)
            theme.setUseDarkColors(true)
        }.style.apply {
            setCursorAnimation(CursorMovingAnimation(editor))
            setTypefaceFromAssets(this@MainActivity, "font/HarmonyOS-Sans-Regular.ttf")
        }

        openES()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.activity_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    @Suppress("DEPRECATION")
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val actionController = editor.getController().action
        val controller = editor.getController()

        when (item.itemId) {
            R.id.undo -> {
                actionController.undo()
            }

            R.id.redo -> {
                actionController.redo()
            }

            R.id.open -> {
                editor.hideSoftInputMethod()
                val intent = Intent(this, FileSelectorActivity::class.java)
                startActivityForResult(intent, REQUEST_SELECT_FILE)
            }

            R.id.save -> {
                if (this.path == null) {
                    "你还没有打开文件".showToast()
                    return false
                }

                save()
            }

            R.id.close -> {
                close()
            }

            R.id.select_language_es -> {
                if (!::ecmaScriptLanguage.isInitialized) {
                    ecmaScriptLanguage = EcmaScriptLanguage(controller)
                }
                controller.setLanguage(ecmaScriptLanguage)
                openES()
            }

            R.id.select_language_html -> {
                if (!::htmlLanguage.isInitialized) {
                    htmlLanguage = HtmlLanguage(controller)
                }
                controller.setLanguage(htmlLanguage)
                openHtml()
            }

            R.id.select_language_css -> {
                if (!::cssLanguage.isInitialized) {
                    cssLanguage = CssLanguage(controller)
                }
                controller.setLanguage(cssLanguage)
                openCss()
            }

            R.id.colorPicker -> {
                ColorPickerDialog(this)
                    .setTitleTextColor("#FFFFFFFF".toColorInt())
                    .setBackgroundColor("#1e1e1e".toColorInt())
                    .show()
            }

            R.id.daytime -> {
                if (dark) {
                    controller.theme.setUseDarkColors(false)
                    dark = false
                    editor.updateComponent()
                }
            }

            R.id.dark -> {
                if (!dark) {
                    controller.theme.setUseDarkColors(true)
                    dark = true
                    editor.updateComponent()
                }
            }

        }
        return super.onOptionsItemSelected(item)
    }

    private inline fun save(crossinline onComplete: () -> Unit = {}) {
        CoroutineScope(Dispatchers.IO).launch {
            if (path == null) {
                "你还没有打开文件!".showToast()
                return@launch
            }
            val result = editor.save(path!!)
            if (result.isFailure) {
                "保存失败：${result.exceptionOrNull()}".showToast()
            } else {
                "保存成功".showToast()
            }
            onComplete()
        }
    }

    private fun close() {
        save {
            this.path = null
            when (language) {
                "es" -> openES()
                "html" -> openHtml()
                "css" -> openCss()
            }
        }
    }

    private fun String.showToast() {
        runOnUiThread {
            Toast.makeText(this@MainActivity, this, Toast.LENGTH_SHORT).show()
        }
    }

    private fun openES() {
        language = "es"
        if (path != null) {
            return
        }
        CoroutineScope(Dispatchers.IO).launch {
            addText("test/main_js", editor)
        }
    }

    private fun openHtml() {
        language = "html"
        if (path != null) {
            return
        }
        CoroutineScope(Dispatchers.IO).launch {
            addText("test/index_html", editor)
        }
    }

    private fun openCss() {
        language = "css"
        if (path != null) {
            return
        }
        CoroutineScope(Dispatchers.IO).launch {
            addText("test/style_css", editor)
        }
    }

    @Suppress("DEPRECATION")
    @Deprecated("Deprecated in Java",
        ReplaceWith("super.onActivityResult(requestCode, resultCode, data)",
            "androidx.appcompat.app.AppCompatActivity"))
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == REQUEST_SELECT_FILE && resultCode == RESULT_OK) {
            val path = data!!.getStringExtra("path")!!
            if (this.path.equals(path)) {
                "你已经在编辑这个文件了!".showToast()
                return
            }
            this.path = path
            CoroutineScope(Dispatchers.IO).launch {
                editor.open(path)
            }
        }
        super.onActivityResult(requestCode, resultCode, data)
    }

    private suspend fun addText(path: String, editor: MuCodeEditor) {
        withContext(Dispatchers.IO) {
            val result = editor.open(assets.open(path))
            if (result.isFailure) {
                "打开失败：${result.exceptionOrNull()}".showToast()
            }
        }
    }

}
