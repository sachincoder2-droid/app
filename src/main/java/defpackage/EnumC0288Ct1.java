package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ct1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0288Ct1 {
    public static final EnumC0288Ct1 O;
    public static final /* synthetic */ EnumC0288Ct1[] P;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0288Ct1 EF0;

    static {
        EnumC0288Ct1 enumC0288Ct1 = new EnumC0288Ct1("ACCESSIBILITY", 0);
        EnumC0288Ct1 enumC0288Ct2 = new EnumC0288Ct1("NOTIFICATION_ACCESS", 1);
        EnumC0288Ct1 enumC0288Ct3 = new EnumC0288Ct1("SMS", 2);
        O = enumC0288Ct3;
        P = new EnumC0288Ct1[]{enumC0288Ct1, enumC0288Ct2, enumC0288Ct3};
    }

    public static EnumC0288Ct1 valueOf(String str) {
        return (EnumC0288Ct1) Enum.valueOf(EnumC0288Ct1.class, str);
    }

    public static EnumC0288Ct1[] values() {
        return (EnumC0288Ct1[]) P.clone();
    }
}
