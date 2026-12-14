package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4642hD {
    public static final List O;
    public static final EnumC4642hD P;
    public static final EnumC4642hD Q;
    public static final EnumC4642hD R;
    public static final EnumC4642hD S;
    public static final EnumC4642hD T;
    public static final EnumC4642hD U;
    public static final EnumC4642hD V;
    public static final EnumC4642hD W;
    public static final EnumC4642hD X;
    public static final EnumC4642hD Y;
    public static final EnumC4642hD Z;
    public static final EnumC4642hD a0;
    public static final EnumC4642hD b0;
    public static final /* synthetic */ EnumC4642hD[] c0;

    static {
        EnumC4642hD enumC4642hD = new EnumC4642hD("DAY_QUOTA", 0);
        P = enumC4642hD;
        EnumC4642hD enumC4642hD2 = new EnumC4642hD("MINUTE_QUOTA", 1);
        Q = enumC4642hD2;
        EnumC4642hD enumC4642hD3 = new EnumC4642hD("TOKEN_QUOTA", 2);
        R = enumC4642hD3;
        EnumC4642hD enumC4642hD4 = new EnumC4642hD("UNKNOWN_QUOTA", 3);
        S = enumC4642hD4;
        EnumC4642hD enumC4642hD5 = new EnumC4642hD("OVERLOAD", 4);
        T = enumC4642hD5;
        EnumC4642hD enumC4642hD6 = new EnumC4642hD("SLOW", 5);
        U = enumC4642hD6;
        EnumC4642hD enumC4642hD7 = new EnumC4642hD("KEY_REFUSED", 6);
        V = enumC4642hD7;
        EnumC4642hD enumC4642hD8 = new EnumC4642hD("NO_PROVIDER", 7);
        W = enumC4642hD8;
        EnumC4642hD enumC4642hD9 = new EnumC4642hD("MODEL_GONE", 8);
        X = enumC4642hD9;
        EnumC4642hD enumC4642hD10 = new EnumC4642hD("SAFETY", 9);
        Y = enumC4642hD10;
        EnumC4642hD enumC4642hD11 = new EnumC4642hD("NETWORK", 10);
        Z = enumC4642hD11;
        EnumC4642hD enumC4642hD12 = new EnumC4642hD("RELAY_REFUSED", 11);
        a0 = enumC4642hD12;
        EnumC4642hD enumC4642hD13 = new EnumC4642hD("OTHER", 12);
        b0 = enumC4642hD13;
        c0 = new EnumC4642hD[]{enumC4642hD, enumC4642hD2, enumC4642hD3, enumC4642hD4, enumC4642hD5, enumC4642hD6, enumC4642hD7, enumC4642hD8, enumC4642hD9, enumC4642hD10, enumC4642hD11, enumC4642hD12, enumC4642hD13};
        O = AbstractC6820pM.i(enumC4642hD10, enumC4642hD12, enumC4642hD5, enumC4642hD6, enumC4642hD11, enumC4642hD13);
    }

    public static EnumC4642hD valueOf(String str) {
        return (EnumC4642hD) Enum.valueOf(EnumC4642hD.class, str);
    }

    public static EnumC4642hD[] values() {
        return (EnumC4642hD[]) c0.clone();
    }

    public final boolean a() {
        return this == P || this == Q || this == R || this == S;
    }

    public final boolean b() {
        return a() && this != P;
    }
}
