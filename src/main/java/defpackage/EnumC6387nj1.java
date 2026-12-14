package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: nj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6387nj1 {
    public static final EnumC6387nj1 O;
    public static final EnumC6387nj1 P;
    public static final EnumC6387nj1 Q;
    public static final EnumC6387nj1 R;
    public static final EnumC6387nj1 S;
    public static final /* synthetic */ EnumC6387nj1[] T;

    static {
        EnumC6387nj1 enumC6387nj1 = new EnumC6387nj1("IDLE", 0);
        O = enumC6387nj1;
        EnumC6387nj1 enumC6387nj2 = new EnumC6387nj1("LISTENING", 1);
        P = enumC6387nj2;
        EnumC6387nj1 enumC6387nj3 = new EnumC6387nj1("THINKING", 2);
        Q = enumC6387nj3;
        EnumC6387nj1 enumC6387nj4 = new EnumC6387nj1("FORWARDING", 3);
        R = enumC6387nj4;
        EnumC6387nj1 enumC6387nj5 = new EnumC6387nj1("SUPPRESSED", 4);
        S = enumC6387nj5;
        T = new EnumC6387nj1[]{enumC6387nj1, enumC6387nj2, enumC6387nj3, enumC6387nj4, enumC6387nj5};
    }

    public static EnumC6387nj1 valueOf(String str) {
        return (EnumC6387nj1) Enum.valueOf(EnumC6387nj1.class, str);
    }

    public static EnumC6387nj1[] values() {
        return (EnumC6387nj1[]) T.clone();
    }
}
