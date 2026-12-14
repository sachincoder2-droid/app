package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4827hv {
    public static final EnumC4827hv O;
    public static final EnumC4827hv P;
    public static final EnumC4827hv Q;
    public static final /* synthetic */ EnumC4827hv[] R;

    static {
        EnumC4827hv enumC4827hv = new EnumC4827hv("ACCEPT", 0);
        O = enumC4827hv;
        EnumC4827hv enumC4827hv2 = new EnumC4827hv("REJECT", 1);
        P = enumC4827hv2;
        EnumC4827hv enumC4827hv3 = new EnumC4827hv("NONE", 2);
        Q = enumC4827hv3;
        R = new EnumC4827hv[]{enumC4827hv, enumC4827hv2, enumC4827hv3};
    }

    public static EnumC4827hv valueOf(String str) {
        return (EnumC4827hv) Enum.valueOf(EnumC4827hv.class, str);
    }

    public static EnumC4827hv[] values() {
        return (EnumC4827hv[]) R.clone();
    }
}
