package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EG0 {
    public static final EG0 O;
    public static final EG0 P;
    public static final EG0 Q;
    public static final EG0 R;
    public static final EG0 S;
    public static final EG0 T;
    public static final EG0 U;
    public static final /* synthetic */ EG0[] V;

    static {
        EG0 eg0 = new EG0("UNLOCKED", 0);
        O = eg0;
        EG0 eg1 = new EG0("NOT_ARMED", 1);
        P = eg1;
        EG0 eg2 = new EG0("COOLING_DOWN", 2);
        Q = eg2;
        EG0 eg3 = new EG0("NO_SERVICE", 3);
        R = eg3;
        EG0 eg4 = new EG0("NO_GRID", 4);
        S = eg4;
        EG0 eg5 = new EG0("DISPATCH_FAILED", 5);
        T = eg5;
        EG0 eg6 = new EG0("WRONG", 6);
        U = eg6;
        V = new EG0[]{eg0, eg1, eg2, eg3, eg4, eg5, eg6};
    }

    public static EG0 valueOf(String str) {
        return (EG0) Enum.valueOf(EG0.class, str);
    }

    public static EG0[] values() {
        return (EG0[]) V.clone();
    }
}
