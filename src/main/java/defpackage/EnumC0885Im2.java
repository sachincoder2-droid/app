package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Im2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0885Im2 {
    public static final EnumC0885Im2 O;
    public static final EnumC0885Im2 P;
    public static final EnumC0885Im2 Q;
    public static final EnumC0885Im2 R;
    public static final /* synthetic */ EnumC0885Im2[] S;

    static {
        EnumC0885Im2 enumC0885Im2 = new EnumC0885Im2("NOT_INSTALLED", 0);
        O = enumC0885Im2;
        EnumC0885Im2 enumC0885Im3 = new EnumC0885Im2("INSTALLED", 1);
        P = enumC0885Im3;
        EnumC0885Im2 enumC0885Im4 = new EnumC0885Im2("UPDATE", 2);
        Q = enumC0885Im4;
        EnumC0885Im2 enumC0885Im5 = new EnumC0885Im2("BUSY", 3);
        R = enumC0885Im5;
        S = new EnumC0885Im2[]{enumC0885Im2, enumC0885Im3, enumC0885Im4, enumC0885Im5};
    }

    public static EnumC0885Im2 valueOf(String str) {
        return (EnumC0885Im2) Enum.valueOf(EnumC0885Im2.class, str);
    }

    public static EnumC0885Im2[] values() {
        return (EnumC0885Im2[]) S.clone();
    }
}
