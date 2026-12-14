package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ia1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5004ia1 {
    public static final EnumC5004ia1 O;
    public static final EnumC5004ia1 P;
    public static final EnumC5004ia1 Q;
    public static final EnumC5004ia1 R;
    public static final EnumC5004ia1 S;
    public static final /* synthetic */ EnumC5004ia1[] T;

    static {
        EnumC5004ia1 enumC5004ia1 = new EnumC5004ia1("IDLE", 0);
        O = enumC5004ia1;
        EnumC5004ia1 enumC5004ia2 = new EnumC5004ia1("CONNECTING", 1);
        P = enumC5004ia2;
        EnumC5004ia1 enumC5004ia3 = new EnumC5004ia1("LISTENING", 2);
        Q = enumC5004ia3;
        EnumC5004ia1 enumC5004ia4 = new EnumC5004ia1("SPEAKING", 3);
        R = enumC5004ia4;
        EnumC5004ia1 enumC5004ia5 = new EnumC5004ia1("ERROR", 4);
        S = enumC5004ia5;
        T = new EnumC5004ia1[]{enumC5004ia1, enumC5004ia2, enumC5004ia3, enumC5004ia4, enumC5004ia5};
    }

    public static EnumC5004ia1 valueOf(String str) {
        return (EnumC5004ia1) Enum.valueOf(EnumC5004ia1.class, str);
    }

    public static EnumC5004ia1[] values() {
        return (EnumC5004ia1[]) T.clone();
    }
}
