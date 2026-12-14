package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class S2 {
    public static final S2 O;
    public static final S2 P;
    public static final S2 Q;
    public static final /* synthetic */ S2[] R;

    static {
        S2 s2 = new S2("USER", 0);
        O = s2;
        S2 s3 = new S2("MAYA", 1);
        P = s3;
        S2 s4 = new S2("SYSTEM", 2);
        Q = s4;
        R = new S2[]{s2, s3, s4};
    }

    public static S2 valueOf(String str) {
        return (S2) Enum.valueOf(S2.class, str);
    }

    public static S2[] values() {
        return (S2[]) R.clone();
    }
}
