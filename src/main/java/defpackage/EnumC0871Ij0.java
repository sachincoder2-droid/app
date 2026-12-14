package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ij0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0871Ij0 {
    public static final EnumC0871Ij0 O;
    public static final EnumC0871Ij0 P;
    public static final EnumC0871Ij0 Q;
    public static final EnumC0871Ij0 R;
    public static final EnumC0871Ij0 S;
    public static final /* synthetic */ EnumC0871Ij0[] T;

    static {
        EnumC0871Ij0 enumC0871Ij0 = new EnumC0871Ij0("NO_NETWORK", 0);
        O = enumC0871Ij0;
        EnumC0871Ij0 enumC0871Ij1 = new EnumC0871Ij0("NOT_VALIDATED", 1);
        P = enumC0871Ij1;
        EnumC0871Ij0 enumC0871Ij2 = new EnumC0871Ij0("ONLINE", 2);
        Q = enumC0871Ij2;
        EnumC0871Ij0 enumC0871Ij3 = new EnumC0871Ij0("ONLINE_VPN", 3);
        R = enumC0871Ij3;
        EnumC0871Ij0 enumC0871Ij4 = new EnumC0871Ij0("APP_BLOCKED", 4);
        S = enumC0871Ij4;
        T = new EnumC0871Ij0[]{enumC0871Ij0, enumC0871Ij1, enumC0871Ij2, enumC0871Ij3, enumC0871Ij4};
    }

    public static EnumC0871Ij0 valueOf(String str) {
        return (EnumC0871Ij0) Enum.valueOf(EnumC0871Ij0.class, str);
    }

    public static EnumC0871Ij0[] values() {
        return (EnumC0871Ij0[]) T.clone();
    }
}
