package com.smartgram.bhayale.controller;

import com.smartgram.bhayale.entity.Member;
import com.smartgram.bhayale.entity.RegistrationStatus;
import com.smartgram.bhayale.repository.MemberRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MemberController {

    private final MemberRepository memberRepository;

    public MemberController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @GetMapping("/members")
    @PreAuthorize("hasRole('SARPANCH') or hasRole('MEMBER')")
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @GetMapping("/members/{id}")
    @PreAuthorize("hasRole('SARPANCH') or hasRole('MEMBER')")
        public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
            return memberRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/members/{id}/approve")
    @PreAuthorize("hasRole('SARPANCH')")
    public ResponseEntity<?> approveMember(@PathVariable Long id) {
        Member member = memberRepository.findById(id).orElse(null);
        if (member == null) {
            return ResponseEntity.notFound().build();
        }
        member.setRegistrationStatus(RegistrationStatus.APPROVED);
        memberRepository.save(member);
        return ResponseEntity.ok(Map.of("message", "Member approved successfully"));
    }

    @PutMapping("/members/{id}/reject")
    @PreAuthorize("hasRole('SARPANCH')")
    public ResponseEntity<?> rejectMember(@PathVariable Long id) {
        Member member = memberRepository.findById(id).orElse(null);
        if (member == null) {
            return ResponseEntity.notFound().build();
        }
        member.setRegistrationStatus(RegistrationStatus.REJECTED);
        memberRepository.save(member);
        return ResponseEntity.ok(Map.of("message", "Member rejected"));
    }

    @GetMapping("/members/pending")
    @PreAuthorize("hasRole('SARPANCH')")
    public List<Member> getPendingMembers() {
        return memberRepository.findByRegistrationStatus(RegistrationStatus.PENDING);
    }
}
