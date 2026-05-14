package com.example.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.library.service.BookService;
import com.example.library.service.BorrowRecordService;
import com.example.library.service.MemberService;

@Controller
public class HomeController {

    private final BookService bookService;
    private final BorrowRecordService borrowRecordService;
    private final MemberService memberService;

    public HomeController(BookService bookService,
            BorrowRecordService borrowRecordService,
            MemberService memberService) {
        this.bookService = bookService;
        this.borrowRecordService = borrowRecordService;
        this.memberService = memberService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("bookCount", bookService.countAll());
        model.addAttribute("borrowedCount", borrowRecordService.countActiveBorrows());
        model.addAttribute("memberCount", memberService.countAll());
        return "index";
    }
}
