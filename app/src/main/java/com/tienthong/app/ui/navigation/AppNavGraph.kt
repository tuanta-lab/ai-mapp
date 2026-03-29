package com.tienthong.app.ui.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tienthong.app.TienThongApp
import com.tienthong.app.ui.AppViewModelFactory
import com.tienthong.app.ui.screens.community.CommunityScreen
import com.tienthong.app.ui.screens.community.CreatePostScreen
import com.tienthong.app.ui.screens.community.PostDetailScreen
import com.tienthong.app.ui.screens.home.HomeScreen
import com.tienthong.app.ui.screens.learn.LearnScreen
import com.tienthong.app.ui.screens.learn.LessonDetailScreen
import com.tienthong.app.ui.screens.onboarding.OnboardingScreen
import com.tienthong.app.ui.screens.profile.ProfileScreen
import com.tienthong.app.ui.screens.splash.SplashScreen
import com.tienthong.app.ui.screens.story.AnimationPlayerScreen
import com.tienthong.app.ui.screens.story.ComicReaderScreen
import com.tienthong.app.ui.screens.story.StoryScreen

object TabRoutes {
    const val Home = "tab_home"
    const val Learn = "tab_learn"
    const val Story = "tab_story"
    const val Community = "tab_community"
    const val Profile = "tab_profile"
}

private val tabs = listOf(
    Triple(TabRoutes.Home, "Trang chủ", Icons.Outlined.Home),
    Triple(TabRoutes.Learn, "Học", Icons.Outlined.School),
    Triple(TabRoutes.Story, "Truyện", Icons.Outlined.AutoStories),
    Triple(TabRoutes.Community, "Cộng đồng", Icons.Outlined.Forum),
    Triple(TabRoutes.Profile, "Cá nhân", Icons.Outlined.AccountCircle),
)

@Composable
fun TienThongNavHost() {
    val rootNav = rememberNavController()
    val factory = remember {
        AppViewModelFactory(LocalContext.current.applicationContext as TienThongApp)
    }

    NavHost(
        navController = rootNav,
        startDestination = Routes.Splash,
        enterTransition = { fadeIn() },
        exitTransition = { fadeOut() },
    ) {
        composable(Routes.Splash) {
            SplashScreen(
                onContinueToOnboarding = {
                    rootNav.navigate(Routes.Onboarding) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                },
                onContinueToMain = {
                    rootNav.navigate(Routes.Main) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.Onboarding) {
            OnboardingScreen(
                onDone = {
                    rootNav.navigate(Routes.Main) {
                        popUpTo(Routes.Onboarding) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.Main) {
            MainShell(
                rootNav = rootNav,
                factory = factory,
            )
        }
        composable(
            Routes.LessonDetail,
            arguments = listOf(navArgument("lessonId") { type = NavType.StringType }),
        ) { entry ->
            LessonDetailScreen(
                viewModel = viewModel(viewModelStoreOwner = entry, factory = factory),
                onBack = { rootNav.popBackStack() },
            )
        }
        composable(
            Routes.ComicReader,
            arguments = listOf(navArgument("storyId") { type = NavType.StringType }),
        ) { entry ->
            ComicReaderScreen(
                storyId = entry.arguments?.getString("storyId")!!,
                onBack = { rootNav.popBackStack() },
            )
        }
        composable(
            Routes.AnimationPlayer,
            arguments = listOf(navArgument("storyId") { type = NavType.StringType }),
        ) { entry ->
            AnimationPlayerScreen(
                storyId = entry.arguments?.getString("storyId")!!,
                onBack = { rootNav.popBackStack() },
            )
        }
        composable(
            Routes.PostDetail,
            arguments = listOf(navArgument("postId") { type = NavType.StringType }),
        ) { entry ->
            PostDetailScreen(
                viewModel = viewModel(viewModelStoreOwner = entry, factory = factory),
                onBack = { rootNav.popBackStack() },
            )
        }
        composable(Routes.CreatePost) {
            CreatePostScreen(
                onBack = { rootNav.popBackStack() },
                onPosted = { rootNav.popBackStack() },
            )
        }
    }
}

@Composable
private fun MainShell(
    rootNav: NavHostController,
    factory: AppViewModelFactory,
) {
    val tabNav = rememberNavController()
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by tabNav.currentBackStackEntryAsState()
                val current = navBackStackEntry?.destination
                tabs.forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = current?.hierarchy?.any { it.route == route } == true,
                        onClick = {
                            tabNav.navigate(route) {
                                popUpTo(tabNav.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                    )
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = tabNav,
            startDestination = TabRoutes.Home,
            modifier = Modifier.padding(padding),
            enterTransition = { fadeIn() },
            exitTransition = { fadeOut() },
        ) {
            composable(TabRoutes.Home) {
                HomeScreen(
                    viewModel = viewModel(factory = factory),
                    onOpenLesson = { rootNav.navigate(Routes.lesson(it)) },
                    onOpenStory = { id, isComic ->
                        if (isComic) rootNav.navigate(Routes.comic(id))
                        else rootNav.navigate(Routes.animation(id))
                    },
                    onOpenPost = { rootNav.navigate(Routes.post(it)) },
                )
            }
            composable(TabRoutes.Learn) {
                LearnScreen(
                    viewModel = viewModel(factory = factory),
                    onLessonClick = { rootNav.navigate(Routes.lesson(it)) },
                )
            }
            composable(TabRoutes.Story) {
                StoryScreen(
                    viewModel = viewModel(factory = factory),
                    onStoryClick = { id, isComic ->
                        if (isComic) rootNav.navigate(Routes.comic(id))
                        else rootNav.navigate(Routes.animation(id))
                    },
                )
            }
            composable(TabRoutes.Community) {
                CommunityScreen(
                    viewModel = viewModel(factory = factory),
                    onPostClick = { rootNav.navigate(Routes.post(it)) },
                    onCreatePost = { rootNav.navigate(Routes.CreatePost) },
                )
            }
            composable(TabRoutes.Profile) {
                ProfileScreen(viewModel = viewModel(factory = factory))
            }
        }
    }
}
