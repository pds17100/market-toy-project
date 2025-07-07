package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import toyproject.market.backend.admin.dto.AdminCreateDto;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Role;
import toyproject.market.backend.dto.member.MemberRequestDto;
import toyproject.market.backend.dto.member.MemberResponseDto;
import toyproject.market.backend.dto.member.MemberUpdateRequestDto;
import toyproject.market.backend.repository.MemberRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final RedisTemplate<String, Object> redisTemplate;


    /**
     * 회원 가입
     *
     * @return
     */
    @Transactional
    public MemberResponseDto join(MemberRequestDto memberRequestDto) {
        validateDuplicateMember(memberRequestDto);
        String encodedPassword = passwordEncoder.encode(memberRequestDto.getPassword());
        Member member = new Member(
                memberRequestDto.getName(),
                memberRequestDto.getAddress(),
                memberRequestDto.getEmail(),
                encodedPassword,
                memberRequestDto.getPhone(),
                Role.USER);
        memberRepository.save(member);
        return MemberResponseDto.from(member);
    }

    /**
     * ADMIN 회원 가입
     */
    @Transactional
    public Long admin_join(AdminCreateDto adminDto) {

        String encodedPassword = passwordEncoder.encode(adminDto.getPassword());

        Member admin = new Member(
                adminDto.getName(),
                adminDto.getAddress(),
                adminDto.getEmail(),
                encodedPassword,
                adminDto.getPhone(),
                Role.ADMIN);
        memberRepository.save(admin);
        return admin.getId();
    }



    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    /**
     *  id값으로 회원정보 조회
     */
    public MemberResponseDto findMember(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));
        return MemberResponseDto.from(member);
    }


    /**
     *  ADMIN에서 회원 목록 조회
     */
    public List<MemberResponseDto> findAllMemberDtos() {
        return memberRepository.findAll().stream()
                .map(MemberResponseDto::from)
                .collect(Collectors.toList());
    }

    /**
     * ADMIN에서 회원 삭제
     */
    @Transactional
    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }


    /**
     * 회원정보 수정
     */
    @Transactional
    public MemberResponseDto update(String email, MemberUpdateRequestDto requestDto) {

        Member member = (memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "회원정보가 존재하지 않습니다.")));


        member.updateInfo(requestDto.getAddress(), requestDto.getPhone());

        return MemberResponseDto.from(member);
    }

    /**
     *  이메일로 회원찾기
     */
    public Member findByEmail(String email) {
        return memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "회원정보가 없습니다."));
    }

    /**
     * sessionId로 이메일 찾기
     */
    public String findEmailBySessionId(String sessionId) {
        return (String) redisTemplate.opsForValue().get(sessionId);
    }


    /**
     * 이메일 중복검증
     */
    private void validateDuplicateMember(MemberRequestDto memberRequestDto) {
        if (memberRepository.findByEmail(memberRequestDto.getEmail()).isPresent()) {
            throw new IllegalStateException("이미 존재 하는 이메일 입니다.");
        }
    }

}
