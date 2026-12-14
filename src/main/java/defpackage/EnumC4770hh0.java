package defpackage;

/* JADX INFO: renamed from: hh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4770hh0 {
    OTP("OTP / verification code"),
    AADHAAR("Aadhaar"),
    PAN("PAN"),
    CARD("card number"),
    CVV("CVV"),
    CARD_EXPIRY("card expiry"),
    BANK("bank account / IFSC"),
    SECRET_PIN("UPI / ATM PIN");

    public final String O;

    EnumC4770hh0(String str) {
        this.O = str;
    }
}
