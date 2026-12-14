package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class C70 {
    public static final C70 O;
    public static final C70 P;
    public static final C70 Q;
    public static final C70 R;
    public static final /* synthetic */ C70[] S;
    public static final /* synthetic */ C5954m70 T;

    static {
        C70 c70 = new C70("POWER", 0);
        O = c70;
        C70 c71 = new C70("AUDIO", 1);
        P = c71;
        C70 c72 = new C70("NETWORK", 2);
        Q = c72;
        C70 c73 = new C70("SYSTEM", 3);
        R = c73;
        C70[] c70Arr = {c70, c71, c72, c73};
        S = c70Arr;
        T = new C5954m70(c70Arr);
    }

    public static C70 valueOf(String str) {
        return (C70) Enum.valueOf(C70.class, str);
    }

    public static C70[] values() {
        return (C70[]) S.clone();
    }
}
