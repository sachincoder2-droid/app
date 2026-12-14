package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: np0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6410np0 {
    public static final EnumC6410np0 O;
    public static final EnumC6410np0 P;
    public static final EnumC6410np0 Q;
    public static final /* synthetic */ EnumC6410np0[] R;

    static {
        EnumC6410np0 enumC6410np0 = new EnumC6410np0("None", 0);
        O = enumC6410np0;
        EnumC6410np0 enumC6410np1 = new EnumC6410np0("Selection", 1);
        P = enumC6410np1;
        EnumC6410np0 enumC6410np2 = new EnumC6410np0("Cursor", 2);
        Q = enumC6410np2;
        R = new EnumC6410np0[]{enumC6410np0, enumC6410np1, enumC6410np2};
    }

    public static EnumC6410np0 valueOf(String str) {
        return (EnumC6410np0) Enum.valueOf(EnumC6410np0.class, str);
    }

    public static EnumC6410np0[] values() {
        return (EnumC6410np0[]) R.clone();
    }
}
