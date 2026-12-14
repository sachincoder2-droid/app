package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {
    public static final A0 O;
    public static final A0 P;
    public static final A0 Q;
    public static final A0 R;
    public static final /* synthetic */ A0[] S;

    static {
        A0 a0 = new A0("ENTER_KEY", 0);
        O = a0;
        A0 a1 = new A0("BUY", 1);
        P = a1;
        A0 a2 = new A0("RETRY", 2);
        Q = a2;
        A0 a3 = new A0("SUPPORT", 3);
        R = a3;
        S = new A0[]{a0, a1, a2, a3};
    }

    public static A0 valueOf(String str) {
        return (A0) Enum.valueOf(A0.class, str);
    }

    public static A0[] values() {
        return (A0[]) S.clone();
    }
}
