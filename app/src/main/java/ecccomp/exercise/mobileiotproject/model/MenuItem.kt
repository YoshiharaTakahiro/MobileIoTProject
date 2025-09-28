package ecccomp.exercise.mobileiotproject.model

data class MenuItem(
    val iconResId : Int,
    val title : String,
    val content : String,
    val activityClass : Class<*>?
)
