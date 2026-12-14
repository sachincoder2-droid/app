package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ym1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9346ym1 {
    public static final EnumC9346ym1 O;
    public static final EnumC9346ym1 P;
    public static final /* synthetic */ EnumC9346ym1[] Q;

    static {
        EnumC9346ym1 enumC9346ym1 = new EnumC9346ym1("TAP", 0);
        O = enumC9346ym1;
        EnumC9346ym1 enumC9346ym2 = new EnumC9346ym1("QUICKSHARE", 1);
        P = enumC9346ym2;
        Q = new EnumC9346ym1[]{enumC9346ym1, enumC9346ym2};
    }

    public static EnumC9346ym1 valueOf(String str) {
        return (EnumC9346ym1) Enum.valueOf(EnumC9346ym1.class, str);
    }

    public static EnumC9346ym1[] values() {
        return (EnumC9346ym1[]) Q.clone();
    }
}
