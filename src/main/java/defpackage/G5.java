package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class G5 {
    public static final G5 O;
    public static final G5 P;
    public static final G5 Q;
    public static final /* synthetic */ G5[] R;

    static {
        G5 g5 = new G5("VISION", 0);
        O = g5;
        G5 g6 = new G5("RESET", 1);
        P = g6;
        G5 g7 = new G5("REPLAN", 2);
        Q = g7;
        R = new G5[]{g5, g6, g7};
    }

    public static G5 valueOf(String str) {
        return (G5) Enum.valueOf(G5.class, str);
    }

    public static G5[] values() {
        return (G5[]) R.clone();
    }
}
