package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class OY1 {
    public static final OY1 O;
    public static final OY1 P;
    public static final OY1 Q;
    public static final OY1 R;
    public static final /* synthetic */ OY1[] S;

    static {
        OY1 oy1 = new OY1("ASKED", 0);
        O = oy1;
        OY1 oy2 = new OY1("NOT_ASKED", 1);
        P = oy2;
        OY1 oy3 = new OY1("UNKNOWN", 2);
        Q = oy3;
        OY1 oy4 = new OY1("IN_RUN", 3);
        R = oy4;
        S = new OY1[]{oy1, oy2, oy3, oy4};
    }

    public static OY1 valueOf(String str) {
        return (OY1) Enum.valueOf(OY1.class, str);
    }

    public static OY1[] values() {
        return (OY1[]) S.clone();
    }
}
