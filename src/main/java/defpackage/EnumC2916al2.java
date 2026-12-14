package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: al2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2916al2 {
    public static final EnumC2916al2 O;
    public static final EnumC2916al2 P;
    public static final EnumC2916al2 Q;
    public static final /* synthetic */ EnumC2916al2[] R;

    static {
        EnumC2916al2 enumC2916al2 = new EnumC2916al2("TAKE", 0);
        O = enumC2916al2;
        EnumC2916al2 enumC2916al3 = new EnumC2916al2("PASS", 1);
        P = enumC2916al3;
        EnumC2916al2 enumC2916al4 = new EnumC2916al2("STOP", 2);
        Q = enumC2916al4;
        R = new EnumC2916al2[]{enumC2916al2, enumC2916al3, enumC2916al4};
    }

    public static EnumC2916al2 valueOf(String str) {
        return (EnumC2916al2) Enum.valueOf(EnumC2916al2.class, str);
    }

    public static EnumC2916al2[] values() {
        return (EnumC2916al2[]) R.clone();
    }
}
