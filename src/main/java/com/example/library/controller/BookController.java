package com.example.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.library.entity.Book;
import com.example.library.service.BookService;
import com.example.library.service.BorrowRecordService;
import com.example.library.service.MemberService;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final BorrowRecordService borrowRecordService;
    private final MemberService memberService;

    public BookController(BookService bookService,
            BorrowRecordService borrowRecordService,
            MemberService memberService) {
        this.bookService = bookService;
        this.borrowRecordService = borrowRecordService;
        this.memberService = memberService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.listAll());
        model.addAttribute("members", memberService.listAll());
        return "books/list";
    }

    @PostMapping
    public String create(@RequestParam String title,
            @RequestParam String author,
            @RequestParam String isbn,
            RedirectAttributes redirectAttributes) {
        try {
            Book book = new Book(null, title, author, isbn, 0);
            bookService.create(book);
            redirectAttributes.addFlashAttribute("success", "图书新增成功");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/books";
    }

    @PostMapping("/{id}/borrow")
    public String borrow(@PathVariable Long id,
            @RequestParam Long memberId,
            RedirectAttributes redirectAttributes) {
        try {
            borrowRecordService.borrow(id, memberId);
            redirectAttributes.addFlashAttribute("success", "借书成功");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/books";
    }

    @PostMapping("/{id}/return")
    public String returnBook(@PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        try {
            borrowRecordService.returnByBookId(id);
            redirectAttributes.addFlashAttribute("success", "还书成功");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/books";
    }
}
