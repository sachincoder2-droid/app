package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ky, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5641ky {
    public static final EnumC5641ky O;
    public static final EnumC5641ky P;
    public static final EnumC5641ky Q;
    public static final EnumC5641ky R;
    public static final EnumC5641ky S;
    public static final /* synthetic */ EnumC5641ky[] T;

    static {
        EnumC5641ky enumC5641ky = new EnumC5641ky("UNKNOWN", 0);
        O = enumC5641ky;
        EnumC5641ky enumC5641ky2 = new EnumC5641ky("INACTIVE", 1);
        P = enumC5641ky2;
        EnumC5641ky enumC5641ky3 = new EnumC5641ky("METERING", 2);
        Q = enumC5641ky3;
        EnumC5641ky enumC5641ky4 = new EnumC5641ky("CONVERGED", 3);
        R = enumC5641ky4;
        EnumC5641ky enumC5641ky5 = new EnumC5641ky("LOCKED", 4);
        S = enumC5641ky5;
        T = new EnumC5641ky[]{enumC5641ky, enumC5641ky2, enumC5641ky3, enumC5641ky4, enumC5641ky5};
    }

    public static EnumC5641ky valueOf(String str) {
        return (EnumC5641ky) Enum.valueOf(EnumC5641ky.class, str);
    }

    public static EnumC5641ky[] values() {
        return (EnumC5641ky[]) T.clone();
    }
}
