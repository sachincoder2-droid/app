package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5373jy {
    public static final EnumC5373jy O;
    public static final EnumC5373jy P;
    public static final EnumC5373jy Q;
    public static final EnumC5373jy R;
    public static final EnumC5373jy S;
    public static final EnumC5373jy T;
    public static final EnumC5373jy U;
    public static final /* synthetic */ EnumC5373jy[] V;

    static {
        EnumC5373jy enumC5373jy = new EnumC5373jy("UNKNOWN", 0);
        O = enumC5373jy;
        EnumC5373jy enumC5373jy2 = new EnumC5373jy("INACTIVE", 1);
        P = enumC5373jy2;
        EnumC5373jy enumC5373jy3 = new EnumC5373jy("SCANNING", 2);
        Q = enumC5373jy3;
        EnumC5373jy enumC5373jy4 = new EnumC5373jy("PASSIVE_FOCUSED", 3);
        R = enumC5373jy4;
        EnumC5373jy enumC5373jy5 = new EnumC5373jy("PASSIVE_NOT_FOCUSED", 4);
        S = enumC5373jy5;
        EnumC5373jy enumC5373jy6 = new EnumC5373jy("LOCKED_FOCUSED", 5);
        T = enumC5373jy6;
        EnumC5373jy enumC5373jy7 = new EnumC5373jy("LOCKED_NOT_FOCUSED", 6);
        U = enumC5373jy7;
        V = new EnumC5373jy[]{enumC5373jy, enumC5373jy2, enumC5373jy3, enumC5373jy4, enumC5373jy5, enumC5373jy6, enumC5373jy7};
    }

    public static EnumC5373jy valueOf(String str) {
        return (EnumC5373jy) Enum.valueOf(EnumC5373jy.class, str);
    }

    public static EnumC5373jy[] values() {
        return (EnumC5373jy[]) V.clone();
    }
}
