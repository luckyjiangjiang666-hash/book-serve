package com.example.library.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.entity.Member;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRecordRepository;
import com.example.library.repository.MemberRepository;

@Service
public class BorrowRecordService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public BorrowRecordService(BorrowRecordRepository borrowRecordRepository,
            BookRepository bookRepository,
            MemberRepository memberRepository) {
        this.borrowRecordRepository = borrowRecordRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    public List<BorrowRecord> listAll() {
        return borrowRecordRepository.findAll();
    }

    public long countActiveBorrows() {
        return borrowRecordRepository.countByReturnDateIsNull();
    }

    public BorrowRecord getById(Long id) {
        Objects.requireNonNull(id, "借还记录ID不能为空");
        return borrowRecordRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("借还记录不存在"));
    }

    @Transactional
    public BorrowRecord borrow(Long bookId, Long memberId) {
        Objects.requireNonNull(bookId, "图书ID不能为空");
        Objects.requireNonNull(memberId, "读者ID不能为空");
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("图书不存在"));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("读者不存在"));

        // 关键业务逻辑：同一本书不能重复借出
        if (Objects.equals(book.getStatus(), 1)) {
            throw new IllegalStateException("该图书已借出");
        }

        // 关键业务逻辑：读者同时借阅不得超过 5 本
        long activeCount = borrowRecordRepository.countByMemberAndReturnDateIsNull(member);
        if (activeCount >= 5) {
            throw new IllegalStateException("读者借阅已达上限");
        }

        book.setStatus(1);
        bookRepository.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setBook(book);
        record.setMember(member);
        record.setBorrowDate(LocalDateTime.now());
        record.setReturnDate(null);

        return borrowRecordRepository.save(record);
    }

    @Transactional
    public BorrowRecord returnBook(Long recordId) {
        BorrowRecord record = getById(recordId);
        if (record.getReturnDate() != null) {
            return record;
        }

        Book book = record.getBook();
        book.setStatus(0);
        bookRepository.save(book);

        record.setReturnDate(LocalDateTime.now());
        return borrowRecordRepository.save(record);
    }

    @Transactional
    public BorrowRecord returnByBookId(Long bookId) {
        Objects.requireNonNull(bookId, "图书ID不能为空");
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("图书不存在"));
        BorrowRecord record = borrowRecordRepository.findFirstByBookAndReturnDateIsNull(book)
                .orElseThrow(() -> new IllegalStateException("该图书当前没有可归还的借阅记录"));
        return returnBook(record.getId());
    }

    public void delete(Long id) {
        BorrowRecord record = getById(id);
        borrowRecordRepository.delete(record);
    }
}
