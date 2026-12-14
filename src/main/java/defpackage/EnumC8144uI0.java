package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: uI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8144uI0 {
    public static final EnumC8144uI0 O;
    public static final EnumC8144uI0 P;
    public static final /* synthetic */ EnumC8144uI0[] Q;

    static {
        EnumC8144uI0 enumC8144uI0 = new EnumC8144uI0("Ltr", 0);
        O = enumC8144uI0;
        EnumC8144uI0 enumC8144uI1 = new EnumC8144uI0("Rtl", 1);
        P = enumC8144uI1;
        Q = new EnumC8144uI0[]{enumC8144uI0, enumC8144uI1};
    }

    public static EnumC8144uI0 valueOf(String str) {
        return (EnumC8144uI0) Enum.valueOf(EnumC8144uI0.class, str);
    }

    public static EnumC8144uI0[] values() {
        return (EnumC8144uI0[]) Q.clone();
    }
}
