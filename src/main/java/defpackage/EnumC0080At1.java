package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: At1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0080At1 {
    public static final EnumC0080At1 O;
    public static final /* synthetic */ EnumC0080At1[] P;

    static {
        EnumC0080At1 enumC0080At1 = new EnumC0080At1("BATTERY_MISSING", 0);
        O = enumC0080At1;
        P = new EnumC0080At1[]{enumC0080At1};
    }

    public static EnumC0080At1 valueOf(String str) {
        return (EnumC0080At1) Enum.valueOf(EnumC0080At1.class, str);
    }

    public static EnumC0080At1[] values() {
        return (EnumC0080At1[]) P.clone();
    }
}
