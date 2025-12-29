package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    @Autowired
    private MemberRepo memberRepo;

    public Member addMember(Member member) {
        return memberRepo.save(member);
    }

    public List<Member> getAllMembers() {
        return memberRepo.findAll();
    }

    public Member getMemberById(Long id) {
        return memberRepo.findById(id).orElse(null);
    }

    public Member updateMember(Long id, Member member) {
        member.setMemberId(id);
        return memberRepo.save(member);
    }

    public List<Member> getMembersByPhone(String phone) {
        return memberRepo.findByPhone(phone);
    }

    public List<Member> getMembersByEmail(String email) {
        return memberRepo.findByEmail(email);
    }
}
