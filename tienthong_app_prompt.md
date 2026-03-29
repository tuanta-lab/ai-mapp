# TiềnThông - Ứng dụng học tài chính cá nhân qua truyện vui

## 📋 Tổng quan dự án

### Mục tiêu
Xây dựng ứng dụng Android giáo dục tài chính cá nhân cho người Việt Nam, kết hợp storytelling hài hước với kiến thức thực tế.

### Đối tượng người dùng
- Đa dạng mọi lứa tuổi (18-60+)
- Ưu tiên: Sinh viên, người mới đi làm, người đã có thu nhập muốn học quản lý tài chính

### Ngôn ngữ
- Tiếng Việt 100%
- UI/UX thân thiện, gần gũi
- Tone: Hài hước nhưng chuyên nghiệp

---

## 🎯 Phạm vi MVP (Phiên bản đầu tiên)

### Tính năng chính
1. **Thư viện bài học theo chủ đề** - 3 chủ đề cốt lõi:
   - Tiết kiệm thông minh (8 bài học)
   - Đầu tư cơ bản (12 bài học)
   - Quản lý nợ (6 bài học)

2. **Truyện tranh/animation** - 4-6 truyện ngắn:
   - Cáo và Chồn tiết kiệm
   - Thỏ mua nhà
   - Gấu đầu tư chứng khoán
   - Voi quản lý thu chi

3. **Cộng đồng** - Forum đơn giản:
   - Đăng câu hỏi
   - Bình luận/trả lời
   - Upvote/downvote
   - Lọc theo chủ đề

---

## 🛠️ Tech Stack Đề xuất

### Frontend - Android Native
```
- Kotlin
- Jetpack Compose (UI hiện đại, declarative)
- Material Design 3
- Navigation Component
- ViewModel + LiveData/Flow
```

### Backend Options (Chọn 1)

**Option 1: Firebase (Khuyến nghị cho MVP nhanh)**
```
- Firebase Authentication (đăng nhập)
- Cloud Firestore (database)
- Firebase Storage (lưu ảnh/video)
- Firebase Cloud Messaging (notifications)
- Firebase Analytics
```

**Option 2: REST API tự build**
```
- Backend: Node.js + Express / Python + FastAPI
- Database: PostgreSQL / MongoDB
- Storage: AWS S3 / Cloudinary
- Authentication: JWT
```

### Libraries bổ sung
```kotlin
// Networking
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

// Image loading
implementation("io.coil-kt:coil-compose:2.5.0")

// JSON parsing
implementation("com.google.code.gson:gson:2.10.1")

// Animation/Lottie
implementation("com.airbnb.android:lottie-compose:6.1.0")

// Video player (nếu có video)
implementation("androidx.media3:media3-exoplayer:1.2.0")
implementation("androidx.media3:media3-ui:1.2.0")
```

---

## 📱 Cấu trúc ứng dụng

### 1. Navigation Flow
```
SplashScreen
    ↓
OnboardingScreen (lần đầu mở app)
    ↓
MainScreen (Bottom Navigation):
    ├── HomeScreen (Dashboard)
    ├── LearnScreen (Thư viện bài học)
    ├── StoryScreen (Truyện tranh)
    ├── CommunityScreen (Forum)
    └── ProfileScreen (Cá nhân)
```

### 2. Screen Details

#### HomeScreen
```kotlin
// Hiển thị:
- Banner chào mừng với animation nhẹ
- "Tiếp tục học" (bài học đang dở)
- "Truyện mới nhất" (2-3 truyện)
- "Thảo luận nổi bật" (3-4 posts)
- Progress bar tổng thể
```

#### LearnScreen
```kotlin
// Cấu trúc:
- Tab filter theo chủ đề
- Grid/List view các bài học
- Mỗi item hiển thị:
  * Icon minh họa
  * Tiêu đề
  * Thời lượng
  * Trạng thái (chưa học/đang học/hoàn thành)
  * Progress bar cá nhân

// Khi click vào 1 bài học:
LessonDetailScreen:
  - Video/Animation ngắn (30-90s)
  - Nội dung văn bản (markdown support)
  - Infographic/diagram
  - Quiz (3-5 câu hỏi trắc nghiệm)
  - Nút "Hoàn thành" -> unlock bài tiếp theo
```

#### StoryScreen
```kotlin
// 2 tabs:
- "Truyện tranh" (Webtoon-style vertical scroll)
- "Animation" (Video ngắn 30-60s)

// Truyện tranh format:
- Vertical scroll infinite
- Panel-by-panel với transition mượt
- Support zoom in/out
- Bookmark trang đang đọc
- Comment section ở cuối mỗi chapter

// Animation format:
- Grid view thumbnails
- Video player fullscreen
- Like/Share/Comment
```

#### CommunityScreen
```kotlin
// Forum structure:
- Tab filter: "Mới nhất" | "Hot" | "Theo chủ đề"
- List posts (Reddit-style):
  * Avatar user
  * Tên user
  * Tiêu đề post
  * Preview nội dung (2-3 dòng)
  * Số comment + thời gian
  * Upvote count

// Khi click post:
PostDetailScreen:
  - Full content
  - Comments thread (nested support)
  - Reply/Edit/Delete (nếu là chủ)
  
// Create post:
CreatePostScreen:
  - Text editor (markdown support)
  - Attach images (optional)
  - Select category
  - Post button
```

#### ProfileScreen
```kotlin
// User info:
- Avatar (editable)
- Tên hiển thị
- Bio ngắn
- Số bài học đã hoàn thành
- Số truyện đã đọc
- Số bài đăng trong forum

// Settings:
- Đổi avatar/tên
- Thông báo on/off
- Ngôn ngữ (VN/EN future)
- Dark mode toggle
- Về ứng dụng
- Đăng xuất
```

---

## 🎨 Design System

### Color Palette
```kotlin
// colors.xml hoặc Compose Theme
val Purple500 = Color(0xFF7F77DD)  // Primary - Brand color
val Purple700 = Color(0xFF534AB7)  // Primary dark
val Teal500 = Color(0xFF1D9E75)    // Success
val Coral500 = Color(0xFFD85A30)   // Warning/Error
val Blue500 = Color(0xFF378ADD)    // Info
val Amber500 = Color(0xFFBA7517)   // Highlight

val BackgroundLight = Color(0xFFFAFAFA)
val SurfaceLight = Color(0xFFFFFFFF)
val TextPrimary = Color(0xFF2C2C2A)
val TextSecondary = Color(0xFF888780)
```

### Typography
```kotlin
val Typography = Typography(
    headlineLarge = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Medium
    ),
    headlineMedium = TextStyle(
        fontSize = 20.sp,
        fontWeight = FontWeight.Medium
    ),
    bodyLarge = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium
    )
)
```

### Component Styles
```kotlin
// Card style cho bài học
@Composable
fun LessonCard(
    title: String,
    duration: String,
    icon: String,
    progress: Float,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon box
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = Purple500.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(text = icon, fontSize = 24.sp)
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Content
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = duration,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                // Progress bar
                LinearProgressIndicator(
                    progress = progress,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp))
                )
            }
        }
    }
}
```

---

## 📊 Data Models

### User
```kotlin
data class User(
    val id: String,
    val email: String,
    val displayName: String,
    val avatarUrl: String? = null,
    val bio: String? = null,
    val createdAt: Long,
    val completedLessons: List<String> = emptyList(), // List of lesson IDs
    val readStories: List<String> = emptyList(),      // List of story IDs
    val bookmarks: List<String> = emptyList()
)
```

### Lesson
```kotlin
data class Lesson(
    val id: String,
    val categoryId: String,          // "saving", "investing", "debt"
    val title: String,
    val description: String,
    val duration: Int,               // minutes
    val thumbnailUrl: String,
    val videoUrl: String? = null,
    val contentMarkdown: String,     // Main content
    val infographicUrl: String? = null,
    val quiz: Quiz? = null,
    val order: Int,                  // Order in category
    val isPremium: Boolean = false
)

data class Quiz(
    val questions: List<Question>
)

data class Question(
    val id: String,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)
```

### Story
```kotlin
data class Story(
    val id: String,
    val title: String,
    val description: String,
    val thumbnailUrl: String,
    val type: StoryType,             // COMIC or ANIMATION
    val chapters: List<Chapter>? = null,  // For comics
    val videoUrl: String? = null,         // For animations
    val duration: Int? = null,            // For animations (seconds)
    val createdAt: Long
)

enum class StoryType {
    COMIC,
    ANIMATION
}

data class Chapter(
    val id: String,
    val chapterNumber: Int,
    val title: String,
    val panels: List<String>         // List of image URLs
)
```

### Post (Community)
```kotlin
data class Post(
    val id: String,
    val authorId: String,
    val authorName: String,
    val authorAvatarUrl: String?,
    val title: String,
    val content: String,
    val category: String,            // "saving", "investing", etc.
    val upvotes: Int = 0,
    val commentCount: Int = 0,
    val createdAt: Long,
    val updatedAt: Long? = null
)

data class Comment(
    val id: String,
    val postId: String,
    val authorId: String,
    val authorName: String,
    val authorAvatarUrl: String?,
    val content: String,
    val parentCommentId: String? = null,  // For nested comments
    val upvotes: Int = 0,
    val createdAt: Long
)
```

---

## 🔥 Firebase Setup (Nếu chọn Firebase)

### Firestore Collections Structure
```
users/
  {userId}/
    - email
    - displayName
    - avatarUrl
    - bio
    - createdAt
    - completedLessons: []
    - readStories: []

categories/
  {categoryId}/
    - name
    - nameVi
    - icon
    - order
    - color

lessons/
  {lessonId}/
    - categoryId
    - title
    - description
    - duration
    - thumbnailUrl
    - videoUrl
    - contentMarkdown
    - quizData: {}
    - order
    - isPremium

stories/
  {storyId}/
    - title
    - description
    - thumbnailUrl
    - type
    - chapters: []
    - videoUrl
    - duration
    - createdAt

posts/
  {postId}/
    - authorId
    - title
    - content
    - category
    - upvotes
    - commentCount
    - createdAt
    - updatedAt

comments/
  {commentId}/
    - postId
    - authorId
    - content
    - parentCommentId
    - upvotes
    - createdAt

user_progress/
  {userId}/
    lessons/
      {lessonId}/
        - completed: boolean
        - quizScore: int
        - completedAt: timestamp
```

### Security Rules (Firestore)
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    
    // Users can read all user profiles, but only write their own
    match /users/{userId} {
      allow read: if true;
      allow write: if request.auth != null && request.auth.uid == userId;
    }
    
    // Everyone can read lessons and stories
    match /lessons/{lessonId} {
      allow read: if true;
      allow write: if false; // Only admins via backend
    }
    
    match /stories/{storyId} {
      allow read: if true;
      allow write: if false;
    }
    
    // Posts: authenticated users can create, authors can update/delete
    match /posts/{postId} {
      allow read: if true;
      allow create: if request.auth != null;
      allow update, delete: if request.auth != null && 
                             request.auth.uid == resource.data.authorId;
    }
    
    // Comments: similar to posts
    match /comments/{commentId} {
      allow read: if true;
      allow create: if request.auth != null;
      allow update, delete: if request.auth != null && 
                             request.auth.uid == resource.data.authorId;
    }
    
    // User progress: users can only read/write their own
    match /user_progress/{userId}/{document=**} {
      allow read, write: if request.auth != null && request.auth.uid == userId;
    }
  }
}
```

---

## 📁 Project Structure (Android)

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/tienthong/app/
│   │   │   ├── data/
│   │   │   │   ├── model/
│   │   │   │   │   ├── User.kt
│   │   │   │   │   ├── Lesson.kt
│   │   │   │   │   ├── Story.kt
│   │   │   │   │   ├── Post.kt
│   │   │   │   │   └── Comment.kt
│   │   │   │   ├── repository/
│   │   │   │   │   ├── AuthRepository.kt
│   │   │   │   │   ├── LessonRepository.kt
│   │   │   │   │   ├── StoryRepository.kt
│   │   │   │   │   ├── CommunityRepository.kt
│   │   │   │   │   └── UserRepository.kt
│   │   │   │   └── remote/
│   │   │   │       └── FirebaseDataSource.kt
│   │   │   ├── ui/
│   │   │   │   ├── theme/
│   │   │   │   │   ├── Color.kt
│   │   │   │   │   ├── Theme.kt
│   │   │   │   │   └── Type.kt
│   │   │   │   ├── components/
│   │   │   │   │   ├── LessonCard.kt
│   │   │   │   │   ├── StoryCard.kt
│   │   │   │   │   ├── PostCard.kt
│   │   │   │   │   └── CommonComponents.kt
│   │   │   │   ├── screens/
│   │   │   │   │   ├── splash/
│   │   │   │   │   ├── onboarding/
│   │   │   │   │   ├── auth/
│   │   │   │   │   ├── home/
│   │   │   │   │   │   ├── HomeScreen.kt
│   │   │   │   │   │   └── HomeViewModel.kt
│   │   │   │   │   ├── learn/
│   │   │   │   │   │   ├── LearnScreen.kt
│   │   │   │   │   │   ├── LessonDetailScreen.kt
│   │   │   │   │   │   ├── QuizScreen.kt
│   │   │   │   │   │   └── LearnViewModel.kt
│   │   │   │   │   ├── story/
│   │   │   │   │   │   ├── StoryScreen.kt
│   │   │   │   │   │   ├── ComicReaderScreen.kt
│   │   │   │   │   │   ├── AnimationPlayerScreen.kt
│   │   │   │   │   │   └── StoryViewModel.kt
│   │   │   │   │   ├── community/
│   │   │   │   │   │   ├── CommunityScreen.kt
│   │   │   │   │   │   ├── PostDetailScreen.kt
│   │   │   │   │   │   ├── CreatePostScreen.kt
│   │   │   │   │   │   └── CommunityViewModel.kt
│   │   │   │   │   └── profile/
│   │   │   │   │       ├── ProfileScreen.kt
│   │   │   │   │       └── ProfileViewModel.kt
│   │   │   │   └── navigation/
│   │   │   │       └── NavGraph.kt
│   │   │   ├── utils/
│   │   │   │   ├── Constants.kt
│   │   │   │   ├── Extensions.kt
│   │   │   │   └── DateUtils.kt
│   │   │   └── MainActivity.kt
│   │   ├── res/
│   │   │   ├── drawable/
│   │   │   ├── values/
│   │   │   │   ├── strings.xml
│   │   │   │   ├── colors.xml
│   │   │   │   └── themes.xml
│   │   │   └── xml/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
└── build.gradle.kts
```

---

## 🚀 Implementation Steps

### Phase 1: Setup & Authentication (Week 1)
1. Create new Android project with Kotlin + Jetpack Compose
2. Setup Firebase project & connect to app
3. Implement authentication (Email/Password, Google Sign-in)
4. Create splash screen & onboarding screens
5. Setup navigation structure

### Phase 2: Core UI & Data Layer (Week 2-3)
1. Setup Firestore database structure
2. Create data models & repositories
3. Implement main navigation (Bottom Nav)
4. Build HomeScreen với dummy data
5. Setup theming & design system

### Phase 3: Learn Module (Week 4-5)
1. Create LearnScreen với category tabs
2. Implement LessonDetailScreen:
   - Video player integration
   - Markdown content renderer
   - Image viewer
3. Build QuizScreen với timer & scoring
4. Save user progress to Firestore
5. Testing & bug fixes

### Phase 4: Story Module (Week 6)
1. Create StoryScreen với tabs (Comic/Animation)
2. Implement ComicReaderScreen:
   - Vertical scroll
   - Panel-by-panel loading
   - Zoom & pan gestures
3. Build AnimationPlayerScreen với ExoPlayer
4. Bookmark functionality
5. Testing

### Phase 5: Community Module (Week 7)
1. Create CommunityScreen với filter tabs
2. Implement post list với pagination
3. Build PostDetailScreen với nested comments
4. Create CreatePostScreen với markdown editor
5. Upvote/downvote functionality
6. Testing

### Phase 6: Profile & Settings (Week 8)
1. Build ProfileScreen với user stats
2. Edit profile functionality
3. Settings screen (notifications, dark mode, etc.)
4. Logout functionality
5. Testing

### Phase 7: Polish & Testing (Week 9-10)
1. Add loading states & error handling
2. Implement offline support (caching)
3. Add animations & transitions
4. Performance optimization
5. Full app testing
6. Bug fixes
7. Prepare for release

---

## 💡 Sample Content Ideas

### Bài học mẫu: "Tiết kiệm thông minh"

**Bài 1: Tại sao phải tiết kiệm?**
- Video: Animation 60s về câu chuyện "Chuột đồng và chuột thành phố"
- Nội dung: 
  * Emergency fund là gì?
  * 3-6 tháng chi phí sinh hoạt
  * Ví dụ thực tế VN (mất việc, ốm đau)
- Quiz: 3 câu hỏi về emergency fund

**Bài 2: Rule 50/30/20**
- Video: Infographic động phân chia lương
- Nội dung:
  * 50% nhu cầu thiết yếu
  * 30% muốn có
  * 20% tiết kiệm & đầu tư
  * Calculator tương tác
- Quiz: Tính toán thực tế với lương 15 triệu

**Bài 3: Tự động hóa tiết kiệm**
- Video: Tutorial setup auto-transfer ngân hàng VN
- Nội dung:
  * Standing order là gì?
  * Cách setup tại các ngân hàng (VCB, TCB, MB)
  * Pay yourself first mindset
- Quiz: Case study thực tế

### Truyện mẫu: "Cáo và Chồn tiết kiệm"

**Episode 1: Khởi đầu**
- Panel 1-3: Cáo và Chồn nhận lương đầu tháng
- Panel 4-6: Cáo chi tiêu lung tung, Chồn tiết kiệm 20%
- Panel 7-9: Cuối tháng Cáo hết tiền, Chồn vẫn còn dư
- Panel 10: Moral lesson + link bài học "Rule 50/30/20"

**Episode 2: Khẩn cấp**
- Panel 1-3: Xe máy Cáo bị hỏng, cần 5 triệu sửa
- Panel 4-6: Cáo phải đi vay nặng lãi, Chồn dùng emergency fund
- Panel 7-9: Cáo trả lãi 3 tháng, Chồn tiếp tục build lại fund
- Panel 10: Moral lesson + link "Emergency Fund"

---

## 📝 Prompts cho AI Coding Assistant

### Prompt tạo màn hình mới
```
Tôi đang xây dựng app TiềnThông - app học tài chính cá nhân bằng Kotlin + Jetpack Compose.

Hãy tạo cho tôi [TÊN_SCREEN] với các yêu cầu:
- Sử dụng Material Design 3
- State hoisting pattern với ViewModel
- Hiển thị [MÔ_TẢ_UI]
- Data từ Firebase Firestore
- Handle loading/error states
- Navigation với NavController

Data model đã có: [CHỈ_ĐỊNH_MODEL]
Theme colors: Purple500 (#7F77DD), Teal500 (#1D9E75)
```

### Prompt tạo repository
```
Tạo [TÊN]Repository cho app TiềnThông với:
- Firebase Firestore data source
- Suspend functions cho coroutines
- Flow<> cho real-time updates
- Error handling với sealed class Result
- Collection path: [COLLECTION_NAME]
- Model: [DATA_MODEL]

Include:
- CRUD operations
- Pagination support
- Filtering/sorting methods
```

### Prompt fix bug
```
Trong app TiềnThông, tôi gặp lỗi:
[MÔ_TẢ_LỖI]

Code hiện tại:
```kotlin
[PASTE_CODE]
```

Expected behavior: [HÀNH_VI_MONG_MUỐN]
Actual behavior: [HÀNH_VI_THỰC_TẾ]

Hãy giúp tôi debug và fix lỗi này.
```

---

## 🎯 Next Steps sau MVP

1. **Analytics & Monitoring**
   - Firebase Analytics
   - Crashlytics
   - Performance monitoring

2. **Monetization**
   - Freemium model (premium lessons)
   - In-app purchases
   - Ads (Google AdMob) - optional

3. **Advanced Features**
   - Push notifications
   - Gamification (badges, streaks)
   - Personal finance tracker integration
   - AI chatbot tư vấn tài chính
   - Social sharing

4. **Scale & Optimize**
   - Performance optimization
   - Multi-language support (English)
   - Tablet/fold support
   - iOS version

---

## 📚 Resources & References

### Documentation
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Firebase for Android](https://firebase.google.com/docs/android/setup)
- [Material Design 3](https://m3.material.io/)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)

### Sample Code
- [Now in Android](https://github.com/android/nowinandroid) - Google's official architecture sample
- [Compose Samples](https://github.com/android/compose-samples)

### UI/UX Inspiration
- Duolingo (gamification)
- Medium (content reading)
- Reddit (community forum)
- Webtoon (comic reader)

---

## ✅ Definition of Done

MVP được coi là hoàn thành khi:
- [ ] User có thể đăng ký/đăng nhập
- [ ] Xem được 3 chủ đề bài học (26 bài tổng)
- [ ] Hoàn thành quiz và track progress
- [ ] Đọc được 4-6 truyện (comic + animation)
- [ ] Tạo/đọc/comment posts trong forum
- [ ] Edit profile & settings
- [ ] App chạy mượt 60fps
- [ ] Không có crash > 1%
- [ ] Offline mode cơ bản (cache content)
- [ ] Pass UAT với 10 users

---

## 🤝 Contributing

Nếu làm việc nhóm, tuân theo:
- Git flow: main, develop, feature branches
- PR review before merge
- Code style: ktlint
- Commit message: Conventional Commits
- Testing: Unit test coverage > 60%

---

**Chúc bạn build app thành công! 🚀**

Nếu cần hỗ trợ bất kỳ phần nào, hãy hỏi:
- "Tạo màn hình HomeScreen với Jetpack Compose"
- "Setup Firebase Authentication với Google Sign-in"
- "Implement comic reader với zoom/pan gesture"
- "Tạo quiz screen với countdown timer"
- v.v...
