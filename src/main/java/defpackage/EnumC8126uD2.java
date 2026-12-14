package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8126uD2 {
    public static final EnumC8126uD2 O;
    public static final EnumC8126uD2 P;
    public static final EnumC8126uD2 Q;
    public static final EnumC8126uD2 R;
    public static final /* synthetic */ EnumC8126uD2[] S;

    static {
        EnumC8126uD2 enumC8126uD2 = new EnumC8126uD2("SILENT", 0);
        O = enumC8126uD2;
        EnumC8126uD2 enumC8126uD3 = new EnumC8126uD2("WARN", 1);
        P = enumC8126uD3;
        EnumC8126uD2 enumC8126uD4 = new EnumC8126uD2("SIREN", 2);
        Q = enumC8126uD4;
        EnumC8126uD2 enumC8126uD5 = new EnumC8126uD2("SIREN_AND_ALERT", 3);
        R = enumC8126uD5;
        S = new EnumC8126uD2[]{enumC8126uD2, enumC8126uD3, enumC8126uD4, enumC8126uD5};
    }

    public static EnumC8126uD2 valueOf(String str) {
        return (EnumC8126uD2) Enum.valueOf(EnumC8126uD2.class, str);
    }

    public static EnumC8126uD2[] values() {
        return (EnumC8126uD2[]) S.clone();
    }
}
