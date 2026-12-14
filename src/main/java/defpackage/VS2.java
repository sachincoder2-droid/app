package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class VS2 {
    public static final VS2 O;
    public static final VS2 P;
    public static final VS2 Q;
    public static final /* synthetic */ VS2[] R;

    static {
        VS2 vs2 = new VS2("PICKER", 0);
        O = vs2;
        VS2 vs3 = new VS2("PREVIEW", 1);
        P = vs3;
        VS2 vs4 = new VS2("CHAT", 2);
        Q = vs4;
        R = new VS2[]{vs2, vs3, vs4};
    }

    public static VS2 valueOf(String str) {
        return (VS2) Enum.valueOf(VS2.class, str);
    }

    public static VS2[] values() {
        return (VS2[]) R.clone();
    }
}
