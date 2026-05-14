package com.example.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.library.entity.Member;
import com.example.library.repository.MemberRepository;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> listAll() {
        return memberRepository.findAll();
    }

    public long countAll() {
        return memberRepository.count();
    }

    public Member getById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("读者ID不能为空");
        }
        return memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("读者不存在"));
    }

    public Member create(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("读者信息不能为空");
        }
        Member toSave = member;
        return memberRepository.save(toSave);
    }

    public Member update(Long id, Member member) {
        Member existing = getById(id);
        existing.setName(member.getName());
        existing.setPhone(member.getPhone());
        return memberRepository.save(existing);
    }

    public void delete(Long id) {
        Member existing = getById(id);
        memberRepository.delete(existing);
    }
}
