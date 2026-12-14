package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.media.AudioAttributes;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: wd3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C8770wd3 implements InterfaceC0234Cg, EN, InterfaceC1484Og2, InterfaceC8398vE2, InterfaceC7659sV, FE2, InterfaceC6907pg0, InterfaceC7451ri, InterfaceC4508gi1, InterfaceC6312nT, InterfaceC1724Qo2 {
    public static C8770wd3 P = null;
    public static volatile AW2 U = null;
    public static volatile QB0 V = null;
    public static volatile C7082qK1 a0 = null;
    public static volatile String c0 = "idle";
    public static volatile C9136y02 d0 = null;
    public static volatile String e0 = "";
    public static volatile String f0 = "";
    public static volatile C4801ho1 g0 = null;
    public static volatile String h0 = "";
    public final /* synthetic */ int O;
    public static final C8770wd3 Q = new C8770wd3(1);
    public static final C8770wd3 R = new C8770wd3(4);
    public static final C8770wd3 S = new C8770wd3(5);
    public static final C8770wd3 T = new C8770wd3(6);
    public static final C4873i5 W = new C4873i5();
    public static final C8770wd3 X = new C8770wd3(9);
    public static final C8770wd3 Y = new C8770wd3(10);
    public static final C8770wd3 Z = new C8770wd3(11);
    public static final C8770wd3 b0 = new C8770wd3(12);
    public static final C8770wd3 i0 = new C8770wd3(13);
    public static final C8770wd3 j0 = new C8770wd3(14);
    public static final C8770wd3 k0 = new C8770wd3(15);
    public static final int[] l0 = {8, 16, 32};
    public static final /* synthetic */ C8770wd3 m0 = new C8770wd3(17);

    public /* synthetic */ C8770wd3(int i) {
        this.O = i;
    }

    public static String A(double d) {
        return String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00da  */
    public static C4706hT B(DW0 dw0, C5625ku c5625ku, XS xs) {
        String strC;
        String str;
        String str2;
        EnumC4438gT enumC4438gT;
        YS ys;
        String strC2;
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC3 = C3302cC2.c("contentSystem", new C5911ly1("brief", AbstractC5833lf3.b(c5625ku)));
        int i = dw0.a;
        int iC = AbstractC0094Ax.C(i);
        YS ys2 = dw0.d;
        String str3 = dw0.e;
        String str4 = dw0.h;
        EnumC4438gT enumC4438gT2 = dw0.c;
        String str5 = dw0.b;
        switch (iC) {
            case 0:
                String strQ = Q(strC3, "contentPlanFormat");
                C3302cC2 c3302cC3 = C3302cC2.a;
                return R(strQ, C3302cC2.c("contentPlanUser", new C5911ly1("topic", str5), new C5911ly1("budget", q(dw0, "contentPlanNoBudget")), new C5911ly1("duration", y(dw0))));
            case 1:
                String strQ2 = Q(strC3, "contentFormat");
                C3302cC2 c3302cC4 = C3302cC2.a;
                C5911ly1 c5911ly1 = new C5911ly1("kind", ys2.O);
                C5911ly1 c5911ly2 = new C5911ly1("platform", enumC4438gT2.P);
                C5911ly1 c5911ly3 = new C5911ly1("topic", str5);
                C5911ly1 c5911ly4 = new C5911ly1("pillarLine", P(str3));
                int iOrdinal = enumC4438gT2.ordinal();
                if (iOrdinal == 2) {
                    strC = C3302cC2.c("contentCaptionLinkedin", new C5911ly1[0]);
                } else if (iOrdinal != 3) {
                    strC = iOrdinal != 4 ? C3302cC2.c("contentCaptionDefault", new C5911ly1[0]) : C3302cC2.c("contentCaptionWhatsapp", new C5911ly1[0]);
                } else {
                    strC = C3302cC2.c("contentCaptionX", new C5911ly1[0]);
                }
                if (strC == null) {
                    strC = "";
                }
                return R(strQ2, C3302cC2.c("contentPostUser", c5911ly1, c5911ly2, c5911ly3, c5911ly4, new C5911ly1("caption", strC), new C5911ly1("tags", d0(enumC4438gT2))));
            case 2:
                String strQ3 = Q(strC3, "contentFormat");
                C3302cC2 c3302cC5 = C3302cC2.a;
                return R(strQ3, C3302cC2.c("contentReelUser", new C5911ly1("platform", enumC4438gT2.P), new C5911ly1("topic", str5), new C5911ly1("pillarLine", P(str3)), new C5911ly1("seconds", String.valueOf(AbstractC9316yf3.i(dw0.j, 15, 60))), new C5911ly1("tags", d0(enumC4438gT2))));
            case 3:
                String strQ4 = Q(strC3, "contentFormat");
                C3302cC2 c3302cC6 = C3302cC2.a;
                return R(strQ4, C3302cC2.c("contentCarouselUser", new C5911ly1("platform", enumC4438gT2.P), new C5911ly1("topic", str5), new C5911ly1("pillarLine", P(str3)), new C5911ly1("slides", String.valueOf(AbstractC9316yf3.i(dw0.k, 4, 10))), new C5911ly1("tags", d0(enumC4438gT2))));
            case 4:
                String strQ5 = Q(strC3, "contentFormat");
                C3302cC2 c3302cC7 = C3302cC2.a;
                return R(strQ5, C3302cC2.c("contentRepurposeUser", new C5911ly1("platform", enumC4438gT2.P), new C5911ly1("source", AbstractC5868ln2.p0(14000, str4))));
            case 5:
                return r(dw0, c5625ku, 0, Math.min(7, dw0.f), Q50.O);
            case 6:
                String strQ6 = Q(strC3, "contentFormat");
                C3302cC2 c3302cC8 = C3302cC2.a;
                if (xs == null || (ys = xs.c) == null || (str = ys.O) == null) {
                    str = ys2.O;
                }
                C5911ly1 c5911ly5 = new C5911ly1("kind", str);
                C5911ly1 c5911ly6 = new C5911ly1("platform", ((xs == null || (enumC4438gT = xs.d) == null) ? enumC4438gT2 : enumC4438gT).O);
                String str6 = xs != null ? xs.m : null;
                if (str6 == null) {
                    str6 = "";
                }
                C5911ly1 c5911ly7 = new C5911ly1("pillar", str6);
                String str7 = xs != null ? xs.e : null;
                if (str7 == null) {
                    str7 = "";
                }
                C5911ly1 c5911ly8 = new C5911ly1("title", str7);
                str2 = xs != null ? xs.f : null;
                return R(strQ6, C3302cC2.c("contentExpandUser", c5911ly5, c5911ly6, c5911ly7, c5911ly8, new C5911ly1("hook", str2 == null ? "" : str2)));
            case 7:
                String strQ7 = Q(Q(strC3, "contentFormat"), "contentBlogFormat");
                C3302cC2 c3302cC9 = C3302cC2.a;
                return R(strQ7, C3302cC2.c("contentBlogUser", new C5911ly1("topic", str5)));
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(AbstractC0707Gu0.u(i).concat(" is run by MarketResearch, not by a content prompt").toString());
            case 12:
                C3302cC2 c3302cC10 = C3302cC2.a;
                String strC4 = C3302cC2.c("contentReviewSystem", new C5911ly1("brief", AbstractC5833lf3.b(c5625ku)));
                String str8 = dw0.o;
                if (AbstractC8011tn2.o(str8)) {
                    str8 = "neutral";
                }
                int i2 = dw0.n;
                String strE = i2 > 0 ? AbstractC0094Ax.e(i2, "/5") : "not given";
                if (AbstractC8011tn2.o(str5)) {
                    str5 = "not given";
                }
                return R(strC4, "TONE: " + ((Object) str8) + "\nRATING: " + strE + "\nREVIEWER: " + ((Object) str5) + "\nREVIEW:\n" + AbstractC5868ln2.p0(2000, str4));
            case TYPE_UINT32_VALUE:
                C3302cC2 c3302cC11 = C3302cC2.a;
                return R(C3302cC2.c("contentReviewThemesSystem", new C5911ly1("brief", AbstractC5833lf3.b(c5625ku))), "REVIEWS:\n".concat(AbstractC5868ln2.p0(14000, str4)));
            case TYPE_ENUM_VALUE:
                String strQ8 = Q(strC3, "contentAdsFormat");
                C3302cC2 c3302cC12 = C3302cC2.a;
                return R(strQ8, C3302cC2.c("contentAdsUser", new C5911ly1("topic", str5), new C5911ly1("budget", q(dw0, "contentAdsNoBudget")), new C5911ly1("duration", y(dw0))));
            case TYPE_SFIXED32_VALUE:
                String strQ9 = Q(strC3, "contentLandingFormat");
                C3302cC2 c3302cC13 = C3302cC2.a;
                C5911ly1 c5911ly9 = new C5911ly1("topic", str5);
                String str9 = c5625ku != null ? c5625ku.o : null;
                if (str9 == null || AbstractC8011tn2.o(str9)) {
                    strC2 = "";
                } else {
                    str2 = c5625ku != null ? c5625ku.o : null;
                    strC2 = C3302cC2.c("contentLandingLead", new C5911ly1("phone", str2 == null ? "" : str2));
                    if (strC2 == null) {
                        strC2 = "";
                    }
                }
                return R(strQ9, C3302cC2.c("contentLandingUser", c5911ly9, new C5911ly1("lead", strC2)));
            case 16:
                Map map = AbstractC2915al1.a;
                C3302cC2 c3302cC14 = C3302cC2.a;
                String strC5 = C3302cC2.c("n8nSystem", new C5911ly1[0]);
                if (AbstractC8011tn2.o(str4)) {
                    str4 = str5;
                }
                return R(strC5, "WORKFLOW TO BUILD:\n" + ((Object) str4));
            case TYPE_SINT32_VALUE:
                C3302cC2 c3302cC15 = C3302cC2.a;
                return R(C3302cC2.c("contentKpiSystem", new C5911ly1("brief", AbstractC5833lf3.b(c5625ku))), AbstractC5868ln2.p0(6000, str4));
            default:
                throw new C6288nN();
        }
    }

    public static InterfaceC8830wr1 C(InterfaceC8830wr1 interfaceC8830wr1, boolean z) {
        if (!(interfaceC8830wr1 instanceof C8294ur1)) {
            return interfaceC8830wr1;
        }
        if (z) {
            C8294ur1 c8294ur1 = (C8294ur1) interfaceC8830wr1;
            return new C8026tr1(c8294ur1.a, c8294ur1.b, c8294ur1.c, true);
        }
        C8294ur1 c8294ur2 = (C8294ur1) interfaceC8830wr1;
        double d = c8294ur2.a;
        return d <= 2.0d ? new C8026tr1(d, c8294ur2.b, c8294ur2.c, false) : interfaceC8830wr1;
    }

    public static YJ D(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        Object nu1;
        String strOptString;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("steps")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strJ = AbstractC0094Ax.j("what", jSONObjectOptJSONObject);
                if (strJ.length() != 0) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("files");
                    ArrayList arrayList2 = new ArrayList();
                    int length2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (jSONArrayOptJSONArray2 != null && (strOptString = jSONArrayOptJSONArray2.optString(i2)) != null) {
                            if (!(!AbstractC8011tn2.o(strOptString))) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                arrayList2.add(strOptString);
                            }
                        }
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt("id", i + 1);
                    try {
                        nu1 = NE1.valueOf(jSONObjectOptJSONObject.optString("status"));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj = NE1.O;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    arrayList.add(new PE1(iOptInt, strJ, arrayList2, (NE1) nu1, jSONObjectOptJSONObject.optString("note"), jSONObjectOptJSONObject.optInt("turns", 0)));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new YJ(jSONObject.optInt("revision", 1), jSONObject.optLong("createdAt"), jSONObject.optString("forRequest"), arrayList);
    }

    public static int H() {
        int i = 0;
        List listO = AbstractC0094Ax.o("\\s+", 0, f0);
        if (!listO.isEmpty()) {
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                if ((!AbstractC8011tn2.o((String) it.next())) && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        return i;
    }

    public static boolean I(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static boolean J(int i, String str, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && AbstractC5471kJ2.r(str.charAt(i + 1)) != -1 && AbstractC5471kJ2.r(str.charAt(i3)) != -1;
    }

    public static Double K(Context context, String str, String str2) {
        int iP = p();
        C7490rr1 c7490rr1A = AbstractC3018b83.a(context.getApplicationContext().getSharedPreferences("ondevice_voice", 0).getString("late.".concat(str), null));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c7490rr1A == null || !AbstractC2894ag3.b(c7490rr1A.a, str2) || c7490rr1A.b != iP || jCurrentTimeMillis - c7490rr1A.f > 86400000) {
            c7490rr1A = null;
        }
        if (c7490rr1A != null) {
            return Double.valueOf(c7490rr1A.d);
        }
        return null;
    }

    public static YJ M(String str, List list) {
        List list2 = YJ.e;
        Q50 q50 = Q50.O;
        String string = AbstractC5868ln2.s0(str).toString();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String string2 = AbstractC5868ln2.s0((String) obj).toString();
            List list3 = (List) AbstractC6552oM.L(i, q50);
            if (list3 == null) {
                list3 = q50;
            }
            Integer num = (Integer) AbstractC6552oM.L(i, q50);
            arrayList.add(new PE1(i2, string2, list3, AbstractC9316yf3.i(num != null ? num.intValue() : 0, 0, 30)));
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((PE1) obj2).b.length() > 0) {
                arrayList2.add(obj2);
            }
        }
        return new YJ(1, System.currentTimeMillis(), string, AbstractC6552oM.l0(arrayList2, 20));
    }

    public static boolean N(long j, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        QB0 qb0 = V;
        return qb0 != null && AbstractC2894ag3.b(qb0.a, AbstractC0781Hm2.c(str)) && j > qb0.b && jCurrentTimeMillis - qb0.c <= 180000;
    }

    public static String O(String str, int i, int i2, boolean z, int i3) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                C0702Gt c0702Gt = new C0702Gt();
                c0702Gt.u0(i, str, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iR = AbstractC5471kJ2.r(str.charAt(iCharCount + 1));
                        int iR2 = AbstractC5471kJ2.r(str.charAt(i4));
                        if (iR == -1 || iR2 == -1) {
                            c0702Gt.w0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            c0702Gt.f0((iR << 4) + iR2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        c0702Gt.f0(32);
                        iCharCount++;
                    } else {
                        c0702Gt.w0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return c0702Gt.Q();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static String P(String str) {
        if (AbstractC8011tn2.o(str)) {
            return "";
        }
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c("contentPillarLine", new C5911ly1("pillar", str));
        return strC == null ? "" : strC;
    }

    public static String Q(String str, String str2) {
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c(str2, new C5911ly1[0]);
        if (strC == null || str == null) {
            return null;
        }
        return str.concat(strC);
    }

    public static C4706hT R(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return new C4706hT(str, str2);
    }

    public static void S(Context context, String str, String str2, InterfaceC8830wr1 interfaceC8830wr1) {
        C7490rr1 c7490rr1;
        String str3 = AbstractC7404rY0.j() ? "debug" : "check";
        if (interfaceC8830wr1 instanceof C8562vr1) {
            C8562vr1 c8562vr1 = (C8562vr1) interfaceC8830wr1;
            c7490rr1 = new C7490rr1(str2, p(), true, c8562vr1.a, c8562vr1.b, System.currentTimeMillis(), c8562vr1.c, str3);
        } else if (interfaceC8830wr1 instanceof C8294ur1) {
            C8294ur1 c8294ur1 = (C8294ur1) interfaceC8830wr1;
            c7490rr1 = new C7490rr1(str2, p(), false, c8294ur1.a, c8294ur1.b, System.currentTimeMillis(), c8294ur1.c, str3);
        } else if (!(interfaceC8830wr1 instanceof C8026tr1)) {
            if (!(interfaceC8830wr1 instanceof C7758sr1)) {
                throw new C6288nN();
            }
            return;
        } else {
            C8026tr1 c8026tr1 = (C8026tr1) interfaceC8830wr1;
            c7490rr1 = new C7490rr1(str2, p(), false, c8026tr1.a, c8026tr1.b, System.currentTimeMillis(), c8026tr1.c, str3);
        }
        AbstractC0094Ax.d(0, context, "ondevice_voice").putString(AbstractC1329Mu.h("speed.", str), c7490rr1.a + "|" + c7490rr1.b + "|" + (c7490rr1.c ? 1 : 0) + "|" + Math.round(c7490rr1.d * 1000.0d) + "|" + c7490rr1.e + "|" + c7490rr1.f + "|" + c7490rr1.g + "|" + c7490rr1.h).apply();
    }

    public static InterfaceC8830wr1 T(Context context, String str, String str2) {
        int iP = p();
        C7490rr1 c7490rr1C0 = c0(context, str);
        InterfaceC8830wr1 interfaceC8830wr1B0 = b0(c7490rr1C0, str2, iP, AbstractC7404rY0.j());
        if (interfaceC8830wr1B0 == null) {
            return null;
        }
        return C(interfaceC8830wr1B0, AbstractC2894ag3.b(c7490rr1C0 != null ? c7490rr1C0.h : null, "session"));
    }

    public static AbstractC4227ff3 U(String str, C7606sH2 c7606sH2) {
        byte[] bArrCopyOf;
        C7225qs c7225qsX;
        SecureRandom secureRandom = new SecureRandom();
        boolean zO = AbstractC8011tn2.o(str);
        C6421ns c6421ns = C6421ns.a;
        if (zO) {
            return c6421ns;
        }
        C9431z6 c9431z6 = null;
        if (c7606sH2.f) {
            bArrCopyOf = null;
        } else {
            byte[] bArr = c7606sH2.c;
            bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        }
        if (bArrCopyOf != null) {
            AbstractC8136uG0 abstractC8136uG0C = AbstractC8404vG0.c(str, bArrCopyOf);
            if (abstractC8136uG0C instanceof C7868tG0) {
                Iterator it = c7606sH2.e().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c9431z6 = new C9431z6(abstractC8136uG0C, false);
                        break;
                    }
                    AbstractC8136uG0 abstractC8136uG0C2 = AbstractC8404vG0.c(str, (byte[]) it.next());
                    if (abstractC8136uG0C2 instanceof C7600sG0) {
                        c9431z6 = new C9431z6(abstractC8136uG0C2, true);
                        break;
                    }
                }
            } else {
                c9431z6 = new C9431z6(abstractC8136uG0C, false);
            }
        }
        if (c9431z6 == null) {
            return c6421ns;
        }
        AbstractC8136uG0 abstractC8136uG0 = (AbstractC8136uG0) c9431z6.b;
        if (abstractC8136uG0 instanceof C7600sG0) {
            return (c9431z6.a && (c7225qsX = X(((C7600sG0) abstractC8136uG0).a, c7606sH2, secureRandom)) != null) ? new C6689os(c7225qsX) : c6421ns;
        }
        return new C6957ps(abstractC8136uG0);
    }

    public static double V(InterfaceC8830wr1 interfaceC8830wr1) {
        if (interfaceC8830wr1 instanceof C8562vr1) {
            return ((C8562vr1) interfaceC8830wr1).a;
        }
        if (interfaceC8830wr1 instanceof C8294ur1) {
            return ((C8294ur1) interfaceC8830wr1).a;
        }
        if (interfaceC8830wr1 instanceof C8026tr1) {
            return ((C8026tr1) interfaceC8830wr1).a;
        }
        if (interfaceC8830wr1 instanceof C7758sr1) {
            return Double.MAX_VALUE;
        }
        throw new C6288nN();
    }

    public static C7225qs X(String str, C7606sH2 c7606sH2, SecureRandom secureRandom) {
        byte[] bArrCopyOf;
        String str2;
        Object nu1;
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', '\'', '`');
        if (strT0.length() == 0) {
            return null;
        }
        if (c7606sH2.f) {
            bArrCopyOf = null;
        } else {
            byte[] bArr = c7606sH2.c;
            bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        }
        if (bArrCopyOf == null) {
            return null;
        }
        byte[] bArr2 = AbstractC8404vG0.a;
        if (strT0.length() != 0 && bArrCopyOf.length == 32) {
            try {
                byte[] bArr3 = new byte[12];
                secureRandom.nextBytes(bArr3);
                byte[] bArr4 = new byte[5];
                bArr4[0] = 1;
                byte[] bArr5 = AbstractC8404vG0.a;
                AbstractC0450Ei.p(AbstractC8404vG0.a(bArrCopyOf, bArr5, AbstractC8404vG0.c, 4), bArr4, 1, 0, 0, 12);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, new SecretKeySpec(AbstractC8404vG0.a(bArrCopyOf, bArr5, AbstractC8404vG0.b, 32), "AES"), new GCMParameterSpec(128, bArr3));
                cipher.updateAAD(bArr4);
                nu1 = Base64.getEncoder().encodeToString(AbstractC0450Ei.I(AbstractC0450Ei.I(bArr4, bArr3), cipher.doFinal(strT0.getBytes(SD.a))));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            str2 = (String) nu1;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        AbstractC8136uG0 abstractC8136uG0C = AbstractC8404vG0.c(str2, bArrCopyOf);
        if ((abstractC8136uG0C instanceof C7600sG0) && AbstractC2894ag3.b(((C7600sG0) abstractC8136uG0C).a, strT0)) {
            return new C7225qs(str2, AbstractC5868ln2.q0(4, strT0));
        }
        return null;
    }

    public static String Z(String str, String str2) {
        String string = AbstractC5868ln2.s0(str2).toString();
        if (string.length() == 0) {
            string = "Boss";
        }
        String string2 = AbstractC5868ln2.s0(str).toString();
        if (string2.length() == 0) {
            string2 = "{name} abhi drive kar rahe hain, isliye call nahi utha paye. Free hote hi call back karenge. - Maya (auto reply)";
        }
        String string3 = AbstractC5868ln2.s0(AbstractC8011tn2.r(string2, "{name}", string, false)).toString();
        String strConcat = AbstractC5868ln2.x(string3, "- Maya (auto reply)", true) ? string3 : string3.concat(" - Maya (auto reply)");
        return strConcat.length() <= 320 ? strConcat : AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(297, string3)).toString(), "... - Maya (auto reply)");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String a0() {
        String str = c0;
        switch (str.hashCode()) {
            case -1281977283:
                if (str.equals("failed")) {
                    return AbstractC1329Mu.h("Pichhla script nahi ban paaya", AbstractC8011tn2.o(h0) ^ true ? " — ".concat(h0) : ".");
                }
                return "Abhi tak koi video script nahi banayi.";
            case 3089282:
                if (str.equals("done")) {
                    C4801ho1 c4801ho1 = g0;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Script ready hai: \"" + e0 + "\" (~");
                    sb.append(H());
                    sb.append(" shabd).\n");
                    if (c4801ho1 == null) {
                        sb.append("Notes app me abhi nahi gaya.");
                    } else if (c4801ho1.a) {
                        sb.append(c4801ho1.d);
                    } else {
                        sb.append("Notes app me nahi likh paayi — ");
                        sb.append(c4801ho1.d);
                        sb.append(" Phone unlock karke 'notes me likh do' bolo.");
                    }
                    sb.append("\n\nScript ki shuruaat:\n");
                    sb.append(AbstractC5868ln2.p0(400, f0));
                    return sb.toString();
                }
                return "Abhi tak koi video script nahi banayi.";
            case 476588369:
                if (str.equals("cancelled")) {
                    return "Pichhla script cancel kar diya tha.";
                }
                return "Abhi tak koi video script nahi banayi.";
            case 1550783935:
                if (str.equals("running")) {
                    return AbstractC1258Mc0.j("Script pe kaam chal raha hai: \"", e0, "\"", AbstractC8011tn2.o(h0) ^ true ? AbstractC6079mb1.e(" — ", h0, ".") : ".");
                }
                return "Abhi tak koi video script nahi banayi.";
            default:
                return "Abhi tak koi video script nahi banayi.";
        }
    }

    public static InterfaceC8830wr1 b0(C7490rr1 c7490rr1, String str, int i, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c7490rr1 == null || !AbstractC2894ag3.b(c7490rr1.a, str) || AbstractC2894ag3.b(c7490rr1.h, "debug") != z) {
            return null;
        }
        boolean z2 = c7490rr1.c;
        if (!z2 && jCurrentTimeMillis - c7490rr1.f > 86400000) {
            return null;
        }
        if (z2) {
            double d = c7490rr1.d;
            if (d <= 0.55d) {
                return z2 ? new C8562vr1(d, c7490rr1.e, c7490rr1.g) : new C8294ur1(d, c7490rr1.e, c7490rr1.g);
            }
        }
        if (c7490rr1.b == i) {
            return new C8294ur1(c7490rr1.d, c7490rr1.e, c7490rr1.g);
        }
        return null;
    }

    public static C7490rr1 c0(Context context, String str) {
        return AbstractC3018b83.a(context.getApplicationContext().getSharedPreferences("ondevice_voice", 0).getString("speed.".concat(str), null));
    }

    public static String d0(EnumC4438gT enumC4438gT) {
        int iOrdinal = enumC4438gT.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return "3 to 5";
        }
        if (iOrdinal != 3) {
            return iOrdinal != 4 ? "6 to 10" : "none";
        }
        return "1 to 2";
    }

    public static ArrayList g0(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iK = AbstractC5868ln2.K(str, '&', i, false, 4);
            if (iK == -1) {
                iK = str.length();
            }
            int iK2 = AbstractC5868ln2.K(str, '=', i, false, 4);
            if (iK2 == -1 || iK2 > iK) {
                arrayList.add(str.substring(i, iK));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iK2));
                arrayList.add(str.substring(iK2 + 1, iK));
            }
            i = iK + 1;
        }
        return arrayList;
    }

    public static synchronized void h0() {
        if (P == null) {
            P = new C8770wd3(0);
        }
    }

    public static final GU1 n(GU1 gu1) {
        if ((gu1 != null ? gu1.U : null) == null) {
            return gu1;
        }
        FU1 fu1D = gu1.d();
        fu1D.g = null;
        return fu1D.a();
    }

    public static int p() {
        Object nu1;
        try {
            nu1 = 262;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = 0;
        }
        return ((Number) nu1).intValue();
    }

    public static String q(DW0 dw0, String str) {
        String strC;
        if (!AbstractC8011tn2.o(dw0.g)) {
            C3302cC2 c3302cC2 = C3302cC2.a;
            strC = C3302cC2.c("contentBudgetLine", new C5911ly1("budget", dw0.g));
            if (strC == null) {
                return "";
            }
        } else {
            C3302cC2 c3302cC3 = C3302cC2.a;
            strC = C3302cC2.c(str, new C5911ly1[0]);
            if (strC == null) {
                return "";
            }
        }
        return strC;
    }

    public static C4706hT r(DW0 dw0, C5625ku c5625ku, int i, int i2, List list) {
        List listC;
        String strC;
        String strC2;
        if (c5625ku == null || (listC = c5625ku.c()) == null) {
            listC = C5625ku.r;
        }
        String strQ = AbstractC6552oM.Q(listC, ", ", null, null, null, 62);
        String strQ2 = AbstractC6552oM.Q(c5625ku != null ? c5625ku.d() : Collections.singletonList("instagram"), ", ", null, null, null, 62);
        int i3 = (i * 7) + 1;
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strQ3 = Q(C3302cC2.c("contentSystem", new C5911ly1("brief", AbstractC5833lf3.b(c5625ku))), "contentFormat");
        C3302cC2 c3302cC3 = C3302cC2.a;
        C5911ly1 c5911ly1 = new C5911ly1("first", String.valueOf(i3));
        C5911ly1 c5911ly2 = new C5911ly1("last", String.valueOf((i3 + i2) - 1));
        String str = dw0.b;
        String str2 = "";
        if (!(!AbstractC8011tn2.o(str)) || (strC = C3302cC2.c("contentCalendarFocus", new C5911ly1("topic", str))) == null) {
            strC = "";
        }
        C5911ly1 c5911ly3 = new C5911ly1("focus", strC);
        C5911ly1 c5911ly4 = new C5911ly1("count", String.valueOf(i2));
        C5911ly1 c5911ly5 = new C5911ly1("platforms", strQ2);
        C5911ly1 c5911ly6 = new C5911ly1("pillars", strQ);
        if (!list.isEmpty() && (strC2 = C3302cC2.c("contentCalendarAvoid", new C5911ly1("titles", AbstractC6552oM.Q(AbstractC6552oM.m0(30, list), "; ", null, null, WR.X, 30)))) != null) {
            str2 = strC2;
        }
        return R(strQ3, C3302cC2.c("contentCalendarUser", c5911ly1, c5911ly2, c5911ly3, c5911ly4, c5911ly5, c5911ly6, new C5911ly1("avoid", str2)));
    }

    public static String s(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) {
        int i4 = 0;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z5 = (i3 & 8) != 0 ? false : z;
        boolean z6 = (i3 & 16) != 0 ? false : z2;
        boolean z7 = (i3 & 32) != 0 ? false : z3;
        boolean z8 = (i3 & 64) != 0 ? false : z4;
        int iCharCount = i5;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i6 = 32;
            int i7 = 43;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z8) || AbstractC5868ln2.y(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z5 || (z6 && !J(iCharCount, str, length)))) || (iCodePointAt == 43 && z7)))) {
                C0702Gt c0702Gt = new C0702Gt();
                c0702Gt.u0(i5, str, iCharCount);
                C0702Gt c0702Gt2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z5 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == i7 && z7) {
                            String str3 = z5 ? "+" : "%2B";
                            c0702Gt.u0(i4, str3, str3.length());
                        } else {
                            if (iCodePointAt2 >= i6 && iCodePointAt2 != 127) {
                                if ((iCodePointAt2 < 128 || z8) && !AbstractC5868ln2.y(str2, (char) iCodePointAt2) && (iCodePointAt2 != 37 || (z5 && (!z6 || J(iCharCount, str, length))))) {
                                    c0702Gt.w0(iCodePointAt2);
                                }
                            }
                            if (c0702Gt2 == null) {
                                c0702Gt2 = new C0702Gt();
                            }
                            c0702Gt2.w0(iCodePointAt2);
                            while (!c0702Gt2.I()) {
                                byte b = c0702Gt2.readByte();
                                c0702Gt.f0(37);
                                char[] cArr = C5354jt0.k;
                                c0702Gt.f0(cArr[((b & 255) >> 4) & 15]);
                                c0702Gt.f0(cArr[b & 15]);
                            }
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i4 = 0;
                    i6 = 32;
                    i7 = 43;
                }
                return c0702Gt.Q();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i5, length);
    }

    public static boolean u(YJ yj, String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        if (lowerCase.length() == 0 || lowerCase.equals(AbstractC5868ln2.s0(yj.a).toString().toLowerCase(locale))) {
            return true;
        }
        if (lowerCase.length() > 60) {
            return false;
        }
        List list = YJ.e;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int v(Boolean bool) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C4873i5 c4873i5 = W;
        synchronized (c4873i5) {
            if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                return 2;
            }
            long j = c4873i5.a;
            if (j > 0) {
                long j2 = jCurrentTimeMillis - j;
                if (0 <= j2 && j2 < 60000) {
                    return 3;
                }
            }
            c4873i5.a = jCurrentTimeMillis;
            return 1;
        }
    }

    public static ArrayList w(HashMap map, float f, float f2) {
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int[] iArr = l0;
        int i = 0;
        while (true) {
            float f3 = 0.0f;
            if (i >= 3) {
                break;
            }
            int i2 = iArr[i];
            C5799lY2 c5799lY2 = (C5799lY2) map.get(Integer.valueOf(i2));
            if (c5799lY2 != null) {
                int i3 = 640 / i2;
                float[] fArr2 = c5799lY2.a;
                int length = fArr2.length;
                float[] fArr3 = c5799lY2.b;
                int iMin = Math.min(length, fArr3.length);
                int i4 = 0;
                while (i4 < iMin) {
                    float fSqrt = (float) Math.sqrt(AbstractC9316yf3.h(fArr3[i4], f3, 1.0f) * AbstractC9316yf3.h(fArr2[i4], f3, 1.0f));
                    if (fSqrt >= f2) {
                        float f4 = i4 % i3;
                        int i5 = i4 * 4;
                        float[] fArr4 = c5799lY2.c;
                        float f5 = i2;
                        float f6 = (f4 + fArr4[i5]) * f5;
                        float f7 = i4 / i3;
                        float f8 = (f7 + fArr4[i5 + 1]) * f5;
                        float fExp = ((float) Math.exp(fArr4[i5 + 2])) * f5;
                        float fExp2 = ((float) Math.exp(fArr4[i5 + 3])) * f5;
                        float[] fArr5 = new float[10];
                        int i6 = 0;
                        while (i6 < 5) {
                            int i7 = i6 * 2;
                            int i8 = (i4 * 10) + i7;
                            float[] fArr6 = fArr2;
                            float[] fArr7 = c5799lY2.d;
                            fArr5[i7] = ((fArr7[i8] + f4) * f5) / f;
                            fArr5[i7 + 1] = ((fArr7[i8 + 1] + f7) * f5) / f;
                            i6++;
                            fArr2 = fArr6;
                        }
                        fArr = fArr2;
                        arrayList.add(new N90(fSqrt, (f6 - (fExp / 2.0f)) / f, (f8 - (fExp2 / 2.0f)) / f, fExp / f, fExp2 / f, fArr5));
                    } else {
                        fArr = fArr2;
                    }
                    i4++;
                    iArr = iArr;
                    i3 = i3;
                    i2 = i2;
                    fArr2 = fArr;
                    f3 = 0.0f;
                }
            }
            i++;
            iArr = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        for (N90 n90 : AbstractC6552oM.k0(arrayList, new C4189fX2(2))) {
            if (arrayList2.isEmpty()) {
                arrayList2.add(n90);
            } else {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        N90 n91 = (N90) it.next();
                        float f9 = n91.b;
                        float f10 = n91.d;
                        float f11 = n90.b;
                        float f12 = n90.d;
                        float fMax = Math.max(0.0f, Math.min(f9 + f10, f11 + f12) - Math.max(f9, f11));
                        float f13 = n91.c;
                        float f14 = n91.e;
                        float f15 = n90.c;
                        float f16 = n90.e;
                        float fMax2 = Math.max(0.0f, Math.min(f13 + f14, f15 + f16) - Math.max(f13, f15)) * fMax;
                        float f17 = ((f12 * f16) + (f10 * f14)) - fMax2;
                        if ((f17 <= 0.0f ? 0.0f : fMax2 / f17) > 0.3f) {
                        }
                    } else {
                        arrayList2.add(n90);
                    }
                }
            }
            if (arrayList2.size() >= 20) {
                break;
            }
        }
        return arrayList2;
    }

    public static String y(DW0 dw0) {
        int i = dw0.f;
        if (i <= 0) {
            return "";
        }
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c("contentDurationLine", new C5911ly1("days", String.valueOf(i)));
        return strC == null ? "" : strC;
    }

    public static String z(S60 s60) {
        if (s60 instanceof R60) {
            return ((R60) s60).a.h;
        }
        if (!(s60 instanceof Q60)) {
            throw new C6288nN();
        }
        C7325rE1 c7325rE1 = ((Q60) s60).a;
        return "plain-" + c7325rE1.g + "-" + c7325rE1.c.size();
    }

    public C9169y70 E(Context context) {
        C9169y70 c9169y70 = C9169y70.i;
        if (c9169y70 == null) {
            synchronized (this) {
                c9169y70 = C9169y70.i;
                if (c9169y70 == null) {
                    c9169y70 = new C9169y70(context.getApplicationContext());
                    C9169y70.i = c9169y70;
                }
            }
        }
        return c9169y70;
    }

    public C6887pc0 F(Context context) {
        C6887pc0 c6887pc0 = C6887pc0.f;
        if (c6887pc0 == null) {
            synchronized (this) {
                c6887pc0 = C6887pc0.f;
                if (c6887pc0 == null) {
                    c6887pc0 = new C6887pc0(context.getApplicationContext());
                    C6887pc0.f = c6887pc0;
                }
            }
        }
        return c6887pc0;
    }

    public Signature[] G(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object L(N60 n60, S60 s60, Object obj, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        C9366yr1 c9366yr1;
        if (interfaceC4174fU instanceof C9366yr1) {
            c9366yr1 = (C9366yr1) interfaceC4174fU;
            int i = c9366yr1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9366yr1.T = i - Integer.MIN_VALUE;
            } else {
                c9366yr1 = new C9366yr1(this, interfaceC4174fU);
            }
        } else {
            c9366yr1 = new C9366yr1(this, interfaceC4174fU);
        }
        C9366yr1 c9366yr2 = c9366yr1;
        Object objJ = c9366yr2.R;
        XU xu = XU.O;
        int i2 = c9366yr2.T;
        if (i2 == 0) {
            Gg3.i(objJ);
            D7 d7 = new D7(9, interfaceC0035Ai0);
            c9366yr2.T = 1;
            objJ = ((C7345rJ1) n60).j(s60, obj, 45000L, 20000L, d7, c9366yr2);
            if (objJ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objJ);
        }
        M60 m60 = (M60) objJ;
        if (m60 instanceof K60) {
            return (InterfaceC8830wr1) ((K60) m60).a;
        }
        if (AbstractC2894ag3.b(m60, J60.a)) {
            return new C7758sr1("the voice did not load in 45 s", null);
        }
        if (!(m60 instanceof L60)) {
            throw new C6288nN();
        }
        L60 l60 = (L60) m60;
        return new C7758sr1(l60.a.b(), l60.a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9 A[Catch: all -> 0x0052, Exception -> 0x010a, TryCatch #0 {all -> 0x0052, blocks: (B:16:0x004d, B:49:0x00e2, B:59:0x010a, B:21:0x005a, B:40:0x00c5, B:42:0x00c9, B:44:0x00cf), top: B:73:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [int] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r11v0, types: [kl2] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r11v28, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v7, types: [lQ1] */
    public Object W(Context context, C5592kl2 c5592kl2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        PD2 pd2;
        final String str;
        Object objJ;
        final C5766lQ1 c5766lQ1;
        C5766lQ1 c5766lQ2;
        Boolean bool;
        ?? BooleanValue;
        ?? r10;
        Boolean boolValueOf;
        TextToSpeech textToSpeech;
        PU puB;
        QD2 qd2;
        if (interfaceC4174fU instanceof PD2) {
            pd2 = (PD2) interfaceC4174fU;
            int i = pd2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                pd2.W = i - Integer.MIN_VALUE;
            } else {
                pd2 = new PD2(this, interfaceC4174fU);
            }
        } else {
            pd2 = new PD2(this, interfaceC4174fU);
        }
        Object objQ = pd2.U;
        XU xu = XU.O;
        try {
            try {
                switch (pd2.W) {
                    case 0:
                        Gg3.i(objQ);
                        str = c5592kl2.a;
                        if (AbstractC8011tn2.o(str)) {
                            return Boolean.FALSE;
                        }
                        C0673Gl2 c0673Gl2 = C0673Gl2.a;
                        pd2.R = context;
                        pd2.S = str;
                        pd2.W = 1;
                        objJ = C0673Gl2.j(context, c5592kl2, 4000L, pd2);
                        if (objJ == xu) {
                            return xu;
                        }
                        if (((Boolean) objJ).booleanValue()) {
                            return Boolean.TRUE;
                        }
                        final C4682hN c4682hNA = Th3.a();
                        c5766lQ1 = new C5766lQ1();
                        try {
                            c5766lQ1.O = new TextToSpeech(context.getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: OD2
                                @Override // android.speech.tts.TextToSpeech.OnInitListener
                                public final void onInit(int i2) {
                                    Object next;
                                    Object nu1;
                                    Object nu2;
                                    int iIntValue;
                                    TextToSpeech textToSpeech2 = (TextToSpeech) c5766lQ1.O;
                                    InterfaceC4414gN interfaceC4414gN = c4682hNA;
                                    if (i2 != 0 || textToSpeech2 == null) {
                                        ((C4682hN) interfaceC4414gN).j0(Boolean.FALSE);
                                        return;
                                    }
                                    textToSpeech2.setAudioAttributes(new AudioAttributes.Builder().setUsage(4).setContentType(1).build());
                                    Iterator it = AbstractC6820pM.i(new Locale("en", "IN"), Locale.UK, Locale.US).iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                        try {
                                            nu2 = Integer.valueOf(textToSpeech2.isLanguageAvailable((Locale) next));
                                        } catch (Throwable th) {
                                            nu2 = new NU1(th);
                                        }
                                        if (nu2 instanceof NU1) {
                                            nu2 = -2;
                                        }
                                        iIntValue = ((Number) nu2).intValue();
                                        if (iIntValue == 0 || iIntValue == 1) {
                                            break;
                                        }
                                    } while (iIntValue != 2);
                                    Locale locale = (Locale) next;
                                    if (locale != null) {
                                        try {
                                            textToSpeech2.setLanguage(locale);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    try {
                                        nu1 = textToSpeech2.getVoices();
                                    } catch (Throwable th2) {
                                        nu1 = new NU1(th2);
                                    }
                                    if (nu1 instanceof NU1) {
                                        nu1 = null;
                                    }
                                    Set set = (Set) nu1;
                                    if (set != null) {
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj : set) {
                                            Voice voice = (Voice) obj;
                                            Locale locale2 = voice.getLocale();
                                            if (AbstractC2894ag3.b(locale2 != null ? locale2.getLanguage() : null, "en") && !voice.isNetworkConnectionRequired()) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        Voice voice2 = (Voice) AbstractC6552oM.X(arrayList, B52.b(C2288Vz2.i0, C2288Vz2.j0));
                                        if (voice2 != null) {
                                            try {
                                                textToSpeech2.setVoice(voice2);
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                    }
                                    textToSpeech2.setOnUtteranceProgressListener(new N70((C4682hN) interfaceC4414gN, 1));
                                    textToSpeech2.speak(str, 0, new Bundle(), "maya_touch_guard");
                                }
                            });
                            RD2 rd2 = new RD2(c4682hNA, null);
                            pd2.R = c5766lQ1;
                            pd2.S = null;
                            pd2.W = 2;
                            objQ = AbstractC6885pb3.q(12000L, rd2, pd2);
                            if (objQ == xu) {
                                return xu;
                            }
                            c5766lQ2 = c5766lQ1;
                            bool = (Boolean) objQ;
                            if (bool != null) {
                                BooleanValue = bool.booleanValue();
                            } else {
                                BooleanValue = 0;
                            }
                            pd2.R = c5766lQ2;
                            pd2.T = BooleanValue;
                            pd2.W = 3;
                            r10 = BooleanValue;
                            c5592kl2 = c5766lQ2;
                            if (R03.b(350L, pd2) == xu) {
                                return xu;
                            }
                            boolValueOf = Boolean.valueOf(r10 != 0);
                            textToSpeech = (TextToSpeech) c5592kl2.O;
                            if (textToSpeech != null) {
                                return boolValueOf;
                            }
                            puB = AbstractC1743Qt1.b(C1303Mn1.P, AbstractC5651l00.b);
                            qd2 = new QD2(textToSpeech, null);
                            pd2.R = boolValueOf;
                            pd2.W = 4;
                            if (AbstractC5030if3.h(puB, qd2, pd2) == xu) {
                                return xu;
                            }
                            return boolValueOf;
                        } catch (Exception unused) {
                            c5592kl2 = c5766lQ1;
                            Boolean bool2 = Boolean.FALSE;
                            TextToSpeech textToSpeech2 = (TextToSpeech) c5592kl2.O;
                            if (textToSpeech2 == null) {
                                return bool2;
                            }
                            PU puB2 = AbstractC1743Qt1.b(C1303Mn1.P, AbstractC5651l00.b);
                            QD2 qd3 = new QD2(textToSpeech2, null);
                            pd2.R = bool2;
                            pd2.S = null;
                            pd2.W = 5;
                            return AbstractC5030if3.h(puB2, qd3, pd2) == xu ? xu : bool2;
                        } catch (Throwable th) {
                            th = th;
                            c5592kl2 = c5766lQ1;
                            TextToSpeech textToSpeech3 = (TextToSpeech) c5592kl2.O;
                            if (textToSpeech3 == null) {
                                throw th;
                            }
                            PU puB3 = AbstractC1743Qt1.b(C1303Mn1.P, AbstractC5651l00.b);
                            QD2 qd4 = new QD2(textToSpeech3, null);
                            pd2.R = th;
                            pd2.S = null;
                            pd2.W = 6;
                            if (AbstractC5030if3.h(puB3, qd4, pd2) == xu) {
                                return xu;
                            }
                            throw th;
                        }
                    case 1:
                        String str2 = pd2.S;
                        Context context2 = (Context) pd2.R;
                        Gg3.i(objQ);
                        str = str2;
                        context = context2;
                        objJ = objQ;
                        if (((Boolean) objJ).booleanValue()) {
                            return Boolean.TRUE;
                        }
                        final C4682hN c4682hNA2 = Th3.a();
                        c5766lQ1 = new C5766lQ1();
                        c5766lQ1.O = new TextToSpeech(context.getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: OD2
                            @Override // android.speech.tts.TextToSpeech.OnInitListener
                            public final void onInit(int i2) {
                                Object next;
                                Object nu1;
                                Object nu2;
                                int iIntValue;
                                TextToSpeech textToSpeech4 = (TextToSpeech) c5766lQ1.O;
                                InterfaceC4414gN interfaceC4414gN = c4682hNA2;
                                if (i2 != 0 || textToSpeech4 == null) {
                                    ((C4682hN) interfaceC4414gN).j0(Boolean.FALSE);
                                    return;
                                }
                                textToSpeech4.setAudioAttributes(new AudioAttributes.Builder().setUsage(4).setContentType(1).build());
                                Iterator it = AbstractC6820pM.i(new Locale("en", "IN"), Locale.UK, Locale.US).iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    try {
                                        nu2 = Integer.valueOf(textToSpeech4.isLanguageAvailable((Locale) next));
                                    } catch (Throwable th2) {
                                        nu2 = new NU1(th2);
                                    }
                                    if (nu2 instanceof NU1) {
                                        nu2 = -2;
                                    }
                                    iIntValue = ((Number) nu2).intValue();
                                    if (iIntValue == 0 || iIntValue == 1) {
                                        break;
                                    }
                                } while (iIntValue != 2);
                                Locale locale = (Locale) next;
                                if (locale != null) {
                                    try {
                                        textToSpeech4.setLanguage(locale);
                                    } catch (Throwable unused2) {
                                    }
                                }
                                try {
                                    nu1 = textToSpeech4.getVoices();
                                } catch (Throwable th3) {
                                    nu1 = new NU1(th3);
                                }
                                if (nu1 instanceof NU1) {
                                    nu1 = null;
                                }
                                Set set = (Set) nu1;
                                if (set != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : set) {
                                        Voice voice = (Voice) obj;
                                        Locale locale2 = voice.getLocale();
                                        if (AbstractC2894ag3.b(locale2 != null ? locale2.getLanguage() : null, "en") && !voice.isNetworkConnectionRequired()) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    Voice voice2 = (Voice) AbstractC6552oM.X(arrayList, B52.b(C2288Vz2.i0, C2288Vz2.j0));
                                    if (voice2 != null) {
                                        try {
                                            textToSpeech4.setVoice(voice2);
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                }
                                textToSpeech4.setOnUtteranceProgressListener(new N70((C4682hN) interfaceC4414gN, 1));
                                textToSpeech4.speak(str, 0, new Bundle(), "maya_touch_guard");
                            }
                        });
                        RD2 rd3 = new RD2(c4682hNA2, null);
                        pd2.R = c5766lQ1;
                        pd2.S = null;
                        pd2.W = 2;
                        objQ = AbstractC6885pb3.q(12000L, rd3, pd2);
                        if (objQ == xu) {
                            return xu;
                        }
                        c5766lQ2 = c5766lQ1;
                        bool = (Boolean) objQ;
                        if (bool != null) {
                            BooleanValue = bool.booleanValue();
                        } else {
                            BooleanValue = 0;
                        }
                        pd2.R = c5766lQ2;
                        pd2.T = BooleanValue;
                        pd2.W = 3;
                        r10 = BooleanValue;
                        c5592kl2 = c5766lQ2;
                        if (R03.b(350L, pd2) == xu) {
                            return xu;
                        }
                        boolValueOf = Boolean.valueOf(r10 != 0);
                        textToSpeech = (TextToSpeech) c5592kl2.O;
                        if (textToSpeech != null) {
                            return boolValueOf;
                        }
                        puB = AbstractC1743Qt1.b(C1303Mn1.P, AbstractC5651l00.b);
                        qd2 = new QD2(textToSpeech, null);
                        pd2.R = boolValueOf;
                        pd2.W = 4;
                        if (AbstractC5030if3.h(puB, qd2, pd2) == xu) {
                            return xu;
                        }
                        return boolValueOf;
                    case 2:
                        C5766lQ1 c5766lQ3 = (C5766lQ1) pd2.R;
                        Gg3.i(objQ);
                        c5766lQ2 = c5766lQ3;
                        bool = (Boolean) objQ;
                        if (bool != null) {
                            BooleanValue = bool.booleanValue();
                        } else {
                            BooleanValue = 0;
                        }
                        pd2.R = c5766lQ2;
                        pd2.T = BooleanValue;
                        pd2.W = 3;
                        r10 = BooleanValue;
                        c5592kl2 = c5766lQ2;
                        if (R03.b(350L, pd2) == xu) {
                            return xu;
                        }
                        boolValueOf = Boolean.valueOf(r10 != 0);
                        textToSpeech = (TextToSpeech) c5592kl2.O;
                        if (textToSpeech != null) {
                            return boolValueOf;
                        }
                        puB = AbstractC1743Qt1.b(C1303Mn1.P, AbstractC5651l00.b);
                        qd2 = new QD2(textToSpeech, null);
                        pd2.R = boolValueOf;
                        pd2.W = 4;
                        if (AbstractC5030if3.h(puB, qd2, pd2) == xu) {
                            return xu;
                        }
                        return boolValueOf;
                    case 3:
                        int i2 = pd2.T;
                        C5766lQ1 c5766lQ4 = (C5766lQ1) pd2.R;
                        Gg3.i(objQ);
                        r10 = i2;
                        c5592kl2 = c5766lQ4;
                        boolValueOf = Boolean.valueOf(r10 != 0);
                        textToSpeech = (TextToSpeech) c5592kl2.O;
                        if (textToSpeech != null) {
                            return boolValueOf;
                        }
                        puB = AbstractC1743Qt1.b(C1303Mn1.P, AbstractC5651l00.b);
                        qd2 = new QD2(textToSpeech, null);
                        pd2.R = boolValueOf;
                        pd2.W = 4;
                        if (AbstractC5030if3.h(puB, qd2, pd2) == xu) {
                            return xu;
                        }
                        return boolValueOf;
                    case 4:
                        Boolean bool3 = (Boolean) pd2.R;
                        Gg3.i(objQ);
                        return bool3;
                    case 5:
                        Boolean bool4 = (Boolean) pd2.R;
                        Gg3.i(objQ);
                        return bool4;
                    case 6:
                        Throwable th2 = (Throwable) pd2.R;
                        Gg3.i(objQ);
                        throw th2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a6 -> B:29:0x00a9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object Y(android.content.Context r9, int r10, defpackage.InterfaceC4174fU r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.HG
            if (r0 == 0) goto L13
            r0 = r11
            HG r0 = (defpackage.HG) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            HG r0 = new HG
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            java.lang.String r3 = "chess"
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            int r9 = r0.T
            int r10 = r0.S
            rE0 r2 = r0.R
            defpackage.Gg3.i(r11)
            goto La9
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            defpackage.Gg3.i(r11)
            Yl2 r11 = defpackage.C9203yF.f
            java.lang.Object r2 = r11.getValue()
            ly1 r2 = (defpackage.C5911ly1) r2
            java.lang.Object r2 = r2.O
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r2 = r2 + r4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            ly1 r5 = new ly1
            r5.<init>(r2, r10)
            r10 = 0
            r11.j(r10, r5)
            rE0 r11 = com.getmaya.android.MainActivity.n0
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L6e
            java.lang.String r2 = com.getmaya.android.MainActivity.r0
            boolean r2 = defpackage.AbstractC2894ag3.b(r2, r3)
            if (r2 == 0) goto L6e
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L6e:
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L7b
            Yl2 r9 = com.getmaya.android.MainActivity.p0
            r9.getClass()
            r9.j(r10, r3)
            goto L8f
        L7b:
            android.content.Intent r10 = new android.content.Intent     // Catch: java.lang.Throwable -> L8f
            java.lang.Class<com.getmaya.android.MainActivity> r2 = com.getmaya.android.MainActivity.class
            r10.<init>(r9, r2)     // Catch: java.lang.Throwable -> L8f
            r2 = 805306368(0x30000000, float:4.656613E-10)
            r10.addFlags(r2)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r2 = "open_route"
            r10.putExtra(r2, r3)     // Catch: java.lang.Throwable -> L8f
            r9.startActivity(r10)     // Catch: java.lang.Throwable -> L8f
        L8f:
            r9 = 30
            r10 = 0
            r2 = r11
            r7 = r10
            r10 = r9
            r9 = r7
        L96:
            if (r9 >= r10) goto Lbd
            r0.R = r2
            r0.S = r10
            r0.T = r9
            r0.W = r4
            r5 = 100
            java.lang.Object r11 = defpackage.R03.b(r5, r0)
            if (r11 != r1) goto La9
            return r1
        La9:
            r2.getClass()
            boolean r11 = com.getmaya.android.MainActivity.o0
            if (r11 == 0) goto Lbb
            java.lang.String r11 = com.getmaya.android.MainActivity.r0
            boolean r11 = defpackage.AbstractC2894ag3.b(r11, r3)
            if (r11 == 0) goto Lbb
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        Lbb:
            int r9 = r9 + r4
            goto L96
        Lbd:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8770wd3.Y(android.content.Context, int, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC0234Cg
    public EnumC0338Dg a() {
        return EnumC0338Dg.HELP_NOT_PRIVATE;
    }

    @Override // defpackage.FE2
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.InterfaceC1484Og2
    public boolean c(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.InterfaceC0234Cg
    public boolean d() {
        return false;
    }

    @Override // defpackage.InterfaceC6312nT
    public long e(long j, long j2) {
        float fMax = Math.max(C2088Ub2.d(j2) / C2088Ub2.d(j), C2088Ub2.b(j2) / C2088Ub2.b(j));
        return AbstractC4773hh3.a(fMax, fMax);
    }

    public synchronized Ve3 e0(long j, long j2) {
        Ve3 c7617sK1;
        try {
            C7082qK1 c7082qK1 = a0;
            if (c7082qK1 == null) {
                c7617sK1 = C7885tK1.a;
            } else if (j - c7082qK1.c > 300000) {
                c7617sK1 = C7349rK1.a;
            } else {
                c7617sK1 = j2 <= c7082qK1.d ? C8153uK1.a : new C7617sK1(c7082qK1);
            }
            if ((c7617sK1 instanceof C7617sK1) || (c7617sK1 instanceof C7349rK1)) {
                a0 = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c7617sK1;
    }

    @Override // defpackage.InterfaceC4508gi1
    public Object f(HM1 hm1) {
        return hm1.a.a();
    }

    public AW2 f0(Context context) {
        AW2 aw2 = U;
        if (aw2 == null) {
            synchronized (this) {
                aw2 = U;
                if (aw2 == null) {
                    aw2 = new AW2(new NY(context.getApplicationContext(), 9));
                    U = aw2;
                }
            }
        }
        return aw2;
    }

    @Override // defpackage.InterfaceC0234Cg
    public boolean g() {
        return false;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return AbstractC5421k73.b((Executor) c8890x5.h(new C3345cN1(InterfaceC6941po.class, Executor.class)));
    }

    @Override // defpackage.InterfaceC8398vE2
    public String i(short[] sArr) {
        return null;
    }

    @Override // defpackage.InterfaceC0234Cg
    public boolean j() {
        return false;
    }

    @Override // defpackage.InterfaceC1724Qo2
    public InterfaceC1828Ro2 k(C8819wo2 c8819wo2) {
        return new C8787wh0((Context) c8819wo2.c, (String) c8819wo2.d, (C0991Jn0) c8819wo2.e, c8819wo2.a, c8819wo2.b);
    }

    @Override // defpackage.InterfaceC8398vE2
    public boolean m() {
        return false;
    }

    @Override // defpackage.InterfaceC7451ri
    public void o(GY gy, int i, int[] iArr, int[] iArr2) {
        AbstractC8255ui.c(i, iArr, iArr2, false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public Object t(Context context, N60 n60, S60 s60, Object obj, InterfaceC4174fU interfaceC4174fU) {
        C9098xr1 c9098xr1;
        C8770wd3 c8770wd3;
        String str;
        String str2;
        InterfaceC8830wr1 c8026tr1;
        if (interfaceC4174fU instanceof C9098xr1) {
            c9098xr1 = (C9098xr1) interfaceC4174fU;
            int i = c9098xr1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9098xr1.X = i - Integer.MIN_VALUE;
            } else {
                c9098xr1 = new C9098xr1(this, interfaceC4174fU);
            }
        } else {
            c9098xr1 = new C9098xr1(this, interfaceC4174fU);
        }
        C9098xr1 c9098xr2 = c9098xr1;
        Object objL = c9098xr2.V;
        XU xu = XU.O;
        int i2 = c9098xr2.X;
        if (i2 == 0) {
            Gg3.i(objL);
            InterfaceC4013es1 interfaceC4013es1D = AbstractC3553d83.d(context);
            if (interfaceC4013es1D instanceof C3478cs1) {
                return new C7758sr1("not on this phone: ".concat(AbstractC6079mb1.m(((C3478cs1) interfaceC4013es1D).a).toLowerCase(Locale.ROOT)), null);
            }
            interfaceC4013es1D.equals(C3745ds1.a);
            c9098xr2.R = this;
            c9098xr2.S = context;
            c9098xr2.T = n60;
            c9098xr2.U = s60;
            c9098xr2.X = 1;
            objL = L(n60, s60, obj, C9634zr1.W, c9098xr2);
            if (objL == xu) {
                return xu;
            }
            c8770wd3 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s60 = c9098xr2.U;
            n60 = c9098xr2.T;
            context = c9098xr2.S;
            c8770wd3 = c9098xr2.R;
            Gg3.i(objL);
        }
        InterfaceC8830wr1 interfaceC8830wr1 = (InterfaceC8830wr1) objL;
        if (n60 == C7345rJ1.a) {
            long j = C7345rJ1.k;
            if (j > 0) {
                if (interfaceC8830wr1 instanceof C8562vr1) {
                    C8562vr1 c8562vr1 = (C8562vr1) interfaceC8830wr1;
                    c8026tr1 = new C8562vr1(c8562vr1.a, c8562vr1.b, j);
                } else if (interfaceC8830wr1 instanceof C8294ur1) {
                    C8294ur1 c8294ur1 = (C8294ur1) interfaceC8830wr1;
                    c8026tr1 = new C8294ur1(c8294ur1.a, c8294ur1.b, j);
                } else if (interfaceC8830wr1 instanceof C8026tr1) {
                    C8026tr1 c8026tr2 = (C8026tr1) interfaceC8830wr1;
                    c8026tr1 = new C8026tr1(c8026tr2.a, c8026tr2.b, j, c8026tr2.d);
                } else if (!(interfaceC8830wr1 instanceof C7758sr1)) {
                    throw new C6288nN();
                }
                interfaceC8830wr1 = c8026tr1;
            }
        }
        String strB = s60.b();
        c8770wd3.getClass();
        S(context, strB, z(s60), interfaceC8830wr1);
        InterfaceC8830wr1 interfaceC8830wr1C = C(interfaceC8830wr1, false);
        try {
            File file = AbstractC3806e6.a;
            if (interfaceC8830wr1 instanceof C8562vr1) {
                str = "TTS-LOCAL speed pack=" + s60.b() + " usable rtf=" + A(((C8562vr1) interfaceC8830wr1).a) + " first_ms=" + ((C8562vr1) interfaceC8830wr1).b + " load_ms=" + ((C8562vr1) interfaceC8830wr1).c;
            } else if (interfaceC8830wr1 instanceof C8294ur1) {
                str = "TTS-LOCAL speed pack=" + s60.b() + " TOO SLOW rtf=" + A(((C8294ur1) interfaceC8830wr1).a) + " first_ms=" + ((C8294ur1) interfaceC8830wr1).b + " load_ms=" + ((C8294ur1) interfaceC8830wr1).c + " limit=0.55" + (interfaceC8830wr1C instanceof C8026tr1 ? " - spoken late" : " - not offered, late_limit=2.0");
            } else if (interfaceC8830wr1 instanceof C7758sr1) {
                str = "TTS-LOCAL speed pack=" + s60.b() + " failed " + AbstractC5868ln2.p0(120, ((C7758sr1) interfaceC8830wr1).a);
            } else {
                if (!(interfaceC8830wr1 instanceof C8026tr1)) {
                    throw new C6288nN();
                }
                str = "TTS-LOCAL speed pack=" + s60.b() + " late rtf=" + A(((C8026tr1) interfaceC8830wr1).a);
            }
            if (AbstractC7404rY0.j()) {
                str2 = " debug_slow=" + AbstractC7404rY0.n();
            } else {
                str2 = "";
            }
            AbstractC3806e6.c(str + str2);
        } catch (Throwable unused) {
        }
        return interfaceC8830wr1C;
    }

    public String toString() {
        switch (this.O) {
            case 9:
                return "NeverEqualPolicy";
            case com.google.crypto.tink.subtle.Base64.Encoder.LINE_GROUPS /* 19 */:
                return "Arrangement#Bottom";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object x(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        GG gg;
        if (interfaceC4174fU instanceof GG) {
            gg = (GG) interfaceC4174fU;
            int i = gg.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                gg.T = i - Integer.MIN_VALUE;
            } else {
                gg = new GG(this, interfaceC4174fU);
            }
        } else {
            gg = new GG(this, interfaceC4174fU);
        }
        Object objY = gg.R;
        Object obj = XU.O;
        int i2 = gg.T;
        if (i2 == 0) {
            Gg3.i(objY);
            PE pe = (PE) C9203yF.e.O.getValue();
            if ((!pe.b && pe.s == null) || !UG.d.contains(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT))) {
                return null;
            }
            int i3 = pe.b ? 1 : 2;
            gg.T = 1;
            objY = Y(context, i3, gg);
            if (objY == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objY);
        }
        return AbstractC6079mb1.e("Boss ki chess isi app ke andar chal rahi hai, isliye koi doosri app nahi kholi. ", ((Boolean) objY).booleanValue() ? "Apna chess board saamne le aayi. " : "Board abhi saamne nahi aa paya: Boss se kaho app khol lein. ", "Aage ki chaal chess_move se, haal chess_status se.");
    }
}
