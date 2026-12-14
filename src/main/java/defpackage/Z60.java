package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Z60 {
    public static final Z60 O;
    public static final Z60 P;
    public static final Z60 Q;
    public static final /* synthetic */ Z60[] R;

    static {
        Z60 z60 = new Z60("PreEnter", 0);
        O = z60;
        Z60 z61 = new Z60("Visible", 1);
        P = z61;
        Z60 z62 = new Z60("PostExit", 2);
        Q = z62;
        R = new Z60[]{z60, z61, z62};
    }

    public static Z60 valueOf(String str) {
        return (Z60) Enum.valueOf(Z60.class, str);
    }

    public static Z60[] values() {
        return (Z60[]) R.clone();
    }
}
