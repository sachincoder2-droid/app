package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8612w3 {
    public static final EnumC8612w3 O;
    public static final EnumC8612w3 P;
    public static final /* synthetic */ EnumC8612w3[] Q;

    static {
        EnumC8612w3 enumC8612w3 = new EnumC8612w3("GIRLFRIEND", 0);
        O = enumC8612w3;
        EnumC8612w3 enumC8612w4 = new EnumC8612w3("R_RATED", 1);
        P = enumC8612w4;
        Q = new EnumC8612w3[]{enumC8612w3, enumC8612w4};
    }

    public static EnumC8612w3 valueOf(String str) {
        return (EnumC8612w3) Enum.valueOf(EnumC8612w3.class, str);
    }

    public static EnumC8612w3[] values() {
        return (EnumC8612w3[]) Q.clone();
    }
}
