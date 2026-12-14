package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class D40 {
    public static final D40 O;
    public static final D40 P;
    public static final D40 Q;
    public static final /* synthetic */ D40[] R;

    static {
        D40 d40 = new D40("OWN_KEY", 0);
        O = d40;
        D40 d41 = new D40("RELAY", 1);
        P = d41;
        D40 d42 = new D40("APP", 2);
        Q = d42;
        R = new D40[]{d40, d41, d42};
    }

    public static D40 valueOf(String str) {
        return (D40) Enum.valueOf(D40.class, str);
    }

    public static D40[] values() {
        return (D40[]) R.clone();
    }
}
