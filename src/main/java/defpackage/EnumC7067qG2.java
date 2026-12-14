package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7067qG2 {
    public static final EnumC7067qG2 O;
    public static final EnumC7067qG2 P;
    public static final EnumC7067qG2 Q;
    public static final /* synthetic */ EnumC7067qG2[] R;

    static {
        EnumC7067qG2 enumC7067qG2 = new EnumC7067qG2("SLOW", 0);
        O = enumC7067qG2;
        EnumC7067qG2 enumC7067qG3 = new EnumC7067qG2("NORMAL", 1);
        P = enumC7067qG3;
        EnumC7067qG2 enumC7067qG4 = new EnumC7067qG2("FAST", 2);
        Q = enumC7067qG4;
        R = new EnumC7067qG2[]{enumC7067qG2, enumC7067qG3, enumC7067qG4};
    }

    public static EnumC7067qG2 valueOf(String str) {
        return (EnumC7067qG2) Enum.valueOf(EnumC7067qG2.class, str);
    }

    public static EnumC7067qG2[] values() {
        return (EnumC7067qG2[]) R.clone();
    }
}
