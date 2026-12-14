package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: iI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4930iI {
    public static final EnumC4930iI O;
    public static final /* synthetic */ EnumC4930iI[] P;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4930iI EF0;

    static {
        EnumC4930iI enumC4930iI = new EnumC4930iI("UNKNOWN", 0);
        EnumC4930iI enumC4930iI2 = new EnumC4930iI("ANDROID_FIREBASE", 1);
        O = enumC4930iI2;
        P = new EnumC4930iI[]{enumC4930iI, enumC4930iI2};
    }

    public static EnumC4930iI valueOf(String str) {
        return (EnumC4930iI) Enum.valueOf(EnumC4930iI.class, str);
    }

    public static EnumC4930iI[] values() {
        return (EnumC4930iI[]) P.clone();
    }
}
