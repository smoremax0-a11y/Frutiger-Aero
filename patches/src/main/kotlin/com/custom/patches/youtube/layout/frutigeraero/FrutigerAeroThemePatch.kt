
​import app.morphe.patch.patch.resourcePatch
​import app.morphe.util.ResourceGroup
​@Suppress("unused")
​val frutigerAeroThemePatch = resourcePatch(
​name = "Frutiger Aero theme",
​description = "Applies a glossy Frutiger Aero theme",
​compatibleWith("com.google.android.youtube")
​) {
​copyResources(
​"frutigeraero",
​ResourceGroup(
​"drawable",
​"aero_nature_bg.xml",
​"aero_gloss_pill.xml",
​"aero_leaf_icon.xml",
​"aero_fish_icon.xml"
​)
​)
