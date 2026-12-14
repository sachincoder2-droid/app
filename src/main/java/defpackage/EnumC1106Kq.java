package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Kq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1106Kq {
    public static final EnumC1106Kq O;
    public static final EnumC1106Kq P;
    public static final EnumC1106Kq Q;
    public static final EnumC1106Kq R;
    public static final /* synthetic */ EnumC1106Kq[] S;

    static {
        EnumC1106Kq enumC1106Kq = new EnumC1106Kq("VERIFIED", 0);
        O = enumC1106Kq;
        EnumC1106Kq enumC1106Kq2 = new EnumC1106Kq("VERIFIED_WITH_MORE", 1);
        P = enumC1106Kq2;
        EnumC1106Kq enumC1106Kq3 = new EnumC1106Kq("MISMATCH", 2);
        Q = enumC1106Kq3;
        EnumC1106Kq enumC1106Kq4 = new EnumC1106Kq("UNREADABLE", 3);
        R = enumC1106Kq4;
        S = new EnumC1106Kq[]{enumC1106Kq, enumC1106Kq2, enumC1106Kq3, enumC1106Kq4};
    }

    public static EnumC1106Kq valueOf(String str) {
        return (EnumC1106Kq) Enum.valueOf(EnumC1106Kq.class, str);
    }

    public static EnumC1106Kq[] values() {
        return (EnumC1106Kq[]) S.clone();
    }
}
