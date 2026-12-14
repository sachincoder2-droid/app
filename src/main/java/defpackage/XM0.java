package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class XM0 {
    public static final XM0 O;
    public static final XM0 P;
    public static final XM0 Q;
    public static final XM0 R;
    public static final XM0 S;
    public static final XM0 T;
    public static final XM0 U;
    public static final /* synthetic */ XM0[] V;

    static {
        XM0 xm0 = new XM0("CHECKING", 0);
        O = xm0;
        XM0 xm1 = new XM0("NO_KEY", 1);
        P = xm1;
        XM0 xm2 = new XM0("LICENSED", 2);
        Q = xm2;
        XM0 xm3 = new XM0("LOCKED", 3);
        R = xm3;
        XM0 xm4 = new XM0("OFFLINE", 4);
        S = xm4;
        XM0 xm5 = new XM0("SUSPENDED", 5);
        T = xm5;
        XM0 xm6 = new XM0("UPDATE_REQUIRED", 6);
        U = xm6;
        V = new XM0[]{xm0, xm1, xm2, xm3, xm4, xm5, xm6};
    }

    public static XM0 valueOf(String str) {
        return (XM0) Enum.valueOf(XM0.class, str);
    }

    public static XM0[] values() {
        return (XM0[]) V.clone();
    }
}
