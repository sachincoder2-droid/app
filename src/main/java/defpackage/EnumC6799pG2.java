package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: pG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6799pG2 {
    public static final EnumC6799pG2 O;
    public static final EnumC6799pG2 P;
    public static final /* synthetic */ EnumC6799pG2[] Q;

    static {
        EnumC6799pG2 enumC6799pG2 = new EnumC6799pG2("INSTANT", 0);
        O = enumC6799pG2;
        EnumC6799pG2 enumC6799pG3 = new EnumC6799pG2("REALISTIC", 1);
        P = enumC6799pG3;
        Q = new EnumC6799pG2[]{enumC6799pG2, enumC6799pG3};
    }

    public static EnumC6799pG2 valueOf(String str) {
        return (EnumC6799pG2) Enum.valueOf(EnumC6799pG2.class, str);
    }

    public static EnumC6799pG2[] values() {
        return (EnumC6799pG2[]) Q.clone();
    }
}
