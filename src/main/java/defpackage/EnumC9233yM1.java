package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: yM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC9233yM1 {
    public static final EnumC9233yM1 O;
    public static final /* synthetic */ EnumC9233yM1[] P;

    static {
        EnumC9233yM1 enumC9233yM1 = new EnumC9233yM1("DEFAULT", 0);
        O = enumC9233yM1;
        P = new EnumC9233yM1[]{enumC9233yM1, new EnumC9233yM1("SIGNED", 1), new EnumC9233yM1("FIXED", 2)};
    }

    public static EnumC9233yM1 valueOf(String str) {
        return (EnumC9233yM1) Enum.valueOf(EnumC9233yM1.class, str);
    }

    public static EnumC9233yM1[] values() {
        return (EnumC9233yM1[]) P.clone();
    }
}
