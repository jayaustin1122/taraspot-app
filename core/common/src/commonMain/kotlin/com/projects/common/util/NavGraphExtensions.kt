//package com.projects.common.util
//
//import androidx.compose.animation.AnimatedContentScope
//import androidx.compose.runtime.Composable
//import androidx.navigation.NavBackStackEntry
//import androidx.navigation.NavGraphBuilder
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.navigation
//import com.multi.common.defaultEnterTransition
//import com.multi.common.defaultExitTransition
//import com.multi.common.defaultPopEnterTransition
//import com.multi.common.defaultPopExitTransition
//
//inline fun <reified T : Any> NavGraphBuilder.featureNavigation(
//    startDestination: Any,
//    noinline builder: NavGraphBuilder.() -> Unit
//) {
//    navigation<T>(
//        startDestination = startDestination,
//        enterTransition = { defaultEnterTransition() },
//        exitTransition = { defaultExitTransition() },
//        popEnterTransition = { defaultPopEnterTransition() },
//        popExitTransition = { defaultPopExitTransition() },
//        builder = builder
//    )
//}
//inline fun <reified T : Any> NavGraphBuilder.animatedComposable(
//    noinline content: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit
//) {
//    composable<T>(
//        enterTransition = { defaultEnterTransition() },
//        exitTransition = { defaultExitTransition() },
//        popEnterTransition = { defaultPopEnterTransition() },
//        popExitTransition = { defaultPopExitTransition() },
//        content = content
//    )
//}