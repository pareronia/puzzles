package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SignedTextTest {

    final SignedText st1 = new SignedText("", "Wong");
    final SignedText st2 = new SignedText("henri", "dubois");
    final SignedText st3 = new SignedText("GRACE", "LOPEZ");
    final SignedText st4 = new SignedText("", "FOX");

    @Test
    void test1() {
        assertThat(st1.getSignature()).isEqualTo("Wong");
    }

    @Test
    void test2() {
        assertThat(st2.getSignature()).isEqualTo("h-dubois");
    }

    @Test
    void test3() {
        assertThat(st3.getSignature()).isEqualTo("G-LOPEZ");
    }

    @Test
    void test4() {
        assertThat(st4.addSignature("Dear")).isEqualTo("DearFOX");
    }

    @Test
    void test5() {
        assertThat(st4.addSignature("Best wishesFOX")).isEqualTo("Best wishesFOX");
    }

    @Test
    void test6() {
        assertThat(st4.addSignature("FOXThanks")).isEqualTo("ThanksFOX");
    }

    @Test
    void test7() {
        assertThat(st3.addSignature("G-LOPEZHello")).isEqualTo("HelloG-LOPEZ");
    }
}
