package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: eh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3968eh2 {
    public static final EnumC3968eh2 O;
    public static final EnumC3968eh2 P;
    public static final EnumC3968eh2 Q;
    public static final EnumC3968eh2 R;
    public static final /* synthetic */ EnumC3968eh2[] S;

    static {
        EnumC3968eh2 enumC3968eh2 = new EnumC3968eh2("ALREADY_FRONT", 0);
        O = enumC3968eh2;
        EnumC3968eh2 enumC3968eh3 = new EnumC3968eh2("ARRIVED", 1);
        P = enumC3968eh3;
        EnumC3968eh2 enumC3968eh4 = new EnumC3968eh2("NOT_ARRIVED", 2);
        Q = enumC3968eh4;
        EnumC3968eh2 enumC3968eh5 = new EnumC3968eh2("NO_LAUNCH_INTENT", 3);
        R = enumC3968eh5;
        S = new EnumC3968eh2[]{enumC3968eh2, enumC3968eh3, enumC3968eh4, enumC3968eh5};
    }

    public static EnumC3968eh2 valueOf(String str) {
        return (EnumC3968eh2) Enum.valueOf(EnumC3968eh2.class, str);
    }

    public static EnumC3968eh2[] values() {
        return (EnumC3968eh2[]) S.clone();
    }
}
