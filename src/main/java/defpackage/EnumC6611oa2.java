package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: oa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6611oa2 {
    public static final EnumC6611oa2 O;
    public static final EnumC6611oa2 P;
    public static final EnumC6611oa2 Q;
    public static final /* synthetic */ EnumC6611oa2[] R;

    static {
        EnumC6611oa2 enumC6611oa2 = new EnumC6611oa2("Hidden", 0);
        O = enumC6611oa2;
        EnumC6611oa2 enumC6611oa3 = new EnumC6611oa2("Expanded", 1);
        P = enumC6611oa3;
        EnumC6611oa2 enumC6611oa4 = new EnumC6611oa2("PartiallyExpanded", 2);
        Q = enumC6611oa4;
        R = new EnumC6611oa2[]{enumC6611oa2, enumC6611oa3, enumC6611oa4};
    }

    public static EnumC6611oa2 valueOf(String str) {
        return (EnumC6611oa2) Enum.valueOf(EnumC6611oa2.class, str);
    }

    public static EnumC6611oa2[] values() {
        return (EnumC6611oa2[]) R.clone();
    }
}
