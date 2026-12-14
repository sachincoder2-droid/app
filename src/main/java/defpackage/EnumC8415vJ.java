package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8415vJ {
    public static final EnumC8415vJ O;
    public static final EnumC8415vJ P;
    public static final EnumC8415vJ Q;
    public static final EnumC8415vJ R;
    public static final EnumC8415vJ S;
    public static final EnumC8415vJ T;
    public static final EnumC8415vJ U;
    public static final EnumC8415vJ V;
    public static final /* synthetic */ EnumC8415vJ[] W;

    static {
        EnumC8415vJ enumC8415vJ = new EnumC8415vJ("THOUGHT", 0);
        O = enumC8415vJ;
        EnumC8415vJ enumC8415vJ2 = new EnumC8415vJ("TEXT", 1);
        P = enumC8415vJ2;
        EnumC8415vJ enumC8415vJ3 = new EnumC8415vJ("CODE", 2);
        Q = enumC8415vJ3;
        EnumC8415vJ enumC8415vJ4 = new EnumC8415vJ("TOOL", 3);
        R = enumC8415vJ4;
        EnumC8415vJ enumC8415vJ5 = new EnumC8415vJ("OK", 4);
        S = enumC8415vJ5;
        EnumC8415vJ enumC8415vJ6 = new EnumC8415vJ("ERR", 5);
        T = enumC8415vJ6;
        EnumC8415vJ enumC8415vJ7 = new EnumC8415vJ("STATUS", 6);
        U = enumC8415vJ7;
        EnumC8415vJ enumC8415vJ8 = new EnumC8415vJ("WAIT", 7);
        V = enumC8415vJ8;
        W = new EnumC8415vJ[]{enumC8415vJ, enumC8415vJ2, enumC8415vJ3, enumC8415vJ4, enumC8415vJ5, enumC8415vJ6, enumC8415vJ7, enumC8415vJ8};
    }

    public static EnumC8415vJ valueOf(String str) {
        return (EnumC8415vJ) Enum.valueOf(EnumC8415vJ.class, str);
    }

    public static EnumC8415vJ[] values() {
        return (EnumC8415vJ[]) W.clone();
    }
}
