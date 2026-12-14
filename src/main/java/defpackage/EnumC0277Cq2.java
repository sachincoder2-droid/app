package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Cq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0277Cq2 {
    public static final EnumC0277Cq2 O;
    public static final EnumC0277Cq2 P;
    public static final EnumC0277Cq2 Q;
    public static final /* synthetic */ EnumC0277Cq2[] R;

    static {
        EnumC0277Cq2 enumC0277Cq2 = new EnumC0277Cq2("ON", 0);
        O = enumC0277Cq2;
        EnumC0277Cq2 enumC0277Cq3 = new EnumC0277Cq2("OFF", 1);
        P = enumC0277Cq3;
        EnumC0277Cq2 enumC0277Cq4 = new EnumC0277Cq2("UNKNOWN", 2);
        Q = enumC0277Cq4;
        R = new EnumC0277Cq2[]{enumC0277Cq2, enumC0277Cq3, enumC0277Cq4};
    }

    public static EnumC0277Cq2 valueOf(String str) {
        return (EnumC0277Cq2) Enum.valueOf(EnumC0277Cq2.class, str);
    }

    public static EnumC0277Cq2[] values() {
        return (EnumC0277Cq2[]) R.clone();
    }

    public final boolean a(boolean z) {
        return this == (z ? O : P);
    }
}
