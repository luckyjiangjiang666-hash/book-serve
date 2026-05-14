package com.example.library.controller;

import com.example.library.common.Result;
import com.example.library.entity.BorrowRecord;
import com.example.library.service.BorrowRecordService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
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
@RequestMapping("/api/borrows")
public class BorrowRecordApiController {

    private final BorrowRecordService borrowRecordService;

    public BorrowRecordApiController(BorrowRecordService borrowRecordService) {
        this.borrowRecordService = borrowRecordService;
    }

    @GetMapping
    public Result<List<BorrowRecord>> list() {
        return Result.ok(borrowRecordService.listAll());
    }

    @GetMapping("/{id}")
    public Result<BorrowRecord> get(@PathVariable Long id) {
        return Result.ok(borrowRecordService.getById(id));
    }

    @PostMapping
    public Result<BorrowRecord> borrow(@Valid @RequestBody BorrowRequest request) {
        return Result.ok(borrowRecordService.borrow(request.getBookId(), request.getMemberId()));
    }

    @PutMapping("/{id}/return")
    public Result<BorrowRecord> returnBook(@PathVariable Long id) {
        return Result.ok(borrowRecordService.returnBook(id));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        borrowRecordService.delete(id);
        return Result.ok(null);
    }

    public static class BorrowRequest {
        @NotNull
        private Long bookId;
        @NotNull
        private Long memberId;

        public Long getBookId() {
            return bookId;
        }

        public void setBookId(Long bookId) {
            this.bookId = bookId;
        }

        public Long getMemberId() {
            return memberId;
        }

        public void setMemberId(Long memberId) {
            this.memberId = memberId;
        }
    }
}
