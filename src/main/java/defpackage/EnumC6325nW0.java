package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: nW0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6325nW0 {
    public static final EnumC6325nW0 O;
    public static final EnumC6325nW0 P;
    public static final EnumC6325nW0 Q;
    public static final /* synthetic */ EnumC6325nW0[] R;

    static {
        EnumC6325nW0 enumC6325nW0 = new EnumC6325nW0("WAITING", 0);
        O = enumC6325nW0;
        EnumC6325nW0 enumC6325nW1 = new EnumC6325nW0("CLAIMED_INLINE", 1);
        P = enumC6325nW1;
        EnumC6325nW0 enumC6325nW2 = new EnumC6325nW0("DETACHED", 2);
        Q = enumC6325nW2;
        R = new EnumC6325nW0[]{enumC6325nW0, enumC6325nW1, enumC6325nW2};
    }

    public static EnumC6325nW0 valueOf(String str) {
        return (EnumC6325nW0) Enum.valueOf(EnumC6325nW0.class, str);
    }

    public static EnumC6325nW0[] values() {
        return (EnumC6325nW0[]) R.clone();
    }
}
