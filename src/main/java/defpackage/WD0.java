package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class WD0 {
    public static final WD0 O;
    public static final WD0 P;
    public static final WD0 Q;
    public static final WD0 R;
    public static final WD0 S;
    public static final WD0 T;
    public static final WD0 U;
    public static final WD0 V;
    public static final WD0 W;
    public static final WD0 X;
    public static final WD0 Y;
    public static final /* synthetic */ WD0[] Z;

    static {
        WD0 wd0 = new WD0("DONE", 0);
        O = wd0;
        WD0 wd1 = new WD0("NEEDS_USER", 1);
        P = wd1;
        WD0 wd2 = new WD0("CANCELLED", 2);
        WD0 wd3 = new WD0("DAY_QUOTA", 3);
        Q = wd3;
        WD0 wd4 = new WD0("BUSY_QUOTA", 4);
        R = wd4;
        WD0 wd5 = new WD0("KEY", 5);
        S = wd5;
        WD0 wd6 = new WD0("NETWORK", 6);
        T = wd6;
        WD0 wd7 = new WD0("REFUSED_CONTENT", 7);
        U = wd7;
        WD0 wd8 = new WD0("PLAN_REFUSED", 8);
        V = wd8;
        WD0 wd9 = new WD0("GAVE_UP", 9);
        W = wd9;
        WD0 wd10 = new WD0("WORKER_DOWN", 10);
        X = wd10;
        WD0 wd11 = new WD0("CRASHED", 11);
        Y = wd11;
        Z = new WD0[]{wd0, wd1, wd2, wd3, wd4, wd5, wd6, wd7, wd8, wd9, wd10, wd11};
    }

    public static WD0 valueOf(String str) {
        return (WD0) Enum.valueOf(WD0.class, str);
    }

    public static WD0[] values() {
        return (WD0[]) Z.clone();
    }
}
