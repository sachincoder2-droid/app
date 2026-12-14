package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7050qC1 {
    public static final EnumC7050qC1 O;
    public static final EnumC7050qC1 P;
    public static final EnumC7050qC1 Q;
    public static final /* synthetic */ EnumC7050qC1[] R;

    static {
        EnumC7050qC1 enumC7050qC1 = new EnumC7050qC1("SHOWN", 0);
        O = enumC7050qC1;
        EnumC7050qC1 enumC7050qC2 = new EnumC7050qC1("UNCONFIRMED", 1);
        P = enumC7050qC2;
        EnumC7050qC1 enumC7050qC3 = new EnumC7050qC1("FAILED", 2);
        Q = enumC7050qC3;
        R = new EnumC7050qC1[]{enumC7050qC1, enumC7050qC2, enumC7050qC3};
    }

    public static EnumC7050qC1 valueOf(String str) {
        return (EnumC7050qC1) Enum.valueOf(EnumC7050qC1.class, str);
    }

    public static EnumC7050qC1[] values() {
        return (EnumC7050qC1[]) R.clone();
    }
}
