package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: yP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9245yP1 {
    public static final EnumC9245yP1 O;
    public static final EnumC9245yP1 P;
    public static final /* synthetic */ EnumC9245yP1[] Q;

    static {
        EnumC9245yP1 enumC9245yP1 = new EnumC9245yP1("NEXT", 0);
        O = enumC9245yP1;
        EnumC9245yP1 enumC9245yP2 = new EnumC9245yP1("PREVIOUS", 1);
        P = enumC9245yP2;
        Q = new EnumC9245yP1[]{enumC9245yP1, enumC9245yP2};
    }

    public static EnumC9245yP1 valueOf(String str) {
        return (EnumC9245yP1) Enum.valueOf(EnumC9245yP1.class, str);
    }

    public static EnumC9245yP1[] values() {
        return (EnumC9245yP1[]) Q.clone();
    }
}
