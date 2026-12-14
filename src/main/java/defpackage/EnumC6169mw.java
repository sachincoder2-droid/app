package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6169mw {
    public static final EnumC6169mw O;
    public static final EnumC6169mw P;
    public static final EnumC6169mw Q;
    public static final EnumC6169mw R;
    public static final /* synthetic */ EnumC6169mw[] S;

    static {
        EnumC6169mw enumC6169mw = new EnumC6169mw("ALL", 0);
        O = enumC6169mw;
        EnumC6169mw enumC6169mw2 = new EnumC6169mw("MISSED", 1);
        P = enumC6169mw2;
        EnumC6169mw enumC6169mw3 = new EnumC6169mw("INCOMING", 2);
        Q = enumC6169mw3;
        EnumC6169mw enumC6169mw4 = new EnumC6169mw("OUTGOING", 3);
        R = enumC6169mw4;
        S = new EnumC6169mw[]{enumC6169mw, enumC6169mw2, enumC6169mw3, enumC6169mw4};
    }

    public static EnumC6169mw valueOf(String str) {
        return (EnumC6169mw) Enum.valueOf(EnumC6169mw.class, str);
    }

    public static EnumC6169mw[] values() {
        return (EnumC6169mw[]) S.clone();
    }
}
