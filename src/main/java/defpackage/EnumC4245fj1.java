package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4245fj1 {
    public static final C7592sE0 O;
    public static final EnumC4245fj1 P;
    public static final EnumC4245fj1 Q;
    public static final EnumC4245fj1 R;
    public static final EnumC4245fj1 S;
    public static final EnumC4245fj1 T;
    public static final /* synthetic */ EnumC4245fj1[] U;
    public static final /* synthetic */ C5954m70 V;

    static {
        EnumC4245fj1 enumC4245fj1 = new EnumC4245fj1("BEST", 0);
        P = enumC4245fj1;
        EnumC4245fj1 enumC4245fj2 = new EnumC4245fj1("GOOD", 1);
        Q = enumC4245fj2;
        EnumC4245fj1 enumC4245fj3 = new EnumC4245fj1("INACCURACY", 2);
        R = enumC4245fj3;
        EnumC4245fj1 enumC4245fj4 = new EnumC4245fj1("MISTAKE", 3);
        S = enumC4245fj4;
        EnumC4245fj1 enumC4245fj5 = new EnumC4245fj1("BLUNDER", 4);
        T = enumC4245fj5;
        EnumC4245fj1[] enumC4245fj1Arr = {enumC4245fj1, enumC4245fj2, enumC4245fj3, enumC4245fj4, enumC4245fj5};
        U = enumC4245fj1Arr;
        V = new C5954m70(enumC4245fj1Arr);
        O = new C7592sE0();
    }

    public static EnumC4245fj1 valueOf(String str) {
        return (EnumC4245fj1) Enum.valueOf(EnumC4245fj1.class, str);
    }

    public static EnumC4245fj1[] values() {
        return (EnumC4245fj1[]) U.clone();
    }
}
