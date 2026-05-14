package com.example.library.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.entity.Member;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
	Optional<BorrowRecord> findFirstByBookAndReturnDateIsNull(Book book);

	long countByMemberAndReturnDateIsNull(Member member);

	long countByReturnDateIsNull();
}
