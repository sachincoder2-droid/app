package defpackage;

/* JADX INFO: renamed from: wc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8762wc0 {
    OTP("OTP / verification code"),
    AADHAAR("Aadhaar"),
    PAN("PAN"),
    CARD("card number"),
    CVV("CVV"),
    /* JADX INFO: Fake field, exist only in values array */
    CARD_EXPIRY("card expiry"),
    /* JADX INFO: Fake field, exist only in values array */
    BANK("bank account / IFSC"),
    /* JADX INFO: Fake field, exist only in values array */
    SECRET_PIN("UPI / ATM PIN");

    public final String O;

    EnumC8762wc0(String str) {
        this.O = str;
    }
}
