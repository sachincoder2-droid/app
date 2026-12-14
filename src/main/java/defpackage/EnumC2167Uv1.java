package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Uv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2167Uv1 {
    public static final EnumC2167Uv1 O;
    public static final EnumC2167Uv1 P;
    public static final EnumC2167Uv1 Q;
    public static final EnumC2167Uv1 R;
    public static final EnumC2167Uv1 S;
    public static final EnumC2167Uv1 T;
    public static final EnumC2167Uv1 U;
    public static final /* synthetic */ EnumC2167Uv1[] V;

    static {
        EnumC2167Uv1 enumC2167Uv1 = new EnumC2167Uv1("ACCEPTED", 0);
        O = enumC2167Uv1;
        EnumC2167Uv1 enumC2167Uv2 = new EnumC2167Uv1("CONFIRMED", 1);
        P = enumC2167Uv2;
        EnumC2167Uv1 enumC2167Uv3 = new EnumC2167Uv1("CORRECTED", 2);
        Q = enumC2167Uv3;
        EnumC2167Uv1 enumC2167Uv4 = new EnumC2167Uv1("REJECTED", 3);
        R = enumC2167Uv4;
        EnumC2167Uv1 enumC2167Uv5 = new EnumC2167Uv1("UNDONE", 4);
        S = enumC2167Uv5;
        EnumC2167Uv1 enumC2167Uv6 = new EnumC2167Uv1("IGNORED", 5);
        T = enumC2167Uv6;
        EnumC2167Uv1 enumC2167Uv7 = new EnumC2167Uv1("FAILED", 6);
        U = enumC2167Uv7;
        V = new EnumC2167Uv1[]{enumC2167Uv1, enumC2167Uv2, enumC2167Uv3, enumC2167Uv4, enumC2167Uv5, enumC2167Uv6, enumC2167Uv7};
    }

    public static EnumC2167Uv1 valueOf(String str) {
        return (EnumC2167Uv1) Enum.valueOf(EnumC2167Uv1.class, str);
    }

    public static EnumC2167Uv1[] values() {
        return (EnumC2167Uv1[]) V.clone();
    }
}
