package com.tienthong.app.ui.navigation

object Routes {
    const val Splash = "splash"
    const val Onboarding = "onboarding"
    const val Main = "main"
    const val Home = "home"
    const val Learn = "learn"
    const val Story = "story"
    const val Community = "community"
    const val Profile = "profile"
    const val LessonDetail = "lesson/{lessonId}"
    const val ComicReader = "comic/{storyId}"
    const val AnimationPlayer = "animation/{storyId}"
    const val PostDetail = "post/{postId}"
    const val CreatePost = "create_post"

    fun lesson(lessonId: String) = "lesson/$lessonId"
    fun comic(storyId: String) = "comic/$storyId"
    fun animation(storyId: String) = "animation/$storyId"
    fun post(postId: String) = "post/$postId"
}
