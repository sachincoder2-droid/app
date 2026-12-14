package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: yf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9316yf3 {
    public static C6986pz0 a;

    public static double a(double d, double d2) {
        return d < d2 ? d2 : d;
    }

    public static float b(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static long c(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static Comparable d(K10 k10, K10 k11) {
        return k10.compareTo(k11) < 0 ? k11 : k10;
    }

    public static float e(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    public static long f(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static double g(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float h(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int i(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long j(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sbA = AbstractC2868ab2.a(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbA.append(j2);
        sbA.append('.');
        throw new IllegalArgumentException(sbA.toString());
    }

    public static Comparable k(Float f, C7875tI c7875tI) {
        if (c7875tI.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + c7875tI + '.');
        }
        float f2 = c7875tI.a;
        if (C7875tI.b(f, Float.valueOf(f2)) && !C7875tI.b(Float.valueOf(f2), f)) {
            return Float.valueOf(f2);
        }
        float f3 = c7875tI.b;
        return (!C7875tI.b(Float.valueOf(f3), f) || C7875tI.b(f, Float.valueOf(f3))) ? f : Float.valueOf(f3);
    }

    public static String l(int i, C7095qN2 c7095qN2) {
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return null;
        }
        int i2 = c7095qN2.a;
        if (iC == 1) {
            switch (AbstractC0094Ax.C(i2)) {
                case 0:
                    return "Hunter TTS ki key galat hai ya band kar di gayi hai — abhi Gemini ki awaaz se bol rahi hoon. Settings → Voice engine → Voice me sahi key daalo.";
                case 1:
                    return "Hunter TTS ke minute khatam ho gaye — refill hone tak Gemini ki awaaz se bolungi.";
                case 2:
                case 3:
                case 4:
                    return null;
                case 5:
                case 6:
                    return "Hunter TTS ka server abhi jawab nahi de raha — tab tak Gemini ki awaaz se bol rahi hoon.";
                default:
                    throw new C6288nN();
            }
        }
        String str = c7095qN2.b;
        if (iC != 2) {
            if (iC == 3) {
                switch (AbstractC0094Ax.C(i2)) {
                    case 0:
                        return "Gemini TTS ne key reject kar di — Gemini voice se bol rahi hoon.";
                    case 1:
                        return AbstractC5868ln2.x(str, "daily", false) ? "Gemini TTS ka aaj ka free quota khatam ho gaya (free key pe din ke 10 request) — baaki jawab Gemini voice se bolungi." : "Gemini TTS ki per-minute limit lag gayi (free key pe 3 request har minute) — thodi der Gemini voice se bolungi.";
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                        return null;
                    case 4:
                        return "Gemini TTS ka ye model nahi chala — Gemini voice se bol rahi hoon. Settings → Voice engine → Voice me doosra model chuno.";
                    default:
                        throw new C6288nN();
                }
            }
            if (iC == 4) {
                switch (AbstractC0094Ax.C(i2)) {
                    case 0:
                        return "OpenRouter ne voice ke liye key reject kar di — Gemini voice se bol rahi hoon.";
                    case 1:
                        return "OpenRouter ke credits khatam lag rahe hain, isliye OpenRouter TTS ruk gaya — Gemini Live voice se bol rahi hoon. openrouter.ai pe credits daalo.";
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                        return null;
                    case 4:
                        return "OpenRouter ka ye audio model nahi chala — Gemini voice se bol rahi hoon. Settings → Voice engine → Voice me doosra model chuno.";
                    default:
                        throw new C6288nN();
                }
            }
            if (iC != 5) {
                throw new C6288nN();
            }
            switch (AbstractC0094Ax.C(i2)) {
                case 0:
                    return "Ultra awaaz abhi tumhare plan pe nahi chal rahi — normal awaaz se bol rahi hoon.";
                case 1:
                    return "Ultra awaaz ki aaj ki limit khatam ho gayi — ab normal awaaz se bol rahi hoon. Limit khulte hi wapas aa jayegi.";
                case 2:
                case 3:
                    return null;
                case 4:
                case 5:
                    return "Ultra awaaz me abhi dikkat hai — thodi der normal awaaz se bol rahi hoon.";
                case 6:
                    return "Ultra awaaz tak abhi pahunch nahi pa rahi, internet dekh lo — tab tak normal awaaz se bol rahi hoon.";
                default:
                    throw new C6288nN();
            }
        }
        if (i2 == 4 || i2 == 3) {
            return null;
        }
        String strL0 = AbstractC5868ln2.l0(str, ' ', str);
        if (strL0.equals("key_not_included")) {
            return "Hunter TTS Pro Max ke saath aata hai, aur abhi is phone pe Pro Max nahi hai — isliye Gemini voice se bol rahi hoon.";
        }
        if (strL0.equals("key_refused")) {
            return "Is phone ka licence abhi accept nahi hua, isliye Hunter TTS nahi chal raha — Gemini voice se bol rahi hoon.";
        }
        if (strL0.equals("key_unreachable") || strL0.equals("key_not_asked") || strL0.equals("key_ready")) {
            return "Hunter TTS abhi unlock nahi ho paya, server tak baat nahi pahunchi — tab tak Gemini voice se bol rahi hoon.";
        }
        if (strL0.equals("key_wrong")) {
            return "Hunter TTS ka voice pack abhi khul nahi raha — tab tak Gemini voice se bol rahi hoon.";
        }
        if (strL0.equals("pack_missing") || strL0.equals("pack_broken")) {
            return "Hunter TTS ka voice pack poora nahi hai — Settings → Voice engine → Voice me use dobara download karo. Tab tak Gemini voice se bol rahi hoon.";
        }
        if (strL0.equals("too_slow") && AbstractC5868ln2.x(str, "rest_s=", false)) {
            return "Hunter TTS is phone pe thoda atak raha tha, isliye thodi der Gemini voice se bol rahi hoon. Phir se Hunter TTS pe aa jaungi.";
        }
        if (strL0.equals("too_slow")) {
            return "Hunter TTS is phone pe aaj bahut atak raha hai, isliye is baat-cheet me ab Gemini voice se bol rahi hoon.";
        }
        if (strL0.equals("not_on_this_phone/low_ram")) {
            return "Hunter TTS ko 4 GB ya usse zyada RAM wala phone chahiye, is phone me kam hai — isliye Gemini voice se bol rahi hoon.";
        }
        if (AbstractC8011tn2.u(strL0, "not_on_this_phone", false)) {
            return "Hunter TTS is phone pe available nahi hai — Gemini voice se bol rahi hoon.";
        }
        if (strL0.equals("load_failed") || strL0.equals("engine_failed")) {
            return "Hunter TTS abhi shuru nahi ho paya — tab tak Gemini voice se bol rahi hoon.";
        }
        return null;
    }

    public static int m(ZB0 zb0, PN1 pn1) {
        try {
            if (zb0.isEmpty()) {
                throw new IllegalArgumentException("Cannot get random in empty range: " + zb0);
            }
            int i = zb0.O;
            int i2 = zb0.P;
            if (i2 < Integer.MAX_VALUE) {
                return pn1.g(i, i2 + 1);
            }
            return i > Integer.MIN_VALUE ? pn1.g(i - 1, i2) + 1 : pn1.e();
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static XB0 n(ZB0 zb0, int i) {
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (z) {
            if (zb0.Q <= 0) {
                i = -i;
            }
            return new XB0(zb0.O, zb0.P, i);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static ZB0 o(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new ZB0(i, i2 - 1, 1);
        }
        ZB0 zb0 = ZB0.R;
        return ZB0.R;
    }
}
