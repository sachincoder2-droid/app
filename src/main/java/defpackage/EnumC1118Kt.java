package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Kt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1118Kt {
    public static final EnumC1118Kt O;
    public static final EnumC1118Kt P;
    public static final /* synthetic */ EnumC1118Kt[] Q;

    static {
        EnumC1118Kt enumC1118Kt = new EnumC1118Kt("ACTIVE", 0);
        O = enumC1118Kt;
        EnumC1118Kt enumC1118Kt2 = new EnumC1118Kt("INACTIVE", 1);
        P = enumC1118Kt2;
        Q = new EnumC1118Kt[]{enumC1118Kt, enumC1118Kt2};
    }

    public static EnumC1118Kt valueOf(String str) {
        return (EnumC1118Kt) Enum.valueOf(EnumC1118Kt.class, str);
    }

    public static EnumC1118Kt[] values() {
        return (EnumC1118Kt[]) Q.clone();
    }
}
