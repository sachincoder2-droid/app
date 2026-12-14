package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ij2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0873Ij2 {
    public static final EnumC0873Ij2 O;
    public static final EnumC0873Ij2 P;
    public static final EnumC0873Ij2 Q;
    public static final /* synthetic */ EnumC0873Ij2[] R;

    static {
        EnumC0873Ij2 enumC0873Ij2 = new EnumC0873Ij2("TURNS_ON", 0);
        O = enumC0873Ij2;
        EnumC0873Ij2 enumC0873Ij3 = new EnumC0873Ij2("TURNS_OFF", 1);
        P = enumC0873Ij3;
        EnumC0873Ij2 enumC0873Ij4 = new EnumC0873Ij2("NOT_SPEAKER", 2);
        Q = enumC0873Ij4;
        R = new EnumC0873Ij2[]{enumC0873Ij2, enumC0873Ij3, enumC0873Ij4};
    }

    public static EnumC0873Ij2 valueOf(String str) {
        return (EnumC0873Ij2) Enum.valueOf(EnumC0873Ij2.class, str);
    }

    public static EnumC0873Ij2[] values() {
        return (EnumC0873Ij2[]) R.clone();
    }
}
