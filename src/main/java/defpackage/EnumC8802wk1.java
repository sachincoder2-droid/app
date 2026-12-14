package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8802wk1 {
    public static final EnumC8802wk1 O;
    public static final EnumC8802wk1 P;
    public static final /* synthetic */ EnumC8802wk1[] Q;

    static {
        EnumC8802wk1 enumC8802wk1 = new EnumC8802wk1("Default", 0);
        O = enumC8802wk1;
        EnumC8802wk1 enumC8802wk2 = new EnumC8802wk1("UserInput", 1);
        P = enumC8802wk2;
        Q = new EnumC8802wk1[]{enumC8802wk1, enumC8802wk2, new EnumC8802wk1("PreventUserInput", 2)};
    }

    public static EnumC8802wk1 valueOf(String str) {
        return (EnumC8802wk1) Enum.valueOf(EnumC8802wk1.class, str);
    }

    public static EnumC8802wk1[] values() {
        return (EnumC8802wk1[]) Q.clone();
    }
}
