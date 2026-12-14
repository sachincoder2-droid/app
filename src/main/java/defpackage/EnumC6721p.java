package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6721p {
    public static final EnumC6721p O;
    public static final EnumC6721p P;
    public static final EnumC6721p Q;
    public static final EnumC6721p R;
    public static final /* synthetic */ EnumC6721p[] S;

    static {
        EnumC6721p enumC6721p = new EnumC6721p("READY", 0);
        O = enumC6721p;
        EnumC6721p enumC6721p2 = new EnumC6721p("REBINDING", 1);
        P = enumC6721p2;
        EnumC6721p enumC6721p3 = new EnumC6721p("STOPPED", 2);
        Q = enumC6721p3;
        EnumC6721p enumC6721p4 = new EnumC6721p("OFF", 3);
        R = enumC6721p4;
        S = new EnumC6721p[]{enumC6721p, enumC6721p2, enumC6721p3, enumC6721p4};
    }

    public static EnumC6721p valueOf(String str) {
        return (EnumC6721p) Enum.valueOf(EnumC6721p.class, str);
    }

    public static EnumC6721p[] values() {
        return (EnumC6721p[]) S.clone();
    }
}
