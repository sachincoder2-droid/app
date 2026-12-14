package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class HP1 {
    public static final HP1 O;
    public static final HP1 P;
    public static final HP1 Q;
    public static final /* synthetic */ HP1[] R;

    static {
        HP1 hp1 = new HP1("COMPONENT", 0);
        O = hp1;
        HP1 hp2 = new HP1("RESOLVED", 1);
        P = hp2;
        HP1 hp3 = new HP1("CHOOSER", 2);
        Q = hp3;
        R = new HP1[]{hp1, hp2, hp3};
    }

    public static HP1 valueOf(String str) {
        return (HP1) Enum.valueOf(HP1.class, str);
    }

    public static HP1[] values() {
        return (HP1[]) R.clone();
    }
}
