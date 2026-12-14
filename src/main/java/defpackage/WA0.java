package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class WA0 {
    public static final WA0 O;
    public static final WA0 P;
    public static final WA0 Q;
    public static final /* synthetic */ WA0[] R;

    static {
        WA0 wa0 = new WA0("Focused", 0);
        O = wa0;
        WA0 wa1 = new WA0("UnfocusedEmpty", 1);
        P = wa1;
        WA0 wa2 = new WA0("UnfocusedNotEmpty", 2);
        Q = wa2;
        R = new WA0[]{wa0, wa1, wa2};
    }

    public static WA0 valueOf(String str) {
        return (WA0) Enum.valueOf(WA0.class, str);
    }

    public static WA0[] values() {
        return (WA0[]) R.clone();
    }
}
