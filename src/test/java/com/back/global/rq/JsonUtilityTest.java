package com.back.global.rq;

import com.back.standard.util.Ut;
import com.back.global.rsData.RsData;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JsonUtilityTest {
    private tools.jackson.databind.ObjectMapper previousMapper;
    @org.junit.jupiter.api.BeforeEach void configureUnitJson(){
        previousMapper=com.back.standard.util.Ut.json.objectMapper;
        com.back.standard.util.Ut.json.objectMapper=tools.jackson.databind.json.JsonMapper.builder().build();
    }
    @org.junit.jupiter.api.AfterEach void restoreUnitJson(){com.back.standard.util.Ut.json.objectMapper=previousMapper;}
    public static class BrokenValue {public String getValue(){throw new IllegalStateException("conversion-test");}}
    @Test void errors_escape_text_and_hide_internal_status(){
        String message="한글 \"인용\"\n다음 줄";
        var body=tools.jackson.databind.json.JsonMapper.builder().build().readValue(Ut.json.toString(new RsData<Void>("401-2",message)),java.util.Map.class);
        assertEquals(message,body.get("msg"));assertEquals("401-2",body.get("resultCode"));assertFalse(body.containsKey("statusCode"));
    }
    @Test void conversion_failure_returns_explicit_fallback(){assertEquals("fallback",Ut.json.toString(new BrokenValue(),"fallback"));}
    @Test void conversion_failure_without_fallback_returns_null(){assertNull(Ut.json.toString(new BrokenValue()));}
}