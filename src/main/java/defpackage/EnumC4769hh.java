package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4769hh {
    public static final EnumC4769hh O;
    public static final EnumC4769hh P;
    public static final EnumC4769hh Q;
    public static final /* synthetic */ EnumC4769hh[] R;

    static {
        EnumC4769hh enumC4769hh = new EnumC4769hh("AS_IS", 0);
        O = enumC4769hh;
        EnumC4769hh enumC4769hh2 = new EnumC4769hh("PRIVATE", 1);
        P = enumC4769hh2;
        EnumC4769hh enumC4769hh3 = new EnumC4769hh("GENERIC", 2);
        Q = enumC4769hh3;
        R = new EnumC4769hh[]{enumC4769hh, enumC4769hh2, enumC4769hh3};
    }

    public static EnumC4769hh valueOf(String str) {
        return (EnumC4769hh) Enum.valueOf(EnumC4769hh.class, str);
    }

    public static EnumC4769hh[] values() {
        return (EnumC4769hh[]) R.clone();
    }
}
