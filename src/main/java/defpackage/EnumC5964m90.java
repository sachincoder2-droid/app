package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: m90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5964m90 {
    public static final EnumC5964m90 O;
    public static final EnumC5964m90 P;
    public static final EnumC5964m90 Q;
    public static final EnumC5964m90 R;
    public static final /* synthetic */ EnumC5964m90[] S;

    static {
        EnumC5964m90 enumC5964m90 = new EnumC5964m90("SAVED", 0);
        O = enumC5964m90;
        EnumC5964m90 enumC5964m91 = new EnumC5964m90("INCONSISTENT", 1);
        P = enumC5964m91;
        EnumC5964m90 enumC5964m92 = new EnumC5964m90("SAVE_FAILED", 2);
        Q = enumC5964m92;
        EnumC5964m90 enumC5964m93 = new EnumC5964m90("CANCELLED", 3);
        R = enumC5964m93;
        S = new EnumC5964m90[]{enumC5964m90, enumC5964m91, enumC5964m92, enumC5964m93};
    }

    public static EnumC5964m90 valueOf(String str) {
        return (EnumC5964m90) Enum.valueOf(EnumC5964m90.class, str);
    }

    public static EnumC5964m90[] values() {
        return (EnumC5964m90[]) S.clone();
    }
}
