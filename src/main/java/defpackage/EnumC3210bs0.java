package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3210bs0 {
    public static final EnumC3210bs0 O;
    public static final EnumC3210bs0 P;
    public static final EnumC3210bs0 Q;
    public static final EnumC3210bs0 R;
    public static final EnumC3210bs0 S;
    public static final EnumC3210bs0 T;
    public static final EnumC3210bs0 U;
    public static final EnumC3210bs0 V;
    public static final /* synthetic */ EnumC3210bs0[] W;

    static {
        EnumC3210bs0 enumC3210bs0 = new EnumC3210bs0("REPORT", 0);
        O = enumC3210bs0;
        EnumC3210bs0 enumC3210bs1 = new EnumC3210bs0("ASK_USER", 1);
        P = enumC3210bs1;
        EnumC3210bs0 enumC3210bs2 = new EnumC3210bs0("LIMIT_LINE", 2);
        Q = enumC3210bs2;
        EnumC3210bs0 enumC3210bs3 = new EnumC3210bs0("DAY_QUOTA_LINE", 3);
        R = enumC3210bs3;
        EnumC3210bs0 enumC3210bs4 = new EnumC3210bs0("BUSY_LINE", 4);
        S = enumC3210bs4;
        EnumC3210bs0 enumC3210bs5 = new EnumC3210bs0("KEY_LINE", 5);
        T = enumC3210bs5;
        EnumC3210bs0 enumC3210bs6 = new EnumC3210bs0("NETWORK_LINE", 6);
        U = enumC3210bs6;
        EnumC3210bs0 enumC3210bs7 = new EnumC3210bs0("NOTHING", 7);
        V = enumC3210bs7;
        W = new EnumC3210bs0[]{enumC3210bs0, enumC3210bs1, enumC3210bs2, enumC3210bs3, enumC3210bs4, enumC3210bs5, enumC3210bs6, enumC3210bs7};
    }

    public static EnumC3210bs0 valueOf(String str) {
        return (EnumC3210bs0) Enum.valueOf(EnumC3210bs0.class, str);
    }

    public static EnumC3210bs0[] values() {
        return (EnumC3210bs0[]) W.clone();
    }
}
