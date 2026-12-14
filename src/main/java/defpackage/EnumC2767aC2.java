package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2767aC2 {
    public static final EnumC2767aC2 O;
    public static final EnumC2767aC2 P;
    public static final /* synthetic */ EnumC2767aC2[] Q;

    static {
        EnumC2767aC2 enumC2767aC2 = new EnumC2767aC2("On", 0);
        O = enumC2767aC2;
        EnumC2767aC2 enumC2767aC3 = new EnumC2767aC2("Off", 1);
        P = enumC2767aC3;
        Q = new EnumC2767aC2[]{enumC2767aC2, enumC2767aC3, new EnumC2767aC2("Indeterminate", 2)};
    }

    public static EnumC2767aC2 valueOf(String str) {
        return (EnumC2767aC2) Enum.valueOf(EnumC2767aC2.class, str);
    }

    public static EnumC2767aC2[] values() {
        return (EnumC2767aC2[]) Q.clone();
    }
}
