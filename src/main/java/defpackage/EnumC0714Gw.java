package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Gw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0714Gw {
    public static final EnumC0714Gw O;
    public static final EnumC0714Gw P;
    public static final EnumC0714Gw Q;
    public static final /* synthetic */ EnumC0714Gw[] R;

    static {
        EnumC0714Gw enumC0714Gw = new EnumC0714Gw("SPEAKER", 0);
        O = enumC0714Gw;
        EnumC0714Gw enumC0714Gw2 = new EnumC0714Gw("EARPIECE", 1);
        P = enumC0714Gw2;
        EnumC0714Gw enumC0714Gw3 = new EnumC0714Gw("UNSAID", 2);
        Q = enumC0714Gw3;
        R = new EnumC0714Gw[]{enumC0714Gw, enumC0714Gw2, enumC0714Gw3};
    }

    public static EnumC0714Gw valueOf(String str) {
        return (EnumC0714Gw) Enum.valueOf(EnumC0714Gw.class, str);
    }

    public static EnumC0714Gw[] values() {
        return (EnumC0714Gw[]) R.clone();
    }
}
