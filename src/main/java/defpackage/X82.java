package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class X82 {
    public static final X82 O;
    public static final X82 P;
    public static final X82 Q;
    public static final X82 R;
    public static final X82 S;
    public static final X82 T;
    public static final X82 U;
    public static final X82 V;
    public static final X82 W;
    public static final X82 X;
    public static final /* synthetic */ X82[] Y;

    static {
        X82 x82 = new X82("MIC", 0);
        O = x82;
        X82 x83 = new X82("NOTIFICATIONS", 1);
        P = x83;
        X82 x84 = new X82("CAMERA", 2);
        Q = x84;
        X82 x85 = new X82("PHONE", 3);
        R = x85;
        X82 x86 = new X82("CONTACTS", 4);
        S = x86;
        X82 x87 = new X82("SMS", 5);
        T = x87;
        X82 x88 = new X82("LOCATION", 6);
        U = x88;
        X82 x89 = new X82("MEDIA", 7);
        V = x89;
        X82 x810 = new X82("CALLS", 8);
        W = x810;
        X82 x811 = new X82("BLUETOOTH", 9);
        X = x811;
        Y = new X82[]{x82, x83, x84, x85, x86, x87, x88, x89, x810, x811};
    }

    public static X82 valueOf(String str) {
        return (X82) Enum.valueOf(X82.class, str);
    }

    public static X82[] values() {
        return (X82[]) Y.clone();
    }
}
