package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ow, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6705ow {
    public static final EnumC6705ow O;
    public static final EnumC6705ow P;
    public static final EnumC6705ow Q;
    public static final /* synthetic */ EnumC6705ow[] R;

    static {
        EnumC6705ow enumC6705ow = new EnumC6705ow("YES", 0);
        O = enumC6705ow;
        EnumC6705ow enumC6705ow2 = new EnumC6705ow("NO", 1);
        P = enumC6705ow2;
        EnumC6705ow enumC6705ow3 = new EnumC6705ow("UNKNOWN", 2);
        Q = enumC6705ow3;
        R = new EnumC6705ow[]{enumC6705ow, enumC6705ow2, enumC6705ow3};
    }

    public static EnumC6705ow valueOf(String str) {
        return (EnumC6705ow) Enum.valueOf(EnumC6705ow.class, str);
    }

    public static EnumC6705ow[] values() {
        return (EnumC6705ow[]) R.clone();
    }
}
