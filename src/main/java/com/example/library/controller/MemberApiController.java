package com.example.library.controller;

import com.example.library.common.Result;
import com.example.library.entity.Member;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/members")
public class MemberApiController {

    private final MemberService memberService;

    public MemberApiController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public Result<List<Member>> list() {
        return Result.ok(memberService.listAll());
    }

    @GetMapping("/{id}")
    public Result<Member> get(@PathVariable Long id) {
        return Result.ok(memberService.getById(id));
    }

    @PostMapping
    public Result<Member> create(@Valid @RequestBody Member member) {
        return Result.ok(memberService.create(member));
    }

    @PutMapping("/{id}")
    public Result<Member> update(@PathVariable Long id, @Valid @RequestBody Member member) {
        return Result.ok(memberService.update(id, member));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        memberService.delete(id);
        return Result.ok(null);
    }
}
