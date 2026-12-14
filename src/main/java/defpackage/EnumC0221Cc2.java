package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Cc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0221Cc2 {
    public static final EnumC0221Cc2 O;
    public static final EnumC0221Cc2 P;
    public static final /* synthetic */ EnumC0221Cc2[] Q;

    static {
        EnumC0221Cc2 enumC0221Cc2 = new EnumC0221Cc2("THUMB", 0);
        O = enumC0221Cc2;
        EnumC0221Cc2 enumC0221Cc3 = new EnumC0221Cc2("TRACK", 1);
        P = enumC0221Cc3;
        Q = new EnumC0221Cc2[]{enumC0221Cc2, enumC0221Cc3};
    }

    public static EnumC0221Cc2 valueOf(String str) {
        return (EnumC0221Cc2) Enum.valueOf(EnumC0221Cc2.class, str);
    }

    public static EnumC0221Cc2[] values() {
        return (EnumC0221Cc2[]) Q.clone();
    }
}
