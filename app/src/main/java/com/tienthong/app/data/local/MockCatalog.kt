package com.tienthong.app.data.local

import com.tienthong.app.data.model.Chapter
import com.tienthong.app.data.model.Comment
import com.tienthong.app.data.model.LearnCategory
import com.tienthong.app.data.model.Lesson
import com.tienthong.app.data.model.Post
import com.tienthong.app.data.model.Question
import com.tienthong.app.data.model.Quiz
import com.tienthong.app.data.model.Story
import com.tienthong.app.data.model.StoryType

/** Nội dung mẫu tiếng Việt; production thay bằng Firestore/CMS. */
object MockCatalog {
    val categories: List<LearnCategory> = listOf(
        LearnCategory("saving", "Tiết kiệm thông minh", "🐿️", 1),
        LearnCategory("investing", "Đầu tư cơ bản", "📈", 2),
        LearnCategory("debt", "Quản lý nợ", "💳", 3),
    )

    val lessons: List<Lesson> = listOf(
        sampleLessonSaving1(),
        sampleLessonSaving2(),
        sampleLessonSaving3(),
        sampleLessonInvest1(),
        sampleLessonInvest2(),
        sampleLessonDebt1(),
        sampleLessonDebt2(),
    )

    private fun sampleLessonSaving1() = Lesson(
        id = "l_sv_1",
        categoryId = "saving",
        title = "Tại sao phải tiết kiệm?",
        description = "Quỹ khẩn cấp và tâm lý \"tiền ứng phó\".",
        duration = 8,
        thumbnailUrl = "https://picsum.photos/seed/tienthong-sv1/400/240",
        videoUrl = null,
        contentMarkdown = """
## Vì sao cần tiết kiệm?

- **Ổn định tài chính** khi mất việc hoặc chi phội bất ngờ (y tế, sửa xe…).
- **Quỹ khẩn cấp** thường gợi ý **3–6 tháng** chi phí cốt lõi.

### Gợi ý thực tế (Việt Nam)

Bắt đầu từ mục tiêu nhỏ: *vài triệu* trong tài khoản thanh toán riêng, sau đó tăng dần.

> Tiết kiệm không phải “sống khổ” — là **ưu tiên cho tương lai mình**.
        """.trimIndent(),
        infographicUrl = "https://picsum.photos/seed/tienthong-infographic1/800/500",
        quiz = Quiz(
            questions = listOf(
                Question(
                    id = "q1",
                    text = "Quỹ khẩn cấp nên gần với mức nào?",
                    options = listOf("1 tuần chi phí", "3–6 tháng chi phí cốt lõi", "12 năm chi phí"),
                    correctAnswerIndex = 1,
                    explanation = "Phổ biến là 3–6 tháng chi phí thiết yếu, tùy rủi ro công việc.",
                ),
                Question(
                    id = "q2",
                    text = "Tiết kiệm khẩn cấp nên ưu tiên loại tài sản nào?",
                    options = listOf("Thanh khoản cao (tiền gửi…)", "Crypto leverage x100", "Một món đồ xa xỉ"),
                    correctAnswerIndex = 0,
                    explanation = "Cần rút nhanh khi sự cố — ưu tiên thanh khoản và an toàn.",
                ),
            ),
        ),
        order = 1,
    )

    private fun sampleLessonSaving2() = Lesson(
        id = "l_sv_2",
        categoryId = "saving",
        title = "Quy tắc 50/30/20",
        description = "Chia lương: thiết yếu / muốn có / tiết kiệm & đầu tư.",
        duration = 10,
        thumbnailUrl = "https://picsum.photos/seed/tienthong-sv2/400/240",
        contentMarkdown = """
## 50 / 30 / 20 là gì?

| Nhóm | Tỉ lệ gợi ý | Ví dụ |
|------|-------------|-------|
| **Cần** | 50% | Thuê nhà, điện nước, ăn uống cơ bản |
| **Muốn** | 30% | Đi cafe, entertainment |
| **Dài hạn** | 20% | Tiết kiệm, trả nợ tốt, đầu tư nhẹ

Với **15 triệu/tháng**: ~7,5tr cần, ~4,5tr muốn, ~3tr dài hạn (điều chỉnh theo thực tế!).
        """.trimIndent(),
        quiz = Quiz(
            questions = listOf(
                Question(
                    id = "q3",
                    text = "20% cuối trong 50/30/20 thường dùng để?",
                    options = listOf("Chỉ mua đồ sale", "Tiết kiệm & khoản dài hạn", "Đặt cược"),
                    correctAnswerIndex = 1,
                    explanation = "Nhóm 20% thường gom tiết kiệm, trả nợ có lãi cao, đầu tư cơ bản.",
                ),
            ),
        ),
        order = 2,
    )

    private fun sampleLessonSaving3() = Lesson(
        id = "l_sv_3",
        categoryId = "saving",
        title = "Tự động hóa: trả mình trước",
        description = "Standing order và thói quen \"pay yourself first\".",
        duration = 7,
        thumbnailUrl = "https://picsum.photos/seed/tienthong-sv3/400/240",
        contentMarkdown = """
## Pay yourself first

Ngày nhận lương, **chuyển tự động** một phần sang tài khoản tiết kiệm hoặc quỹ mục tiêu.

**Ý tưởng:** não không phải “nhớ tiết kiệm” — hệ thống làm giúp.

> Gợi ý: đặt lịch chuyển 1–2 ngày sau khi lương về (tránh cuối tháng hụt).
        """.trimIndent(),
        order = 3,
    )

    private fun sampleLessonInvest1() = Lesson(
        id = "l_inv_1",
        categoryId = "investing",
        title = "Rủi ro & lợi nhuận: hiểu đúng từ đầu",
        description = "Không có bữa trưa miễn phí; đa dạng hóa là bạn.",
        duration = 12,
        thumbnailUrl = "https://picsum.photos/seed/tienthong-inv1/400/240",
        contentMarkdown = """
## Cặp song sinh: rủi ro & lợi nhuận

- Lợi nhuận kỳ vọng cao hơn thường đi kèm **biến động** lớn hơn.
- **Đa dạng hóa** giúp giảm “đặt cược một con bài”.

Với người mới: học **chỉ số**, phí, kỳ hạn; tránh margin khi chưa hiểu.
        """.trimIndent(),
        quiz = Quiz(
            questions = listOf(
                Question(
                    id = "q4",
                    text = "Đa dạng hóa chủ yếu giúp gì?",
                    options = listOf("Đảm bảo không lỗ", "Giảm phụ thuộc một tài sản", "Tăng lãi gấp đôi"),
                    correctAnswerIndex = 1,
                    explanation = "Mục tiêu là quản lý rủi ro tập trung, không phải loại bỏ rủi ro.",
                ),
            ),
        ),
        order = 1,
    )

    private fun sampleLessonInvest2() = Lesson(
        id = "l_inv_2",
        categoryId = "investing",
        title = "Quỹ chỉ số cho người mới",
        description = "Phí thấp, theo thị trường rộng.",
        duration = 15,
        thumbnailUrl = "https://picsum.photos/seed/tienthong-inv2/400/240",
        contentMarkdown = """
## Quỹ chỉ số (index fund / ETF)

- Theo sát một **chỉ số** (VD: thị trường rộng).
- Thường có **phí quản lý** thấp hơn quỹ chủ động nhiều.

**Lưu ý:** vẫn có dao động theo chu kỳ — kỷ luật và kỳ hạn quan trọng.
        """.trimIndent(),
        order = 2,
    )

    private fun sampleLessonDebt1() = Lesson(
        id = "l_debt_1",
        categoryId = "debt",
        title = "Nợ tốt vs nợ xấu",
        description = "Lãi suất là “giá” của việc vay trước.",
        duration = 9,
        thumbnailUrl = "https://picsum.photos/seed/tienthong-debt1/400/240",
        contentMarkdown = """
## Phân loại nhanh

- **Nợ lãi cao** (thẻ cắt cổ, app vay nóng): ưu tiên trả trước.
- **Nợ lãi thấp có tài sản** (ví dụ nhà ở hợp lý): cân bằng với tiết kiệm khẩn cấp.

> Quy tắc thực dụng: nếu lãi vay > kỳ vọng đầu tư ròng (sau thuế) của bạn → ưu tiên trả nợ.
        """.trimIndent(),
        order = 1,
    )

    private fun sampleLessonDebt2() = Lesson(
        id = "l_debt_2",
        categoryId = "debt",
        title = "Chiến lược Snowball vs Avalanche",
        description = "Hai cách xếp hàng trả nợ có chủ đích.",
        duration = 11,
        thumbnailUrl = "https://picsum.photos/seed/tienthong-debt2/400/240",
        contentMarkdown = """
## Snowball (cầu tuyết)

Trả **khoản nhỏ nhất** trước để có động lực tâm lý.

## Avalanche (lở tuyết)

Trả **lãi cao nhất** trước để tối ưu toán học.

Cả hai đều hợp lệ — chọn cái **bạn duy trì được**.
        """.trimIndent(),
        order = 2,
    )

    val stories: List<Story> = listOf(
        Story(
            id = "st_fox_weasel",
            title = "Cáo và Chồn tiết kiệm",
            description = "Hai người bạn, hai lối chi tiêu.",
            thumbnailUrl = "https://picsum.photos/seed/tienthong-comic1/400/400",
            type = StoryType.COMIC,
            chapters = listOf(
                Chapter(
                    id = "ch1",
                    chapterNumber = 1,
                    title = "Khởi đầu",
                    panels = listOf(
                        "https://picsum.photos/seed/panel-c1-1/720/1280",
                        "https://picsum.photos/seed/panel-c1-2/720/1280",
                        "https://picsum.photos/seed/panel-c1-3/720/1280",
                    ),
                ),
                Chapter(
                    id = "ch2",
                    chapterNumber = 2,
                    title = "Khẩn cấp",
                    panels = listOf(
                        "https://picsum.photos/seed/panel-c2-1/720/1280",
                        "https://picsum.photos/seed/panel-c2-2/720/1280",
                    ),
                ),
            ),
            createdAt = System.currentTimeMillis() - 86400_000L * 3,
        ),
        Story(
            id = "st_rabbit_house",
            title = "Thỏ mua nhà",
            description = "Mục tiêu dài hạn vừa vui vừa… có kế hoạch.",
            thumbnailUrl = "https://picsum.photos/seed/tienthong-comic2/400/400",
            type = StoryType.COMIC,
            chapters = listOf(
                Chapter(
                    id = "rh1",
                    chapterNumber = 1,
                    title = "Giấc mơ có deadline",
                    panels = listOf(
                        "https://picsum.photos/seed/panel-rh-1/720/1280",
                        "https://picsum.photos/seed/panel-rh-2/720/1280",
                    ),
                ),
            ),
            createdAt = System.currentTimeMillis() - 86400_000L * 10,
        ),
        Story(
            id = "st_bear_market",
            title = "Gấu đầu tư chứng khoán",
            description = "Bài học về tĩnh lặng khi biển động.",
            thumbnailUrl = "https://picsum.photos/seed/tienthong-anim1/400/225",
            type = StoryType.ANIMATION,
            videoUrl = "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4",
            duration = 60,
            createdAt = System.currentTimeMillis() - 86400_000L,
        ),
        Story(
            id = "st_elephant_budget",
            title = "Voi quản lý thu chi",
            description = "Cuốn sổ nhỏ – đời bớt hỗn loạn.",
            thumbnailUrl = "https://picsum.photos/seed/tienthong-anim2/400/225",
            type = StoryType.ANIMATION,
            videoUrl = "https://storage.googleapis.com/exoplayer-test-media-1/mp4/android-screens-10s.mp4",
            duration = 45,
            createdAt = System.currentTimeMillis() - 86400_000L * 2,
        ),
    )

    private val now = System.currentTimeMillis()

    val posts: List<Post> = listOf(
        Post(
            id = "p1",
            authorId = "u_mod",
            authorName = "Mod TiềnThông",
            authorAvatarUrl = "https://picsum.photos/seed/ava-mod/128/128",
            title = "Chia sẻ: làm sao bắt đầu quỹ khẩn cấp khi lương 8tr?",
            content = "Mình bắt đầu 500k/tháng tự động + cắt 1 subscription… 6 tháng sau đã có đáy an tâm.",
            category = "saving",
            upvotes = 42,
            commentCount = 2,
            createdAt = now - 3_600_000L * 5,
        ),
        Post(
            id = "p2",
            authorId = "u_a",
            authorName = "Hà",
            authorAvatarUrl = "https://picsum.photos/seed/ava-ha/128/128",
            title = "ETF đầu tiên — nên đọc gì?",
            content = "Đang hoa mắt với thuật ngữ. Muốn roadmap 2 tuần cho người làm IT.",
            category = "investing",
            upvotes = 28,
            commentCount = 1,
            createdAt = now - 3_600_000L * 30,
        ),
        Post(
            id = "p3",
            authorId = "u_b",
            authorName = "Khoa",
            authorAvatarUrl = null,
            title = "Trả thẻ tín dụng: snowball hay avalanche?",
            content = "Mình có 2 khoản, một khoản nhỏ lãi 15%/năm, một khoản lớn lãi 24%.",
            category = "debt",
            upvotes = 15,
            commentCount = 0,
            createdAt = now - 86_400_000L,
        ),
    )

    val commentsByPost: Map<String, List<Comment>> = mapOf(
        "p1" to listOf(
            Comment(
                id = "c1",
                postId = "p1",
                authorId = "u_x",
                authorName = "Lan",
                authorAvatarUrl = null,
                content = "Mình cũng làm tương tự, quan trọng là tự động hoá!",
                parentCommentId = null,
                upvotes = 5,
                createdAt = now - 3_600_000L,
            ),
            Comment(
                id = "c2",
                postId = "p1",
                authorId = "u_y",
                authorName = "Tuấn",
                authorAvatarUrl = "https://picsum.photos/seed/ava-tuan/128/128",
                content = "Bạn có giữ riêng tài khoản tiết kiệm không cho link thẻ không?",
                parentCommentId = "c1",
                upvotes = 2,
                createdAt = now - 3_600_000L / 2,
            ),
        ),
        "p2" to listOf(
            Comment(
                id = "c3",
                postId = "p2",
                authorId = "u_mod",
                authorName = "Mod TiềnThông",
                authorAvatarUrl = "https://picsum.photos/seed/ava-mod/128/128",
                content = "Xem bài “Quỹ chỉ số cho người mới” trong app nhé — có quiz cuối bài.",
                parentCommentId = null,
                upvotes = 9,
                createdAt = now - 3_600_000L * 10,
            ),
        ),
    )
}
