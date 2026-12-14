package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class GA0 {
    public static final GA0 O;
    public static final GA0 P;
    public static final GA0 Q;
    public static final GA0 R;
    public static final GA0 S;
    public static final GA0 T;
    public static final GA0 U;
    public static final GA0 V;
    public static final GA0 W;
    public static final GA0 X;
    public static final GA0 Y;
    public static final GA0 Z;
    public static final GA0 a0;
    public static final GA0 b0;
    public static final /* synthetic */ GA0[] c0;
    public static final /* synthetic */ C5954m70 d0;

    static {
        GA0 ga0 = new GA0("CALL_ANNOUNCE", 0);
        O = ga0;
        GA0 ga1 = new GA0("CALL_SPEAKER", 1);
        P = ga1;
        GA0 ga2 = new GA0("DIAL_SPEAKER", 2);
        Q = ga2;
        GA0 ga3 = new GA0("AUTO_UPDATE", 3);
        R = ga3;
        GA0 ga4 = new GA0("REELS_AUTO_SCROLL", 4);
        S = ga4;
        GA0 ga5 = new GA0("MESSAGE_ALERTS", 5);
        T = ga5;
        GA0 ga6 = new GA0("FLOATING_ORB", 6);
        U = ga6;
        GA0 ga7 = new GA0("EDGE_GLOW", 7);
        V = ga7;
        GA0 ga8 = new GA0("MEDIA_MODE", 8);
        W = ga8;
        GA0 ga9 = new GA0("START_ON_BOOT", 9);
        X = ga9;
        GA0 ga10 = new GA0("TERMINAL_PAGE", 10);
        Y = ga10;
        GA0 ga11 = new GA0("REALISTIC_TYPING", 11);
        Z = ga11;
        GA0 ga12 = new GA0("CODING_TYPING", 12);
        a0 = ga12;
        GA0 ga13 = new GA0("BT_MIC", 13);
        b0 = ga13;
        GA0[] ga0Arr = {ga0, ga1, ga2, ga3, ga4, ga5, ga6, ga7, ga8, ga9, ga10, ga11, ga12, ga13};
        c0 = ga0Arr;
        d0 = new C5954m70(ga0Arr);
    }

    public static GA0 valueOf(String str) {
        return (GA0) Enum.valueOf(GA0.class, str);
    }

    public static GA0[] values() {
        return (GA0[]) c0.clone();
    }
}
