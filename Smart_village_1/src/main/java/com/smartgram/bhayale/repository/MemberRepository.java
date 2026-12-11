package com.smartgram.bhayale.repository;

import com.smartgram.bhayale.entity.Member;
import com.smartgram.bhayale.entity.RegistrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByRegistrationStatus(RegistrationStatus status);
    List<Member> findByWardNumber(Integer wardNumber);
    List<Member> findByOccupation(String occupation);
}
