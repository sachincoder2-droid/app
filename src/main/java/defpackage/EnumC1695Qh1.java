package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Qh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1695Qh1 {
    public static final EnumC1695Qh1 O;
    public static final EnumC1695Qh1 P;
    public static final EnumC1695Qh1 Q;
    public static final EnumC1695Qh1 R;
    public static final /* synthetic */ EnumC1695Qh1[] S;

    static {
        EnumC1695Qh1 enumC1695Qh1 = new EnumC1695Qh1("PIN", 0);
        O = enumC1695Qh1;
        EnumC1695Qh1 enumC1695Qh2 = new EnumC1695Qh1("VOICE", 1);
        P = enumC1695Qh2;
        EnumC1695Qh1 enumC1695Qh3 = new EnumC1695Qh1("FACE", 2);
        Q = enumC1695Qh3;
        EnumC1695Qh1 enumC1695Qh4 = new EnumC1695Qh1("RECOVER", 3);
        R = enumC1695Qh4;
        S = new EnumC1695Qh1[]{enumC1695Qh1, enumC1695Qh2, enumC1695Qh3, enumC1695Qh4};
    }

    public static EnumC1695Qh1 valueOf(String str) {
        return (EnumC1695Qh1) Enum.valueOf(EnumC1695Qh1.class, str);
    }

    public static EnumC1695Qh1[] values() {
        return (EnumC1695Qh1[]) S.clone();
    }
}
