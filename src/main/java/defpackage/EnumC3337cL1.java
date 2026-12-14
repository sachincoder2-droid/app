package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3337cL1 {
    public static final EnumC3337cL1 O;
    public static final EnumC3337cL1 P;
    public static final EnumC3337cL1 Q;
    public static final /* synthetic */ EnumC3337cL1[] R;

    static {
        EnumC3337cL1 enumC3337cL1 = new EnumC3337cL1("DEFAULT", 0);
        O = enumC3337cL1;
        EnumC3337cL1 enumC3337cL2 = new EnumC3337cL1("VERY_LOW", 1);
        P = enumC3337cL2;
        EnumC3337cL1 enumC3337cL3 = new EnumC3337cL1("HIGHEST", 2);
        Q = enumC3337cL3;
        R = new EnumC3337cL1[]{enumC3337cL1, enumC3337cL2, enumC3337cL3};
    }

    public static EnumC3337cL1 valueOf(String str) {
        return (EnumC3337cL1) Enum.valueOf(EnumC3337cL1.class, str);
    }

    public static EnumC3337cL1[] values() {
        return (EnumC3337cL1[]) R.clone();
    }
}
