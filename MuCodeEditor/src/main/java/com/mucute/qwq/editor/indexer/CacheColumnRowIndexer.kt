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

package com.mucute.qwq.editor.indexer

import com.mucute.qwq.editor.base.ColumnRowIndexer
import com.mucute.qwq.editor.exceptions.CharPositionNotFoundException
import com.mucute.qwq.editor.position.Position
import com.mucute.qwq.editor.text.ContentProvider

// 实现了能够缓存的 -> 行列索引器
class CacheColumnRowIndexer(private val contentProvider: ContentProvider) : ColumnRowIndexer {

    // 缓存 Position
    private val cache: MutableList<Position> = ArrayList()

    // 实现 (Line & Row) -> Index 变换
    override fun columnRow2Index(column: Int, row: Int): Position {
        val result: Position
        // 通过距离最近的 CharPosition 推出 index
        for (alreadyCharPosition in cache) {
            if (alreadyCharPosition.column == column) {
                val thisRow = alreadyCharPosition.row
                val thisIndex = alreadyCharPosition.index
                if (thisRow == row) {
                    return alreadyCharPosition
                }

                result = Position(column, row, thisIndex + row - thisRow)
                cache.add(result)
                return result
            }
        }

        if (column == 1) {
            result = Position(column, row, row)
            cache.add(result)
            return result
        }

        val lastColumn = column - 1
        var offsetIndex = 0
        for (workColumn in 1..lastColumn) {
            val workRowSize =
                contentProvider.getColumnRowCount(workColumn) + 1
            offsetIndex += workRowSize
        }

        offsetIndex += row
        result = Position(column, row, offsetIndex)
        cache.add(result)
        return result
    }

    // FIXME 待修复 index -> (column, row)
    override fun index2columnRow(index: Int): Position {
        val result: Position
        // 通过距离最近的 CharPosition 推出 (column, row)
        for (alreadyCharPosition in cache) {
            if (alreadyCharPosition.index == index) {
                return alreadyCharPosition
            }
        }

        if (index == 0) {
            result = Position(1, 0, 0)
            cache.add(result)
            return result
        }

        if (index <= contentProvider.getColumnRowCount(1)) {
            result = Position(1, index, index)
            cache.add(result)
            return result
        }

        var workColumn = 1
        var offsetIndex = 0
        while (workColumn <= contentProvider.columnCount) {
            var rowCount = contentProvider.getColumnRowCount(workColumn) + 1
            offsetIndex += rowCount

            if (offsetIndex == index) {
                result = Position(workColumn, rowCount, offsetIndex)
                cache.add(result)
                return result
            }

            if (offsetIndex > index) {
                while (offsetIndex > index) {
                    if (rowCount == 0) {
                        --workColumn
                        rowCount = contentProvider.getColumnRowCount(workColumn) + 1
                    }
                    --rowCount
                    --offsetIndex
                }
                result = Position(workColumn, rowCount, offsetIndex)
                cache.add(result)
                return result
            }

            ++workColumn
        }

        throw CharPositionNotFoundException()
    }

}