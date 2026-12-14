package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LR2 {
    public static final LR2 O;
    public static final LR2 P;
    public static final LR2 Q;
    public static final LR2 R;
    public static final LR2 S;
    public static final /* synthetic */ LR2[] T;

    static {
        LR2 lr2 = new LR2("MENU", 0);
        O = lr2;
        LR2 lr3 = new LR2("LICENCE", 1);
        P = lr3;
        LR2 lr4 = new LR2("ACCOUNT", 2);
        Q = lr4;
        LR2 lr5 = new LR2("CODE", 3);
        R = lr5;
        LR2 lr6 = new LR2("NEW_PIN", 4);
        S = lr6;
        T = new LR2[]{lr2, lr3, lr4, lr5, lr6};
    }

    public static LR2 valueOf(String str) {
        return (LR2) Enum.valueOf(LR2.class, str);
    }

    public static LR2[] values() {
        return (LR2[]) T.clone();
    }
}
