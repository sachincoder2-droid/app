package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Tv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2063Tv1 {
    public static final EnumC2063Tv1 O;
    public static final EnumC2063Tv1 P;
    public static final EnumC2063Tv1 Q;
    public static final /* synthetic */ EnumC2063Tv1[] R;

    static {
        EnumC2063Tv1 enumC2063Tv1 = new EnumC2063Tv1("SAVED", 0);
        O = enumC2063Tv1;
        EnumC2063Tv1 enumC2063Tv2 = new EnumC2063Tv1("INCONSISTENT", 1);
        P = enumC2063Tv2;
        EnumC2063Tv1 enumC2063Tv3 = new EnumC2063Tv1("SAVE_FAILED", 2);
        Q = enumC2063Tv3;
        R = new EnumC2063Tv1[]{enumC2063Tv1, enumC2063Tv2, enumC2063Tv3};
    }

    public static EnumC2063Tv1 valueOf(String str) {
        return (EnumC2063Tv1) Enum.valueOf(EnumC2063Tv1.class, str);
    }

    public static EnumC2063Tv1[] values() {
        return (EnumC2063Tv1[]) R.clone();
    }
}
