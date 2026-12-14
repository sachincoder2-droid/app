package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0658Gi {
    public static final EnumC0658Gi O;
    public static final EnumC0658Gi P;
    public static final EnumC0658Gi Q;
    public static final /* synthetic */ EnumC0658Gi[] R;

    static {
        EnumC0658Gi enumC0658Gi = new EnumC0658Gi("LADDER", 0);
        O = enumC0658Gi;
        EnumC0658Gi enumC0658Gi2 = new EnumC0658Gi("HUNTER", 1);
        P = enumC0658Gi2;
        EnumC0658Gi enumC0658Gi3 = new EnumC0658Gi("SYSTEM", 2);
        Q = enumC0658Gi3;
        R = new EnumC0658Gi[]{enumC0658Gi, enumC0658Gi2, enumC0658Gi3};
    }

    public static EnumC0658Gi valueOf(String str) {
        return (EnumC0658Gi) Enum.valueOf(EnumC0658Gi.class, str);
    }

    public static EnumC0658Gi[] values() {
        return (EnumC0658Gi[]) R.clone();
    }
}
