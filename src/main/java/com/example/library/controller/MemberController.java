package com.example.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.library.entity.Member;
import com.example.library.service.MemberService;

@Controller
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("members", memberService.listAll());
        return "members/list";
    }

    @PostMapping
    public String create(@RequestParam String name,
            @RequestParam String phone,
            RedirectAttributes redirectAttributes) {
        try {
            memberService.create(new Member(null, name, phone));
            redirectAttributes.addFlashAttribute("success", "读者新增成功");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/members";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id,
            @RequestParam String name,
            @RequestParam String phone,
            RedirectAttributes redirectAttributes) {
        try {
            memberService.update(id, new Member(null, name, phone));
            redirectAttributes.addFlashAttribute("success", "读者更新成功");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/members";
    }
}
