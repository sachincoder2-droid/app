package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3086bP1 {
    public static final EnumC3086bP1 O;
    public static final EnumC3086bP1 P;
    public static final EnumC3086bP1 Q;
    public static final EnumC3086bP1 R;
    public static final EnumC3086bP1 S;
    public static final EnumC3086bP1 T;
    public static final EnumC3086bP1 U;
    public static final /* synthetic */ EnumC3086bP1[] V;

    static {
        EnumC3086bP1 enumC3086bP1 = new EnumC3086bP1("SAME", 0);
        O = enumC3086bP1;
        EnumC3086bP1 enumC3086bP2 = new EnumC3086bP1("OTHER_ACCOUNT", 1);
        P = enumC3086bP2;
        EnumC3086bP1 enumC3086bP3 = new EnumC3086bP1("WRONG", 2);
        Q = enumC3086bP3;
        EnumC3086bP1 enumC3086bP4 = new EnumC3086bP1("OFFLINE", 3);
        R = enumC3086bP4;
        EnumC3086bP1 enumC3086bP5 = new EnumC3086bP1("SERVER", 4);
        S = enumC3086bP5;
        EnumC3086bP1 enumC3086bP6 = new EnumC3086bP1("BUSY", 5);
        T = enumC3086bP6;
        EnumC3086bP1 enumC3086bP7 = new EnumC3086bP1("NOT_LINKED", 6);
        U = enumC3086bP7;
        V = new EnumC3086bP1[]{enumC3086bP1, enumC3086bP2, enumC3086bP3, enumC3086bP4, enumC3086bP5, enumC3086bP6, enumC3086bP7};
    }

    public static EnumC3086bP1 valueOf(String str) {
        return (EnumC3086bP1) Enum.valueOf(EnumC3086bP1.class, str);
    }

    public static EnumC3086bP1[] values() {
        return (EnumC3086bP1[]) V.clone();
    }
}
