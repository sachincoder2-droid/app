package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: b42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2997b42 {
    public static final EnumC2997b42 O;
    public static final EnumC2997b42 P;
    public static final EnumC2997b42 Q;
    public static final EnumC2997b42 R;
    public static final EnumC2997b42 S;
    public static final EnumC2997b42 T;
    public static final EnumC2997b42 U;
    public static final EnumC2997b42 V;
    public static final EnumC2997b42 W;
    public static final /* synthetic */ EnumC2997b42[] X;

    static {
        EnumC2997b42 enumC2997b42 = new EnumC2997b42("NO_FACE", 0);
        O = enumC2997b42;
        EnumC2997b42 enumC2997b43 = new EnumC2997b42("DARK", 1);
        P = enumC2997b43;
        EnumC2997b42 enumC2997b44 = new EnumC2997b42("TOO_FAR", 2);
        Q = enumC2997b44;
        EnumC2997b42 enumC2997b45 = new EnumC2997b42("TOO_CLOSE", 3);
        R = enumC2997b45;
        EnumC2997b42 enumC2997b46 = new EnumC2997b42("MOVE_UP", 4);
        S = enumC2997b46;
        EnumC2997b42 enumC2997b47 = new EnumC2997b42("MOVE_DOWN", 5);
        T = enumC2997b47;
        EnumC2997b42 enumC2997b48 = new EnumC2997b42("OFF_CENTRE", 6);
        U = enumC2997b48;
        EnumC2997b42 enumC2997b49 = new EnumC2997b42("TURNED", 7);
        V = enumC2997b49;
        EnumC2997b42 enumC2997b410 = new EnumC2997b42("TILTED", 8);
        W = enumC2997b410;
        X = new EnumC2997b42[]{enumC2997b42, enumC2997b43, enumC2997b44, enumC2997b45, enumC2997b46, enumC2997b47, enumC2997b48, enumC2997b49, enumC2997b410};
    }

    public static EnumC2997b42 valueOf(String str) {
        return (EnumC2997b42) Enum.valueOf(EnumC2997b42.class, str);
    }

    public static EnumC2997b42[] values() {
        return (EnumC2997b42[]) X.clone();
    }
}
