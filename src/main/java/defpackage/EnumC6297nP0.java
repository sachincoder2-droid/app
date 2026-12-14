package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: nP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6297nP0 {
    public static final LQ1 O;
    public static final EnumC6297nP0 P;
    public static final EnumC6297nP0 Q;
    public static final EnumC6297nP0 R;
    public static final EnumC6297nP0 S;
    public static final EnumC6297nP0 T;
    public static final EnumC6297nP0 U;
    public static final EnumC6297nP0 V;
    public static final EnumC6297nP0 W;
    public static final EnumC6297nP0 X;
    public static final EnumC6297nP0 Y;
    public static final EnumC6297nP0 Z;
    public static final EnumC6297nP0 a0;
    public static final EnumC6297nP0 b0;
    public static final EnumC6297nP0 c0;
    public static final EnumC6297nP0 d0;
    public static final EnumC6297nP0 e0;
    public static final EnumC6297nP0 f0;
    public static final /* synthetic */ EnumC6297nP0[] g0;

    static {
        EnumC6297nP0 enumC6297nP0 = new EnumC6297nP0("AUTH", 0);
        P = enumC6297nP0;
        EnumC6297nP0 enumC6297nP1 = new EnumC6297nP0("CREDITS", 1);
        Q = enumC6297nP1;
        EnumC6297nP0 enumC6297nP2 = new EnumC6297nP0("MODEL", 2);
        R = enumC6297nP2;
        EnumC6297nP0 enumC6297nP3 = new EnumC6297nP0("NO_TOOLS", 3);
        S = enumC6297nP3;
        EnumC6297nP0 enumC6297nP4 = new EnumC6297nP0("RATE", 4);
        T = enumC6297nP4;
        EnumC6297nP0 enumC6297nP5 = new EnumC6297nP0("FREE_LIMIT", 5);
        U = enumC6297nP5;
        EnumC6297nP0 enumC6297nP6 = new EnumC6297nP0("DAY_QUOTA", 6);
        V = enumC6297nP6;
        EnumC6297nP0 enumC6297nP7 = new EnumC6297nP0("NO_FREE", 7);
        W = enumC6297nP7;
        EnumC6297nP0 enumC6297nP8 = new EnumC6297nP0("TRANSIENT", 8);
        X = enumC6297nP8;
        EnumC6297nP0 enumC6297nP9 = new EnumC6297nP0("SLOW", 9);
        Y = enumC6297nP9;
        EnumC6297nP0 enumC6297nP10 = new EnumC6297nP0("EMPTY", 10);
        Z = enumC6297nP10;
        EnumC6297nP0 enumC6297nP11 = new EnumC6297nP0("BAD_REQUEST", 11);
        a0 = enumC6297nP11;
        EnumC6297nP0 enumC6297nP12 = new EnumC6297nP0("PLAN_LIMIT", 12);
        b0 = enumC6297nP12;
        EnumC6297nP0 enumC6297nP13 = new EnumC6297nP0("PLAN_TASK", 13);
        c0 = enumC6297nP13;
        EnumC6297nP0 enumC6297nP14 = new EnumC6297nP0("PLAN_ENDED", 14);
        d0 = enumC6297nP14;
        EnumC6297nP0 enumC6297nP15 = new EnumC6297nP0("PLAN_CLOSED", 15);
        e0 = enumC6297nP15;
        EnumC6297nP0 enumC6297nP16 = new EnumC6297nP0("PLAN_BUSY", 16);
        f0 = enumC6297nP16;
        g0 = new EnumC6297nP0[]{enumC6297nP0, enumC6297nP1, enumC6297nP2, enumC6297nP3, enumC6297nP4, enumC6297nP5, enumC6297nP6, enumC6297nP7, enumC6297nP8, enumC6297nP9, enumC6297nP10, enumC6297nP11, enumC6297nP12, enumC6297nP13, enumC6297nP14, enumC6297nP15, enumC6297nP16};
        O = new LQ1("retry in \\d+h");
    }

    public static EnumC6297nP0 valueOf(String str) {
        return (EnumC6297nP0) Enum.valueOf(EnumC6297nP0.class, str);
    }

    public static EnumC6297nP0[] values() {
        return (EnumC6297nP0[]) g0.clone();
    }

    public final String a() {
        switch (ordinal()) {
            case 0:
                return "Agentic mode ke LLM ki API key reject ho gayi. Settings me Voice engine kholo aur key dobara daalo.";
            case 1:
                return "LLM account me credit khatam ho gaya hai. Wahan balance daalo, ya Settings me Voice engine se doosra model chuno.";
            case 2:
                return "Jo LLM model chuna hai wo is provider pe mila nahi. Settings me Voice engine kholo aur list se model chuno.";
            case 3:
                return "Ye LLM model tool nahi chala sakta, isliye agentic mode me kaam nahi karega. Settings me Voice engine se aisa model chuno jo tool calling karta ho.";
            case 4:
                return "LLM ne abhi rate limit laga di hai. Thodi der me phir bolo.";
            case 5:
                return "Free model ki aaj ki limit khatam ho gayi. Kal phir chalega, ya OpenRouter me das credit daal do to din ki limit hazaar ho jaati hai.";
            case 6:
                return "Is API key ka is model pe aaj ka quota khatam ho gaya hai. Kal phir chalega, ya Settings me Voice engine se doosra model chuno.";
            case 7:
                return "Abhi koi free model kaam nahi kar raha. Thodi der me phir try karo, ya Settings me Voice engine se apna model chuno.";
            case 8:
                return "LLM server abhi jawab nahi de raha. Ek baar phir bolo.";
            case 9:
                return "Ye LLM model abhi bahut der laga raha hai. Ek baar phir bolo, ya Settings me Voice engine se tez model chuno.";
            case 10:
                return "Model se khaali jawab aaya. Ek baar phir bol do.";
            case 11:
                return "LLM ne request thukra di. Settings me Voice engine ka model aur URL check karo.";
            case 12:
                return "Agentic plan ki limit poori ho gayi. Tab tak normal mode chalega.";
            case TYPE_UINT32_VALUE:
                return "Is kaam ki apni limit poori ho gayi, isliye ye kaam yahin ruk gaya. Baaki baat chalti rahegi.";
            case TYPE_ENUM_VALUE:
                return "Agentic plan active nahi hai. Hamari website ke dashboard pe renew karo - tab tak normal mode chalega.";
            case TYPE_SFIXED32_VALUE:
                return "Agentic plan abhi is phone pe nahi chal sakta. Tab tak normal mode chalega.";
            case 16:
                return "Agentic plan ka server abhi busy hai. Thodi der me phir bolo.";
            default:
                throw new C6288nN();
        }
    }

    public final boolean b() {
        return this == b0 || this == d0 || this == e0;
    }

    public final boolean c() {
        return this == P || this == Q || this == R || this == S;
    }
}
