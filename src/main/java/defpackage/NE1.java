package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class NE1 {
    public static final NE1 O;
    public static final NE1 P;
    public static final NE1 Q;
    public static final /* synthetic */ NE1[] R;

    static {
        NE1 ne1 = new NE1("PENDING", 0);
        O = ne1;
        NE1 ne2 = new NE1("DOING", 1);
        P = ne2;
        NE1 ne3 = new NE1("DONE", 2);
        Q = ne3;
        R = new NE1[]{ne1, ne2, ne3, new NE1("FAILED", 3)};
    }

    public static NE1 valueOf(String str) {
        return (NE1) Enum.valueOf(NE1.class, str);
    }

    public static NE1[] values() {
        return (NE1[]) R.clone();
    }
}
