package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Rh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1798Rh0 {
    public static final EnumC1798Rh0 O;
    public static final EnumC1798Rh0 P;
    public static final EnumC1798Rh0 Q;
    public static final EnumC1798Rh0 R;
    public static final EnumC1798Rh0 S;
    public static final EnumC1798Rh0 T;
    public static final EnumC1798Rh0 U;
    public static final EnumC1798Rh0 V;
    public static final /* synthetic */ EnumC1798Rh0[] W;

    static {
        EnumC1798Rh0 enumC1798Rh0 = new EnumC1798Rh0("NONE", 0);
        O = enumC1798Rh0;
        EnumC1798Rh0 enumC1798Rh1 = new EnumC1798Rh0("QUOTA", 1);
        P = enumC1798Rh1;
        EnumC1798Rh0 enumC1798Rh2 = new EnumC1798Rh0("TRIAL_OFF", 2);
        Q = enumC1798Rh2;
        EnumC1798Rh0 enumC1798Rh3 = new EnumC1798Rh0("BANNED", 3);
        R = enumC1798Rh3;
        EnumC1798Rh0 enumC1798Rh4 = new EnumC1798Rh0("BUSY", 4);
        S = enumC1798Rh4;
        EnumC1798Rh0 enumC1798Rh5 = new EnumC1798Rh0("SERVER", 5);
        T = enumC1798Rh5;
        EnumC1798Rh0 enumC1798Rh6 = new EnumC1798Rh0("UNTRUSTED", 6);
        U = enumC1798Rh6;
        EnumC1798Rh0 enumC1798Rh7 = new EnumC1798Rh0("OFFLINE", 7);
        V = enumC1798Rh7;
        W = new EnumC1798Rh0[]{enumC1798Rh0, enumC1798Rh1, enumC1798Rh2, enumC1798Rh3, enumC1798Rh4, enumC1798Rh5, enumC1798Rh6, enumC1798Rh7};
    }

    public static EnumC1798Rh0 valueOf(String str) {
        return (EnumC1798Rh0) Enum.valueOf(EnumC1798Rh0.class, str);
    }

    public static EnumC1798Rh0[] values() {
        return (EnumC1798Rh0[]) W.clone();
    }
}
