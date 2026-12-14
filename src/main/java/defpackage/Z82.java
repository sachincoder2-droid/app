package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Z82 {
    public static final Z82 O;
    public static final Z82 P;
    public static final Z82 Q;
    public static final /* synthetic */ Z82[] R;

    static {
        Z82 z82 = new Z82("KEY", 0);
        O = z82;
        Z82 z83 = new Z82("PERMISSIONS", 1);
        P = z83;
        Z82 z84 = new Z82("ACCESS", 2);
        Q = z84;
        R = new Z82[]{z82, z83, z84};
    }

    public static Z82 valueOf(String str) {
        return (Z82) Enum.valueOf(Z82.class, str);
    }

    public static Z82[] values() {
        return (Z82[]) R.clone();
    }
}
