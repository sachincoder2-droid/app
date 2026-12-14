package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4305fy1 {
    public static final EnumC4305fy1 O;
    public static final EnumC4305fy1 P;
    public static final EnumC4305fy1 Q;
    public static final /* synthetic */ EnumC4305fy1[] R;

    static {
        EnumC4305fy1 enumC4305fy1 = new EnumC4305fy1("LIVE", 0);
        O = enumC4305fy1;
        EnumC4305fy1 enumC4305fy2 = new EnumC4305fy1("HISTORY", 1);
        P = enumC4305fy2;
        EnumC4305fy1 enumC4305fy3 = new EnumC4305fy1("REPLAY", 2);
        Q = enumC4305fy3;
        R = new EnumC4305fy1[]{enumC4305fy1, enumC4305fy2, enumC4305fy3};
    }

    public static EnumC4305fy1 valueOf(String str) {
        return (EnumC4305fy1) Enum.valueOf(EnumC4305fy1.class, str);
    }

    public static EnumC4305fy1[] values() {
        return (EnumC4305fy1[]) R.clone();
    }
}
