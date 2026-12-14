package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3231bx1 {
    public static final EnumC3231bx1 O;
    public static final EnumC3231bx1 P;
    public static final EnumC3231bx1 Q;
    public static final /* synthetic */ EnumC3231bx1[] R;

    static {
        EnumC3231bx1 enumC3231bx1 = new EnumC3231bx1("NONE", 0);
        O = enumC3231bx1;
        EnumC3231bx1 enumC3231bx2 = new EnumC3231bx1("OURS_REMOVED", 1);
        P = enumC3231bx2;
        EnumC3231bx1 enumC3231bx3 = new EnumC3231bx1("OTHER", 2);
        Q = enumC3231bx3;
        R = new EnumC3231bx1[]{enumC3231bx1, enumC3231bx2, enumC3231bx3};
    }

    public static EnumC3231bx1 valueOf(String str) {
        return (EnumC3231bx1) Enum.valueOf(EnumC3231bx1.class, str);
    }

    public static EnumC3231bx1[] values() {
        return (EnumC3231bx1[]) R.clone();
    }
}
