package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8134uF2 {
    public static final EnumC8134uF2 O;
    public static final EnumC8134uF2 P;
    public static final EnumC8134uF2 Q;
    public static final /* synthetic */ EnumC8134uF2[] R;

    static {
        EnumC8134uF2 enumC8134uF2 = new EnumC8134uF2("OURS", 0);
        O = enumC8134uF2;
        EnumC8134uF2 enumC8134uF3 = new EnumC8134uF2("NOT_OURS", 1);
        P = enumC8134uF3;
        EnumC8134uF2 enumC8134uF4 = new EnumC8134uF2("UNKNOWN", 2);
        Q = enumC8134uF4;
        R = new EnumC8134uF2[]{enumC8134uF2, enumC8134uF3, enumC8134uF4};
    }

    public static EnumC8134uF2 valueOf(String str) {
        return (EnumC8134uF2) Enum.valueOf(EnumC8134uF2.class, str);
    }

    public static EnumC8134uF2[] values() {
        return (EnumC8134uF2[]) R.clone();
    }
}
