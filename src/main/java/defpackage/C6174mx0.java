package defpackage;

import android.content.Context;
import android.util.Base64;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6174mx0 {
    public static final C0432Ed1 c;
    public static final ConcurrentHashMap d;
    public static final C4273fq1 e;
    public final List a;
    public final String b;

    static {
        Pattern pattern = C0432Ed1.d;
        c = AbstractC2983b13.b("application/json; charset=utf-8");
        d = new ConcurrentHashMap();
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(20L, timeUnit);
        c4005eq1.e(180L, timeUnit);
        c4005eq1.a(210L, timeUnit);
        e = new C4273fq1(c4005eq1);
    }

    public C6174mx0(Context context, ArrayList arrayList, String str) {
        this.a = arrayList;
        this.b = str;
        context.getApplicationContext();
    }

    public static final AbstractC4568gx0 a(C6174mx0 c6174mx0, C0615Fx0 c0615Fx0, String str, C2296Wb2 c2296Wb2, int i) throws JSONException {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        JSONObject jSONObject;
        String str10;
        String str11;
        List listSingletonList;
        Object next;
        String string;
        AbstractC4568gx0 c4032ex0;
        Object nu1;
        StringBuilder sb;
        String str12;
        JSONObject jSONObject2;
        C4032ex0 c4032ex1;
        Object nu2;
        JSONObject jSONObjectOptJSONObject;
        Object nu3;
        JSONObject jSONObjectOptJSONObject2;
        c6174mx0.getClass();
        String str13 = c0615Fx0.c;
        if (AbstractC2894ag3.b(str13, "pollinations")) {
            return new C4032ex0("ye generator hata diya gaya hai", false);
        }
        boolean zB = AbstractC2894ag3.b(str13, "gemini");
        C0432Ed1 c0432Ed1D = c;
        String str14 = "Content-Type";
        if (zB && AbstractC2894ag3.b(str13, "gemini")) {
            str2 = "";
            if (AbstractC8011tn2.u(c0615Fx0.a(), "imagen", false)) {
                C5911ly1 c5911ly1H = c6174mx0.h(c0615Fx0);
                String str15 = (String) c5911ly1H.O;
                AbstractC4568gx0 abstractC4568gx0 = (AbstractC4568gx0) c5911ly1H.P;
                if (str15 == null) {
                    return abstractC4568gx0;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("instances", new JSONArray().put(new JSONObject().put("prompt", str)));
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("sampleCount", 1);
                C2296Wb2 c2296Wb3 = C5910ly0.a;
                jSONObject4.put("aspectRatio", C5910ly0.a(c2296Wb2));
                jSONObject3.put("parameters", jSONObject4);
                KT1 kt1 = new KT1();
                kt1.f(f(c0615Fx0) + "/v1beta/models/" + c0615Fx0.a() + ":predict");
                kt1.c.g("x-goog-api-key", str15);
                kt1.c.g("Content-Type", "application/json");
                String string2 = jSONObject3.toString();
                Charset charset = SD.a;
                if (c0432Ed1D != null) {
                    Charset charsetA = c0432Ed1D.a(null);
                    if (charsetA == null) {
                        Pattern pattern = C0432Ed1.d;
                        c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                    } else {
                        charset = charsetA;
                    }
                }
                byte[] bytes = string2.getBytes(charset);
                int length = bytes.length;
                AbstractC5471kJ2.c(bytes.length, 0, length);
                kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
                C5911ly1 c5911ly1E = e(kt1.a());
                if (c5911ly1E == null) {
                    return new C4032ex0("network", false);
                }
                int iIntValue = ((Number) c5911ly1E.O).intValue();
                String str16 = (String) c5911ly1E.P;
                if (200 <= iIntValue && iIntValue < 300) {
                    try {
                        nu3 = new JSONObject(str16);
                    } catch (Throwable th) {
                        nu3 = new NU1(th);
                    }
                    if (nu3 instanceof NU1) {
                        nu3 = null;
                    }
                    JSONObject jSONObject5 = (JSONObject) nu3;
                    if (jSONObject5 == null) {
                        return new C4032ex0("bad JSON", false);
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject5.optJSONArray("predictions");
                    String strOptString = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject2.optString("bytesBase64Encoded");
                    String str17 = strOptString == null ? str2 : strOptString;
                    if (!AbstractC8011tn2.o(str17)) {
                        return c(str17);
                    }
                    String strB = AbstractC4227ff3.b(jSONObject5);
                    if (strB == null) {
                        strB = "no prediction";
                    }
                    return new C4032ex0(strB, false);
                }
                c4032ex1 = new C4032ex0(AbstractC4495gf3.b(iIntValue, str16), iIntValue == 429);
            }
            return c4032ex1;
        }
        str2 = "";
        if (AbstractC2894ag3.b(str13, "gemini")) {
            C2296Wb2 c2296Wb4 = C5910ly0.a;
            c4032ex0 = c6174mx0.g(c0615Fx0, str, C5910ly0.a(c2296Wb2), null);
            if (!(c4032ex0 instanceof C4300fx0) && AbstractC8011tn2.u(((C4032ex0) c4032ex0).a, "HTTP 400", false)) {
                return c6174mx0.g(c0615Fx0, str, null, null);
            }
        } else {
            boolean zB2 = AbstractC2894ag3.b(str13, "nvidia");
            String str18 = "Bearer ";
            String str19 = "Authorization";
            String str20 = c0615Fx0.d;
            String str21 = c0615Fx0.e;
            if (zB2) {
                if (AbstractC8011tn2.o(str21)) {
                    return new C4032ex0("NVIDIA key nahi hai", false);
                }
                String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(str20).toString(), '/');
                if (AbstractC8011tn2.o(strV0)) {
                    strV0 = "https://ai.api.nvidia.com/v1/genai";
                }
                C2296Wb2 c2296Wb5 = C5910ly0.a;
                int i2 = c2296Wb2.c;
                int i3 = c2296Wb2.d;
                int iMax = Math.max(i2, i3);
                double d2 = iMax > 2048 ? 2048.0d / ((double) iMax) : 1.0d;
                long j = 8;
                int iRound = (int) (Math.round((((double) i2) * d2) / 8.0d) * j);
                if (iRound < 64) {
                    iRound = 64;
                }
                int iRound2 = (int) (Math.round((((double) i3) * d2) / 8.0d) * j);
                int i4 = iRound2 >= 64 ? iRound2 : 64;
                JSONObject jSONObjectJ = AbstractC6079mb1.j("prompt", str);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("text", str);
                jSONObject6.put("weight", 1);
                jSONObjectJ.put("text_prompts", jSONArray.put(jSONObject6));
                jSONObjectJ.put("width", iRound);
                jSONObjectJ.put("height", i4);
                jSONObjectJ.put("seed", i);
                jSONObjectJ.put("steps", 40);
                jSONObjectJ.put("cfg_scale", 3.5d);
                jSONObjectJ.put("mode", "base");
                KT1 kt2 = new KT1();
                kt2.f(strV0 + "/" + c0615Fx0.a());
                kt2.c.g("Authorization", "Bearer ".concat(str21));
                kt2.c.g("Accept", "application/json");
                kt2.c.g("Content-Type", "application/json");
                String string3 = jSONObjectJ.toString();
                Charset charset2 = SD.a;
                if (c0432Ed1D != null) {
                    Charset charsetA2 = c0432Ed1D.a(null);
                    if (charsetA2 == null) {
                        Pattern pattern2 = C0432Ed1.d;
                        c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                    } else {
                        charset2 = charsetA2;
                    }
                }
                byte[] bytes2 = string3.getBytes(charset2);
                int length2 = bytes2.length;
                AbstractC5471kJ2.c(bytes2.length, 0, length2);
                kt2.d("POST", new NT1(c0432Ed1D, length2, bytes2, 0));
                C5911ly1 c5911ly1E2 = e(kt2.a());
                if (c5911ly1E2 == null) {
                    return new C4032ex0("network", false);
                }
                int iIntValue2 = ((Number) c5911ly1E2.O).intValue();
                String str22 = (String) c5911ly1E2.P;
                if (200 > iIntValue2 || iIntValue2 >= 300) {
                    c4032ex1 = new C4032ex0(AbstractC4495gf3.b(iIntValue2, str22), iIntValue2 == 429);
                    return c4032ex1;
                }
                try {
                    nu2 = new JSONObject(str22);
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Object obj = nu2;
                if (obj instanceof NU1) {
                    obj = null;
                }
                JSONObject jSONObject7 = (JSONObject) obj;
                if (jSONObject7 == null) {
                    return new C4032ex0("bad JSON", false);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject7.optJSONArray("artifacts");
                String strOptString2 = (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optString("base64");
                String strOptString3 = strOptString2 == null ? str2 : strOptString2;
                if (AbstractC8011tn2.o(strOptString3)) {
                    strOptString3 = jSONObject7.optString("image");
                }
                if (AbstractC8011tn2.o(strOptString3)) {
                    strOptString3 = jSONObject7.optString("b64_json");
                }
                if (!AbstractC8011tn2.o(strOptString3)) {
                    return c(strOptString3);
                }
                String strB2 = AbstractC4227ff3.b(jSONObject7);
                if (strB2 == null) {
                    strB2 = "no artifact in response";
                }
                return new C4032ex0(strB2, false);
            }
            String str23 = "network";
            String strV1 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(str20).toString(), '/');
            if (AbstractC8011tn2.o(strV1)) {
                return new C4032ex0("base URL khaali hai", false);
            }
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("model", c0615Fx0.a());
            jSONObject8.put("prompt", str);
            jSONObject8.put("n", 1);
            C2296Wb2 c2296Wb6 = C5910ly0.a;
            String lowerCase = c0615Fx0.a().toLowerCase(Locale.ROOT);
            if (AbstractC5868ln2.x(lowerCase, "gpt-image-2", false)) {
                double d3 = c2296Wb2.c;
                str3 = "POST";
                double d4 = c2296Wb2.d;
                double dMax = Math.max(d3, d4);
                str10 = "application/json";
                str11 = str21;
                str4 = "; charset=utf-8";
                double d5 = 2048;
                if (dMax > d5) {
                    double d6 = d5 / dMax;
                    d3 *= d6;
                    d4 *= d6;
                }
                boolean z = d3 <= d4;
                double dMin = Math.min(d3, d4);
                double dMax2 = Math.max(d3, d4) / dMin;
                C5911ly1 c5911ly1 = new C5911ly1(0, 0);
                int i5 = -2;
                double d7 = Double.MAX_VALUE;
                while (i5 < 3) {
                    String str24 = str14;
                    String str25 = str18;
                    double d8 = 16;
                    String str26 = str19;
                    String str27 = strV1;
                    int iRound3 = (i5 * 16) + (((int) Math.round(dMin / d8)) * 16);
                    if (iRound3 >= 512 && iRound3 <= 2048) {
                        double d9 = iRound3;
                        double d10 = (d9 * dMax2) / d8;
                        Iterator it = AbstractC6820pM.i(Integer.valueOf(((int) d10) * 16), Integer.valueOf(((int) Math.ceil(d10)) * 16)).iterator();
                        while (it.hasNext()) {
                            int iIntValue3 = ((Number) it.next()).intValue();
                            if (iIntValue3 < 512 || iIntValue3 > 2048) {
                                str12 = str23;
                                jSONObject2 = jSONObject8;
                                str23 = str12;
                                jSONObject8 = jSONObject2;
                                dMax2 = dMax2;
                            } else {
                                str12 = str23;
                                jSONObject2 = jSONObject8;
                                double dB = C5910ly0.b(((double) iIntValue3) / d9, dMax2);
                                if (dB < d7) {
                                    c5911ly1 = new C5911ly1(Integer.valueOf(iRound3), Integer.valueOf(iIntValue3));
                                    d7 = dB;
                                    jSONObject8 = jSONObject2;
                                    dMax2 = dMax2;
                                    str23 = str12;
                                } else {
                                    str23 = str12;
                                    jSONObject8 = jSONObject2;
                                    dMax2 = dMax2;
                                }
                            }
                        }
                    }
                    i5++;
                    strV1 = str27;
                    str23 = str23;
                    str18 = str25;
                    str14 = str24;
                    jSONObject8 = jSONObject8;
                    str19 = str26;
                    dMax2 = dMax2;
                }
                str5 = str14;
                str6 = str18;
                str7 = str19;
                str8 = strV1;
                str9 = str23;
                jSONObject = jSONObject8;
                if (d7 == Double.MAX_VALUE) {
                    int i6 = AbstractC9316yf3.i(((int) Math.round(dMin / ((double) 16))) * 16, 512, 2048);
                    string = i6 + "x" + i6;
                } else {
                    int iIntValue4 = ((Number) c5911ly1.O).intValue();
                    int iIntValue5 = ((Number) c5911ly1.P).intValue();
                    if (z) {
                        sb = new StringBuilder();
                        sb.append(iIntValue4);
                        sb.append("x");
                        sb.append(iIntValue5);
                    } else {
                        sb = new StringBuilder();
                        sb.append(iIntValue5);
                        sb.append("x");
                        sb.append(iIntValue4);
                    }
                    string = sb.toString();
                }
            } else {
                str3 = "POST";
                str4 = "; charset=utf-8";
                str5 = "Content-Type";
                str6 = "Bearer ";
                str7 = "Authorization";
                str8 = strV1;
                str9 = str23;
                jSONObject = jSONObject8;
                str10 = "application/json";
                str11 = str21;
                if (AbstractC5868ln2.x(lowerCase, "dall-e-2", false) || AbstractC5868ln2.x(lowerCase, "dalle-2", false)) {
                    listSingletonList = Collections.singletonList(new C5911ly1(1024, 1024));
                } else {
                    listSingletonList = (AbstractC5868ln2.x(lowerCase, "dall-e-3", false) || AbstractC5868ln2.x(lowerCase, "dalle-3", false)) ? AbstractC6820pM.i(new C5911ly1(1024, 1024), new C5911ly1(1792, 1024), new C5911ly1(1024, 1792)) : AbstractC6820pM.i(new C5911ly1(1024, 1024), new C5911ly1(1024, 1536), new C5911ly1(1536, 1024));
                }
                Iterator it2 = listSingletonList.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        C5911ly1 c5911ly2 = (C5911ly1) next;
                        double dB2 = C5910ly0.b(((double) ((Number) c5911ly2.O).intValue()) / ((double) ((Number) c5911ly2.P).intValue()), c2296Wb2.b());
                        while (true) {
                            Object next2 = it2.next();
                            C5911ly1 c5911ly3 = (C5911ly1) next2;
                            double dB3 = C5910ly0.b(((double) ((Number) c5911ly3.O).intValue()) / ((double) ((Number) c5911ly3.P).intValue()), c2296Wb2.b());
                            if (Double.compare(dB2, dB3) > 0) {
                                next = next2;
                                dB2 = dB3;
                            }
                            if (!it2.hasNext()) {
                                break;
                            }
                            str6 = str6;
                        }
                    }
                } else {
                    next = null;
                }
                C5911ly1 c5911ly4 = (C5911ly1) next;
                string = c5911ly4.O + "x" + c5911ly4.P;
            }
            JSONObject jSONObject9 = jSONObject;
            jSONObject9.put("size", string);
            KT1 kt3 = new KT1();
            kt3.f(str8.concat("/images/generations"));
            kt3.c.g(str7, str6 + str11);
            kt3.c.g(str5, str10);
            String string4 = jSONObject9.toString();
            Charset charset3 = SD.a;
            if (c0432Ed1D != null) {
                Charset charsetA3 = c0432Ed1D.a(null);
                if (charsetA3 == null) {
                    Pattern pattern3 = C0432Ed1.d;
                    c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, str4);
                } else {
                    charset3 = charsetA3;
                }
            }
            byte[] bytes3 = string4.getBytes(charset3);
            int length3 = bytes3.length;
            AbstractC5471kJ2.c(bytes3.length, 0, length3);
            kt3.d(str3, new NT1(c0432Ed1D, length3, bytes3, 0));
            C5911ly1 c5911ly1E3 = e(kt3.a());
            if (c5911ly1E3 == null) {
                return new C4032ex0(str9, false);
            }
            int iIntValue6 = ((Number) c5911ly1E3.O).intValue();
            String str28 = (String) c5911ly1E3.P;
            if (200 <= iIntValue6 && iIntValue6 < 300) {
                try {
                    nu1 = new JSONObject(str28);
                } catch (Throwable th3) {
                    nu1 = new NU1(th3);
                }
                Object obj2 = nu1;
                if (obj2 instanceof NU1) {
                    obj2 = null;
                }
                JSONObject jSONObject10 = (JSONObject) obj2;
                if (jSONObject10 == null) {
                    return new C4032ex0("bad JSON", false);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject10.optJSONArray("data");
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.optJSONObject(0) : null;
                if (jSONObjectOptJSONObject3 == null) {
                    String strB3 = AbstractC4227ff3.b(jSONObject10);
                    if (strB3 == null) {
                        strB3 = "no data";
                    }
                    return new C4032ex0(strB3, false);
                }
                String strOptString4 = jSONObjectOptJSONObject3.optString("b64_json");
                if (!(!AbstractC8011tn2.o(strOptString4))) {
                    strOptString4 = null;
                }
                if (strOptString4 != null) {
                    return c(strOptString4);
                }
                String strOptString5 = jSONObjectOptJSONObject3.optString("url");
                String str29 = AbstractC8011tn2.o(strOptString5) ^ true ? strOptString5 : null;
                return str29 != null ? d(str29) : new C4032ex0("response me na b64 tha na url", false);
            }
            c4032ex0 = new C4032ex0(AbstractC4495gf3.b(iIntValue6, str28), iIntValue6 == 429);
        }
        return c4032ex0;
    }

    public static long b(String str) {
        ConcurrentHashMap concurrentHashMap = d;
        Long l = (Long) concurrentHashMap.get(str);
        if (l == null) {
            return 0L;
        }
        long jLongValue = l.longValue() - System.currentTimeMillis();
        if (jLongValue > 0) {
            return jLongValue;
        }
        concurrentHashMap.remove(str);
        return 0L;
    }

    public static AbstractC4568gx0 c(String str) {
        AbstractC4568gx0 c4032ex0;
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            if (bArrDecode.length > 2048) {
                c4032ex0 = new C4300fx0(bArrDecode);
            } else {
                c4032ex0 = new C4032ex0("empty image (" + bArrDecode.length + " bytes)", false);
            }
            return c4032ex0;
        } catch (Exception unused) {
            return new C4032ex0("base64 decode failed", false);
        }
    }

    public static AbstractC4568gx0 d(String str) {
        AbstractC4568gx0 c4032ex0;
        try {
            C4273fq1 c4273fq1 = e;
            KT1 kt1 = new KT1();
            kt1.f(str);
            GU1 gu1F = c4273fq1.b(kt1.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                byte[] bArrD = c6026mO1 != null ? c6026mO1.d() : null;
                if (!gu1F.c() || bArrD == null || bArrD.length <= 2048) {
                    c4032ex0 = new C4032ex0("image URL fetch failed (HTTP " + gu1F.R + ")", false);
                } else {
                    c4032ex0 = new C4300fx0(bArrD);
                }
                AbstractC8254uh3.a(gu1F, null);
                return c4032ex0;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            return new C4032ex0(AbstractC1329Mu.h("image URL fetch failed: ", e2.getMessage()), false);
        }
    }

    public static C5911ly1 e(LT1 lt1) {
        try {
            GU1 gu1F = e.b(lt1).f();
            try {
                Integer numValueOf = Integer.valueOf(gu1F.R);
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                C5911ly1 c5911ly1 = new C5911ly1(numValueOf, strY);
                AbstractC8254uh3.a(gu1F, null);
                return c5911ly1;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public static String f(C0615Fx0 c0615Fx0) {
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c0615Fx0.d).toString(), '/');
        return AbstractC8011tn2.o(strV0) ? "https://generativelanguage.googleapis.com" : strV0;
    }

    public static Object i(C6174mx0 c6174mx0, String str, C2296Wb2 c2296Wb2, InterfaceC4174fU interfaceC4174fU) {
        int iM = AbstractC9316yf3.m(new ZB0(0, 999999, 1), PN1.O);
        c6174mx0.getClass();
        return AbstractC5030if3.h(AbstractC5651l00.b, new C5906lx0(str, c6174mx0, c2296Wb2, iM, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0269  */
    /* JADX WARN: Code duplicated, block: B:115:0x0270  */
    /* JADX WARN: Code duplicated, block: B:118:0x0274  */
    /* JADX WARN: Code duplicated, block: B:121:0x027d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0283  */
    /* JADX WARN: Code duplicated, block: B:46:0x0128  */
    /* JADX WARN: Code duplicated, block: B:48:0x016c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0172  */
    /* JADX WARN: Code duplicated, block: B:51:0x017b  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a2  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x0128, please report this as an issue */
    public final AbstractC4568gx0 g(C0615Fx0 c0615Fx0, String str, String str2, YJ1 yj1) throws JSONException {
        String str3;
        Charset charset;
        C0432Ed1 c0432Ed1D;
        C5911ly1 c5911ly1E;
        Charset charsetA;
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        String strI;
        String str4;
        AbstractC3959ef3 c1442Nw0;
        C4032ex0 c4032ex0;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        C5911ly1 c5911ly1H = h(c0615Fx0);
        String str5 = (String) c5911ly1H.O;
        AbstractC4568gx0 abstractC4568gx0 = (AbstractC4568gx0) c5911ly1H.P;
        if (str5 == null) {
            return abstractC4568gx0;
        }
        String str6 = yj1 != null ? (String) yj1.P : null;
        if (yj1 == null || (str3 = (String) yj1.Q) == null) {
            str3 = "image/jpeg";
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(new JSONObject().put("text", str));
        String str7 = "inlineData";
        if (str6 != null && str6.length() != 0) {
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("mimeType", AbstractC8011tn2.o(str3) ? "image/jpeg" : str3);
            jSONObject4.put("data", str6);
            jSONArray2.put(jSONObject3.put("inlineData", jSONObject4));
        }
        jSONObject2.put("parts", jSONArray2);
        jSONObject.put("contents", jSONArray.put(jSONObject2));
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("responseModalities", new JSONArray().put("TEXT").put("IMAGE"));
        if (str2 != null) {
            jSONObject5.put("imageConfig", new JSONObject().put("aspectRatio", str2));
        }
        jSONObject.put("generationConfig", jSONObject5);
        boolean zO = AbstractC8011tn2.o(c0615Fx0.e);
        EnumC5638kx0 enumC5638kx0 = EnumC5638kx0.Q;
        if (zO && f(c0615Fx0).equals("https://generativelanguage.googleapis.com")) {
            C0432Ed1 c0432Ed1 = C8648wA0.a;
            if (C8648wA0.a()) {
                AbstractC9291ya3 abstractC9291ya3B = C8801wk0.a.b(c0615Fx0.a(), jSONObject.toString(), str5, e);
                if (abstractC9291ya3B instanceof C7997tk0) {
                    C7997tk0 c7997tk0 = (C7997tk0) abstractC9291ya3B;
                    return new C4032ex0(AbstractC6106mg3.d(c7997tk0.a, c7997tk0.b), false);
                }
                if (abstractC9291ya3B instanceof C8265uk0) {
                    return new C4032ex0("network", false, enumC5638kx0);
                }
                if (!(abstractC9291ya3B instanceof C8533vk0)) {
                    throw new C6288nN();
                }
                C8533vk0 c8533vk0 = (C8533vk0) abstractC9291ya3B;
                c5911ly1E = new C5911ly1(Integer.valueOf(c8533vk0.a), c8533vk0.b);
            } else {
                KT1 kt1 = new KT1();
                kt1.f(f(c0615Fx0) + "/v1beta/models/" + c0615Fx0.a() + ":generateContent");
                kt1.c.g("x-goog-api-key", str5);
                kt1.c.g("Content-Type", "application/json");
                String string = jSONObject.toString();
                charset = SD.a;
                c0432Ed1D = c;
                if (c0432Ed1D != null) {
                    charsetA = c0432Ed1D.a(null);
                    if (charsetA == null) {
                        Pattern pattern = C0432Ed1.d;
                        c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                    } else {
                        charset = charsetA;
                    }
                }
                byte[] bytes = string.getBytes(charset);
                int length = bytes.length;
                AbstractC5471kJ2.c(bytes.length, 0, length);
                kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
                c5911ly1E = e(kt1.a());
                if (c5911ly1E == null) {
                    return new C4032ex0("network", false, enumC5638kx0);
                }
            }
        } else {
            KT1 kt2 = new KT1();
            kt2.f(f(c0615Fx0) + "/v1beta/models/" + c0615Fx0.a() + ":generateContent");
            kt2.c.g("x-goog-api-key", str5);
            kt2.c.g("Content-Type", "application/json");
            String string2 = jSONObject.toString();
            charset = SD.a;
            c0432Ed1D = c;
            if (c0432Ed1D != null) {
                charsetA = c0432Ed1D.a(null);
                if (charsetA == null) {
                    Pattern pattern2 = C0432Ed1.d;
                    c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
            }
            byte[] bytes2 = string2.getBytes(charset);
            int length2 = bytes2.length;
            AbstractC5471kJ2.c(bytes2.length, 0, length2);
            kt2.d("POST", new NT1(c0432Ed1D, length2, bytes2, 0));
            c5911ly1E = e(kt2.a());
            if (c5911ly1E == null) {
                return new C4032ex0("network", false, enumC5638kx0);
            }
        }
        int iIntValue = ((Number) c5911ly1E.O).intValue();
        String str8 = (String) c5911ly1E.P;
        if (200 > iIntValue || iIntValue >= 300) {
            return new C4032ex0(AbstractC4495gf3.b(iIntValue, str8), iIntValue == 429);
        }
        try {
            nu1 = new JSONObject(str8);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject6 = (JSONObject) nu1;
        if (jSONObject6 == null) {
            return new C4032ex0("bad JSON", false);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject6.optJSONArray("candidates");
        JSONArray jSONArrayOptJSONArray2 = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("content")) == null) ? null : jSONObjectOptJSONObject4.optJSONArray("parts");
        if (jSONArrayOptJSONArray2 != null) {
            int length3 = jSONArrayOptJSONArray2.length();
            int i = 0;
            while (true) {
                if (i < length3) {
                    JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i);
                    String str9 = str7;
                    if (jSONObjectOptJSONObject5 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject(str9)) == null) {
                        JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray2.optJSONObject(i);
                        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optJSONObject("inline_data") : null;
                    }
                    String strI2 = jSONObjectOptJSONObject2 != null ? AbstractC4227ff3.i("data", jSONObjectOptJSONObject2) : null;
                    if (strI2 == null) {
                        strI2 = "";
                    }
                    if (!AbstractC8011tn2.o(strI2)) {
                        c1442Nw0 = new C1546Ow0(strI2);
                    } else {
                        i++;
                        str7 = str9;
                    }
                } else {
                    int length4 = jSONArrayOptJSONArray2.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length4) {
                            jSONObjectOptJSONObject = jSONObject6.optJSONObject("promptFeedback");
                            if (jSONObjectOptJSONObject != null) {
                                strI = AbstractC4227ff3.i("blockReason", jSONObjectOptJSONObject);
                            } else {
                                strI = null;
                            }
                            str4 = strI != null ? strI : "";
                            if (!AbstractC8011tn2.o(str4)) {
                                c1442Nw0 = new C1338Mw0(str4);
                            } else {
                                c1442Nw0 = new C1442Nw0(AbstractC4227ff3.b(jSONObject6));
                            }
                        } else {
                            JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            String strI3 = jSONObjectOptJSONObject7 != null ? AbstractC4227ff3.i("text", jSONObjectOptJSONObject7) : null;
                            if (strI3 == null) {
                                strI3 = "";
                            }
                            if (!AbstractC8011tn2.o(strI3)) {
                                c1442Nw0 = new C1754Qw0(strI3);
                            } else {
                                i2++;
                            }
                        }
                    }
                }
            }
        } else {
            jSONObjectOptJSONObject = jSONObject6.optJSONObject("promptFeedback");
            if (jSONObjectOptJSONObject != null) {
                strI = AbstractC4227ff3.i("blockReason", jSONObjectOptJSONObject);
            } else {
                strI = null;
            }
            if (strI != null) {
            }
            if (!AbstractC8011tn2.o(str4)) {
                c1442Nw0 = new C1338Mw0(str4);
            } else {
                c1442Nw0 = new C1442Nw0(AbstractC4227ff3.b(jSONObject6));
            }
        }
        if (c1442Nw0 instanceof C1546Ow0) {
            return c(((C1546Ow0) c1442Nw0).a);
        }
        if (c1442Nw0 instanceof C1650Pw0) {
            return d(((C1650Pw0) c1442Nw0).a);
        }
        boolean z = c1442Nw0 instanceof C1754Qw0;
        EnumC5638kx0 enumC5638kx1 = EnumC5638kx0.O;
        if (z) {
            c4032ex0 = new C4032ex0("model ne kaha: ".concat(AbstractC5868ln2.p0(120, ((C1754Qw0) c1442Nw0).a)), false, enumC5638kx1);
        } else if (c1442Nw0 instanceof C1338Mw0) {
            c4032ex0 = new C4032ex0("blocked: " + ((C1338Mw0) c1442Nw0).a, false, enumC5638kx1);
        } else {
            if (!(c1442Nw0 instanceof C1442Nw0)) {
                throw new C6288nN();
            }
            String str10 = ((C1442Nw0) c1442Nw0).a;
            if (str10 == null) {
                str10 = "no image in response";
            }
            c4032ex0 = new C4032ex0(str10, false);
        }
        return c4032ex0;
    }

    public final C5911ly1 h(C0615Fx0 c0615Fx0) {
        String str = c0615Fx0.e;
        if (AbstractC8011tn2.o(str)) {
            str = this.b;
        }
        if (AbstractC8011tn2.o(str)) {
            C0432Ed1 c0432Ed1 = C8648wA0.a;
            if (C8648wA0.a()) {
                return new C5911ly1("", null);
            }
        }
        if (AbstractC8011tn2.o(str)) {
            return new C5911ly1(null, new C4032ex0("Gemini key nahi hai", false));
        }
        S72.g.getClass();
        return !C3809e62.f(str) ? new C5911ly1(null, new C4032ex0("Gemini key galat hai — usme space ya line break hai. Settings me sirf key paste karo (AIza… ya AQ.… se shuru hoti hai).", false)) : new C5911ly1(str, null);
    }

    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            C0615Fx0 c0615Fx0 = (C0615Fx0) obj;
            if (c0615Fx0.g && c0615Fx0.b() && !AbstractC2894ag3.b(c0615Fx0.c, "pollinations")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            C0615Fx0 c0615Fx0 = (C0615Fx0) obj;
            if (c0615Fx0.g && c0615Fx0.b()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList l() {
        ArrayList arrayListK = k();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListK) {
            C0615Fx0 c0615Fx0 = (C0615Fx0) obj;
            if (AbstractC2894ag3.b(c0615Fx0.c, "gemini") && (!AbstractC2894ag3.b(c0615Fx0.c, "gemini") || !AbstractC8011tn2.u(c0615Fx0.a(), "imagen", false))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean m() {
        List<C0615Fx0> list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C0615Fx0 c0615Fx0 : list) {
            if (c0615Fx0.g && c0615Fx0.b() && !AbstractC2894ag3.b(c0615Fx0.c, "pollinations")) {
                return true;
            }
        }
        return false;
    }
}
