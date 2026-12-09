package com.back.domain.post.post.entity;

import com.back.domain.member.member.entity.Member;
import com.back.domain.post.postComment.entity.PostComment;
import com.back.global.exception.ServiceException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContentPermissionTest {
    final Member author=new Member("author","1234","작성자");
    final Member other=new Member("other","1234","다른회원");
    final Post post=new Post(author,"원래 제목","원래 내용");
    final PostComment comment=new PostComment(author,post,"원래 댓글");
    void expectCode(String code,Runnable action){
        ServiceException error=assertThrows(ServiceException.class,action::run);
        assertEquals(code,error.getRsData().resultCode());
    }
    @Test void author_may_modify_and_delete_own_content(){
        assertDoesNotThrow(()->post.checkActorCanModify(author));
        assertDoesNotThrow(()->post.checkActorCanDelete(author));
        assertDoesNotThrow(()->comment.checkActorCanModify(author));
        assertDoesNotThrow(()->comment.checkActorCanDelete(author));
    }
    @Test void post_rejects_another_member_before_any_mutation(){
        expectCode("403-1",()->post.checkActorCanModify(other));
        expectCode("403-2",()->post.checkActorCanDelete(other));
        assertEquals("원래 제목",post.getTitle());
        assertEquals("원래 내용",post.getContent());
    }
    @Test void comment_rejects_another_member_before_any_mutation(){
        expectCode("403-1",()->comment.checkActorCanModify(other));
        expectCode("403-2",()->comment.checkActorCanDelete(other));
        assertEquals("원래 댓글",comment.getContent());
    }
}
