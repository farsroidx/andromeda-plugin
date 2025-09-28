package ir.farsroidx.m31.extensions

import com.android.tools.idea.wizard.template.Thumb
import com.intellij.ui.JBColor
import ir.farsroidx.m31.commons.AndromedaException
import ir.farsroidx.m31.template.AndroidTemplate

fun getTemplateImage(template: AndroidTemplate): Thumb {

    val pluginClassLoader = Class
        .forName("ir.farsroidx.m31.template.${template.name}Kt")
        .classLoader

    val imageType = if (JBColor.isBright()) "light" else "dark"

    val imageUrl = pluginClassLoader?.getResource("images/${template.name.lowercase()}_${imageType}.png")
        ?: throw AndromedaException("Template image was not found.")

    return Thumb { imageUrl }
}