
importapp.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.resourcePatch
import app.morphe.util.ResourceGroup

@Suppress("unused")
val frutigerAeroThemePatch = resourcePatch(
    name = "Frutiger Aero theme",
    description = "Applies a glossy Frutiger Aero nature, aqua glass, and fish icon theme to YouTube."
) {
    compatibleWith("com.google.android.youtube")

    execute {
        copyResources(
            "frutigeraero",
            ResourceGroup(
                "drawable",
                "aero_nature_bg.xml",
                "aero_gloss_pill.xml",
                "aero_fish_icon.xml",
                "aero_leaf_icon.xml"
            )
        )
    }
}
