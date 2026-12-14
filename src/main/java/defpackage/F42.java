package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class F42 {
    public static final F42 O;
    public static final F42 P;
    public static final F42 Q;
    public static final F42 R;
    public static final /* synthetic */ F42[] S;

    static {
        F42 f42 = new F42("OPEN", 0);
        O = f42;
        F42 f43 = new F42("USED", 1);
        P = f43;
        F42 f44 = new F42("AWAITING_USER", 2);
        Q = f44;
        F42 f45 = new F42("NOT_STAGED", 3);
        R = f45;
        S = new F42[]{f42, f43, f44, f45};
    }

    public static F42 valueOf(String str) {
        return (F42) Enum.valueOf(F42.class, str);
    }

    public static F42[] values() {
        return (F42[]) S.clone();
    }
}
