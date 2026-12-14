package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DD1 {
    public static final DD1 O;
    public static final DD1 P;
    public static final DD1 Q;
    public static final DD1 R;
    public static final DD1 S;
    public static final /* synthetic */ DD1[] T;

    static {
        DD1 dd1 = new DD1("TOO_SHORT", 0);
        O = dd1;
        DD1 dd2 = new DD1("TOO_LONG", 1);
        P = dd2;
        DD1 dd3 = new DD1("NOT_DIGITS", 2);
        Q = dd3;
        DD1 dd4 = new DD1("TOO_SIMPLE", 3);
        R = dd4;
        DD1 dd5 = new DD1("MISMATCH", 4);
        S = dd5;
        T = new DD1[]{dd1, dd2, dd3, dd4, dd5};
    }

    public static DD1 valueOf(String str) {
        return (DD1) Enum.valueOf(DD1.class, str);
    }

    public static DD1[] values() {
        return (DD1[]) T.clone();
    }
}
