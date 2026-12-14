package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class H01 {
    public static final H01 O;
    public static final H01 P;
    public static final H01 Q;
    public static final H01 R;
    public static final /* synthetic */ H01[] S;

    static {
        H01 h01 = new H01("ARRIVED", 0);
        O = h01;
        H01 h02 = new H01("UNVERIFIED", 1);
        P = h02;
        H01 h03 = new H01("NOT_ARRIVED", 2);
        Q = h03;
        H01 h04 = new H01("NO_BROWSER", 3);
        R = h04;
        S = new H01[]{h01, h02, h03, h04};
    }

    public static H01 valueOf(String str) {
        return (H01) Enum.valueOf(H01.class, str);
    }

    public static H01[] values() {
        return (H01[]) S.clone();
    }
}
