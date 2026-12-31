package com.example.dto.controller;

import com.example.dto.dto.ArticleDto;
import com.example.dto.dto.ArticleForm;
import com.example.dto.model.Article;
import com.example.dto.model.MemberUser;
import com.example.dto.service.ArticleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/article")
@RequiredArgsConstructor
@Slf4j
public class ArticleController {
    private final ArticleService articleService;

//    @GetMapping("/list")
//    public String getArticleList (Model model){
//        List<ArticleDto> articles = articleService.findAll();
//        model.addAttribute("articles", articles);
//        return "article-list";
//    }

    @GetMapping("/content")
    public String getArticle(@RequestParam("id") Long id, Model model){
        model.addAttribute("article", articleService.findById(id));
        return "article-content";
    }

    @GetMapping("/list")
    public String getArticleList(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable, Model model) {
        Page<ArticleDto> page = articleService.findAll(pageable);
        model.addAttribute("page", page);
        return "article-list";
    }

    @GetMapping("/add")
    public String getArticleAdd(@ModelAttribute("article") ArticleForm articleForm){
        articleForm.setDescription("바르고 고운 말을 사용하여 주세요^^");
        return "article-add";
    }

    @PostMapping("/add")
    public String postArticleAdd(@ModelAttribute("article") ArticleForm articleForm, @AuthenticationPrincipal MemberUser user) {
        articleService.create(user.getId(), articleForm);
        return "redirect:/article/list";
    }
}
