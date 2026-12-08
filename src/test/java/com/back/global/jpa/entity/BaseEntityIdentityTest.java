package com.back.global.jpa.entity;

import com.back.domain.member.member.entity.Member;
import com.back.domain.post.post.entity.Post;
import jakarta.persistence.EntityManager;
import org.hibernate.Hibernate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @ActiveProfiles("test") @Transactional
class BaseEntityIdentityTest {
    @Autowired EntityManager em;

    @Test
    void proxy_and_loaded_member_represent_the_same_identity() {
        Member loaded = em.find(Member.class,3);
        em.clear();
        Member proxy = em.getReference(Member.class,3);
        assertFalse(Hibernate.isInitialized(proxy));
        assertEquals(loaded,proxy);
        assertEquals(proxy,loaded);
        assertEquals(loaded.hashCode(),proxy.hashCode());
    }
    @Test
    void same_numeric_id_on_different_entity_types_is_not_equal() {
        assertNotEquals(em.find(Member.class,3),em.find(Post.class,3));
    }
    @Test
    void unsaved_members_are_not_the_same_identity() {
        Member first = new Member("first","1234","첫째");
        Member second = new Member("second","1234","둘째");
        assertEquals(first,first);
        assertNotEquals(first,second);
    }
}
