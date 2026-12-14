package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Gf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0647Gf0 {
    public static final EnumC0647Gf0 O;
    public static final EnumC0647Gf0 P;
    public static final EnumC0647Gf0 Q;
    public static final /* synthetic */ EnumC0647Gf0[] R;

    static {
        EnumC0647Gf0 enumC0647Gf0 = new EnumC0647Gf0("Active", 0);
        O = enumC0647Gf0;
        EnumC0647Gf0 enumC0647Gf1 = new EnumC0647Gf0("ActiveParent", 1);
        P = enumC0647Gf1;
        EnumC0647Gf0 enumC0647Gf2 = new EnumC0647Gf0("Captured", 2);
        EnumC0647Gf0 enumC0647Gf3 = new EnumC0647Gf0("Inactive", 3);
        Q = enumC0647Gf3;
        R = new EnumC0647Gf0[]{enumC0647Gf0, enumC0647Gf1, enumC0647Gf2, enumC0647Gf3};
    }

    public static EnumC0647Gf0 valueOf(String str) {
        return (EnumC0647Gf0) Enum.valueOf(EnumC0647Gf0.class, str);
    }

    public static EnumC0647Gf0[] values() {
        return (EnumC0647Gf0[]) R.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
        }
        return false;
    }
}
