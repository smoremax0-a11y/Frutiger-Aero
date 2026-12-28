package com.custom.patches.youtube.layout.frutigeraero

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.resourcePatch
import app.morphe.util.ResourceGroup
import app.morphe.util.copyResources
import org.w3c.dom.Element

@Suppress("unused")
val frutigerAeroThemePatch = resourcePatch(
    name = "Frutiger Aero theme",
    description = "Applies a glossy Frutiger Aero nature, aqua glass, and fish-icon theme to YouTube. Uses layered XML specular shine so it looks glossy even on Android 11 without native window blur.",
) {
    compatibleWith("com.google.android.youtube")

    execute {
        // 1. Copy Frutiger Aero drawables (nature bg, glossy pills, fish & leaf icons)
        copyResources(
            "frutigeraero",
            ResourceGroup(
                "drawable",
                "aero_nature_bg.xml",
                "aero_gloss_pill.xml",
                "aero_fish_icon.xml",
                "aero_leaf_icon.xml",
            ),
        )

        // 2. Patch res/values/colors.xml with Aero Sky / Aqua / Meadow palette
        document("res/values/colors.xml").use { doc ->
            val aeroColors = mapOf(
                "yt_white1" to "#E6F4FBFF",
                "yt_white2" to "#CCF0FAFF",
                "yt_black1" to "#FF062133",
                "yt_black2" to "#FF0A2E47",
                "yt_black_pure" to "#FF041826",
                "yt_red" to "#FF00A8E8",
                "yt_brand_red" to "#FF0096D6",
            )

            val resources = doc.getElementsByTagName("resources").item(0) as? Element
                ?: throw PatchException("Could not find <resources> in colors.xml")

            val colorNodes = resources.getElementsByTagName("color")
            val updatedKeys = mutableSetOf<String>()

            for (i in 0 until colorNodes.length) {
                val node = colorNodes.item(i) as? Element ?: continue
                val name = node.getAttribute("name")
                aeroColors[name]?.let { newValue ->
                    node.textContent = newValue
                    updatedKeys.add(name)
                }
            }

            // Append any colors not already present
            aeroColors.forEach { (key, value) ->
                if (key !in updatedKeys) {
                    val el = doc.createElement("color")
                    el.setAttribute("name", key)
                    el.textContent = value
                    resources.appendChild(el)
                }
            }
        }

        // 3. Inject glossy Aqua background & specular highlight onto bottom pivot bar
        val pivotLayoutPath = "res/layout/bottom_bar_container.xml"
        try {
            document(pivotLayoutPath).use { doc ->
                val root = doc.documentElement
                root.setAttribute("android:background", "@drawable/aero_gloss_pill")
            }
        } catch (_: Exception) {
            // Layout name varies slightly across YouTube versions; safe fallback
        }
    }
}
