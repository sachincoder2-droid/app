package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Eb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0424Eb1 {
    public static final EnumC0424Eb1 O;
    public static final EnumC0424Eb1 P;
    public static final EnumC0424Eb1 Q;
    public static final /* synthetic */ EnumC0424Eb1[] R;

    static {
        EnumC0424Eb1 enumC0424Eb1 = new EnumC0424Eb1("YES", 0);
        O = enumC0424Eb1;
        EnumC0424Eb1 enumC0424Eb2 = new EnumC0424Eb1("LOCKED", 1);
        P = enumC0424Eb2;
        EnumC0424Eb1 enumC0424Eb3 = new EnumC0424Eb1("NOT_SHOWN", 2);
        Q = enumC0424Eb3;
        R = new EnumC0424Eb1[]{enumC0424Eb1, enumC0424Eb2, enumC0424Eb3};
    }

    public static EnumC0424Eb1 valueOf(String str) {
        return (EnumC0424Eb1) Enum.valueOf(EnumC0424Eb1.class, str);
    }

    public static EnumC0424Eb1[] values() {
        return (EnumC0424Eb1[]) R.clone();
    }
}
