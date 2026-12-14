package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UO1 {
    public static final UO1 O;
    public static final UO1 P;
    public static final UO1 Q;
    public static final UO1 R;
    public static final UO1 S;
    public static final UO1 T;
    public static final UO1 U;
    public static final UO1 V;
    public static final UO1 W;
    public static final /* synthetic */ UO1[] X;

    static {
        UO1 uo1 = new UO1("CONFIGURING", 0);
        O = uo1;
        UO1 uo2 = new UO1("PENDING_RECORDING", 1);
        P = uo2;
        UO1 uo3 = new UO1("PENDING_PAUSED", 2);
        Q = uo3;
        UO1 uo4 = new UO1("IDLING", 3);
        R = uo4;
        UO1 uo5 = new UO1("RECORDING", 4);
        S = uo5;
        UO1 uo6 = new UO1("PAUSED", 5);
        T = uo6;
        UO1 uo7 = new UO1("STOPPING", 6);
        U = uo7;
        UO1 uo8 = new UO1("RESETTING", 7);
        V = uo8;
        UO1 uo9 = new UO1("ERROR", 8);
        W = uo9;
        X = new UO1[]{uo1, uo2, uo3, uo4, uo5, uo6, uo7, uo8, uo9};
    }

    public static UO1 valueOf(String str) {
        return (UO1) Enum.valueOf(UO1.class, str);
    }

    public static UO1[] values() {
        return (UO1[]) X.clone();
    }
}
