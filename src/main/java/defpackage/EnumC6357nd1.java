package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: nd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6357nd1 {
    public static final EnumC6357nd1 O;
    public static final EnumC6357nd1 P;
    public static final EnumC6357nd1 Q;
    public static final /* synthetic */ EnumC6357nd1[] R;

    static {
        EnumC6357nd1 enumC6357nd1 = new EnumC6357nd1("NONE", 0);
        O = enumC6357nd1;
        EnumC6357nd1 enumC6357nd2 = new EnumC6357nd1("SKIPPED", 1);
        P = enumC6357nd2;
        EnumC6357nd1 enumC6357nd3 = new EnumC6357nd1("UNSKIPPABLE", 2);
        Q = enumC6357nd3;
        R = new EnumC6357nd1[]{enumC6357nd1, enumC6357nd2, enumC6357nd3};
    }

    public static EnumC6357nd1 valueOf(String str) {
        return (EnumC6357nd1) Enum.valueOf(EnumC6357nd1.class, str);
    }

    public static EnumC6357nd1[] values() {
        return (EnumC6357nd1[]) R.clone();
    }
}
