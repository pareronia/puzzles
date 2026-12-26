package org.collegeboard.apcentral.ap25_frq_comp_sci_a;

public class SignedText {

    private final String firstName;
    private final String lastName;

    public SignedText(final String firstName, final String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getSignature() {
        if (this.firstName.isBlank()) {
            return this.lastName;
        } else {
            return this.firstName.substring(0, 1) + "-" + this.lastName;
        }
    }

    public String addSignature(final String string) {
        final String signature = getSignature();
        if (string.endsWith(signature)) {
            return string;
        } else if (string.startsWith(signature)) {
            return string.substring(signature.length()) + signature;
        } else {
            return string + signature;
        }
    }
}
