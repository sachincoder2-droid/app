package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: mk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6124mk2 {
    public static final EnumC6124mk2 O;
    public static final EnumC6124mk2 P;
    public static final EnumC6124mk2 Q;
    public static final EnumC6124mk2 R;
    public static final EnumC6124mk2 S;
    public static final /* synthetic */ EnumC6124mk2[] T;

    static {
        EnumC6124mk2 enumC6124mk2 = new EnumC6124mk2("SAVE", 0);
        O = enumC6124mk2;
        EnumC6124mk2 enumC6124mk3 = new EnumC6124mk2("RESET", 1);
        P = enumC6124mk3;
        EnumC6124mk2 enumC6124mk4 = new EnumC6124mk2("RECOGNISE", 2);
        Q = enumC6124mk4;
        EnumC6124mk2 enumC6124mk5 = new EnumC6124mk2("NEITHER", 3);
        R = enumC6124mk5;
        EnumC6124mk2 enumC6124mk6 = new EnumC6124mk2("UNKNOWN", 4);
        S = enumC6124mk6;
        T = new EnumC6124mk2[]{enumC6124mk2, enumC6124mk3, enumC6124mk4, enumC6124mk5, enumC6124mk6};
    }

    public static EnumC6124mk2 valueOf(String str) {
        return (EnumC6124mk2) Enum.valueOf(EnumC6124mk2.class, str);
    }

    public static EnumC6124mk2[] values() {
        return (EnumC6124mk2[]) T.clone();
    }
}
