package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: r70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7293r70 {
    public static final EnumC7293r70 O;
    public static final EnumC7293r70 P;
    public static final EnumC7293r70 Q;
    public static final EnumC7293r70 R;
    public static final /* synthetic */ EnumC7293r70[] S;

    static {
        EnumC7293r70 enumC7293r70 = new EnumC7293r70("REQUEST", 0);
        O = enumC7293r70;
        EnumC7293r70 enumC7293r71 = new EnumC7293r70("ACTION", 1);
        P = enumC7293r71;
        EnumC7293r70 enumC7293r72 = new EnumC7293r70("MISSION", 2);
        EnumC7293r70 enumC7293r73 = new EnumC7293r70("OBSERVATION", 3);
        Q = enumC7293r73;
        EnumC7293r70 enumC7293r74 = new EnumC7293r70("CORRECTION", 4);
        R = enumC7293r74;
        S = new EnumC7293r70[]{enumC7293r70, enumC7293r71, enumC7293r72, enumC7293r73, enumC7293r74, new EnumC7293r70("CONVERSATION", 5)};
    }

    public static EnumC7293r70 valueOf(String str) {
        return (EnumC7293r70) Enum.valueOf(EnumC7293r70.class, str);
    }

    public static EnumC7293r70[] values() {
        return (EnumC7293r70[]) S.clone();
    }
}
