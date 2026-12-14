package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: gj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4511gj {
    public static final EnumC4511gj O;
    public static final EnumC4511gj P;
    public static final EnumC4511gj Q;
    public static final EnumC4511gj R;
    public static final EnumC4511gj S;
    public static final /* synthetic */ EnumC4511gj[] T;

    static {
        EnumC4511gj enumC4511gj = new EnumC4511gj("OWNER", 0);
        O = enumC4511gj;
        EnumC4511gj enumC4511gj2 = new EnumC4511gj("KNOWN", 1);
        P = enumC4511gj2;
        EnumC4511gj enumC4511gj3 = new EnumC4511gj("STRANGER", 2);
        Q = enumC4511gj3;
        EnumC4511gj enumC4511gj4 = new EnumC4511gj("UNKNOWN", 3);
        R = enumC4511gj4;
        EnumC4511gj enumC4511gj5 = new EnumC4511gj("NO_VOICE", 4);
        S = enumC4511gj5;
        T = new EnumC4511gj[]{enumC4511gj, enumC4511gj2, enumC4511gj3, enumC4511gj4, enumC4511gj5};
    }

    public static EnumC4511gj valueOf(String str) {
        return (EnumC4511gj) Enum.valueOf(EnumC4511gj.class, str);
    }

    public static EnumC4511gj[] values() {
        return (EnumC4511gj[]) T.clone();
    }
}
