package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: l30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5666l30 {
    public static final EnumC5666l30 O;
    public static final EnumC5666l30 P;
    public static final /* synthetic */ EnumC5666l30[] Q;

    static {
        EnumC5666l30 enumC5666l30 = new EnumC5666l30("Closed", 0);
        O = enumC5666l30;
        EnumC5666l30 enumC5666l31 = new EnumC5666l30("Open", 1);
        P = enumC5666l31;
        Q = new EnumC5666l30[]{enumC5666l30, enumC5666l31};
    }

    public static EnumC5666l30 valueOf(String str) {
        return (EnumC5666l30) Enum.valueOf(EnumC5666l30.class, str);
    }

    public static EnumC5666l30[] values() {
        return (EnumC5666l30[]) Q.clone();
    }
}
