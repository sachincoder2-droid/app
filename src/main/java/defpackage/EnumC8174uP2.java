package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8174uP2 {
    public static final EnumC8174uP2 O;
    public static final EnumC8174uP2 P;
    public static final EnumC8174uP2 Q;
    public static final EnumC8174uP2 R;
    public static final /* synthetic */ EnumC8174uP2[] S;

    static {
        EnumC8174uP2 enumC8174uP2 = new EnumC8174uP2("SENT", 0);
        O = enumC8174uP2;
        EnumC8174uP2 enumC8174uP3 = new EnumC8174uP2("PENDING", 1);
        P = enumC8174uP3;
        EnumC8174uP2 enumC8174uP4 = new EnumC8174uP2("UNKNOWN", 2);
        Q = enumC8174uP4;
        EnumC8174uP2 enumC8174uP5 = new EnumC8174uP2("AWAY", 3);
        R = enumC8174uP5;
        S = new EnumC8174uP2[]{enumC8174uP2, enumC8174uP3, enumC8174uP4, enumC8174uP5};
    }

    public static EnumC8174uP2 valueOf(String str) {
        return (EnumC8174uP2) Enum.valueOf(EnumC8174uP2.class, str);
    }

    public static EnumC8174uP2[] values() {
        return (EnumC8174uP2[]) S.clone();
    }
}
