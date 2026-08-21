package com.example.board

import jakarta.persistence.*
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam

// 1. DB 테이블 구조
@Entity
class Article(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    var title: String,
    var content: String
)

// 2. DB 데이터 조종기
interface ArticleRepository : JpaRepository<Article, Long>

// 3. 웹 요청 처리기
@Controller
class ArticleController(
    private val articleRepository: ArticleRepository
) {

    // 게시글 목록 및 입력창 화면 띄우기
    @GetMapping("/")
    fun index(model: Model): String {
        val articles = articleRepository.findAll()
        model.addAttribute("articles", articles)
        return "board"
    }

    // 글 등록 처리
    @PostMapping("/write")
    fun write(@RequestParam title: String, @RequestParam content: String): String {
        val article = Article(title = title, content = content)
        articleRepository.save(article)
        return "redirect:/" // 저장 후 메인 페이지로 이동
    }
}