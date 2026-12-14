package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3195bo1 {
    public static final EnumC3195bo1 O;
    public static final EnumC3195bo1 P;
    public static final EnumC3195bo1 Q;
    public static final EnumC3195bo1 R;
    public static final /* synthetic */ EnumC3195bo1[] S;

    static {
        EnumC3195bo1 enumC3195bo1 = new EnumC3195bo1("OWNER", 0);
        O = enumC3195bo1;
        EnumC3195bo1 enumC3195bo2 = new EnumC3195bo1("MODEL", 1);
        P = enumC3195bo2;
        EnumC3195bo1 enumC3195bo3 = new EnumC3195bo1("ENGINE", 2);
        Q = enumC3195bo3;
        EnumC3195bo1 enumC3195bo4 = new EnumC3195bo1("SCREEN_LOCK", 3);
        R = enumC3195bo4;
        S = new EnumC3195bo1[]{enumC3195bo1, enumC3195bo2, enumC3195bo3, enumC3195bo4};
    }

    public static EnumC3195bo1 valueOf(String str) {
        return (EnumC3195bo1) Enum.valueOf(EnumC3195bo1.class, str);
    }

    public static EnumC3195bo1[] values() {
        return (EnumC3195bo1[]) S.clone();
    }
}
