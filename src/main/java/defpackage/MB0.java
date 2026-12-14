package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MB0 {
    public static final MB0 O;
    public static final MB0 P;
    public static final MB0 Q;
    public static final MB0 R;
    public static final MB0 S;
    public static final MB0 T;
    public static final /* synthetic */ MB0[] U;

    static {
        MB0 mb0 = new MB0("ACCESSIBILITY_OFF", 0);
        O = mb0;
        MB0 mb1 = new MB0("ACCESSIBILITY_STOPPED", 1);
        P = mb1;
        MB0 mb2 = new MB0("ACCESSIBILITY_REBINDING", 2);
        Q = mb2;
        MB0 mb3 = new MB0("STORE_NOT_IN_FRONT", 3);
        R = mb3;
        MB0 mb4 = new MB0("NO_INSTALL_BUTTON", 4);
        S = mb4;
        MB0 mb5 = new MB0("PRESS_FAILED", 5);
        T = mb5;
        U = new MB0[]{mb0, mb1, mb2, mb3, mb4, mb5};
    }

    public static MB0 valueOf(String str) {
        return (MB0) Enum.valueOf(MB0.class, str);
    }

    public static MB0[] values() {
        return (MB0[]) U.clone();
    }
}
