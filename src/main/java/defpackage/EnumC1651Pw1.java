package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Pw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1651Pw1 {
    public static final EnumC1651Pw1 O;
    public static final EnumC1651Pw1 P;
    public static final EnumC1651Pw1 Q;
    public static final EnumC1651Pw1 R;
    public static final EnumC1651Pw1 S;
    public static final EnumC1651Pw1 T;
    public static final /* synthetic */ EnumC1651Pw1[] U;

    static {
        EnumC1651Pw1 enumC1651Pw1 = new EnumC1651Pw1("LOOKING", 0);
        O = enumC1651Pw1;
        EnumC1651Pw1 enumC1651Pw2 = new EnumC1651Pw1("CONFIRMING", 1);
        P = enumC1651Pw2;
        EnumC1651Pw1 enumC1651Pw3 = new EnumC1651Pw1("TURN", 2);
        Q = enumC1651Pw3;
        EnumC1651Pw1 enumC1651Pw4 = new EnumC1651Pw1("PASSED", 3);
        R = enumC1651Pw4;
        EnumC1651Pw1 enumC1651Pw5 = new EnumC1651Pw1("STRANGER", 4);
        S = enumC1651Pw5;
        EnumC1651Pw1 enumC1651Pw6 = new EnumC1651Pw1("TIMED_OUT", 5);
        T = enumC1651Pw6;
        U = new EnumC1651Pw1[]{enumC1651Pw1, enumC1651Pw2, enumC1651Pw3, enumC1651Pw4, enumC1651Pw5, enumC1651Pw6};
    }

    public static EnumC1651Pw1 valueOf(String str) {
        return (EnumC1651Pw1) Enum.valueOf(EnumC1651Pw1.class, str);
    }

    public static EnumC1651Pw1[] values() {
        return (EnumC1651Pw1[]) U.clone();
    }

    public final boolean a() {
        return this == R || this == S || this == T;
    }
}
