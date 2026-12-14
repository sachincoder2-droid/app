package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class J7 {
    public static final J7 O;
    public static final J7 P;
    public static final J7 Q;
    public static final J7 R;
    public static final J7 S;
    public static final /* synthetic */ J7[] T;

    static {
        J7 j7 = new J7("LLM_CONFIG", 0);
        O = j7;
        J7 j8 = new J7("LLM_DOWN", 1);
        P = j8;
        J7 j9 = new J7("EARS", 2);
        Q = j9;
        J7 j10 = new J7("VOICE", 3);
        R = j10;
        J7 j11 = new J7("PLAN", 4);
        S = j11;
        T = new J7[]{j7, j8, j9, j10, j11};
    }

    public static J7 valueOf(String str) {
        return (J7) Enum.valueOf(J7.class, str);
    }

    public static J7[] values() {
        return (J7[]) T.clone();
    }
}
