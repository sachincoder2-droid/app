package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class US2 {
    public static final US2 O;
    public static final US2 P;
    public static final US2 Q;
    public static final /* synthetic */ US2[] R;

    static {
        US2 us2 = new US2("NOTHING", 0);
        O = us2;
        US2 us3 = new US2("SELECTED", 1);
        P = us3;
        US2 us4 = new US2("MOVED_ON", 2);
        Q = us4;
        R = new US2[]{us2, us3, us4};
    }

    public static US2 valueOf(String str) {
        return (US2) Enum.valueOf(US2.class, str);
    }

    public static US2[] values() {
        return (US2[]) R.clone();
    }
}
