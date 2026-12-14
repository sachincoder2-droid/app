package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8603w10 {
    public static final EnumC8603w10 O;
    public static final EnumC8603w10 P;
    public static final EnumC8603w10 Q;
    public static final EnumC8603w10 R;
    public static final EnumC8603w10 S;
    public static final EnumC8603w10 T;
    public static final EnumC8603w10 U;
    public static final EnumC8603w10 V;
    public static final EnumC8603w10 W;
    public static final EnumC8603w10 X;
    public static final /* synthetic */ EnumC8603w10[] Y;

    static {
        EnumC8603w10 enumC8603w10 = new EnumC8603w10("NO_TOOL", 0);
        O = enumC8603w10;
        EnumC8603w10 enumC8603w11 = new EnumC8603w10("LOOKUP_ONLY", 1);
        P = enumC8603w11;
        EnumC8603w10 enumC8603w12 = new EnumC8603w10("FAILED", 2);
        Q = enumC8603w12;
        EnumC8603w10 enumC8603w13 = new EnumC8603w10("GATE", 3);
        R = enumC8603w13;
        EnumC8603w10 enumC8603w14 = new EnumC8603w10("UNVERIFIED", 4);
        S = enumC8603w14;
        EnumC8603w10 enumC8603w15 = new EnumC8603w10("UNVERIFIED_TAP", 5);
        T = enumC8603w15;
        EnumC8603w10 enumC8603w16 = new EnumC8603w10("OPEN_ONLY", 6);
        U = enumC8603w16;
        EnumC8603w10 enumC8603w17 = new EnumC8603w10("STAGED", 7);
        V = enumC8603w17;
        EnumC8603w10 enumC8603w18 = new EnumC8603w10("STARTED", 8);
        W = enumC8603w18;
        EnumC8603w10 enumC8603w19 = new EnumC8603w10("OTHER_FAMILY", 9);
        X = enumC8603w19;
        Y = new EnumC8603w10[]{enumC8603w10, enumC8603w11, enumC8603w12, enumC8603w13, enumC8603w14, enumC8603w15, enumC8603w16, enumC8603w17, enumC8603w18, enumC8603w19};
    }

    public static EnumC8603w10 valueOf(String str) {
        return (EnumC8603w10) Enum.valueOf(EnumC8603w10.class, str);
    }

    public static EnumC8603w10[] values() {
        return (EnumC8603w10[]) Y.clone();
    }
}
