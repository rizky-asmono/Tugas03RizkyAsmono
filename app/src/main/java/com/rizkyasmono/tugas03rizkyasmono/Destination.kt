package com.rizkyasmono.tugas03rizkyasmono

sealed class Destination(val route: String, val icon: Int, val title: String) {
    object Home : Destination(
        route = "home",
        icon = R.drawable.home_image,
        title = "Home" )
    object Krs : Destination(
        route = "krs",
        icon = R.drawable.krs_image,
        title = "KRS"
    )
    object Khs : Destination(
        route = "khs",
        icon = R.drawable.khs_image,
        title = "KHS"
    )
    object Transkrip : Destination(
        route = "transkrip",
        icon = R.drawable.transkrip_image,
        title = "Transkrip"
    )
    object Profil : Destination(
        route = "profil",
        icon = R.drawable.profil_image,
        title = "Profil" )

    data object Counters : Destination(
        route = "counters",
        icon = R.drawable.ic_counter,
        title = "Counters" )
    companion object { val toList = listOf(Home, Krs, Khs, Transkrip, Profil) }
}