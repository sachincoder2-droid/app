package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MM1 {
    public static final MM1 O;
    public static final MM1 P;
    public static final MM1 Q;
    public static final MM1 R;
    public static final /* synthetic */ MM1[] S;

    static {
        MM1 mm1 = new MM1("HELD", 0);
        O = mm1;
        MM1 mm2 = new MM1("ALREADY_HELD", 1);
        P = mm2;
        MM1 mm3 = new MM1("UNSUPPORTED", 2);
        Q = mm3;
        MM1 mm4 = new MM1("FAILED", 3);
        R = mm4;
        S = new MM1[]{mm1, mm2, mm3, mm4};
    }

    public static MM1 valueOf(String str) {
        return (MM1) Enum.valueOf(MM1.class, str);
    }

    public static MM1[] values() {
        return (MM1[]) S.clone();
    }
}
