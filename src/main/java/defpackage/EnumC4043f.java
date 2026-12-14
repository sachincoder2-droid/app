package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4043f {
    public static final EnumC4043f O;
    public static final EnumC4043f P;
    public static final EnumC4043f Q;
    public static final EnumC4043f R;
    public static final EnumC4043f S;
    public static final EnumC4043f T;
    public static final /* synthetic */ EnumC4043f[] U;

    static {
        EnumC4043f enumC4043f = new EnumC4043f("USER_STOP", 0);
        O = enumC4043f;
        EnumC4043f enumC4043f2 = new EnumC4043f("USER_CLOSED", 1);
        P = enumC4043f2;
        EnumC4043f enumC4043f3 = new EnumC4043f("CRASH", 2);
        Q = enumC4043f3;
        EnumC4043f enumC4043f4 = new EnumC4043f("PHONE_KILLED", 3);
        R = enumC4043f4;
        EnumC4043f enumC4043f5 = new EnumC4043f("UPDATED", 4);
        S = enumC4043f5;
        EnumC4043f enumC4043f6 = new EnumC4043f("UNKNOWN", 5);
        T = enumC4043f6;
        U = new EnumC4043f[]{enumC4043f, enumC4043f2, enumC4043f3, enumC4043f4, enumC4043f5, enumC4043f6};
    }

    public static EnumC4043f valueOf(String str) {
        return (EnumC4043f) Enum.valueOf(EnumC4043f.class, str);
    }

    public static EnumC4043f[] values() {
        return (EnumC4043f[]) U.clone();
    }
}
