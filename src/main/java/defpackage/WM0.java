package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class WM0 {
    public static final C7324rE0 w = new C7324rE0();
    public static final String x;
    public static final String y;
    public static volatile WM0 z;
    public final Context a;
    public final S72 b;
    public final C0772Hk1 c = AbstractC9162y53.a();
    public long d;
    public final C3639dU e;
    public final C2544Yl2 f;
    public final C2544Yl2 g;
    public final C2544Yl2 h;
    public final C2544Yl2 i;
    public final C2544Yl2 j;
    public final C2544Yl2 k;
    public volatile long l;
    public volatile long m;
    public final C2544Yl2 n;
    public volatile boolean o;
    public final ZN1 p;
    public volatile boolean q;
    public final C2544Yl2 r;
    public final C2544Yl2 s;
    public volatile String t;
    public final C3208br2 u;
    public final C0772Hk1 v;

    static {
        String strD = AbstractC7291r63.d("V+VWCrcycZx2shj3IZvkM1D/ThOqbQ==");
        x = strD;
        y = strD.concat("/android");
    }

    public WM0(Context context) {
        this.a = context;
        this.b = S72.g.d(context);
        C3639dU c3639dUD = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.e = c3639dUD;
        C2544Yl2 c2544Yl2A = U63.a(XM0.O);
        this.f = c2544Yl2A;
        this.g = c2544Yl2A;
        C2544Yl2 c2544Yl2A2 = U63.a("");
        this.h = c2544Yl2A2;
        this.i = c2544Yl2A2;
        C2544Yl2 c2544Yl2A3 = U63.a(Boolean.FALSE);
        this.j = c2544Yl2A3;
        this.k = c2544Yl2A3;
        GB2 gb2 = GB2.O;
        C2544Yl2 c2544Yl2A4 = U63.a(gb2);
        this.n = c2544Yl2A4;
        this.p = AbstractC7301r83.h(new C2514Ye0(c2544Yl2A4, c2544Yl2A, new TM0(3, 0, null)), c3639dUD, C4737ha2.a, gb2);
        C2544Yl2 c2544Yl2A5 = U63.a("");
        this.r = c2544Yl2A5;
        this.s = c2544Yl2A5;
        this.t = "";
        this.u = new C3208br2(new C8428vM0(this, 1));
        this.v = AbstractC9162y53.a();
    }

    public static /* synthetic */ Object B(WM0 wm0, boolean z2, InterfaceC4174fU interfaceC4174fU, int i) {
        if ((i & 1) != 0) {
            z2 = false;
        }
        return wm0.A(z2, false, interfaceC4174fU);
    }

    public static final InterfaceC1300Mm2 E(long j, String str, String str2) {
        if (str2.length() == 0) {
            return C0989Jm2.a;
        }
        C4273fq1 c4273fq1 = C9558za2.a;
        JSONObject jSONObjectE = C9558za2.e(str2, str);
        return jSONObjectE == null ? new C1197Lm2(j) : new C1093Km2(jSONObjectE.optString("entitlement"), jSONObjectE.optString("tier"), AbstractC2894ag3.b(jSONObjectE.optString("action"), "suspended"), j);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x031d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0327  */
    /* JADX WARN: Code duplicated, block: B:104:0x032a  */
    /* JADX WARN: Code duplicated, block: B:108:0x033c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0342  */
    /* JADX WARN: Code duplicated, block: B:113:0x0352  */
    /* JADX WARN: Code duplicated, block: B:117:0x0376  */
    /* JADX WARN: Code duplicated, block: B:118:0x0379  */
    /* JADX WARN: Code duplicated, block: B:121:0x0386  */
    /* JADX WARN: Code duplicated, block: B:124:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:127:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:128:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:131:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:135:0x042a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0441  */
    /* JADX WARN: Code duplicated, block: B:143:0x0459  */
    /* JADX WARN: Code duplicated, block: B:145:0x0466  */
    /* JADX WARN: Code duplicated, block: B:147:0x0472  */
    /* JADX WARN: Code duplicated, block: B:152:0x0484  */
    /* JADX WARN: Code duplicated, block: B:155:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:157:0x04af  */
    /* JADX WARN: Code duplicated, block: B:159:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:160:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:163:0x04db  */
    /* JADX WARN: Code duplicated, block: B:167:0x0500  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:36:0x0100  */
    /* JADX WARN: Code duplicated, block: B:38:0x0115  */
    /* JADX WARN: Code duplicated, block: B:40:0x011f  */
    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX WARN: Code duplicated, block: B:44:0x013e  */
    /* JADX WARN: Code duplicated, block: B:46:0x014a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0175  */
    /* JADX WARN: Code duplicated, block: B:53:0x017e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0197  */
    /* JADX WARN: Code duplicated, block: B:58:0x019f  */
    /* JADX WARN: Code duplicated, block: B:64:0x01be  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x020e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0212  */
    /* JADX WARN: Code duplicated, block: B:79:0x0224  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0231  */
    /* JADX WARN: Code duplicated, block: B:86:0x0256  */
    /* JADX WARN: Code duplicated, block: B:88:0x0259  */
    /* JADX WARN: Code duplicated, block: B:91:0x0272  */
    /* JADX WARN: Code duplicated, block: B:92:0x0276  */
    /* JADX WARN: Code duplicated, block: B:94:0x0286 A[LOOP:0: B:93:0x0284->B:94:0x0286, LOOP_END] */
    public static final Object a(WM0 wm0, AbstractC2093Ud abstractC2093Ud, InterfaceC4174fU interfaceC4174fU) {
        C8696wM0 c8696wM0;
        AbstractC2093Ud abstractC2093Ud2;
        String str;
        C1781Rd c1781Rd;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        WM0 wm1;
        JSONObject jSONObject2;
        S72 s72;
        String strOptString;
        String strOptString2;
        C1885Sd c1885Sd;
        String lowerCase;
        JSONObject jSONObjectOptJSONObject2;
        int iOptInt;
        int i;
        Object objB;
        String str2;
        JSONObject jSONObject3;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString3;
        Context context;
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList;
        int length;
        int i2;
        UG2 ug2;
        boolean zOptBoolean;
        SharedPreferences sharedPreferences;
        Context context2;
        boolean zOptBoolean2;
        C2544Yl2 c2544Yl2;
        JSONObject jSONObjectOptJSONObject4;
        C0019Ae0 c0019Ae0;
        String strOptString4;
        long jElapsedRealtime;
        C1781Rd c1781Rd2;
        String str3;
        String str4;
        Context context3;
        String string;
        String str5;
        String str6;
        Context context4;
        String string2;
        GB2 gb2C;
        InterfaceC6391nk1 interfaceC6391nk1;
        Object obj;
        XM0 xm0;
        S72 s73;
        long jCurrentTimeMillis;
        InterfaceC6391nk1 interfaceC6391nk2;
        WM0 wm2;
        WM0 wm3 = wm0;
        wm0.getClass();
        if (interfaceC4174fU instanceof C8696wM0) {
            c8696wM0 = (C8696wM0) interfaceC4174fU;
            int i3 = c8696wM0.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8696wM0.Y = i3 - Integer.MIN_VALUE;
            } else {
                c8696wM0 = new C8696wM0(wm3, interfaceC4174fU);
            }
        } else {
            c8696wM0 = new C8696wM0(wm3, interfaceC4174fU);
        }
        Object objJ = c8696wM0.W;
        XU xu = XU.O;
        int i4 = c8696wM0.Y;
        GB2 gb2 = GB2.O;
        XM0 xm1 = XM0.T;
        UG2 ug3 = UG2.a;
        switch (i4) {
            case 0:
                Gg3.i(objJ);
                S72 s74 = wm3.b;
                c8696wM0.R = wm3;
                abstractC2093Ud2 = abstractC2093Ud;
                c8696wM0.S = abstractC2093Ud2;
                c8696wM0.Y = 1;
                objJ = s74.j(c8696wM0);
                if (objJ == xu) {
                    return xu;
                }
                str = (String) objJ;
                if (abstractC2093Ud2 instanceof C1885Sd) {
                    C2544Yl2 c2544Yl3 = wm3.h;
                    c1885Sd = (C1885Sd) abstractC2093Ud2;
                    lowerCase = c1885Sd.b;
                    if (lowerCase.length() == 0) {
                        lowerCase = AbstractC6494o8.t(c1885Sd.a).toLowerCase(Locale.ROOT);
                    }
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, lowerCase);
                    c8696wM0.R = null;
                    c8696wM0.S = null;
                    c8696wM0.Y = 2;
                    if (wm3.e(str, c8696wM0) == xu) {
                        return xu;
                    }
                } else if (abstractC2093Ud2 instanceof C1989Td) {
                    wm3.f(((C1989Td) abstractC2093Ud2).a, str);
                } else {
                    if (abstractC2093Ud2 instanceof C1781Rd) {
                        throw new C6288nN();
                    }
                    c1781Rd = (C1781Rd) abstractC2093Ud2;
                    wm3.x();
                    jSONObject = c1781Rd.a;
                    if (AbstractC2894ag3.b(jSONObject.optString("action"), "suspended")) {
                        wm3.m = 0L;
                        if (C7324rE0.B(jSONObject)) {
                            C2544Yl2 c2544Yl4 = wm3.r;
                            strOptString2 = jSONObject.optString("reason");
                            if (AbstractC8011tn2.o(strOptString2)) {
                                strOptString2 = "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
                            }
                            c2544Yl4.getClass();
                            c2544Yl4.j(null, strOptString2);
                            C2544Yl2 c2544Yl5 = wm3.f;
                            XM0 xm2 = XM0.U;
                            c2544Yl5.getClass();
                            c2544Yl5.j(null, xm2);
                        } else {
                            C2544Yl2 c2544Yl6 = wm3.r;
                            strOptString = jSONObject.optString("reason");
                            if (AbstractC8011tn2.o(strOptString)) {
                                strOptString = "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.";
                            }
                            c2544Yl6.getClass();
                            c2544Yl6.j(null, strOptString);
                            c8696wM0.R = wm3;
                            c8696wM0.S = null;
                            c8696wM0.Y = 3;
                            if (wm3.i(c1781Rd, c8696wM0) == xu) {
                                return xu;
                            }
                            C2544Yl2 c2544Yl7 = wm3.f;
                            c2544Yl7.getClass();
                            c2544Yl7.j(null, xm1);
                            C2544Yl2 c2544Yl8 = wm3.n;
                            c2544Yl8.getClass();
                            c2544Yl8.j(null, gb2);
                            wm3.o = true;
                        }
                    } else {
                        if (!jSONObject.optBoolean("ok", false)) {
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
                            if (jSONObjectOptJSONObject != null) {
                                s72 = wm3.b;
                                c8696wM0.R = wm3;
                                c8696wM0.S = str;
                                c8696wM0.T = c1781Rd;
                                c8696wM0.U = jSONObject;
                                c8696wM0.Y = 5;
                                if (s72.b(jSONObjectOptJSONObject, c8696wM0) == xu) {
                                    return xu;
                                }
                            }
                            wm1 = wm3;
                            jSONObject2 = jSONObject;
                            jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("pricing");
                            if (jSONObjectOptJSONObject2 != null) {
                                S72 s75 = wm1.b;
                                c8696wM0.R = wm1;
                                c8696wM0.S = str;
                                c8696wM0.T = c1781Rd;
                                c8696wM0.U = jSONObject2;
                                c8696wM0.Y = 6;
                                s75.getClass();
                                int iOptInt2 = jSONObjectOptJSONObject2.optInt("android", 0);
                                int iOptInt3 = jSONObjectOptJSONObject2.optInt("promaxMonthly", 0);
                                int iOptInt4 = jSONObjectOptJSONObject2.optInt("promaxQuarterly", 0);
                                String strOptString5 = jSONObjectOptJSONObject2.optString("buyUrl", "https://getmaya.online/android");
                                iOptInt = jSONObjectOptJSONObject2.optInt("promaxLifetime", 0);
                                if (iOptInt < 0) {
                                    i = 0;
                                } else {
                                    i = iOptInt;
                                }
                                objB = Ue3.b(C3809e62.a(S72.g, s75.a), new C8367v72(iOptInt2, iOptInt3, iOptInt4, i, strOptString5, null), c8696wM0);
                                if (objB != xu) {
                                    objB = ug3;
                                }
                                if (objB != xu) {
                                    objB = ug3;
                                }
                                if (objB == xu) {
                                    return xu;
                                }
                            }
                            str2 = str;
                            jSONObject3 = jSONObject2;
                            jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("prompts");
                            if (jSONObjectOptJSONObject3 != null) {
                                context4 = wm1.a;
                                string2 = jSONObjectOptJSONObject3.toString();
                                if (AbstractC3692df3.c(string2)) {
                                    S72.g.d(context4).l().edit().putString("prompt_bundle_json", string2).apply();
                                }
                            }
                            strOptString3 = jSONObject3.optString("toolsVersion");
                            if (strOptString3.length() <= 0) {
                                strOptString3 = null;
                            }
                            if (strOptString3 != null) {
                                AbstractC5030if3.f(wm1.e, null, 0, new C8964xM0(wm1, strOptString3, null), 3);
                            }
                            Set set = AbstractC3436ci0.a;
                            context = wm1.a;
                            jSONArrayOptJSONArray = jSONObject3.optJSONArray("freeTools");
                            if (jSONArrayOptJSONArray != null) {
                                ug2 = ug3;
                            } else {
                                arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                                length = jSONArrayOptJSONArray.length();
                                i2 = 0;
                                while (i2 < length) {
                                    arrayList.add(jSONArrayOptJSONArray.optString(i2));
                                    i2++;
                                    ug3 = ug3;
                                }
                                ug2 = ug3;
                                Set setB = AbstractC3436ci0.b(arrayList);
                                AbstractC3436ci0.c = setB;
                                try {
                                    context.getApplicationContext().getSharedPreferences("maya_free_tools", 0).edit().putString("names", AbstractC6552oM.Q(setB, ",", null, null, null, 62)).apply();
                                    break;
                                } catch (Throwable unused) {
                                }
                                try {
                                    File file = AbstractC3806e6.a;
                                    AbstractC3806e6.c("FREE tools from server: " + setB.size() + " (" + AbstractC6552oM.Q(setB, ",", null, null, null, 62) + ")");
                                    break;
                                } catch (Throwable unused2) {
                                }
                            }
                            Context context5 = wm1.a;
                            zOptBoolean = jSONObject3.optBoolean("voiceLowRam", false);
                            sharedPreferences = context5.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0);
                            if (sharedPreferences.getBoolean("voice_low_ram", false) != zOptBoolean) {
                                AbstractC6494o8.p(sharedPreferences, "voice_low_ram", zOptBoolean);
                                AbstractC3553d83.b = null;
                                File file2 = AbstractC3806e6.a;
                                if (zOptBoolean) {
                                    str6 = "ONDEVICE low-memory rule lifted for this licence by the server";
                                } else {
                                    str6 = "ONDEVICE low-memory rule back in force for this licence";
                                }
                                AbstractC3806e6.c(str6);
                            }
                            C2544Yl2 c2544Yl9 = AbstractC8319ux2.a;
                            context2 = wm1.a;
                            if (jSONObject3.has("terminalLive")) {
                                zOptBoolean2 = jSONObject3.optBoolean("terminalLive", true);
                            } else {
                                zOptBoolean2 = true;
                            }
                            c2544Yl2 = AbstractC8319ux2.b;
                            if (((Boolean) c2544Yl2.getValue()).booleanValue() != zOptBoolean2) {
                                c2544Yl2.j(null, Boolean.valueOf(zOptBoolean2));
                                try {
                                    context2.getApplicationContext().getSharedPreferences("maya_terminal", 0).edit().putBoolean("server_on", zOptBoolean2).apply();
                                    break;
                                } catch (Throwable unused3) {
                                }
                                File file3 = AbstractC3806e6.a;
                                if (zOptBoolean2) {
                                    str5 = "on";
                                } else {
                                    str5 = "off";
                                }
                                AbstractC3806e6.c("TERMINAL switch server=".concat(str5));
                                if (!zOptBoolean2) {
                                    C2276Vw2 c2276Vw2 = C2276Vw2.a;
                                    C2276Vw2.s(context2);
                                }
                            }
                            C4423gP0 c4423gP0 = AbstractC4691hP0.a;
                            AbstractC4691hP0.a(wm1.a, jSONObject3.optJSONObject("live"));
                            C1702Qj0 c1702Qj0 = C6390nk0.a;
                            C6390nk0.c(wm1.a, jSONObject3.optJSONObject("textModels"));
                            HF2 hf2 = EF2.a;
                            EF2.a(wm1.a, jSONObject3.optJSONObject("turn"));
                            jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("skills");
                            if (jSONObjectOptJSONObject4 != null) {
                                String str7 = AbstractC2873ac2.a;
                                context3 = wm1.a;
                                string = jSONObjectOptJSONObject4.toString();
                                if (AbstractC2873ac2.a(string)) {
                                    S72.g.d(context3).l().edit().putString("skill_bundle_json", string).apply();
                                    c0019Ae0 = null;
                                    AbstractC5030if3.f(wm1.e, null, 0, new C9232yM0(wm1, null), 3);
                                } else {
                                    c0019Ae0 = null;
                                }
                            } else {
                                c0019Ae0 = null;
                            }
                            if (!wm1.q) {
                                wm1.q = true;
                                S72 s76 = wm1.b;
                                AbstractC5030if3.f(s76.e, c0019Ae0, 0, new R72(s76, c0019Ae0), 3);
                            }
                            strOptString4 = jSONObject3.optString("entitlement", "free");
                            jElapsedRealtime = 0;
                            jSONObject3.optLong("graceExp", 0L);
                            c8696wM0.R = wm1;
                            c8696wM0.S = str2;
                            c8696wM0.T = c1781Rd;
                            c8696wM0.U = jSONObject3;
                            c8696wM0.V = strOptString4;
                            c8696wM0.Y = 7;
                            if (wm1.i(c1781Rd, c8696wM0) == xu) {
                                return xu;
                            }
                            c1781Rd2 = c1781Rd;
                            str3 = str2;
                            str4 = strOptString4;
                            C2544Yl2 c2544Yl10 = wm1.n;
                            gb2C = AbstractC5277jb3.c(jSONObject3.optString("tier"));
                            if (gb2C == gb2 && AbstractC2894ag3.b(str4, "licensed")) {
                                gb2C = GB2.P;
                            }
                            c2544Yl10.getClass();
                            c2544Yl10.j(null, gb2C);
                            wm1.o = true;
                            int[] iArr = C4103fC0.a;
                            if (C4103fC0.c) {
                                C2544Yl2 c2544Yl11 = wm1.f;
                                c2544Yl11.getClass();
                                c2544Yl11.j(null, xm1);
                            } else {
                                wm1.t = jSONObject3.optString("reason", "");
                                if (AbstractC2894ag3.b(str4, "licensed") && c1781Rd2.b != null) {
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                }
                                wm1.m = jElapsedRealtime;
                                interfaceC6391nk1 = wm1.f;
                                if (AbstractC2894ag3.b(str4, "licensed")) {
                                    s73 = wm1.b;
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    c8696wM0.R = wm1;
                                    c8696wM0.S = c1781Rd2;
                                    c8696wM0.T = interfaceC6391nk1;
                                    obj = null;
                                    c8696wM0.U = null;
                                    c8696wM0.V = null;
                                    c8696wM0.Y = 8;
                                    if (s73.N(str3, jCurrentTimeMillis, c8696wM0) == xu) {
                                        return xu;
                                    }
                                    interfaceC6391nk2 = interfaceC6391nk1;
                                    wm2 = wm1;
                                    C2544Yl2 c2544Yl12 = wm2.r;
                                    c2544Yl12.getClass();
                                    c2544Yl12.j(obj, "");
                                    xm0 = XM0.Q;
                                    interfaceC6391nk1 = interfaceC6391nk2;
                                    wm1 = wm2;
                                } else {
                                    obj = null;
                                    if (str3.length() == 0) {
                                        C2544Yl2 c2544Yl13 = wm1.r;
                                        c2544Yl13.getClass();
                                        c2544Yl13.j(null, "");
                                        xm0 = XM0.P;
                                    } else {
                                        C2544Yl2 c2544Yl14 = wm1.r;
                                        String strW = wm1.w();
                                        c2544Yl14.getClass();
                                        c2544Yl14.j(null, strW);
                                        xm0 = XM0.R;
                                    }
                                }
                                C2544Yl2 c2544Yl15 = (C2544Yl2) interfaceC6391nk1;
                                c2544Yl15.getClass();
                                c2544Yl15.j(obj, xm0);
                                if (c1781Rd2.b != null && wm1.f.getValue() != xm1) {
                                    C5185jF0 c5185jF0 = C5185jF0.a;
                                    AbstractC5030if3.f(wm1.e, null, 0, new C4115fF0(wm1.a.getApplicationContext(), new C8428vM0(wm1, 0), null), 3);
                                }
                            }
                            return ug2;
                        }
                        C2544Yl2 c2544Yl16 = wm3.h;
                        c2544Yl16.getClass();
                        c2544Yl16.j(null, "not_ok");
                        c8696wM0.R = null;
                        c8696wM0.S = null;
                        c8696wM0.Y = 4;
                        if (wm3.e(str, c8696wM0) == xu) {
                            return xu;
                        }
                    }
                }
                return ug3;
            case 1:
                AbstractC2093Ud abstractC2093Ud3 = (AbstractC2093Ud) c8696wM0.S;
                WM0 wm4 = c8696wM0.R;
                Gg3.i(objJ);
                abstractC2093Ud2 = abstractC2093Ud3;
                wm3 = wm4;
                str = (String) objJ;
                if (abstractC2093Ud2 instanceof C1885Sd) {
                    C2544Yl2 c2544Yl17 = wm3.h;
                    c1885Sd = (C1885Sd) abstractC2093Ud2;
                    lowerCase = c1885Sd.b;
                    if (lowerCase.length() == 0) {
                        lowerCase = AbstractC6494o8.t(c1885Sd.a).toLowerCase(Locale.ROOT);
                    }
                    c2544Yl17.getClass();
                    c2544Yl17.j(null, lowerCase);
                    c8696wM0.R = null;
                    c8696wM0.S = null;
                    c8696wM0.Y = 2;
                    if (wm3.e(str, c8696wM0) == xu) {
                        return xu;
                    }
                } else if (abstractC2093Ud2 instanceof C1989Td) {
                    wm3.f(((C1989Td) abstractC2093Ud2).a, str);
                } else {
                    if (abstractC2093Ud2 instanceof C1781Rd) {
                        throw new C6288nN();
                    }
                    c1781Rd = (C1781Rd) abstractC2093Ud2;
                    wm3.x();
                    jSONObject = c1781Rd.a;
                    if (AbstractC2894ag3.b(jSONObject.optString("action"), "suspended")) {
                        wm3.m = 0L;
                        if (C7324rE0.B(jSONObject)) {
                            C2544Yl2 c2544Yl18 = wm3.r;
                            strOptString2 = jSONObject.optString("reason");
                            if (AbstractC8011tn2.o(strOptString2)) {
                                strOptString2 = "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
                            }
                            c2544Yl18.getClass();
                            c2544Yl18.j(null, strOptString2);
                            C2544Yl2 c2544Yl19 = wm3.f;
                            XM0 xm3 = XM0.U;
                            c2544Yl19.getClass();
                            c2544Yl19.j(null, xm3);
                        } else {
                            C2544Yl2 c2544Yl20 = wm3.r;
                            strOptString = jSONObject.optString("reason");
                            if (AbstractC8011tn2.o(strOptString)) {
                                strOptString = "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.";
                            }
                            c2544Yl20.getClass();
                            c2544Yl20.j(null, strOptString);
                            c8696wM0.R = wm3;
                            c8696wM0.S = null;
                            c8696wM0.Y = 3;
                            if (wm3.i(c1781Rd, c8696wM0) == xu) {
                                return xu;
                            }
                            C2544Yl2 c2544Yl21 = wm3.f;
                            c2544Yl21.getClass();
                            c2544Yl21.j(null, xm1);
                            C2544Yl2 c2544Yl22 = wm3.n;
                            c2544Yl22.getClass();
                            c2544Yl22.j(null, gb2);
                            wm3.o = true;
                        }
                    } else {
                        if (!jSONObject.optBoolean("ok", false)) {
                            jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
                            if (jSONObjectOptJSONObject != null) {
                                s72 = wm3.b;
                                c8696wM0.R = wm3;
                                c8696wM0.S = str;
                                c8696wM0.T = c1781Rd;
                                c8696wM0.U = jSONObject;
                                c8696wM0.Y = 5;
                                if (s72.b(jSONObjectOptJSONObject, c8696wM0) == xu) {
                                    return xu;
                                }
                            }
                            wm1 = wm3;
                            jSONObject2 = jSONObject;
                            jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("pricing");
                            if (jSONObjectOptJSONObject2 != null) {
                                S72 s77 = wm1.b;
                                c8696wM0.R = wm1;
                                c8696wM0.S = str;
                                c8696wM0.T = c1781Rd;
                                c8696wM0.U = jSONObject2;
                                c8696wM0.Y = 6;
                                s77.getClass();
                                int iOptInt5 = jSONObjectOptJSONObject2.optInt("android", 0);
                                int iOptInt6 = jSONObjectOptJSONObject2.optInt("promaxMonthly", 0);
                                int iOptInt7 = jSONObjectOptJSONObject2.optInt("promaxQuarterly", 0);
                                String strOptString6 = jSONObjectOptJSONObject2.optString("buyUrl", "https://getmaya.online/android");
                                iOptInt = jSONObjectOptJSONObject2.optInt("promaxLifetime", 0);
                                if (iOptInt < 0) {
                                    i = 0;
                                } else {
                                    i = iOptInt;
                                }
                                objB = Ue3.b(C3809e62.a(S72.g, s77.a), new C8367v72(iOptInt5, iOptInt6, iOptInt7, i, strOptString6, null), c8696wM0);
                                if (objB != xu) {
                                    objB = ug3;
                                }
                                if (objB != xu) {
                                    objB = ug3;
                                }
                                if (objB == xu) {
                                    return xu;
                                }
                            }
                            str2 = str;
                            jSONObject3 = jSONObject2;
                            jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("prompts");
                            if (jSONObjectOptJSONObject3 != null) {
                                context4 = wm1.a;
                                string2 = jSONObjectOptJSONObject3.toString();
                                if (AbstractC3692df3.c(string2)) {
                                    S72.g.d(context4).l().edit().putString("prompt_bundle_json", string2).apply();
                                }
                            }
                            strOptString3 = jSONObject3.optString("toolsVersion");
                            if (strOptString3.length() <= 0) {
                                strOptString3 = null;
                            }
                            if (strOptString3 != null) {
                                AbstractC5030if3.f(wm1.e, null, 0, new C8964xM0(wm1, strOptString3, null), 3);
                            }
                            Set set2 = AbstractC3436ci0.a;
                            context = wm1.a;
                            jSONArrayOptJSONArray = jSONObject3.optJSONArray("freeTools");
                            if (jSONArrayOptJSONArray != null) {
                                arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                                length = jSONArrayOptJSONArray.length();
                                i2 = 0;
                                while (i2 < length) {
                                    arrayList.add(jSONArrayOptJSONArray.optString(i2));
                                    i2++;
                                    ug3 = ug3;
                                }
                                ug2 = ug3;
                                Set setB2 = AbstractC3436ci0.b(arrayList);
                                AbstractC3436ci0.c = setB2;
                                context.getApplicationContext().getSharedPreferences("maya_free_tools", 0).edit().putString("names", AbstractC6552oM.Q(setB2, ",", null, null, null, 62)).apply();
                                File file4 = AbstractC3806e6.a;
                                AbstractC3806e6.c("FREE tools from server: " + setB2.size() + " (" + AbstractC6552oM.Q(setB2, ",", null, null, null, 62) + ")");
                                break;
                            } else {
                                ug2 = ug3;
                            }
                            Context context6 = wm1.a;
                            zOptBoolean = jSONObject3.optBoolean("voiceLowRam", false);
                            sharedPreferences = context6.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0);
                            if (sharedPreferences.getBoolean("voice_low_ram", false) != zOptBoolean) {
                                AbstractC6494o8.p(sharedPreferences, "voice_low_ram", zOptBoolean);
                                AbstractC3553d83.b = null;
                                File file5 = AbstractC3806e6.a;
                                if (zOptBoolean) {
                                    str6 = "ONDEVICE low-memory rule lifted for this licence by the server";
                                } else {
                                    str6 = "ONDEVICE low-memory rule back in force for this licence";
                                }
                                AbstractC3806e6.c(str6);
                            }
                            C2544Yl2 c2544Yl23 = AbstractC8319ux2.a;
                            context2 = wm1.a;
                            if (jSONObject3.has("terminalLive")) {
                                zOptBoolean2 = jSONObject3.optBoolean("terminalLive", true);
                            } else {
                                zOptBoolean2 = true;
                            }
                            c2544Yl2 = AbstractC8319ux2.b;
                            if (((Boolean) c2544Yl2.getValue()).booleanValue() != zOptBoolean2) {
                                c2544Yl2.j(null, Boolean.valueOf(zOptBoolean2));
                                context2.getApplicationContext().getSharedPreferences("maya_terminal", 0).edit().putBoolean("server_on", zOptBoolean2).apply();
                                File file6 = AbstractC3806e6.a;
                                if (zOptBoolean2) {
                                    str5 = "on";
                                } else {
                                    str5 = "off";
                                }
                                AbstractC3806e6.c("TERMINAL switch server=".concat(str5));
                                if (!zOptBoolean2) {
                                    C2276Vw2 c2276Vw3 = C2276Vw2.a;
                                    C2276Vw2.s(context2);
                                }
                            }
                            C4423gP0 c4423gP1 = AbstractC4691hP0.a;
                            AbstractC4691hP0.a(wm1.a, jSONObject3.optJSONObject("live"));
                            C1702Qj0 c1702Qj1 = C6390nk0.a;
                            C6390nk0.c(wm1.a, jSONObject3.optJSONObject("textModels"));
                            HF2 hf3 = EF2.a;
                            EF2.a(wm1.a, jSONObject3.optJSONObject("turn"));
                            jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("skills");
                            if (jSONObjectOptJSONObject4 != null) {
                                String str8 = AbstractC2873ac2.a;
                                context3 = wm1.a;
                                string = jSONObjectOptJSONObject4.toString();
                                if (AbstractC2873ac2.a(string)) {
                                    c0019Ae0 = null;
                                } else {
                                    S72.g.d(context3).l().edit().putString("skill_bundle_json", string).apply();
                                    c0019Ae0 = null;
                                    AbstractC5030if3.f(wm1.e, null, 0, new C9232yM0(wm1, null), 3);
                                }
                            } else {
                                c0019Ae0 = null;
                            }
                            if (!wm1.q) {
                                wm1.q = true;
                                S72 s78 = wm1.b;
                                AbstractC5030if3.f(s78.e, c0019Ae0, 0, new R72(s78, c0019Ae0), 3);
                            }
                            strOptString4 = jSONObject3.optString("entitlement", "free");
                            jElapsedRealtime = 0;
                            jSONObject3.optLong("graceExp", 0L);
                            c8696wM0.R = wm1;
                            c8696wM0.S = str2;
                            c8696wM0.T = c1781Rd;
                            c8696wM0.U = jSONObject3;
                            c8696wM0.V = strOptString4;
                            c8696wM0.Y = 7;
                            if (wm1.i(c1781Rd, c8696wM0) == xu) {
                                return xu;
                            }
                            c1781Rd2 = c1781Rd;
                            str3 = str2;
                            str4 = strOptString4;
                            C2544Yl2 c2544Yl110 = wm1.n;
                            gb2C = AbstractC5277jb3.c(jSONObject3.optString("tier"));
                            if (gb2C == gb2) {
                                gb2C = GB2.P;
                            }
                            c2544Yl110.getClass();
                            c2544Yl110.j(null, gb2C);
                            wm1.o = true;
                            int[] iArr2 = C4103fC0.a;
                            if (C4103fC0.c) {
                                C2544Yl2 c2544Yl111 = wm1.f;
                                c2544Yl111.getClass();
                                c2544Yl111.j(null, xm1);
                            } else {
                                wm1.t = jSONObject3.optString("reason", "");
                                if (AbstractC2894ag3.b(str4, "licensed")) {
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                }
                                wm1.m = jElapsedRealtime;
                                interfaceC6391nk1 = wm1.f;
                                if (AbstractC2894ag3.b(str4, "licensed")) {
                                    s73 = wm1.b;
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    c8696wM0.R = wm1;
                                    c8696wM0.S = c1781Rd2;
                                    c8696wM0.T = interfaceC6391nk1;
                                    obj = null;
                                    c8696wM0.U = null;
                                    c8696wM0.V = null;
                                    c8696wM0.Y = 8;
                                    if (s73.N(str3, jCurrentTimeMillis, c8696wM0) == xu) {
                                        return xu;
                                    }
                                    interfaceC6391nk2 = interfaceC6391nk1;
                                    wm2 = wm1;
                                    C2544Yl2 c2544Yl112 = wm2.r;
                                    c2544Yl112.getClass();
                                    c2544Yl112.j(obj, "");
                                    xm0 = XM0.Q;
                                    interfaceC6391nk1 = interfaceC6391nk2;
                                    wm1 = wm2;
                                } else {
                                    obj = null;
                                    if (str3.length() == 0) {
                                        C2544Yl2 c2544Yl113 = wm1.r;
                                        c2544Yl113.getClass();
                                        c2544Yl113.j(null, "");
                                        xm0 = XM0.P;
                                    } else {
                                        C2544Yl2 c2544Yl114 = wm1.r;
                                        String strW2 = wm1.w();
                                        c2544Yl114.getClass();
                                        c2544Yl114.j(null, strW2);
                                        xm0 = XM0.R;
                                    }
                                }
                                C2544Yl2 c2544Yl115 = (C2544Yl2) interfaceC6391nk1;
                                c2544Yl115.getClass();
                                c2544Yl115.j(obj, xm0);
                                if (c1781Rd2.b != null) {
                                    C5185jF0 c5185jF1 = C5185jF0.a;
                                    AbstractC5030if3.f(wm1.e, null, 0, new C4115fF0(wm1.a.getApplicationContext(), new C8428vM0(wm1, 0), null), 3);
                                }
                            }
                            return ug2;
                        }
                        C2544Yl2 c2544Yl116 = wm3.h;
                        c2544Yl116.getClass();
                        c2544Yl116.j(null, "not_ok");
                        c8696wM0.R = null;
                        c8696wM0.S = null;
                        c8696wM0.Y = 4;
                        if (wm3.e(str, c8696wM0) == xu) {
                            return xu;
                        }
                    }
                }
                return ug3;
            case 2:
            case 4:
                Gg3.i(objJ);
                return ug3;
            case 3:
                wm3 = c8696wM0.R;
                Gg3.i(objJ);
                C2544Yl2 c2544Yl24 = wm3.f;
                c2544Yl24.getClass();
                c2544Yl24.j(null, xm1);
                C2544Yl2 c2544Yl25 = wm3.n;
                c2544Yl25.getClass();
                c2544Yl25.j(null, gb2);
                wm3.o = true;
                return ug3;
            case 5:
                jSONObject2 = c8696wM0.U;
                c1781Rd = (C1781Rd) c8696wM0.T;
                str = (String) c8696wM0.S;
                wm1 = c8696wM0.R;
                Gg3.i(objJ);
                jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("pricing");
                if (jSONObjectOptJSONObject2 != null) {
                    S72 s79 = wm1.b;
                    c8696wM0.R = wm1;
                    c8696wM0.S = str;
                    c8696wM0.T = c1781Rd;
                    c8696wM0.U = jSONObject2;
                    c8696wM0.Y = 6;
                    s79.getClass();
                    int iOptInt8 = jSONObjectOptJSONObject2.optInt("android", 0);
                    int iOptInt9 = jSONObjectOptJSONObject2.optInt("promaxMonthly", 0);
                    int iOptInt10 = jSONObjectOptJSONObject2.optInt("promaxQuarterly", 0);
                    String strOptString7 = jSONObjectOptJSONObject2.optString("buyUrl", "https://getmaya.online/android");
                    iOptInt = jSONObjectOptJSONObject2.optInt("promaxLifetime", 0);
                    if (iOptInt < 0) {
                        i = 0;
                    } else {
                        i = iOptInt;
                    }
                    objB = Ue3.b(C3809e62.a(S72.g, s79.a), new C8367v72(iOptInt8, iOptInt9, iOptInt10, i, strOptString7, null), c8696wM0);
                    if (objB != xu) {
                        objB = ug3;
                    }
                    if (objB != xu) {
                        objB = ug3;
                    }
                    if (objB == xu) {
                        return xu;
                    }
                }
                str2 = str;
                jSONObject3 = jSONObject2;
                jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("prompts");
                if (jSONObjectOptJSONObject3 != null) {
                    context4 = wm1.a;
                    string2 = jSONObjectOptJSONObject3.toString();
                    if (AbstractC3692df3.c(string2)) {
                        S72.g.d(context4).l().edit().putString("prompt_bundle_json", string2).apply();
                    }
                }
                strOptString3 = jSONObject3.optString("toolsVersion");
                if (strOptString3.length() <= 0) {
                    strOptString3 = null;
                }
                if (strOptString3 != null) {
                    AbstractC5030if3.f(wm1.e, null, 0, new C8964xM0(wm1, strOptString3, null), 3);
                }
                Set set3 = AbstractC3436ci0.a;
                context = wm1.a;
                jSONArrayOptJSONArray = jSONObject3.optJSONArray("freeTools");
                if (jSONArrayOptJSONArray != null) {
                    arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                    length = jSONArrayOptJSONArray.length();
                    i2 = 0;
                    while (i2 < length) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i2));
                        i2++;
                        ug3 = ug3;
                    }
                    ug2 = ug3;
                    Set setB3 = AbstractC3436ci0.b(arrayList);
                    AbstractC3436ci0.c = setB3;
                    context.getApplicationContext().getSharedPreferences("maya_free_tools", 0).edit().putString("names", AbstractC6552oM.Q(setB3, ",", null, null, null, 62)).apply();
                    File file7 = AbstractC3806e6.a;
                    AbstractC3806e6.c("FREE tools from server: " + setB3.size() + " (" + AbstractC6552oM.Q(setB3, ",", null, null, null, 62) + ")");
                    break;
                } else {
                    ug2 = ug3;
                }
                Context context7 = wm1.a;
                zOptBoolean = jSONObject3.optBoolean("voiceLowRam", false);
                sharedPreferences = context7.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0);
                if (sharedPreferences.getBoolean("voice_low_ram", false) != zOptBoolean) {
                    AbstractC6494o8.p(sharedPreferences, "voice_low_ram", zOptBoolean);
                    AbstractC3553d83.b = null;
                    File file8 = AbstractC3806e6.a;
                    if (zOptBoolean) {
                        str6 = "ONDEVICE low-memory rule lifted for this licence by the server";
                    } else {
                        str6 = "ONDEVICE low-memory rule back in force for this licence";
                    }
                    AbstractC3806e6.c(str6);
                }
                C2544Yl2 c2544Yl26 = AbstractC8319ux2.a;
                context2 = wm1.a;
                if (jSONObject3.has("terminalLive")) {
                    zOptBoolean2 = jSONObject3.optBoolean("terminalLive", true);
                } else {
                    zOptBoolean2 = true;
                }
                c2544Yl2 = AbstractC8319ux2.b;
                if (((Boolean) c2544Yl2.getValue()).booleanValue() != zOptBoolean2) {
                    c2544Yl2.j(null, Boolean.valueOf(zOptBoolean2));
                    context2.getApplicationContext().getSharedPreferences("maya_terminal", 0).edit().putBoolean("server_on", zOptBoolean2).apply();
                    File file9 = AbstractC3806e6.a;
                    if (zOptBoolean2) {
                        str5 = "on";
                    } else {
                        str5 = "off";
                    }
                    AbstractC3806e6.c("TERMINAL switch server=".concat(str5));
                    if (!zOptBoolean2) {
                        C2276Vw2 c2276Vw4 = C2276Vw2.a;
                        C2276Vw2.s(context2);
                    }
                }
                C4423gP0 c4423gP2 = AbstractC4691hP0.a;
                AbstractC4691hP0.a(wm1.a, jSONObject3.optJSONObject("live"));
                C1702Qj0 c1702Qj2 = C6390nk0.a;
                C6390nk0.c(wm1.a, jSONObject3.optJSONObject("textModels"));
                HF2 hf4 = EF2.a;
                EF2.a(wm1.a, jSONObject3.optJSONObject("turn"));
                jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("skills");
                if (jSONObjectOptJSONObject4 != null) {
                    String str9 = AbstractC2873ac2.a;
                    context3 = wm1.a;
                    string = jSONObjectOptJSONObject4.toString();
                    if (AbstractC2873ac2.a(string)) {
                        c0019Ae0 = null;
                    } else {
                        S72.g.d(context3).l().edit().putString("skill_bundle_json", string).apply();
                        c0019Ae0 = null;
                        AbstractC5030if3.f(wm1.e, null, 0, new C9232yM0(wm1, null), 3);
                    }
                } else {
                    c0019Ae0 = null;
                }
                if (!wm1.q) {
                    wm1.q = true;
                    S72 s710 = wm1.b;
                    AbstractC5030if3.f(s710.e, c0019Ae0, 0, new R72(s710, c0019Ae0), 3);
                }
                strOptString4 = jSONObject3.optString("entitlement", "free");
                jElapsedRealtime = 0;
                jSONObject3.optLong("graceExp", 0L);
                c8696wM0.R = wm1;
                c8696wM0.S = str2;
                c8696wM0.T = c1781Rd;
                c8696wM0.U = jSONObject3;
                c8696wM0.V = strOptString4;
                c8696wM0.Y = 7;
                if (wm1.i(c1781Rd, c8696wM0) == xu) {
                    return xu;
                }
                c1781Rd2 = c1781Rd;
                str3 = str2;
                str4 = strOptString4;
                C2544Yl2 c2544Yl117 = wm1.n;
                gb2C = AbstractC5277jb3.c(jSONObject3.optString("tier"));
                if (gb2C == gb2) {
                    gb2C = GB2.P;
                }
                c2544Yl117.getClass();
                c2544Yl117.j(null, gb2C);
                wm1.o = true;
                int[] iArr3 = C4103fC0.a;
                if (C4103fC0.c) {
                    C2544Yl2 c2544Yl118 = wm1.f;
                    c2544Yl118.getClass();
                    c2544Yl118.j(null, xm1);
                } else {
                    wm1.t = jSONObject3.optString("reason", "");
                    if (AbstractC2894ag3.b(str4, "licensed")) {
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    wm1.m = jElapsedRealtime;
                    interfaceC6391nk1 = wm1.f;
                    if (AbstractC2894ag3.b(str4, "licensed")) {
                        s73 = wm1.b;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        c8696wM0.R = wm1;
                        c8696wM0.S = c1781Rd2;
                        c8696wM0.T = interfaceC6391nk1;
                        obj = null;
                        c8696wM0.U = null;
                        c8696wM0.V = null;
                        c8696wM0.Y = 8;
                        if (s73.N(str3, jCurrentTimeMillis, c8696wM0) == xu) {
                            return xu;
                        }
                        interfaceC6391nk2 = interfaceC6391nk1;
                        wm2 = wm1;
                        C2544Yl2 c2544Yl119 = wm2.r;
                        c2544Yl119.getClass();
                        c2544Yl119.j(obj, "");
                        xm0 = XM0.Q;
                        interfaceC6391nk1 = interfaceC6391nk2;
                        wm1 = wm2;
                    } else {
                        obj = null;
                        if (str3.length() == 0) {
                            C2544Yl2 c2544Yl1110 = wm1.r;
                            c2544Yl1110.getClass();
                            c2544Yl1110.j(null, "");
                            xm0 = XM0.P;
                        } else {
                            C2544Yl2 c2544Yl1111 = wm1.r;
                            String strW3 = wm1.w();
                            c2544Yl1111.getClass();
                            c2544Yl1111.j(null, strW3);
                            xm0 = XM0.R;
                        }
                    }
                    C2544Yl2 c2544Yl1112 = (C2544Yl2) interfaceC6391nk1;
                    c2544Yl1112.getClass();
                    c2544Yl1112.j(obj, xm0);
                    if (c1781Rd2.b != null) {
                        C5185jF0 c5185jF2 = C5185jF0.a;
                        AbstractC5030if3.f(wm1.e, null, 0, new C4115fF0(wm1.a.getApplicationContext(), new C8428vM0(wm1, 0), null), 3);
                    }
                }
                return ug2;
            case 6:
                jSONObject2 = c8696wM0.U;
                c1781Rd = (C1781Rd) c8696wM0.T;
                str = (String) c8696wM0.S;
                wm1 = c8696wM0.R;
                Gg3.i(objJ);
                str2 = str;
                jSONObject3 = jSONObject2;
                jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("prompts");
                if (jSONObjectOptJSONObject3 != null) {
                    context4 = wm1.a;
                    string2 = jSONObjectOptJSONObject3.toString();
                    if (AbstractC3692df3.c(string2)) {
                        S72.g.d(context4).l().edit().putString("prompt_bundle_json", string2).apply();
                    }
                }
                strOptString3 = jSONObject3.optString("toolsVersion");
                if (strOptString3.length() <= 0) {
                    strOptString3 = null;
                }
                if (strOptString3 != null) {
                    AbstractC5030if3.f(wm1.e, null, 0, new C8964xM0(wm1, strOptString3, null), 3);
                }
                Set set4 = AbstractC3436ci0.a;
                context = wm1.a;
                jSONArrayOptJSONArray = jSONObject3.optJSONArray("freeTools");
                if (jSONArrayOptJSONArray != null) {
                    arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                    length = jSONArrayOptJSONArray.length();
                    i2 = 0;
                    while (i2 < length) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i2));
                        i2++;
                        ug3 = ug3;
                    }
                    ug2 = ug3;
                    Set setB4 = AbstractC3436ci0.b(arrayList);
                    AbstractC3436ci0.c = setB4;
                    context.getApplicationContext().getSharedPreferences("maya_free_tools", 0).edit().putString("names", AbstractC6552oM.Q(setB4, ",", null, null, null, 62)).apply();
                    File file10 = AbstractC3806e6.a;
                    AbstractC3806e6.c("FREE tools from server: " + setB4.size() + " (" + AbstractC6552oM.Q(setB4, ",", null, null, null, 62) + ")");
                    break;
                } else {
                    ug2 = ug3;
                }
                Context context8 = wm1.a;
                zOptBoolean = jSONObject3.optBoolean("voiceLowRam", false);
                sharedPreferences = context8.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0);
                if (sharedPreferences.getBoolean("voice_low_ram", false) != zOptBoolean) {
                    AbstractC6494o8.p(sharedPreferences, "voice_low_ram", zOptBoolean);
                    AbstractC3553d83.b = null;
                    File file11 = AbstractC3806e6.a;
                    if (zOptBoolean) {
                        str6 = "ONDEVICE low-memory rule lifted for this licence by the server";
                    } else {
                        str6 = "ONDEVICE low-memory rule back in force for this licence";
                    }
                    AbstractC3806e6.c(str6);
                }
                C2544Yl2 c2544Yl27 = AbstractC8319ux2.a;
                context2 = wm1.a;
                if (jSONObject3.has("terminalLive")) {
                    zOptBoolean2 = jSONObject3.optBoolean("terminalLive", true);
                } else {
                    zOptBoolean2 = true;
                }
                c2544Yl2 = AbstractC8319ux2.b;
                if (((Boolean) c2544Yl2.getValue()).booleanValue() != zOptBoolean2) {
                    c2544Yl2.j(null, Boolean.valueOf(zOptBoolean2));
                    context2.getApplicationContext().getSharedPreferences("maya_terminal", 0).edit().putBoolean("server_on", zOptBoolean2).apply();
                    File file12 = AbstractC3806e6.a;
                    if (zOptBoolean2) {
                        str5 = "on";
                    } else {
                        str5 = "off";
                    }
                    AbstractC3806e6.c("TERMINAL switch server=".concat(str5));
                    if (!zOptBoolean2) {
                        C2276Vw2 c2276Vw5 = C2276Vw2.a;
                        C2276Vw2.s(context2);
                    }
                }
                C4423gP0 c4423gP3 = AbstractC4691hP0.a;
                AbstractC4691hP0.a(wm1.a, jSONObject3.optJSONObject("live"));
                C1702Qj0 c1702Qj3 = C6390nk0.a;
                C6390nk0.c(wm1.a, jSONObject3.optJSONObject("textModels"));
                HF2 hf5 = EF2.a;
                EF2.a(wm1.a, jSONObject3.optJSONObject("turn"));
                jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("skills");
                if (jSONObjectOptJSONObject4 != null) {
                    String str10 = AbstractC2873ac2.a;
                    context3 = wm1.a;
                    string = jSONObjectOptJSONObject4.toString();
                    if (AbstractC2873ac2.a(string)) {
                        c0019Ae0 = null;
                    } else {
                        S72.g.d(context3).l().edit().putString("skill_bundle_json", string).apply();
                        c0019Ae0 = null;
                        AbstractC5030if3.f(wm1.e, null, 0, new C9232yM0(wm1, null), 3);
                    }
                } else {
                    c0019Ae0 = null;
                }
                if (!wm1.q) {
                    wm1.q = true;
                    S72 s711 = wm1.b;
                    AbstractC5030if3.f(s711.e, c0019Ae0, 0, new R72(s711, c0019Ae0), 3);
                }
                strOptString4 = jSONObject3.optString("entitlement", "free");
                jElapsedRealtime = 0;
                jSONObject3.optLong("graceExp", 0L);
                c8696wM0.R = wm1;
                c8696wM0.S = str2;
                c8696wM0.T = c1781Rd;
                c8696wM0.U = jSONObject3;
                c8696wM0.V = strOptString4;
                c8696wM0.Y = 7;
                if (wm1.i(c1781Rd, c8696wM0) == xu) {
                    return xu;
                }
                c1781Rd2 = c1781Rd;
                str3 = str2;
                str4 = strOptString4;
                C2544Yl2 c2544Yl1113 = wm1.n;
                gb2C = AbstractC5277jb3.c(jSONObject3.optString("tier"));
                if (gb2C == gb2) {
                    gb2C = GB2.P;
                }
                c2544Yl1113.getClass();
                c2544Yl1113.j(null, gb2C);
                wm1.o = true;
                int[] iArr4 = C4103fC0.a;
                if (C4103fC0.c) {
                    C2544Yl2 c2544Yl1114 = wm1.f;
                    c2544Yl1114.getClass();
                    c2544Yl1114.j(null, xm1);
                } else {
                    wm1.t = jSONObject3.optString("reason", "");
                    if (AbstractC2894ag3.b(str4, "licensed")) {
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    wm1.m = jElapsedRealtime;
                    interfaceC6391nk1 = wm1.f;
                    if (AbstractC2894ag3.b(str4, "licensed")) {
                        s73 = wm1.b;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        c8696wM0.R = wm1;
                        c8696wM0.S = c1781Rd2;
                        c8696wM0.T = interfaceC6391nk1;
                        obj = null;
                        c8696wM0.U = null;
                        c8696wM0.V = null;
                        c8696wM0.Y = 8;
                        if (s73.N(str3, jCurrentTimeMillis, c8696wM0) == xu) {
                            return xu;
                        }
                        interfaceC6391nk2 = interfaceC6391nk1;
                        wm2 = wm1;
                        C2544Yl2 c2544Yl1115 = wm2.r;
                        c2544Yl1115.getClass();
                        c2544Yl1115.j(obj, "");
                        xm0 = XM0.Q;
                        interfaceC6391nk1 = interfaceC6391nk2;
                        wm1 = wm2;
                    } else {
                        obj = null;
                        if (str3.length() == 0) {
                            C2544Yl2 c2544Yl1116 = wm1.r;
                            c2544Yl1116.getClass();
                            c2544Yl1116.j(null, "");
                            xm0 = XM0.P;
                        } else {
                            C2544Yl2 c2544Yl1117 = wm1.r;
                            String strW4 = wm1.w();
                            c2544Yl1117.getClass();
                            c2544Yl1117.j(null, strW4);
                            xm0 = XM0.R;
                        }
                    }
                    C2544Yl2 c2544Yl1118 = (C2544Yl2) interfaceC6391nk1;
                    c2544Yl1118.getClass();
                    c2544Yl1118.j(obj, xm0);
                    if (c1781Rd2.b != null) {
                        C5185jF0 c5185jF3 = C5185jF0.a;
                        AbstractC5030if3.f(wm1.e, null, 0, new C4115fF0(wm1.a.getApplicationContext(), new C8428vM0(wm1, 0), null), 3);
                    }
                }
                return ug2;
            case 7:
                str4 = c8696wM0.V;
                jSONObject3 = c8696wM0.U;
                C1781Rd c1781Rd3 = (C1781Rd) c8696wM0.T;
                String str11 = (String) c8696wM0.S;
                WM0 wm5 = c8696wM0.R;
                Gg3.i(objJ);
                c1781Rd2 = c1781Rd3;
                ug2 = ug3;
                str3 = str11;
                wm1 = wm5;
                jElapsedRealtime = 0;
                C2544Yl2 c2544Yl1119 = wm1.n;
                gb2C = AbstractC5277jb3.c(jSONObject3.optString("tier"));
                if (gb2C == gb2) {
                    gb2C = GB2.P;
                }
                c2544Yl1119.getClass();
                c2544Yl1119.j(null, gb2C);
                wm1.o = true;
                int[] iArr5 = C4103fC0.a;
                if (C4103fC0.c) {
                    C2544Yl2 c2544Yl11110 = wm1.f;
                    c2544Yl11110.getClass();
                    c2544Yl11110.j(null, xm1);
                } else {
                    wm1.t = jSONObject3.optString("reason", "");
                    if (AbstractC2894ag3.b(str4, "licensed")) {
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    wm1.m = jElapsedRealtime;
                    interfaceC6391nk1 = wm1.f;
                    if (AbstractC2894ag3.b(str4, "licensed")) {
                        s73 = wm1.b;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        c8696wM0.R = wm1;
                        c8696wM0.S = c1781Rd2;
                        c8696wM0.T = interfaceC6391nk1;
                        obj = null;
                        c8696wM0.U = null;
                        c8696wM0.V = null;
                        c8696wM0.Y = 8;
                        if (s73.N(str3, jCurrentTimeMillis, c8696wM0) == xu) {
                            return xu;
                        }
                        interfaceC6391nk2 = interfaceC6391nk1;
                        wm2 = wm1;
                        C2544Yl2 c2544Yl11111 = wm2.r;
                        c2544Yl11111.getClass();
                        c2544Yl11111.j(obj, "");
                        xm0 = XM0.Q;
                        interfaceC6391nk1 = interfaceC6391nk2;
                        wm1 = wm2;
                    } else {
                        obj = null;
                        if (str3.length() == 0) {
                            C2544Yl2 c2544Yl11112 = wm1.r;
                            c2544Yl11112.getClass();
                            c2544Yl11112.j(null, "");
                            xm0 = XM0.P;
                        } else {
                            C2544Yl2 c2544Yl11113 = wm1.r;
                            String strW5 = wm1.w();
                            c2544Yl11113.getClass();
                            c2544Yl11113.j(null, strW5);
                            xm0 = XM0.R;
                        }
                    }
                    C2544Yl2 c2544Yl11114 = (C2544Yl2) interfaceC6391nk1;
                    c2544Yl11114.getClass();
                    c2544Yl11114.j(obj, xm0);
                    if (c1781Rd2.b != null) {
                        C5185jF0 c5185jF4 = C5185jF0.a;
                        AbstractC5030if3.f(wm1.e, null, 0, new C4115fF0(wm1.a.getApplicationContext(), new C8428vM0(wm1, 0), null), 3);
                    }
                }
                return ug2;
            case 8:
                interfaceC6391nk2 = (InterfaceC6391nk1) c8696wM0.T;
                c1781Rd2 = (C1781Rd) c8696wM0.S;
                wm2 = c8696wM0.R;
                Gg3.i(objJ);
                ug2 = ug3;
                obj = null;
                C2544Yl2 c2544Yl11115 = wm2.r;
                c2544Yl11115.getClass();
                c2544Yl11115.j(obj, "");
                xm0 = XM0.Q;
                interfaceC6391nk1 = interfaceC6391nk2;
                wm1 = wm2;
                C2544Yl2 c2544Yl11116 = (C2544Yl2) interfaceC6391nk1;
                c2544Yl11116.getClass();
                c2544Yl11116.j(obj, xm0);
                if (c1781Rd2.b != null) {
                    C5185jF0 c5185jF5 = C5185jF0.a;
                    AbstractC5030if3.f(wm1.e, null, 0, new C4115fF0(wm1.a.getApplicationContext(), new C8428vM0(wm1, 0), null), 3);
                }
                return ug2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00cc -> B:51:0x00cf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.WM0 r17, defpackage.InterfaceC4174fU r18) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.WM0.b(WM0, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:37:0x00b4, B:39:0x00ba, B:43:0x00c2, B:46:0x00c7, B:48:0x00d1, B:64:0x0179, B:49:0x00d9, B:51:0x00e2, B:53:0x0109, B:54:0x013a, B:56:0x0140, B:63:0x0169, B:57:0x0151, B:59:0x0155, B:60:0x0162, B:67:0x0183, B:68:0x0188), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:37:0x00b4, B:39:0x00ba, B:43:0x00c2, B:46:0x00c7, B:48:0x00d1, B:64:0x0179, B:49:0x00d9, B:51:0x00e2, B:53:0x0109, B:54:0x013a, B:56:0x0140, B:63:0x0169, B:57:0x0151, B:59:0x0155, B:60:0x0162, B:67:0x0183, B:68:0x0188), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0140 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:37:0x00b4, B:39:0x00ba, B:43:0x00c2, B:46:0x00c7, B:48:0x00d1, B:64:0x0179, B:49:0x00d9, B:51:0x00e2, B:53:0x0109, B:54:0x013a, B:56:0x0140, B:63:0x0169, B:57:0x0151, B:59:0x0155, B:60:0x0162, B:67:0x0183, B:68:0x0188), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0151 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:37:0x00b4, B:39:0x00ba, B:43:0x00c2, B:46:0x00c7, B:48:0x00d1, B:64:0x0179, B:49:0x00d9, B:51:0x00e2, B:53:0x0109, B:54:0x013a, B:56:0x0140, B:63:0x0169, B:57:0x0151, B:59:0x0155, B:60:0x0162, B:67:0x0183, B:68:0x0188), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0155 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:37:0x00b4, B:39:0x00ba, B:43:0x00c2, B:46:0x00c7, B:48:0x00d1, B:64:0x0179, B:49:0x00d9, B:51:0x00e2, B:53:0x0109, B:54:0x013a, B:56:0x0140, B:63:0x0169, B:57:0x0151, B:59:0x0155, B:60:0x0162, B:67:0x0183, B:68:0x0188), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0162 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:37:0x00b4, B:39:0x00ba, B:43:0x00c2, B:46:0x00c7, B:48:0x00d1, B:64:0x0179, B:49:0x00d9, B:51:0x00e2, B:53:0x0109, B:54:0x013a, B:56:0x0140, B:63:0x0169, B:57:0x0151, B:59:0x0155, B:60:0x0162, B:67:0x0183, B:68:0x0188), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x0183 A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:14:0x003d, B:37:0x00b4, B:39:0x00ba, B:43:0x00c2, B:46:0x00c7, B:48:0x00d1, B:64:0x0179, B:49:0x00d9, B:51:0x00e2, B:53:0x0109, B:54:0x013a, B:56:0x0140, B:63:0x0169, B:57:0x0151, B:59:0x0155, B:60:0x0162, B:67:0x0183, B:68:0x0188), top: B:73:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x0140, please report this as an issue */
    public static final Object c(WM0 wm0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        IM0 im0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Object objJ;
        WM0 wm1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Object objY;
        WM0 wm2;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        AbstractC2093Ud abstractC2093Ud;
        C1781Rd c1781Rd;
        String strConcat;
        wm0.getClass();
        if (interfaceC4174fU instanceof IM0) {
            im0 = (IM0) interfaceC4174fU;
            int i = im0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                im0.W = i - Integer.MIN_VALUE;
            } else {
                im0 = new IM0(wm0, interfaceC4174fU);
            }
        } else {
            im0 = new IM0(wm0, interfaceC4174fU);
        }
        Object obj = im0.U;
        Object objValueOf = XU.O;
        int i2 = im0.W;
        boolean zA = true;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = wm0.v;
                im0.R = wm0;
                im0.S = c0772Hk1;
                im0.W = 1;
                Object objD = c0772Hk1.d(im0, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD != objValueOf) {
                }
                return objValueOf;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    wm0 = im0.T;
                    InterfaceC0460Ek1 interfaceC0460Ek4 = im0.S;
                    wm1 = im0.R;
                    try {
                        Gg3.i(obj);
                        objJ = obj;
                        interfaceC0460Ek1 = interfaceC0460Ek4;
                        JSONObject jSONObjectG = wm0.g((String) objJ);
                        C3302cC2 c3302cC2 = C3302cC2.a;
                        JSONObject jSONObjectPut = jSONObjectG.put("have", C3302cC2.f);
                        im0.R = wm1;
                        im0.S = interfaceC0460Ek1;
                        im0.T = null;
                        im0.W = 3;
                        objY = wm1.y("/api/android/tools", jSONObjectPut, im0);
                        if (objY != objValueOf) {
                            wm2 = wm1;
                            InterfaceC0460Ek1 interfaceC0460Ek5 = interfaceC0460Ek1;
                            obj = objY;
                            interfaceC0460Ek3 = interfaceC0460Ek5;
                        }
                        return objValueOf;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC0460Ek2 = interfaceC0460Ek4;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = im0.S;
                    wm2 = im0.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                ((C0772Hk1) interfaceC0460Ek2).f(null);
                throw th;
            }
            InterfaceC0460Ek1 interfaceC0460Ek6 = im0.S;
            WM0 wm3 = im0.R;
            Gg3.i(obj);
            interfaceC0460Ek1 = interfaceC0460Ek6;
            wm0 = wm3;
            abstractC2093Ud = (AbstractC2093Ud) obj;
            if (abstractC2093Ud instanceof C1781Rd) {
                c1781Rd = (C1781Rd) abstractC2093Ud;
            } else {
                c1781Rd = null;
            }
            if (c1781Rd == null && c1781Rd.b != null) {
                JSONObject jSONObject = c1781Rd.a;
                if (jSONObject.optBoolean("same")) {
                    C3302cC2 c3302cC3 = C3302cC2.a;
                    zA = C3302cC2.a();
                } else {
                    wm2.getClass();
                    if (p(jSONObject)) {
                        Bb3.o((File) wm2.u.getValue(), c1781Rd.b);
                        File file = AbstractC3806e6.a;
                        C3302cC2 c3302cC4 = C3302cC2.a;
                        AbstractC3806e6.c("TOOLS installed n=" + C3302cC2.e.size() + " version=" + C3302cC2.f);
                    } else {
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("TOOLS answer not usable ok=" + jSONObject.optBoolean("ok") + " action=" + jSONObject.optString("action"));
                    }
                }
                objValueOf = Boolean.valueOf(zA);
                ((C0772Hk1) interfaceC0460Ek3).f(null);
                return objValueOf;
            }
            File file3 = AbstractC3806e6.a;
            if (abstractC2093Ud instanceof C1885Sd) {
                strConcat = "unreachable " + ((C1885Sd) abstractC2093Ud).b;
            } else if (abstractC2093Ud instanceof C1989Td) {
                strConcat = "unverified ".concat(AbstractC6494o8.v(((C1989Td) abstractC2093Ud).a));
            } else {
                if (!(abstractC2093Ud instanceof C1781Rd)) {
                    throw new C6288nN();
                }
                strConcat = "unsigned";
            }
            AbstractC3806e6.c("TOOLS fetch failed " + strConcat);
            zA = false;
            objValueOf = Boolean.valueOf(zA);
            ((C0772Hk1) interfaceC0460Ek3).f(null);
            return objValueOf;
            S72 s72 = wm0.b;
            im0.R = wm0;
            im0.S = interfaceC0460Ek1;
            im0.T = wm0;
            im0.W = 2;
            objJ = s72.j(im0);
            if (objJ != objValueOf) {
                wm1 = wm0;
                interfaceC0460Ek1 = interfaceC0460Ek1;
                JSONObject jSONObjectG2 = wm0.g((String) objJ);
                C3302cC2 c3302cC5 = C3302cC2.a;
                JSONObject jSONObjectPut2 = jSONObjectG2.put("have", C3302cC2.f);
                im0.R = wm1;
                im0.S = interfaceC0460Ek1;
                im0.T = null;
                im0.W = 3;
                objY = wm1.y("/api/android/tools", jSONObjectPut2, im0);
                if (objY != objValueOf) {
                    wm2 = wm1;
                    InterfaceC0460Ek1 interfaceC0460Ek7 = interfaceC0460Ek1;
                    obj = objY;
                    interfaceC0460Ek3 = interfaceC0460Ek7;
                    abstractC2093Ud = (AbstractC2093Ud) obj;
                    if (abstractC2093Ud instanceof C1781Rd) {
                        c1781Rd = (C1781Rd) abstractC2093Ud;
                    } else {
                        c1781Rd = null;
                    }
                    if (c1781Rd == null) {
                        File file4 = AbstractC3806e6.a;
                        if (abstractC2093Ud instanceof C1885Sd) {
                            strConcat = "unreachable " + ((C1885Sd) abstractC2093Ud).b;
                        } else if (abstractC2093Ud instanceof C1989Td) {
                            strConcat = "unverified ".concat(AbstractC6494o8.v(((C1989Td) abstractC2093Ud).a));
                        } else {
                            if (!(abstractC2093Ud instanceof C1781Rd)) {
                                throw new C6288nN();
                            }
                            strConcat = "unsigned";
                        }
                        AbstractC3806e6.c("TOOLS fetch failed " + strConcat);
                        zA = false;
                    } else {
                        File file5 = AbstractC3806e6.a;
                        if (abstractC2093Ud instanceof C1885Sd) {
                            strConcat = "unreachable " + ((C1885Sd) abstractC2093Ud).b;
                        } else if (abstractC2093Ud instanceof C1989Td) {
                            strConcat = "unverified ".concat(AbstractC6494o8.v(((C1989Td) abstractC2093Ud).a));
                        } else {
                            if (!(abstractC2093Ud instanceof C1781Rd)) {
                                throw new C6288nN();
                            }
                            strConcat = "unsigned";
                        }
                        AbstractC3806e6.c("TOOLS fetch failed " + strConcat);
                        zA = false;
                    }
                    objValueOf = Boolean.valueOf(zA);
                    ((C0772Hk1) interfaceC0460Ek3).f(null);
                }
            }
            return objValueOf;
        } catch (Throwable th4) {
            InterfaceC0460Ek1 interfaceC0460Ek8 = interfaceC0460Ek1;
            th = th4;
            interfaceC0460Ek2 = interfaceC0460Ek8;
        }
    }

    public static boolean p(JSONObject jSONObject) {
        Object nu1;
        String strOptString = jSONObject.optString("gz");
        if (strOptString.length() == 0) {
            return false;
        }
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(strOptString)));
            try {
                String str = new String(AbstractC9048xf3.g(gZIPInputStream), SD.a);
                AbstractC8254uh3.a(gZIPInputStream, null);
                JSONObject jSONObject2 = new JSONObject(str);
                C3302cC2 c3302cC2 = C3302cC2.a;
                nu1 = Boolean.valueOf(C3302cC2.b(jSONObject.optString("toolsVersion"), jSONObject2.getJSONObject("tools"), jSONObject2.optJSONObject("texts")));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gZIPInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(boolean z2, boolean z3, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        QM0 qm0;
        C0772Hk1 c0772Hk1;
        WM0 wm0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        if (interfaceC4174fU instanceof QM0) {
            qm0 = (QM0) interfaceC4174fU;
            int i = qm0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                qm0.X = i - Integer.MIN_VALUE;
            } else {
                qm0 = new QM0(this, interfaceC4174fU);
            }
        } else {
            qm0 = new QM0(this, interfaceC4174fU);
        }
        Object obj = qm0.V;
        XU xu = XU.O;
        int i2 = qm0.X;
        UG2 ug2 = UG2.a;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                c0772Hk1 = this.c;
                qm0.R = this;
                qm0.S = c0772Hk1;
                qm0.T = z2;
                qm0.U = z3;
                qm0.X = 1;
                if (c0772Hk1.d(qm0, null) == xu) {
                    return xu;
                }
                wm0 = this;
            } else if (i2 == 1) {
                z3 = qm0.U;
                z2 = qm0.T;
                C0772Hk1 c0772Hk2 = qm0.S;
                wm0 = (WM0) qm0.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC0460Ek1 = (InterfaceC0460Ek1) qm0.R;
                try {
                    Gg3.i(obj);
                    ((C0772Hk1) interfaceC0460Ek1).f(null);
                    return ug2;
                } catch (Throwable th) {
                    th = th;
                }
            }
            int[] iArr = C4103fC0.a;
            if (C4103fC0.c) {
                C2544Yl2 c2544Yl2 = wm0.r;
                try {
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.");
                    C2544Yl2 c2544Yl3 = wm0.f;
                    XM0 xm0 = XM0.T;
                    try {
                        c2544Yl3.getClass();
                        c2544Yl3.j(null, xm0);
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        interfaceC0460Ek1 = c0772Hk1;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (!z2 && wm0.f.getValue() != XM0.O && System.currentTimeMillis() - wm0.d < 60000) {
                c0772Hk1.f(null);
                return ug2;
            }
            C1303Mn1 c1303Mn1 = C1303Mn1.P;
            RM0 rm0 = new RM0(wm0, z3, null);
            qm0.R = c0772Hk1;
            qm0.S = null;
            qm0.X = 2;
            if (AbstractC5030if3.h(c1303Mn1, rm0, qm0) == xu) {
                return xu;
            }
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return ug2;
        } catch (Throwable th4) {
            th = th4;
        }
        interfaceC0460Ek1 = c0772Hk1;
        ((C0772Hk1) interfaceC0460Ek1).f(null);
        throw th;
    }

    public final Object C(long j, InterfaceC4174fU interfaceC4174fU) {
        Object objB;
        C2544Yl2 c2544Yl2 = this.f;
        Object value = c2544Yl2.getValue();
        XM0 xm0 = XM0.Q;
        UG2 ug2 = UG2.a;
        return (((value == xm0 || c2544Yl2.getValue() == XM0.P) && System.currentTimeMillis() - this.d < j) || (objB = B(this, false, interfaceC4174fU, 3)) != XU.O) ? ug2 : objB;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(InterfaceC4174fU interfaceC4174fU) {
        SM0 sm0;
        WM0 wm0;
        String str;
        String str2;
        String str3;
        long j;
        InterfaceC1300Mm2 interfaceC1300Mm2E;
        InterfaceC1300Mm2 interfaceC1300Mm2E2;
        long jCurrentTimeMillis;
        boolean z2;
        C1093Km2 c1093Km2;
        long j2;
        if (interfaceC4174fU instanceof SM0) {
            sm0 = (SM0) interfaceC4174fU;
            int i = sm0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                sm0.W = i - Integer.MIN_VALUE;
            } else {
                sm0 = new SM0(this, interfaceC4174fU);
            }
        } else {
            sm0 = new SM0(this, interfaceC4174fU);
        }
        Object objD = sm0.U;
        XU xu = XU.O;
        int i2 = sm0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str = sm0.S;
                wm0 = (WM0) sm0.R;
                Gg3.i(objD);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = sm0.T;
                str3 = sm0.S;
                str2 = (String) sm0.R;
                Gg3.i(objD);
            }
            C5911ly1 c5911ly1 = (C5911ly1) objD;
            String str4 = (String) c5911ly1.O;
            long jLongValue = ((Number) c5911ly1.P).longValue();
            interfaceC1300Mm2E = E(j, str2, str3);
            interfaceC1300Mm2E2 = E(jLongValue, str2, str4);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (!(interfaceC1300Mm2E2 instanceof C0989Jm2) && AbstractC8254uh3.b(interfaceC1300Mm2E2) > AbstractC8254uh3.b(interfaceC1300Mm2E)) {
                interfaceC1300Mm2E = interfaceC1300Mm2E2;
            }
            z2 = false;
            if (interfaceC1300Mm2E instanceof C1093Km2) {
                c1093Km2 = (C1093Km2) interfaceC1300Mm2E;
                if (!c1093Km2.c) {
                    j2 = jCurrentTimeMillis - c1093Km2.d;
                    if (j2 >= -120000 && j2 <= 604800000) {
                        z2 = !AbstractC2894ag3.b(c1093Km2.a, "licensed") && AbstractC5277jb3.c(c1093Km2.b) == GB2.Q;
                    }
                }
            }
            return Boolean.valueOf(z2);
        }
        Gg3.i(objD);
        int[] iArr = C4103fC0.a;
        if (C4103fC0.c) {
            return Boolean.FALSE;
        }
        String strK = k();
        S72 s72 = this.b;
        sm0.R = this;
        sm0.S = strK;
        sm0.W = 1;
        Object objM = s72.m(sm0);
        if (objM == xu) {
            return xu;
        }
        wm0 = this;
        str = strK;
        objD = objM;
        C7866tF2 c7866tF2 = (C7866tF2) objD;
        String str5 = (String) c7866tF2.O;
        long jLongValue2 = ((Number) c7866tF2.P).longValue();
        S72 s73 = wm0.b;
        sm0.R = str;
        sm0.S = str5;
        sm0.T = jLongValue2;
        sm0.W = 2;
        objD = AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(S72.g, s73.a).P).d(), 13), sm0);
        if (objD == xu) {
            return xu;
        }
        str2 = str;
        str3 = str5;
        j = jLongValue2;
        C5911ly1 c5911ly2 = (C5911ly1) objD;
        String str6 = (String) c5911ly2.O;
        long jLongValue3 = ((Number) c5911ly2.P).longValue();
        interfaceC1300Mm2E = E(j, str2, str3);
        interfaceC1300Mm2E2 = E(jLongValue3, str2, str6);
        jCurrentTimeMillis = System.currentTimeMillis();
        if (!(interfaceC1300Mm2E2 instanceof C0989Jm2)) {
            interfaceC1300Mm2E = interfaceC1300Mm2E2;
        }
        z2 = false;
        if (interfaceC1300Mm2E instanceof C1093Km2) {
            c1093Km2 = (C1093Km2) interfaceC1300Mm2E;
            if (!c1093Km2.c) {
                j2 = jCurrentTimeMillis - c1093Km2.d;
                if (j2 >= -120000) {
                    z2 = !AbstractC2894ag3.b(c1093Km2.a, "licensed") && AbstractC5277jb3.c(c1093Km2.b) == GB2.Q;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public final boolean F() {
        int[] iArr = C4103fC0.a;
        if (!C4103fC0.c) {
            switch (((XM0) this.f.getValue()).ordinal()) {
                case 0:
                case 2:
                case 4:
                    return true;
                case 1:
                case 3:
                case 5:
                case 6:
                    break;
                default:
                    throw new C6288nN();
            }
        }
        return false;
    }

    public final String G() {
        String str;
        XM0 xm0 = (XM0) this.f.getValue();
        int i = 3;
        if (xm0 == XM0.Q) {
            int[] iArr = C4103fC0.a;
            if (!C4103fC0.c) {
                AtomicLong atomicLong = LL0.c;
                long jA = C4103fC0.a(this.a);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = 2;
                if (jA != 0) {
                    if (LL0.a(jA, jCurrentTimeMillis)) {
                        i2 = 1;
                    } else {
                        int i3 = LL0.f;
                        int iC = AbstractC0094Ax.C(i3);
                        if (iC == 0) {
                            i = LL0.g;
                            if (i == 0) {
                                i = 10;
                            }
                        } else if (iC != 2 || (i3 = LL0.g) != 0) {
                            i = i3;
                        }
                        i2 = i;
                    }
                }
                EnumC0871Ij0 enumC0871Ij0Q = Bf3.q(this.a);
                File file = AbstractC3806e6.a;
                switch (i2) {
                    case 1:
                        str = "OPEN";
                        break;
                    case 2:
                        str = "NO_MASK";
                        break;
                    case 3:
                        str = "NEVER";
                        break;
                    case 4:
                        str = "METERED";
                        break;
                    case 5:
                        str = "BANNED";
                        break;
                    case 6:
                        str = "UNTRUSTED";
                        break;
                    case 7:
                        str = "UNREACHED";
                        break;
                    case 8:
                        str = "BUSY";
                        break;
                    case 9:
                        str = "SERVER";
                        break;
                    case 10:
                        str = "QUIET";
                        break;
                    default:
                        throw null;
                }
                Locale locale = Locale.ROOT;
                AbstractC7896tN0.l("LEASE tool refused why=", str.toLowerCase(locale), " phone=", enumC0871Ij0Q.name().toLowerCase(locale));
                return AbstractC8254uh3.c(xm0, false, this.t, i2, enumC0871Ij0Q);
            }
        }
        int[] iArr2 = C4103fC0.a;
        return AbstractC8254uh3.c(xm0, C4103fC0.c, this.t, 3, EnumC0871Ij0.Q);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        UM0 um0;
        if (interfaceC4174fU instanceof UM0) {
            um0 = (UM0) interfaceC4174fU;
            int i = um0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                um0.T = i - Integer.MIN_VALUE;
            } else {
                um0 = new UM0(this, interfaceC4174fU);
            }
        } else {
            um0 = new UM0(this, interfaceC4174fU);
        }
        Object objY = um0.R;
        Object obj = XU.O;
        int i2 = um0.T;
        if (i2 == 0) {
            Gg3.i(objY);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("license_key", str);
            jSONObject.put("device_id", k());
            jSONObject.put("device_name", Build.MANUFACTURER + " " + Build.MODEL);
            um0.T = 1;
            objY = y("/api/license/verify-android", jSONObject, um0);
            if (objY == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objY);
        }
        AbstractC2093Ud abstractC2093Ud = (AbstractC2093Ud) objY;
        if (abstractC2093Ud instanceof C1885Sd) {
            return EK2.a;
        }
        if (abstractC2093Ud instanceof C1989Td) {
            return new DK2(((C1989Td) abstractC2093Ud).a == 2 ? "clock_skew" : "unverified", "");
        }
        if (!(abstractC2093Ud instanceof C1781Rd)) {
            throw new C6288nN();
        }
        JSONObject jSONObject2 = ((C1781Rd) abstractC2093Ud).a;
        return jSONObject2.optBoolean("success", false) ? FK2.a : new DK2(jSONObject2.optString("error", "rejected"), jSONObject2.optString("message", ""));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(InterfaceC4174fU interfaceC4174fU) {
        VM0 vm0;
        WM0 wm0;
        Object nu1;
        if (interfaceC4174fU instanceof VM0) {
            vm0 = (VM0) interfaceC4174fU;
            int i = vm0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                vm0.U = i - Integer.MIN_VALUE;
            } else {
                vm0 = new VM0(this, interfaceC4174fU);
            }
        } else {
            vm0 = new VM0(this, interfaceC4174fU);
        }
        Object objJ = vm0.S;
        Object obj = XU.O;
        int i2 = vm0.U;
        XM0 xm0 = XM0.T;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(objJ);
            if (this.f.getValue() != XM0.O) {
                return ug2;
            }
            int[] iArr = C4103fC0.a;
            if (C4103fC0.c) {
                C2544Yl2 c2544Yl2 = this.f;
                c2544Yl2.getClass();
                c2544Yl2.j(null, xm0);
                return ug2;
            }
            try {
                vm0.R = this;
                vm0.U = 1;
                objJ = j(vm0);
                if (objJ == obj) {
                    return obj;
                }
                wm0 = this;
            } catch (Throwable th) {
                th = th;
                wm0 = this;
                nu1 = new NU1(th);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wm0 = vm0.R;
            try {
                Gg3.i(objJ);
            } catch (Throwable th2) {
                th = th2;
                nu1 = new NU1(th);
            }
        }
        nu1 = (C5911ly1) objJ;
        Object c5911ly1 = new C5911ly1("", Boolean.FALSE);
        if (nu1 instanceof NU1) {
            nu1 = c5911ly1;
        }
        C5911ly1 c5911ly2 = (C5911ly1) nu1;
        String str = (String) c5911ly2.O;
        boolean zBooleanValue = ((Boolean) c5911ly2.P).booleanValue();
        if (AbstractC2894ag3.b(str, "suspended")) {
            C2544Yl2 c2544Yl3 = wm0.f;
            c2544Yl3.getClass();
            c2544Yl3.j(null, xm0);
        } else if (AbstractC2894ag3.b(str, "licensed") && zBooleanValue) {
            C2544Yl2 c2544Yl4 = wm0.f;
            XM0 xm1 = XM0.Q;
            c2544Yl4.getClass();
            c2544Yl4.j(null, xm1);
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C7892tM0 c7892tM0;
        WM0 wm0;
        GK2 gk2;
        C2020Tk2 c2020Tk2F;
        if (interfaceC4174fU instanceof C7892tM0) {
            c7892tM0 = (C7892tM0) interfaceC4174fU;
            int i = c7892tM0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7892tM0.V = i - Integer.MIN_VALUE;
            } else {
                c7892tM0 = new C7892tM0(this, interfaceC4174fU);
            }
        } else {
            c7892tM0 = new C7892tM0(this, interfaceC4174fU);
        }
        Object objH = c7892tM0.T;
        XU xu = XU.O;
        int i2 = c7892tM0.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) c7892tM0.S;
                wm0 = (WM0) c7892tM0.R;
                Gg3.i(objH);
            } else if (i2 == 2) {
                gk2 = (GK2) c7892tM0.S;
                wm0 = (WM0) c7892tM0.R;
                Gg3.i(objH);
                C2544Yl2 c2544Yl2 = wm0.r;
                c2544Yl2.getClass();
                c2544Yl2.j(null, "");
                c2020Tk2F = AbstractC5030if3.f(wm0.e, null, 0, new C8160uM0(wm0, null), 3);
                c7892tM0.R = gk2;
                c7892tM0.S = null;
                c7892tM0.V = 3;
                if (c2020Tk2F.O(c7892tM0) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gk2 = (GK2) c7892tM0.R;
                Gg3.i(objH);
            }
            return gk2;
        }
        Gg3.i(objH);
        String upperCase = AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT);
        c7892tM0.R = this;
        c7892tM0.S = str;
        c7892tM0.V = 1;
        objH = H(upperCase, c7892tM0);
        if (objH == xu) {
            return xu;
        }
        wm0 = this;
        GK2 gk3 = (GK2) objH;
        if (!(gk3 instanceof FK2)) {
            if (gk3 instanceof DK2) {
                return gk3;
            }
            boolean z2 = gk3 instanceof EK2;
            return gk3;
        }
        S72 s72 = wm0.b;
        String upperCase2 = AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT);
        long jCurrentTimeMillis = System.currentTimeMillis();
        c7892tM0.R = wm0;
        c7892tM0.S = gk3;
        c7892tM0.V = 2;
        if (s72.N(upperCase2, jCurrentTimeMillis, c7892tM0) == xu) {
            return xu;
        }
        gk2 = gk3;
        C2544Yl2 c2544Yl3 = wm0.r;
        c2544Yl3.getClass();
        c2544Yl3.j(null, "");
        c2020Tk2F = AbstractC5030if3.f(wm0.e, null, 0, new C8160uM0(wm0, null), 3);
        c7892tM0.R = gk2;
        c7892tM0.S = null;
        c7892tM0.V = 3;
        if (c2020Tk2F.O(c7892tM0) == xu) {
            return xu;
        }
        return gk2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, InterfaceC4174fU interfaceC4174fU) {
        C9500zM0 c9500zM0;
        WM0 wm0;
        Object nu1;
        String strName;
        if (interfaceC4174fU instanceof C9500zM0) {
            c9500zM0 = (C9500zM0) interfaceC4174fU;
            int i = c9500zM0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9500zM0.V = i - Integer.MIN_VALUE;
            } else {
                c9500zM0 = new C9500zM0(this, interfaceC4174fU);
            }
        } else {
            c9500zM0 = new C9500zM0(this, interfaceC4174fU);
        }
        Object objJ = c9500zM0.T;
        Object obj = XU.O;
        int i2 = c9500zM0.V;
        UG2 ug2 = UG2.a;
        XM0 xm0 = XM0.T;
        if (i2 == 0) {
            Gg3.i(objJ);
            int[] iArr = C4103fC0.a;
            if (C4103fC0.c) {
                C2544Yl2 c2544Yl2 = this.f;
                c2544Yl2.getClass();
                c2544Yl2.j(null, xm0);
                return ug2;
            }
            c9500zM0.R = this;
            c9500zM0.S = str;
            c9500zM0.V = 1;
            objJ = j(c9500zM0);
            if (objJ == obj) {
                return obj;
            }
            wm0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c9500zM0.S;
            wm0 = c9500zM0.R;
            Gg3.i(objJ);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objJ;
        String str2 = (String) c5911ly1.O;
        boolean zBooleanValue = ((Boolean) c5911ly1.P).booleanValue();
        long j = wm0.m;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = j > 0 && jElapsedRealtime >= j && jElapsedRealtime - j < 2700000;
        boolean zB = AbstractC2894ag3.b(str2, "suspended");
        XM0 xm1 = XM0.S;
        if (!zB) {
            if (AbstractC2894ag3.b(str2, "licensed") && (zBooleanValue || z2)) {
                xm0 = XM0.Q;
            } else if (AbstractC2894ag3.b(str2, "licensed")) {
                xm0 = xm1;
            } else {
                xm0 = str.length() == 0 ? XM0.P : XM0.R;
            }
        }
        if (xm0 == xm1 && wm0.l == 0) {
            wm0.l = AbstractC9316yf3.c(SystemClock.elapsedRealtime(), 1L);
            try {
                nu1 = Bf3.q(wm0.a);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            EnumC0871Ij0 enumC0871Ij0 = (EnumC0871Ij0) nu1;
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("LICENCE offline kind=" + wm0.h.getValue() + " phone=" + ((enumC0871Ij0 == null || (strName = enumC0871Ij0.name()) == null) ? "unknown" : strName.toLowerCase(Locale.ROOT)));
        }
        C2544Yl2 c2544Yl3 = wm0.f;
        c2544Yl3.getClass();
        c2544Yl3.j(null, xm0);
        return ug2;
    }

    public final void f(int i, String str) {
        int[] iArr = C4103fC0.a;
        if (C4103fC0.c) {
            C2544Yl2 c2544Yl2 = this.f;
            XM0 xm0 = XM0.T;
            c2544Yl2.getClass();
            c2544Yl2.j(null, xm0);
            return;
        }
        this.t = i == 2 ? "clock_skew" : "bad_response";
        if (str.length() == 0) {
            C2544Yl2 c2544Yl3 = this.r;
            c2544Yl3.getClass();
            c2544Yl3.j(null, "");
            C2544Yl2 c2544Yl4 = this.f;
            XM0 xm1 = XM0.P;
            c2544Yl4.getClass();
            c2544Yl4.j(null, xm1);
            return;
        }
        C2544Yl2 c2544Yl5 = this.r;
        String strW = w();
        c2544Yl5.getClass();
        c2544Yl5.j(null, strW);
        C2544Yl2 c2544Yl6 = this.f;
        XM0 xm2 = XM0.R;
        c2544Yl6.getClass();
        c2544Yl6.j(null, xm2);
    }

    public final JSONObject g(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str.length() > 0) {
            jSONObject.put("license_key", str);
        }
        jSONObject.put("device_id", k());
        jSONObject.put("device_name", Build.MANUFACTURER + " " + Build.MODEL);
        jSONObject.put("app_version", "5.2.73");
        int[] iArr = C4103fC0.a;
        String strD = C4103fC0.d(this.a);
        if (strD == null) {
            strD = "";
        }
        jSONObject.put("signature_hash", strD);
        jSONObject.put("tamper", C4103fC0.c);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        AM0 am0;
        WM0 wm0;
        if (interfaceC4174fU instanceof AM0) {
            am0 = (AM0) interfaceC4174fU;
            int i = am0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                am0.U = i - Integer.MIN_VALUE;
            } else {
                am0 = new AM0(this, interfaceC4174fU);
            }
        } else {
            am0 = new AM0(this, interfaceC4174fU);
        }
        Object objJ = am0.S;
        XU xu = XU.O;
        int i2 = am0.U;
        if (i2 != 0) {
            if (i2 == 1) {
                wm0 = am0.R;
                Gg3.i(objJ);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objJ);
            }
        }
        Gg3.i(objJ);
        am0.R = this;
        am0.U = 1;
        objJ = this.b.j(am0);
        if (objJ == xu) {
            return xu;
        }
        wm0 = this;
        JSONObject jSONObjectG = wm0.g((String) objJ);
        am0.R = null;
        am0.U = 2;
        objJ = wm0.y("/api/android/bootstrap", jSONObjectG, am0);
        return objJ == xu ? xu : objJ;
    }

    public final Object i(C1781Rd c1781Rd, AbstractC4710hU abstractC4710hU) {
        String str = c1781Rd.b;
        UG2 ug2 = UG2.a;
        if (str == null) {
            return ug2;
        }
        Object objB = Ue3.b(C3809e62.a(S72.g, this.b.a), new A72(str, System.currentTimeMillis(), SystemClock.elapsedRealtime(), null), abstractC4710hU);
        return objB == XU.O ? objB : ug2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable j(InterfaceC4174fU interfaceC4174fU) {
        CM0 cm0;
        WM0 wm0;
        if (interfaceC4174fU instanceof CM0) {
            cm0 = (CM0) interfaceC4174fU;
            int i = cm0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                cm0.U = i - Integer.MIN_VALUE;
            } else {
                cm0 = new CM0(this, interfaceC4174fU);
            }
        } else {
            cm0 = new CM0(this, interfaceC4174fU);
        }
        Object objM = cm0.S;
        XU xu = XU.O;
        int i2 = cm0.U;
        if (i2 == 0) {
            Gg3.i(objM);
            cm0.R = this;
            cm0.U = 1;
            objM = this.b.m(cm0);
            if (objM == xu) {
                return xu;
            }
            wm0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wm0 = cm0.R;
            Gg3.i(objM);
        }
        C7866tF2 c7866tF2 = (C7866tF2) objM;
        String str = (String) c7866tF2.O;
        long jLongValue = ((Number) c7866tF2.P).longValue();
        long jLongValue2 = ((Number) c7866tF2.Q).longValue();
        if (str.length() == 0) {
            return new C5911ly1("", Boolean.FALSE);
        }
        C4273fq1 c4273fq1 = C9558za2.a;
        JSONObject jSONObjectE = C9558za2.e(str, wm0.k());
        if (jSONObjectE == null) {
            return new C5911ly1("", Boolean.FALSE);
        }
        if (AbstractC2894ag3.b(jSONObjectE.optString("action"), "suspended")) {
            return new C5911ly1("suspended", Boolean.FALSE);
        }
        SecureRandom secureRandom = YM0.a;
        long jOptLong = jSONObjectE.optLong("graceExp", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = false;
        if (jOptLong > 0 && jLongValue > 0 && jOptLong > jLongValue) {
            long j = jLongValue + 2700000;
            if (jOptLong >= j) {
                jOptLong = j;
            }
            long j2 = jElapsedRealtime - jLongValue2;
            if (j2 >= 0) {
                jCurrentTimeMillis = jLongValue + j2;
            }
            z2 = jCurrentTimeMillis < jOptLong;
        }
        return new C5911ly1(jSONObjectE.optString("entitlement", "free"), Boolean.valueOf(z2));
    }

    public final String k() {
        String string = Settings.Secure.getString(this.a.getContentResolver(), "android_id");
        return string == null ? "unknown" : string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(long j, InterfaceC4174fU interfaceC4174fU) {
        DM0 dm0;
        WM0 wm0;
        if (interfaceC4174fU instanceof DM0) {
            dm0 = (DM0) interfaceC4174fU;
            int i = dm0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                dm0.U = i - Integer.MIN_VALUE;
            } else {
                dm0 = new DM0(this, interfaceC4174fU);
            }
        } else {
            dm0 = new DM0(this, interfaceC4174fU);
        }
        Object obj = dm0.S;
        XU xu = XU.O;
        int i2 = dm0.U;
        if (i2 == 0) {
            Gg3.i(obj);
            C2544Yl2 c2544Yl2 = this.f;
            boolean z2 = c2544Yl2.getValue() == XM0.O;
            if (z2 || c2544Yl2.getValue() == XM0.S || c2544Yl2.getValue() == XM0.R) {
                AbstractC5030if3.f(this.e, null, 0, new EM0(this, null), 3);
            }
            if (!z2) {
                return c2544Yl2.getValue();
            }
            GM0 gm0 = new GM0(this, null);
            dm0.R = this;
            dm0.U = 1;
            if (AbstractC6885pb3.q(j, gm0, dm0) == xu) {
                return xu;
            }
            wm0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wm0 = dm0.R;
            Gg3.i(obj);
        }
        return wm0.f.getValue();
    }

    public final Object n(InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new HM0(this, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba A[Catch: Exception -> 0x01fd, TRY_LEAVE, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0120 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x012c A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0135 A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0195 A[Catch: Exception -> 0x01fd, TRY_LEAVE, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[Catch: Exception -> 0x01fd, TRY_ENTER, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x019e A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a4 A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b6 A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c4 A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f0 A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f7 A[Catch: Exception -> 0x01fd, TryCatch #0 {Exception -> 0x01fd, blocks: (B:15:0x003b, B:93:0x01ea, B:95:0x01f0, B:20:0x004a, B:66:0x0122, B:23:0x0053, B:38:0x00a3, B:41:0x00aa, B:43:0x00ae, B:45:0x00b6, B:47:0x00ba, B:50:0x00d3, B:52:0x00d9, B:55:0x00e7, B:56:0x00f9, B:58:0x00ff, B:62:0x010d, B:67:0x012c, B:69:0x0135, B:72:0x0154, B:73:0x0156, B:75:0x0195, B:78:0x019b, B:83:0x01a8, B:85:0x01b6, B:79:0x019e, B:81:0x01a4, B:87:0x01c4, B:89:0x01c8, B:96:0x01f7, B:97:0x01fc, B:34:0x008f), top: B:100:0x002f }] */
    public final Object o(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        JM0 jm0;
        WM0 wm0;
        String str;
        AbstractC2093Ud abstractC2093Ud;
        C1781Rd c1781Rd;
        JSONObject jSONObject;
        String strOptString;
        boolean zB;
        GB2 gb2C;
        String str2;
        S72 s72;
        long jCurrentTimeMillis;
        WM0 wm1;
        XM0 xm0;
        XM0 xm1;
        String strOptString2;
        WM0 wm2;
        if (interfaceC4174fU instanceof JM0) {
            jm0 = (JM0) interfaceC4174fU;
            int i = jm0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                jm0.V = i - Integer.MIN_VALUE;
            } else {
                jm0 = new JM0(this, interfaceC4174fU);
            }
        } else {
            jm0 = new JM0(this, interfaceC4174fU);
        }
        Object objJ = jm0.T;
        XU xu = XU.O;
        int i2 = jm0.V;
        XM0 xm2 = XM0.T;
        UG2 ug2 = UG2.a;
        String str3 = "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.";
        try {
            if (i2 == 0) {
                Gg3.i(objJ);
                int[] iArr = C4103fC0.a;
                if (C4103fC0.c) {
                    C2544Yl2 c2544Yl2 = this.r;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, "Aapka access rok diya gaya hai. Agar galti lage to getmaya.online/contact pe baat karo.");
                    C2544Yl2 c2544Yl3 = this.f;
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, xm2);
                }
                S72 s73 = this.b;
                jm0.R = this;
                jm0.V = 1;
                objJ = s73.j(jm0);
                if (objJ == xu) {
                    return xu;
                }
                wm0 = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            wm2 = jm0.R;
                            Gg3.i(objJ);
                            C2544Yl2 c2544Yl4 = wm2.f;
                            c2544Yl4.getClass();
                            c2544Yl4.j(null, xm2);
                            return ug2;
                        }
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wm1 = jm0.R;
                        Gg3.i(objJ);
                        int[] iArr2 = C4103fC0.a;
                        if (!C4103fC0.c) {
                            wm1.m = SystemClock.elapsedRealtime();
                        }
                        return ug2;
                    }
                    String str4 = jm0.S;
                    WM0 wm3 = jm0.R;
                    Gg3.i(objJ);
                    str = str4;
                    wm0 = wm3;
                    abstractC2093Ud = (AbstractC2093Ud) objJ;
                    if (abstractC2093Ud instanceof C1885Sd) {
                        return ug2;
                    }
                    if (abstractC2093Ud instanceof C1989Td) {
                        wm0.f(((C1989Td) abstractC2093Ud).a, str);
                        return ug2;
                    }
                    if (abstractC2093Ud instanceof C1781Rd) {
                        throw new C6288nN();
                    }
                    c1781Rd = (C1781Rd) abstractC2093Ud;
                    wm0.x();
                    jSONObject = c1781Rd.a;
                    strOptString = jSONObject.optString("action");
                    wm0.m = 0L;
                    if (!AbstractC2894ag3.b(strOptString, "suspended") && C7324rE0.B(jSONObject)) {
                        C2544Yl2 c2544Yl5 = wm0.r;
                        String strOptString3 = jSONObject.optString("reason");
                        if (AbstractC8011tn2.o(strOptString3)) {
                            strOptString3 = "Maya ka naya version aa gaya hai. Update karke chalu ho jayegi — tumhara data, memories aur license sab waise ka waisa rahega.";
                        }
                        c2544Yl5.getClass();
                        c2544Yl5.j(null, strOptString3);
                        C2544Yl2 c2544Yl6 = wm0.f;
                        XM0 xm3 = XM0.U;
                        c2544Yl6.getClass();
                        c2544Yl6.j(null, xm3);
                    } else if (AbstractC2894ag3.b(strOptString, "suspended")) {
                        C2544Yl2 c2544Yl7 = wm0.r;
                        strOptString2 = jSONObject.optString("reason");
                        if (!AbstractC8011tn2.o(strOptString2)) {
                            str3 = strOptString2;
                        }
                        c2544Yl7.getClass();
                        c2544Yl7.j(null, str3);
                        jm0.R = wm0;
                        jm0.S = null;
                        jm0.V = 3;
                        if (wm0.i(c1781Rd, jm0) == xu) {
                            return xu;
                        }
                        wm2 = wm0;
                        C2544Yl2 c2544Yl8 = wm2.f;
                        c2544Yl8.getClass();
                        c2544Yl8.j(null, xm2);
                    } else if (jSONObject.optBoolean("ok", false)) {
                        zB = AbstractC2894ag3.b(jSONObject.optString("entitlement"), "licensed");
                        C2544Yl2 c2544Yl9 = wm0.n;
                        gb2C = AbstractC5277jb3.c(jSONObject.optString("tier"));
                        if (gb2C == GB2.O && zB) {
                            gb2C = GB2.P;
                        }
                        c2544Yl9.getClass();
                        c2544Yl9.j(null, gb2C);
                        wm0.o = true;
                        wm0.t = jSONObject.optString("reason", "");
                        C4423gP0 c4423gP0 = AbstractC4691hP0.a;
                        AbstractC4691hP0.a(wm0.a, jSONObject.optJSONObject("live"));
                        C1702Qj0 c1702Qj0 = C6390nk0.a;
                        C6390nk0.c(wm0.a, jSONObject.optJSONObject("textModels"));
                        HF2 hf2 = EF2.a;
                        EF2.a(wm0.a, jSONObject.optJSONObject("turn"));
                        int[] iArr3 = C4103fC0.a;
                        if (!C4103fC0.c) {
                            C2544Yl2 c2544Yl10 = wm0.f;
                            xm0 = XM0.R;
                            if (zB) {
                                xm1 = XM0.Q;
                            } else if (str.length() == 0) {
                                xm1 = XM0.P;
                            } else {
                                xm1 = xm0;
                            }
                            c2544Yl10.getClass();
                            c2544Yl10.j(null, xm1);
                            if (wm0.f.getValue() == xm0) {
                                C2544Yl2 c2544Yl11 = wm0.r;
                                String strW = wm0.w();
                                c2544Yl11.getClass();
                                c2544Yl11.j(null, strW);
                            }
                        }
                        if (zB && (str2 = c1781Rd.b) != null) {
                            s72 = wm0.b;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            jm0.R = wm0;
                            jm0.S = null;
                            jm0.V = 4;
                            if (Ue3.b(C3809e62.a(S72.g, s72.a), new C8635w72(str2, jCurrentTimeMillis, null), jm0) == xu) {
                                return xu;
                            }
                            wm1 = wm0;
                            int[] iArr4 = C4103fC0.a;
                            if (!C4103fC0.c) {
                                wm1.m = SystemClock.elapsedRealtime();
                            }
                        }
                    }
                    return ug2;
                }
                wm0 = jm0.R;
                Gg3.i(objJ);
            }
            String str5 = (String) objJ;
            JSONObject jSONObjectG = wm0.g(str5);
            jm0.R = wm0;
            jm0.S = str5;
            jm0.V = 2;
            Object objY = wm0.y("/api/android/heartbeat", jSONObjectG, jm0);
            if (objY == xu) {
                return xu;
            }
            str = str5;
            objJ = objY;
            abstractC2093Ud = (AbstractC2093Ud) objJ;
            if (abstractC2093Ud instanceof C1885Sd) {
                return ug2;
            }
            if (abstractC2093Ud instanceof C1989Td) {
                wm0.f(((C1989Td) abstractC2093Ud).a, str);
                return ug2;
            }
            if (abstractC2093Ud instanceof C1781Rd) {
                throw new C6288nN();
            }
            c1781Rd = (C1781Rd) abstractC2093Ud;
            wm0.x();
            jSONObject = c1781Rd.a;
            strOptString = jSONObject.optString("action");
            wm0.m = 0L;
            if (!AbstractC2894ag3.b(strOptString, "suspended")) {
                if (AbstractC2894ag3.b(strOptString, "suspended")) {
                    C2544Yl2 c2544Yl12 = wm0.r;
                    strOptString2 = jSONObject.optString("reason");
                    if (!AbstractC8011tn2.o(strOptString2)) {
                        str3 = strOptString2;
                    }
                    c2544Yl12.getClass();
                    c2544Yl12.j(null, str3);
                    jm0.R = wm0;
                    jm0.S = null;
                    jm0.V = 3;
                    if (wm0.i(c1781Rd, jm0) == xu) {
                        return xu;
                    }
                    wm2 = wm0;
                    C2544Yl2 c2544Yl13 = wm2.f;
                    c2544Yl13.getClass();
                    c2544Yl13.j(null, xm2);
                } else if (jSONObject.optBoolean("ok", false)) {
                    zB = AbstractC2894ag3.b(jSONObject.optString("entitlement"), "licensed");
                    C2544Yl2 c2544Yl14 = wm0.n;
                    gb2C = AbstractC5277jb3.c(jSONObject.optString("tier"));
                    if (gb2C == GB2.O) {
                        gb2C = GB2.P;
                    }
                    c2544Yl14.getClass();
                    c2544Yl14.j(null, gb2C);
                    wm0.o = true;
                    wm0.t = jSONObject.optString("reason", "");
                    C4423gP0 c4423gP1 = AbstractC4691hP0.a;
                    AbstractC4691hP0.a(wm0.a, jSONObject.optJSONObject("live"));
                    C1702Qj0 c1702Qj1 = C6390nk0.a;
                    C6390nk0.c(wm0.a, jSONObject.optJSONObject("textModels"));
                    HF2 hf3 = EF2.a;
                    EF2.a(wm0.a, jSONObject.optJSONObject("turn"));
                    int[] iArr5 = C4103fC0.a;
                    if (!C4103fC0.c) {
                        C2544Yl2 c2544Yl15 = wm0.f;
                        xm0 = XM0.R;
                        if (zB) {
                            xm1 = XM0.Q;
                        } else if (str.length() == 0) {
                            xm1 = XM0.P;
                        } else {
                            xm1 = xm0;
                        }
                        c2544Yl15.getClass();
                        c2544Yl15.j(null, xm1);
                        if (wm0.f.getValue() == xm0) {
                            C2544Yl2 c2544Yl16 = wm0.r;
                            String strW2 = wm0.w();
                            c2544Yl16.getClass();
                            c2544Yl16.j(null, strW2);
                        }
                    }
                    if (zB) {
                        s72 = wm0.b;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        jm0.R = wm0;
                        jm0.S = null;
                        jm0.V = 4;
                        if (Ue3.b(C3809e62.a(S72.g, s72.a), new C8635w72(str2, jCurrentTimeMillis, null), jm0) == xu) {
                            return xu;
                        }
                        wm1 = wm0;
                        int[] iArr6 = C4103fC0.a;
                        if (!C4103fC0.c) {
                            wm1.m = SystemClock.elapsedRealtime();
                        }
                    }
                }
            } else if (AbstractC2894ag3.b(strOptString, "suspended")) {
                C2544Yl2 c2544Yl17 = wm0.r;
                strOptString2 = jSONObject.optString("reason");
                if (!AbstractC8011tn2.o(strOptString2)) {
                    str3 = strOptString2;
                }
                c2544Yl17.getClass();
                c2544Yl17.j(null, str3);
                jm0.R = wm0;
                jm0.S = null;
                jm0.V = 3;
                if (wm0.i(c1781Rd, jm0) == xu) {
                    return xu;
                }
                wm2 = wm0;
                C2544Yl2 c2544Yl18 = wm2.f;
                c2544Yl18.getClass();
                c2544Yl18.j(null, xm2);
            } else if (jSONObject.optBoolean("ok", false)) {
                zB = AbstractC2894ag3.b(jSONObject.optString("entitlement"), "licensed");
                C2544Yl2 c2544Yl19 = wm0.n;
                gb2C = AbstractC5277jb3.c(jSONObject.optString("tier"));
                if (gb2C == GB2.O) {
                    gb2C = GB2.P;
                }
                c2544Yl19.getClass();
                c2544Yl19.j(null, gb2C);
                wm0.o = true;
                wm0.t = jSONObject.optString("reason", "");
                C4423gP0 c4423gP2 = AbstractC4691hP0.a;
                AbstractC4691hP0.a(wm0.a, jSONObject.optJSONObject("live"));
                C1702Qj0 c1702Qj2 = C6390nk0.a;
                C6390nk0.c(wm0.a, jSONObject.optJSONObject("textModels"));
                HF2 hf4 = EF2.a;
                EF2.a(wm0.a, jSONObject.optJSONObject("turn"));
                int[] iArr7 = C4103fC0.a;
                if (!C4103fC0.c) {
                    C2544Yl2 c2544Yl110 = wm0.f;
                    xm0 = XM0.R;
                    if (zB) {
                        xm1 = XM0.Q;
                    } else if (str.length() == 0) {
                        xm1 = XM0.P;
                    } else {
                        xm1 = xm0;
                    }
                    c2544Yl110.getClass();
                    c2544Yl110.j(null, xm1);
                    if (wm0.f.getValue() == xm0) {
                        C2544Yl2 c2544Yl111 = wm0.r;
                        String strW3 = wm0.w();
                        c2544Yl111.getClass();
                        c2544Yl111.j(null, strW3);
                    }
                }
                if (zB) {
                    s72 = wm0.b;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    jm0.R = wm0;
                    jm0.S = null;
                    jm0.V = 4;
                    if (Ue3.b(C3809e62.a(S72.g, s72.a), new C8635w72(str2, jCurrentTimeMillis, null), jm0) == xu) {
                        return xu;
                    }
                    wm1 = wm0;
                    int[] iArr8 = C4103fC0.a;
                    if (!C4103fC0.c) {
                        wm1.m = SystemClock.elapsedRealtime();
                    }
                }
            }
            return ug2;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(InterfaceC4174fU interfaceC4174fU) {
        KM0 km0;
        WM0 wm0;
        String str;
        long j;
        if (interfaceC4174fU instanceof KM0) {
            km0 = (KM0) interfaceC4174fU;
            int i = km0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                km0.V = i - Integer.MIN_VALUE;
            } else {
                km0 = new KM0(this, interfaceC4174fU);
            }
        } else {
            km0 = new KM0(this, interfaceC4174fU);
        }
        Object objM = km0.T;
        XU xu = XU.O;
        int i2 = km0.V;
        if (i2 != 0) {
            if (i2 == 1) {
                wm0 = (WM0) km0.R;
                Gg3.i(objM);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = km0.S;
                str = (String) km0.R;
                Gg3.i(objM);
            }
            C5911ly1 c5911ly1 = (C5911ly1) objM;
            String str2 = (String) c5911ly1.O;
            return (str2.length() <= 0 || ((Number) c5911ly1.P).longValue() <= j) ? str : str2;
        }
        Gg3.i(objM);
        km0.R = this;
        km0.V = 1;
        objM = this.b.m(km0);
        if (objM == xu) {
            return xu;
        }
        wm0 = this;
        C7866tF2 c7866tF2 = (C7866tF2) objM;
        String str3 = (String) c7866tF2.O;
        long jLongValue = ((Number) c7866tF2.P).longValue();
        S72 s72 = wm0.b;
        km0.R = str3;
        km0.S = jLongValue;
        km0.V = 2;
        objM = AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(S72.g, s72.a).P).d(), 13), km0);
        if (objM == xu) {
            return xu;
        }
        str = str3;
        j = jLongValue;
        C5911ly1 c5911ly2 = (C5911ly1) objM;
        String str4 = (String) c5911ly2.O;
        if (str4.length() <= 0) {
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(InterfaceC4174fU interfaceC4174fU) {
        LM0 lm0;
        WM0 wm0;
        if (interfaceC4174fU instanceof LM0) {
            lm0 = (LM0) interfaceC4174fU;
            int i = lm0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                lm0.U = i - Integer.MIN_VALUE;
            } else {
                lm0 = new LM0(this, interfaceC4174fU);
            }
        } else {
            lm0 = new LM0(this, interfaceC4174fU);
        }
        Object obj = lm0.S;
        XU xu = XU.O;
        int i2 = lm0.U;
        if (i2 == 0) {
            Gg3.i(obj);
            C2544Yl2 c2544Yl2 = this.f;
            if (c2544Yl2.getValue() != XM0.O) {
                if (c2544Yl2.getValue() == XM0.S || c2544Yl2.getValue() == XM0.R) {
                    AbstractC5030if3.f(this.e, null, 0, new MM0(this, null), 3);
                }
                return Boolean.valueOf(s());
            }
            lm0.R = this;
            lm0.U = 1;
            if (l(500L, lm0) == xu) {
                return xu;
            }
            wm0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wm0 = lm0.R;
            Gg3.i(obj);
        }
        return Boolean.valueOf(wm0.s());
    }

    public final boolean s() {
        if (this.f.getValue() == XM0.Q) {
            int[] iArr = C4103fC0.a;
            if (!C4103fC0.c) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(InterfaceC4174fU interfaceC4174fU) {
        NM0 nm0;
        WM0 wm0;
        if (interfaceC4174fU instanceof NM0) {
            nm0 = (NM0) interfaceC4174fU;
            int i = nm0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                nm0.U = i - Integer.MIN_VALUE;
            } else {
                nm0 = new NM0(this, interfaceC4174fU);
            }
        } else {
            nm0 = new NM0(this, interfaceC4174fU);
        }
        Object obj = nm0.S;
        XU xu = XU.O;
        int i2 = nm0.U;
        if (i2 == 0) {
            Gg3.i(obj);
            nm0.R = this;
            nm0.U = 1;
            if (l(2500L, nm0) == xu) {
                return xu;
            }
            wm0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wm0 = nm0.R;
            Gg3.i(obj);
        }
        return Boolean.valueOf(wm0.s());
    }

    public final GB2 u() {
        if (this.o) {
            int[] iArr = C4103fC0.a;
            if (!C4103fC0.c) {
                return (GB2) this.n.getValue();
            }
        }
        return null;
    }

    public final boolean v() {
        String str;
        C3302cC2 c3302cC2 = C3302cC2.a;
        if (C3302cC2.a()) {
            return true;
        }
        if (!this.b.u() || (str = Bb3.k((File) this.u.getValue(), new C8840wu(1, 6)).a) == null) {
            return false;
        }
        C4273fq1 c4273fq1 = C9558za2.a;
        JSONObject jSONObjectE = C9558za2.e(str, k());
        if (jSONObjectE == null) {
            return false;
        }
        return p(jSONObjectE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[RETURN, SYNTHETIC] */
    public final String w() {
        switch (this.t) {
            case "bad_response":
                return "We couldn't verify the reply from our servers, so Maya has stayed locked rather than trusting it. This usually means something on the network is intercepting traffic — try a different Wi-Fi or mobile data. If it keeps happening, contact us from getmaya.online/contact.";
            case "unbound":
                return "This key isn't linked to any phone right now. Enter it below to bind it to this one.";
            case "inactive":
                return "This license has been deactivated. Contact us from getmaya.online/contact.";
            case "other_device":
                return "This key is active on another phone. Unlink that phone from your dashboard on getmaya.online, then enter the key here.";
            case "clock_skew":
                return "This phone's date and time are wrong, so our reply looked expired to it and Maya stayed locked rather than guessing. Open Settings > Date & time and turn on automatic date/time (and automatic time zone), then try again.";
            default:
                return "";
        }
    }

    public final void x() {
        C2544Yl2 c2544Yl2 = this.h;
        c2544Yl2.getClass();
        c2544Yl2.j(null, "");
        long j = this.l;
        if (j == 0) {
            return;
        }
        this.l = 0L;
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - j) / 1000;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("LICENCE back after_s=" + jElapsedRealtime);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object y(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        OM0 om0;
        WM0 wm0;
        if (interfaceC4174fU instanceof OM0) {
            om0 = (OM0) interfaceC4174fU;
            int i = om0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                om0.U = i - Integer.MIN_VALUE;
            } else {
                om0 = new OM0(this, interfaceC4174fU);
            }
        } else {
            om0 = new OM0(this, interfaceC4174fU);
        }
        OM0 om1 = om0;
        Object objD = om1.S;
        XU xu = XU.O;
        int i2 = om1.U;
        if (i2 == 0) {
            Gg3.i(objD);
            C4273fq1 c4273fq1 = C9558za2.a;
            String strK = k();
            om1.R = this;
            om1.U = 1;
            objD = C9558za2.d(str, jSONObject, strK, 45000L, om1, 120);
            if (objD == xu) {
                return xu;
            }
            wm0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wm0 = om1.R;
            Gg3.i(objD);
        }
        AbstractC2093Ud abstractC2093Ud = (AbstractC2093Ud) objD;
        if ((abstractC2093Ud instanceof C1781Rd) && ((C1781Rd) abstractC2093Ud).b != null) {
            wm0.b.w();
        }
        return abstractC2093Ud;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        PM0 pm0;
        WM0 wm0;
        WM0 wm1;
        if (interfaceC4174fU instanceof PM0) {
            pm0 = (PM0) interfaceC4174fU;
            int i = pm0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                pm0.U = i - Integer.MIN_VALUE;
            } else {
                pm0 = new PM0(this, interfaceC4174fU);
            }
        } else {
            pm0 = new PM0(this, interfaceC4174fU);
        }
        Object obj = pm0.S;
        XU xu = XU.O;
        int i2 = pm0.U;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            pm0.R = this;
            pm0.U = 1;
            if (B(this, true, pm0, 2) == xu) {
                return xu;
            }
            wm0 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wm1 = pm0.R;
                try {
                    Gg3.i(obj);
                    C2544Yl2 c2544Yl2 = wm1.j;
                    Boolean bool = Boolean.FALSE;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, bool);
                    return ug2;
                } catch (Throwable th) {
                    th = th;
                    C2544Yl2 c2544Yl3 = wm1.j;
                    Boolean bool2 = Boolean.FALSE;
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, bool2);
                    throw th;
                }
            }
            wm0 = pm0.R;
            Gg3.i(obj);
        }
        if (wm0.f.getValue() != XM0.S) {
            return ug2;
        }
        Boolean bool3 = Boolean.TRUE;
        C2544Yl2 c2544Yl4 = wm0.j;
        c2544Yl4.getClass();
        c2544Yl4.j(null, bool3);
        try {
            pm0.R = wm0;
            pm0.U = 2;
            if (wm0.o(pm0) == xu) {
                return xu;
            }
            wm1 = wm0;
            C2544Yl2 c2544Yl5 = wm1.j;
            Boolean bool4 = Boolean.FALSE;
            c2544Yl5.getClass();
            c2544Yl5.j(null, bool4);
            return ug2;
        } catch (Throwable th2) {
            th = th2;
            wm1 = wm0;
            C2544Yl2 c2544Yl6 = wm1.j;
            Boolean bool5 = Boolean.FALSE;
            c2544Yl6.getClass();
            c2544Yl6.j(null, bool5);
            throw th;
        }
    }
}
