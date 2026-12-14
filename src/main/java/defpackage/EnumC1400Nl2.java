package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Nl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1400Nl2 {
    public static final EnumC1400Nl2 O;
    public static final EnumC1400Nl2 P;
    public static final EnumC1400Nl2 Q;
    public static final EnumC1400Nl2 R;
    public static final /* synthetic */ EnumC1400Nl2[] S;

    static {
        EnumC1400Nl2 enumC1400Nl2 = new EnumC1400Nl2("STARTED", 0);
        O = enumC1400Nl2;
        EnumC1400Nl2 enumC1400Nl3 = new EnumC1400Nl2("ALREADY", 1);
        P = enumC1400Nl3;
        EnumC1400Nl2 enumC1400Nl4 = new EnumC1400Nl2("UPGRADING", 2);
        Q = enumC1400Nl4;
        EnumC1400Nl2 enumC1400Nl5 = new EnumC1400Nl2("BUSY", 3);
        R = enumC1400Nl5;
        S = new EnumC1400Nl2[]{enumC1400Nl2, enumC1400Nl3, enumC1400Nl4, enumC1400Nl5};
    }

    public static EnumC1400Nl2 valueOf(String str) {
        return (EnumC1400Nl2) Enum.valueOf(EnumC1400Nl2.class, str);
    }

    public static EnumC1400Nl2[] values() {
        return (EnumC1400Nl2[]) S.clone();
    }
}
