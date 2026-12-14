package defpackage;

import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class A11 {
    public final /* synthetic */ MayaForegroundService a;

    public /* synthetic */ A11(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    public boolean a() {
        ZI zi = this.a.M1;
        if (zi == null || !zi.h()) {
            return false;
        }
        zi.d();
        MayaForegroundService mayaForegroundService = this.a;
        mayaForegroundService.t5.post(new Z9(mayaForegroundService, 27));
        AbstractC5030if3.f(this.a.O, null, 0, new C8877x21((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
        return true;
    }

    public boolean b() {
        if (this.a.V1) {
            return true;
        }
        C2736a6 c2736a6 = this.a.G1;
        if (c2736a6 != null && c2736a6.m()) {
            return true;
        }
        C2627Zg1 c2627Zg1 = this.a.H1;
        return c2627Zg1 != null && c2627Zg1.k();
    }

    public boolean c() {
        ZI zi = this.a.M1;
        return zi != null && zi.h();
    }

    public String d() {
        String strConcat;
        C6714oy0 c6714oy0;
        String str;
        String strL = C4503gh1.i.m(this.a.getApplicationContext()).l();
        C2627Zg1 c2627Zg1 = this.a.H1;
        String str2 = "";
        if (c2627Zg1 != null) {
            String string = null;
            if (c2627Zg1.k() && (c6714oy0 = c2627Zg1.q) != null) {
                Map map = AbstractC9361yq0.a;
                String str3 = c6714oy0.a;
                String str4 = c6714oy0.b;
                long jC = AbstractC9316yf3.c((System.currentTimeMillis() - c6714oy0.c) / ((long) 1000), 0L);
                if (jC >= 90) {
                    jC /= (long) 60;
                    str = " min";
                } else {
                    str = " sec";
                }
                String strF = AbstractC1329Mu.f(jC, str);
                String strP0 = AbstractC5868ln2.p0(90, AbstractC5868ln2.s0(str4).toString().replace('\n', ' '));
                StringBuilder sbN = AbstractC0094Ax.n("Abhi chal raha hai: ", str3, strP0.length() == 0 ? "" : AbstractC6079mb1.e(" (", strP0, ")"), ", ", strF);
                sbN.append(" se.");
                string = sbN.toString();
            }
            if (string != null && (strConcat = "\n".concat(string)) != null) {
                str2 = strConcat;
            }
        }
        return AbstractC3708dj.j(strL, str2);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0174  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object e(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3011b71 c3011b71;
        String string;
        String str3;
        C32 c32;
        String str4;
        K42 k42;
        A11 a11;
        A11 a12;
        K42 k43;
        C32 c33;
        boolean zOptBoolean;
        if (interfaceC4174fU instanceof C3011b71) {
            c3011b71 = (C3011b71) interfaceC4174fU;
            int i = c3011b71.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3011b71.Z = i - Integer.MIN_VALUE;
            } else {
                c3011b71 = new C3011b71(this, interfaceC4174fU);
            }
        } else {
            c3011b71 = new C3011b71(this, interfaceC4174fU);
        }
        Object objE = c3011b71.X;
        XU xu = XU.O;
        int i2 = c3011b71.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                String str5 = c3011b71.W;
                k42 = c3011b71.V;
                String str6 = (String) c3011b71.U;
                C32 c34 = (C32) c3011b71.T;
                String str7 = (String) c3011b71.S;
                a11 = c3011b71.R;
                Gg3.i(objE);
                str4 = str5;
                string = str6;
                c32 = c34;
                str3 = str7;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k43 = (K42) c3011b71.U;
                string = (String) c3011b71.T;
                c33 = (C32) c3011b71.S;
                a12 = c3011b71.R;
                Gg3.i(objE);
            }
            JSONObject jSONObject = (JSONObject) objE;
            zOptBoolean = jSONObject.optBoolean("success");
            String str8 = c33.a;
            k43.getClass();
            K42.n(string, str8, zOptBoolean);
            if (!zOptBoolean) {
                K42.o(k43, string, c33.a, false, 12);
            }
            String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("_reason");
            String str9 = AbstractC8011tn2.o(strOptString2) ? null : strOptString2;
            a12.getClass();
            return new C3799e42(strOptString, str9, zOptBoolean);
        }
        Gg3.i(objE);
        E32 e32 = E32.a;
        C32 c35 = E32.f;
        if (c35 == null || SystemClock.elapsedRealtime() - c35.d > 600000) {
            return new C3799e42("Abhi koi selfie li nahi gayi — pehle take_selfie (bina confirmed) se selfie lo. Kuch bheja NAHI.", "nothing_to_do", false);
        }
        string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC8011tn2.o(string)) {
            string = c35.b;
        }
        if (AbstractC8011tn2.o(string)) {
            return new C3799e42("Kisko bhejni hai, bataya nahi — user se naam poochho, phir send_to ke saath call karo. Kuch bheja NAHI.", "needs_input", false);
        }
        K42 k44 = K42.a;
        String strE = AbstractC6079mb1.e("CONFIRM_REQUIRED: pehle user se poochho — '", string, " ko ye selfie bhejun?' — aur unke saaf 'haan' ke BAAD hi dobara confirmed=true ke saath call karo. Kuch bheja NAHI.");
        String str10 = c35.a;
        c3011b71.R = this;
        str3 = str2;
        c3011b71.S = str3;
        c3011b71.T = c35;
        c3011b71.U = string;
        c3011b71.V = k44;
        c3011b71.W = strE;
        c3011b71.Z = 1;
        Enum enumC = K42.a.c(string, str10, "take_selfie", 1500L, (24 & 16) != 0, c3011b71);
        if (enumC == xu) {
            return xu;
        }
        c32 = c35;
        objE = enumC;
        str4 = strE;
        k42 = k44;
        a11 = this;
        int iOrdinal = ((F42) objE).ordinal();
        if (iOrdinal == 1) {
            String strQ = K42.q(k42, string, c32.a);
            a11.getClass();
            return new C3799e42(strQ, null, true);
        }
        if (iOrdinal == 2) {
            String str11 = "User ki 'haan' abhi tak nahi aayi — '" + string + " ko ye selfie bhejun?' poochh chuki ho to dobara mat poochho, bas unke jawab ka intezaar karo; 'haan' ke baad dobara call karna. Kuch bheja NAHI.";
            a11.getClass();
            return new C3799e42(str11, "needs_input", false);
        }
        if (iOrdinal == 3) {
            K42.o(k42, string, c32.a, false, 12);
            a11.getClass();
            return new C3799e42(str4, "needs_input", false);
        }
        C6783pC2 c6783pC2 = a11.a.O4;
        if (c6783pC2 == null) {
            return new C3799e42("Session band hai — selfie bheji NAHI gayi.", "error", false);
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("SELFIE send confirmed to=".concat(AbstractC5868ln2.p0(24, string)));
        JSONObject jSONObjectPut = new JSONObject().put("name", string).put("path", c32.a).put("type", "image");
        String string2 = AbstractC5868ln2.s0(str3).toString();
        if (AbstractC8011tn2.o(string2)) {
            string2 = c32.c;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("caption", string2);
        c3011b71.R = a11;
        c3011b71.S = c32;
        c3011b71.T = string;
        c3011b71.U = k42;
        c3011b71.V = null;
        c3011b71.W = null;
        c3011b71.Z = 2;
        List list = C6783pC2.n;
        objE = c6783pC2.e("whatsapp_send_file", jSONObjectPut2, false, c3011b71);
        if (objE == xu) {
            return xu;
        }
        a12 = a11;
        k43 = k42;
        c33 = c32;
        JSONObject jSONObject2 = (JSONObject) objE;
        zOptBoolean = jSONObject2.optBoolean("success");
        String str12 = c33.a;
        k43.getClass();
        K42.n(string, str12, zOptBoolean);
        if (!zOptBoolean) {
            K42.o(k43, string, c33.a, false, 12);
        }
        String strOptString3 = jSONObject2.optString("message");
        String strOptString4 = jSONObject2.optString("_reason");
        if (AbstractC8011tn2.o(strOptString4)) {
        }
        a12.getClass();
        return new C3799e42(strOptString3, str9, zOptBoolean);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x013e  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object f(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C3278c71 c3278c71;
        long jElapsedRealtime;
        String str3;
        A11 a11;
        E32 e32;
        String str4;
        boolean z;
        String strI2;
        if (interfaceC4174fU instanceof C3278c71) {
            c3278c71 = (C3278c71) interfaceC4174fU;
            int i = c3278c71.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3278c71.Y = i - Integer.MIN_VALUE;
            } else {
                c3278c71 = new C3278c71(this, interfaceC4174fU);
            }
        } else {
            c3278c71 = new C3278c71(this, interfaceC4174fU);
        }
        Object obj = c3278c71.W;
        XU xu = XU.O;
        int i2 = c3278c71.Y;
        if (i2 == 0) {
            Gg3.i(obj);
            E32 e33 = E32.a;
            if (E32.c) {
                C7324rE0 c7324rE0 = MainActivity.n0;
                if (MainActivity.o0) {
                    return new C3799e42("Selfie coach pehle se chal raha hai — DOBARA mat kholo, kuch mat bolo; system batayega jab selfie le li.", null, true);
                }
            }
            C2544Yl2 c2544Yl2 = E32.b;
            B32 b32 = new B32(AbstractC5868ln2.s0(str).toString(), AbstractC5868ln2.s0(str2).toString(), SystemClock.elapsedRealtime());
            c2544Yl2.getClass();
            c2544Yl2.j(null, b32);
            C7324rE0 c7324rE1 = MainActivity.n0;
            if (MainActivity.o0) {
                C2544Yl2 c2544Yl3 = MainActivity.p0;
                c2544Yl3.getClass();
                c2544Yl3.j(null, "selfie_coach");
            } else {
                MayaForegroundService mayaForegroundService = this.a;
                try {
                    Intent intent = new Intent(mayaForegroundService, (Class<?>) MainActivity.class);
                    intent.addFlags(805306368);
                    intent.putExtra("open_route", "selfie_coach");
                    mayaForegroundService.startActivity(intent);
                } catch (Throwable unused) {
                }
            }
            jElapsedRealtime = SystemClock.elapsedRealtime() + 3500;
            str3 = str2;
            a11 = this;
            e32 = e33;
            str4 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c3278c71.V;
            e32 = c3278c71.U;
            String str5 = c3278c71.T;
            String str6 = c3278c71.S;
            A11 a12 = c3278c71.R;
            Gg3.i(obj);
            str3 = str5;
            str4 = str6;
            a11 = a12;
        }
        do {
            e32.getClass();
            if (E32.c) {
                C7324rE0 c7324rE2 = MainActivity.n0;
                if (!MainActivity.o0) {
                    if (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                        c3278c71.R = a11;
                        c3278c71.S = str4;
                        c3278c71.T = str3;
                        c3278c71.U = e32;
                        c3278c71.V = jElapsedRealtime;
                        c3278c71.Y = 1;
                    }
                }
            } else if (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                c3278c71.R = a11;
                c3278c71.S = str4;
                c3278c71.T = str3;
                c3278c71.U = e32;
                c3278c71.V = jElapsedRealtime;
                c3278c71.Y = 1;
            }
            if (E32.c) {
                C7324rE0 c7324rE3 = MainActivity.n0;
                if (MainActivity.o0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            MayaForegroundService mayaForegroundService2 = a11.a;
            GD0 gd0 = MayaForegroundService.T5;
            boolean zU2 = mayaForegroundService2.u2();
            File file = AbstractC3806e6.a;
            AbstractC8442vP2.j(AbstractC2868ab2.d("SELFIE open shown=", " camera=", " sendTo=", z, zU2), !AbstractC8011tn2.o(str4));
            if (!z) {
                E32.b.i(null);
                return new C3799e42("Selfie screen nahi khul payi — user ko bolo Maya app khole aur phir 'selfie lo' bole. Selfie NAHI li.", "blocked_by_os", false);
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            SD0 sd0 = a11.a.P4;
            if (sd0 != null) {
                sd0.g(null);
            }
            MayaForegroundService mayaForegroundService3 = a11.a;
            A11 a13 = a11;
            mayaForegroundService3.P4 = AbstractC5030if3.f(mayaForegroundService3.O, null, 0, new C3546d71(mayaForegroundService3, jElapsedRealtime2, str4, str3, null), 3);
            MayaForegroundService mayaForegroundService4 = a13.a;
            String str7 = "";
            if (zU2) {
                strI2 = "";
            } else {
                mayaForegroundService4.getClass();
                strI2 = MayaForegroundService.I2("serviceFaceEnrolNoCamera", new C5911ly1[0]);
                if (strI2 == null) {
                    strI2 = "";
                }
            }
            C5911ly1 c5911ly1 = new C5911ly1("camera", strI2);
            if (!AbstractC8011tn2.o(str4)) {
                MayaForegroundService mayaForegroundService5 = a13.a;
                C5911ly1[] c5911ly1Arr = {new C5911ly1("name", AbstractC5868ln2.s0(str4).toString())};
                mayaForegroundService5.getClass();
                String strI3 = MayaForegroundService.I2("serviceSelfieSendLater", c5911ly1Arr);
                if (strI3 != null) {
                    str7 = strI3;
                }
            }
            C5911ly1[] c5911ly1Arr2 = {c5911ly1, new C5911ly1("send", str7)};
            mayaForegroundService4.getClass();
            String strI4 = MayaForegroundService.I2("serviceSelfieOpened", c5911ly1Arr2);
            if (strI4 == null) {
                strI4 = "Selfie coach screen khul gayi: screen user ko guide karegi aur sahi pose pe khud click karegi. Ek chhoti line bolo, bas. 'Selfie le li' tab tak mat bolna jab tak system na bole.";
            }
            return new C3799e42(strI4, null, true);
        } while (R03.b(100L, c3278c71) != xu);
        return xu;
    }

    public JSONObject g(C3064bK c3064bK, String str, boolean z) throws JSONException {
        ZI zi = this.a.M1;
        if (zi == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi session ready nahi hai - ek sec baad try karo. Kaam shuru NAHI hua.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
            return jSONObjectR;
        }
        if (zi.h()) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Ek coding kaam pehle se chal raha hai - dobara start nahi kiya. ", QK.a.i()), false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        C2544Yl2 c2544Yl2 = MayaForegroundService.T6;
        C3004b6 c3004b6 = new C3004b6(1, 48, "Code: ".concat(AbstractC5868ln2.p0(48, c3064bK.b)), "Coding shuru...", Q50.O);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c3004b6);
        synchronized (zi) {
            if (zi.h() || !zi.b.l()) {
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Coding shuru nahi ho paayi - sub-agent brain (Gemini key ya custom provider) check karo.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "error");
                return jSONObjectR3;
            }
            QK.a.a(c3064bK, null);
            WU wu = zi.a;
            String str2 = "code";
            String strN = Ub3.n("code-" + Long.toString(System.currentTimeMillis(), 36) + "-" + ((int) (Math.random() * ((double) 46656))));
            if (strN != null) {
                str2 = strN;
            }
            zi.j = AbstractC5030if3.f(wu, new QE1(str2), 0, new XI(zi, c3064bK, str, z, null), 2);
            MayaForegroundService mayaForegroundService = this.a;
            mayaForegroundService.t5.post(new RunnableC6485o60(19, mayaForegroundService, "Code: ".concat(AbstractC5868ln2.p0(48, c3064bK.b))));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", "started");
            return jSONObject;
        }
    }
}
