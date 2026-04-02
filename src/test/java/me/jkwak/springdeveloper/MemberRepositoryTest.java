package me.jkwak.springdeveloper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class MemberRepositoryTest {
    @Autowired
    MemberRepository memberRepository;

    @Test
    @Sql("/insert-members.sql")
    void getAllMembers() {
        // given(준비)

        // when (실행)
        List<Member> members = memberRepository.findAll(); // select * from member;

        // then (검증)
        assertThat(members.size()).isEqualTo(3);
    }

    @Test
    @Sql("/insert-members.sql")
    void getMemberById() {
        // given

        // when
        Member member = memberRepository.findById(2L).get();

        // then
        assertThat(member.getName()).isEqualTo("B");
    }

    @Test
    @Sql("/insert-members.sql")
    void getMemberByName() {
        // given

        // when
        Member member = memberRepository.findByName("C").get();

        //then
        assertThat(member.getId()).isEqualTo(3);
    }

    @DisplayName("레코드 삽입 테스트")
    @Test
    void saveMember() {
        // given
        // Member member = new Member(1L, "A");   // Id는 자동생성 되도록  구현했음
        Member m = new Member(null, "A");

        // when
        memberRepository.save(m);

        // then
        assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("A");
    }

    @Test
    void saveMembers() {
        // given
        // Id는 자동생성 되도록  구현했음
        // List<Member> members = List.of(new Member(2L, "B"),new Member(3L, "C"));
        List<Member> members = List.of(new Member(null, "B"),new Member(null, "C"));
        // when
        // memberRepository.flush(); // 불필요함
        memberRepository.saveAll(members);

        // then
        assertThat(memberRepository.findAll().size()).isEqualTo(2);
    }

    @Sql("/insert-members.sql")
    @DisplayName("레코드 삭제 테스트")
    @Test
    void deleteAll() {
        // given
        // when
        memberRepository.deleteAll();

        // then
        assertThat(memberRepository.findAll().size()).isZero();
    }

    @Sql("/insert-members.sql")
    @Test
    void update() {
        // given
        Member member = memberRepository.findById(2L).get();

        // when
        member.changeName("jKwak");

        // then
        assertThat(memberRepository.findById(2L).get().getName()).isEqualTo("jKwak");
    }
}
