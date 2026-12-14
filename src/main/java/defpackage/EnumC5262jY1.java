package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5262jY1 {
    public static final EnumC5262jY1 O;
    public static final EnumC5262jY1 P;
    public static final EnumC5262jY1 Q;
    public static final EnumC5262jY1 R;
    public static final EnumC5262jY1 S;
    public static final /* synthetic */ EnumC5262jY1[] T;

    static {
        EnumC5262jY1 enumC5262jY1 = new EnumC5262jY1("TopBar", 0);
        O = enumC5262jY1;
        EnumC5262jY1 enumC5262jY2 = new EnumC5262jY1("MainContent", 1);
        P = enumC5262jY2;
        EnumC5262jY1 enumC5262jY3 = new EnumC5262jY1("Snackbar", 2);
        Q = enumC5262jY3;
        EnumC5262jY1 enumC5262jY4 = new EnumC5262jY1("Fab", 3);
        R = enumC5262jY4;
        EnumC5262jY1 enumC5262jY5 = new EnumC5262jY1("BottomBar", 4);
        S = enumC5262jY5;
        T = new EnumC5262jY1[]{enumC5262jY1, enumC5262jY2, enumC5262jY3, enumC5262jY4, enumC5262jY5};
    }

    public static EnumC5262jY1 valueOf(String str) {
        return (EnumC5262jY1) Enum.valueOf(EnumC5262jY1.class, str);
    }

    public static EnumC5262jY1[] values() {
        return (EnumC5262jY1[]) T.clone();
    }
}
