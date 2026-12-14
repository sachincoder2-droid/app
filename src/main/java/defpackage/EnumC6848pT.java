package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: pT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6848pT {
    public static final EnumC6848pT O;
    public static final EnumC6848pT P;
    public static final /* synthetic */ EnumC6848pT[] Q;

    static {
        EnumC6848pT enumC6848pT = new EnumC6848pT("FULL", 0);
        O = enumC6848pT;
        EnumC6848pT enumC6848pT2 = new EnumC6848pT("STUB", 1);
        P = enumC6848pT2;
        Q = new EnumC6848pT[]{enumC6848pT, enumC6848pT2};
    }

    public static EnumC6848pT valueOf(String str) {
        return (EnumC6848pT) Enum.valueOf(EnumC6848pT.class, str);
    }

    public static EnumC6848pT[] values() {
        return (EnumC6848pT[]) Q.clone();
    }
}
