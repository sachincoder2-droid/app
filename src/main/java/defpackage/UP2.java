package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class UP2 implements InterfaceC3035bC2 {
    public final Context a;
    public final ET2 b;
    public final ET2 c;
    public final CQ1 d;
    public final C9261yT1 e;
    public final List f;

    public UP2(Context context) {
        this.a = context;
        this.b = new ET2(context);
        ET2 et2 = new ET2(context);
        et2.b = true;
        this.c = et2;
        this.d = new CQ1(2);
        this.e = C9261yT1.f.o(context);
        this.f = Collections.singletonList("whatsapp_send_voice_note");
    }

    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static final Object d(UP2 up2, String str, String str2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        LP2 lp2;
        String str3;
        FP2 fp2A;
        boolean z3;
        UP2 up3;
        String str4;
        boolean z4;
        String str5;
        String str6;
        FP2 fp2;
        UP2 up4 = up2;
        String str7 = str2;
        boolean z5 = z;
        if (interfaceC4174fU instanceof LP2) {
            lp2 = (LP2) interfaceC4174fU;
            int i = lp2.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lp2.b0 = i - Integer.MIN_VALUE;
            } else {
                lp2 = new LP2(up4, interfaceC4174fU);
            }
        } else {
            lp2 = new LP2(up4, interfaceC4174fU);
        }
        LP2 lp3 = lp2;
        Object objF = lp3.Z;
        XU xu = XU.O;
        int i2 = lp3.b0;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z6 = lp3.Y;
                z4 = lp3.X;
                str5 = lp3.W;
                FP2 fp3 = lp3.V;
                String str8 = lp3.U;
                String str9 = lp3.T;
                String str10 = lp3.S;
                UP2 up5 = lp3.R;
                Gg3.i(objF);
                z3 = z6;
                str4 = str9;
                str3 = str10;
                str6 = str8;
                fp2 = fp3;
                up3 = up5;
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objF);
            }
            return objF;
        }
        Gg3.i(objF);
        String strH = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str).toString());
        if (!z5 || (fp2A = AP2.a(strH, str7)) == null) {
            str3 = str;
        } else {
            String strH2 = NK.h(AbstractC6079mb1.i(AbstractC5868ln2.s0(str2).toString(), "\n[voice:"), fp2A.c, "]");
            K42 k42 = K42.a;
            lp3.R = up4;
            str3 = str;
            lp3.S = str3;
            lp3.T = str7;
            lp3.U = strH;
            lp3.V = fp2A;
            lp3.W = strH2;
            lp3.X = z5;
            z3 = z2;
            lp3.Y = z3;
            lp3.b0 = 1;
            Enum enumC = K42.a.c(strH, strH2, "whatsapp_send_voice_note", 1500L, (24 & 16) != 0, lp3);
            if (enumC == xu) {
                return xu;
            }
            up3 = up4;
            str4 = str7;
            z4 = z5;
            str5 = strH2;
            str6 = strH;
            fp2 = fp2A;
            objF = enumC;
        }
        lp3.R = null;
        lp3.S = null;
        lp3.T = null;
        lp3.U = null;
        lp3.V = null;
        lp3.W = null;
        lp3.b0 = 3;
        objF = up4.f(str3, str7, z5, lp3);
        if (objF == xu) {
            return xu;
        }
        return objF;
        String str11 = str6;
        int iOrdinal = ((F42) objF).ordinal();
        if (iOrdinal == 0) {
            lp3.R = null;
            lp3.S = null;
            lp3.T = null;
            lp3.U = null;
            lp3.V = null;
            lp3.W = null;
            lp3.b0 = 2;
            objF = up3.j(str3, str4, fp2, z3, true, true, lp3);
            if (objF == xu) {
                return xu;
            }
        } else {
            if (iOrdinal == 1) {
                return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str11, str5), true);
            }
            if (iOrdinal == 2) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "CONFIRM_REQUIRED — user ne abhi tak 'haan' nahi bola, isliye voice note bheja NAHI. Preview unhe suna do (agar nahi sunaya) aur unke jawab ka intezaar karo; 'haan' ke baad hi confirmed=true ke saath dobara bulao.", true);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_input");
                return jSONObjectR;
            }
            z5 = z4;
            str7 = str4;
            up4 = up3;
            lp3.R = null;
            lp3.S = null;
            lp3.T = null;
            lp3.U = null;
            lp3.V = null;
            lp3.W = null;
            lp3.b0 = 3;
            objF = up4.f(str3, str7, z5, lp3);
            if (objF == xu) {
                return xu;
            }
        }
        return objF;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object e(UP2 up2, String str, String str2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        SP2 sp2;
        String str3;
        boolean z3;
        boolean z4;
        Object objH;
        boolean z5;
        UP2 up3;
        FP2 fp2;
        boolean z6;
        JSONObject jSONObject;
        UP2 up4 = up2;
        String str4 = str2;
        if (interfaceC4174fU instanceof SP2) {
            sp2 = (SP2) interfaceC4174fU;
            int i = sp2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                sp2.Y = i - Integer.MIN_VALUE;
            } else {
                sp2 = new SP2(up4, interfaceC4174fU);
            }
        } else {
            sp2 = new SP2(up4, interfaceC4174fU);
        }
        SP2 sp3 = sp2;
        Object objJ = sp3.W;
        XU xu = XU.O;
        int i2 = sp3.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z7 = sp3.V;
                boolean z8 = sp3.U;
                String str5 = sp3.T;
                String str6 = sp3.S;
                UP2 up5 = (UP2) sp3.R;
                Gg3.i(objJ);
                z4 = z7;
                up4 = up5;
                z3 = z8;
                str4 = str5;
                objH = objJ;
                str3 = str6;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z6 = sp3.U;
                str4 = (String) sp3.R;
                Gg3.i(objJ);
            }
            jSONObject = (JSONObject) objJ;
            if (z6 || !jSONObject.optBoolean("success")) {
                return jSONObject;
            }
            jSONObject.put("message", AbstractC7055qD2.k(jSONObject.optString("message"), " (Tumhare text me user khud 'main/mera' bol rahe the; note me maine unki taraf se ye bola: \"", str4, "\" — aage se aise hi third person me likhna.)"));
            return jSONObject;
        }
        Gg3.i(objJ);
        String strH = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str).toString());
        if (!AbstractC4510gi3.j(up4.a)) {
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Phone lock hai - voice note bhejne ke liye WhatsApp kholna padta hai. Kuch bheja NAHI; unlock karke dobara bolo.").toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
        }
        FP2 fp2A = AP2.a(strH, str4);
        if (fp2A != null) {
            if (!fp2A.a.exists()) {
                fp2A = null;
            }
            if (fp2A != null) {
                z5 = z;
                up3 = up4;
                fp2 = fp2A;
                str3 = str;
                z6 = z2;
            }
            sp3.R = str4;
            sp3.S = null;
            sp3.T = null;
            sp3.U = z6;
            sp3.Y = 2;
            objJ = up3.j(str3, str4, fp2, z5, false, false, sp3);
            if (objJ == xu) {
                return xu;
            }
            jSONObject = (JSONObject) objJ;
            if (z6) {
                return jSONObject;
            }
            return jSONObject;
        }
        sp3.R = up4;
        str3 = str;
        sp3.S = str3;
        sp3.T = str4;
        z3 = z;
        sp3.U = z3;
        z4 = z2;
        sp3.V = z4;
        sp3.Y = 1;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new OP2(up4, str4, null), sp3);
        if (objH == xu) {
            return xu;
        }
        DP2 dp2 = (DP2) objH;
        if (!(dp2 instanceof BP2)) {
            if (!(dp2 instanceof CP2)) {
                throw new C6288nN();
            }
            CP2 cp2 = (CP2) dp2;
            MO2 mo2 = cp2.a;
            up4.getClass();
            return h(mo2, str3, cp2.b);
        }
        fp2 = ((BP2) dp2).a;
        boolean z9 = z3;
        up3 = up4;
        z6 = z4;
        z5 = z9;
        sp3.R = str4;
        sp3.S = null;
        sp3.T = null;
        sp3.U = z6;
        sp3.Y = 2;
        objJ = up3.j(str3, str4, fp2, z5, false, false, sp3);
        if (objJ == xu) {
            return xu;
        }
        jSONObject = (JSONObject) objJ;
        if (z6) {
            return jSONObject;
        }
        return jSONObject;
    }

    public static JSONObject h(MO2 mo2, String str, String str2) throws JSONException {
        String str3;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("VOICENOTE not made outcome=" + mo2.O);
        int iOrdinal = mo2.ordinal();
        if (iOrdinal == 5) {
            str3 = "no_voice";
        } else if (iOrdinal != 6) {
            str3 = iOrdinal != 7 ? "error" : "unreachable";
        } else {
            str3 = "blocked_by_os";
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", Cf3.a(mo2, str, 0L, str2), false);
        if (!AbstractC8011tn2.o(str3)) {
            jSONObjectR.put("_reason", str3);
        }
        return jSONObjectR.put("_own_words", true);
    }

    public static String i(TS2 ts2) {
        if (ts2 instanceof SS2) {
            return ((SS2) ts2).a;
        }
        if (ts2 instanceof RS2) {
            return ((RS2) ts2).a;
        }
        throw new C6288nN();
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x030c  */
    /* JADX WARN: Code duplicated, block: B:121:0x031a  */
    /* JADX WARN: Code duplicated, block: B:122:0x031d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0353 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:126:0x0354  */
    /* JADX WARN: Code duplicated, block: B:131:0x037d A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:133:0x0381 A[Catch: all -> 0x03a1, TRY_ENTER, TryCatch #0 {, blocks: (B:129:0x0377, B:133:0x0381, B:134:0x0395, B:136:0x039d), top: B:241:0x0377 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x039d A[Catch: all -> 0x03a1, TRY_LEAVE, TryCatch #0 {, blocks: (B:129:0x0377, B:133:0x0381, B:134:0x0395, B:136:0x039d), top: B:241:0x0377 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:147:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:149:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:151:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:155:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:158:0x040b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x040d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0441  */
    /* JADX WARN: Code duplicated, block: B:163:0x0449  */
    /* JADX WARN: Code duplicated, block: B:164:0x046f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0471  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:175:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:176:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:178:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:181:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:183:0x0515  */
    /* JADX WARN: Code duplicated, block: B:184:0x051e  */
    /* JADX WARN: Code duplicated, block: B:187:0x052f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0537  */
    /* JADX WARN: Code duplicated, block: B:192:0x056d  */
    /* JADX WARN: Code duplicated, block: B:194:0x0573 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0575  */
    /* JADX WARN: Code duplicated, block: B:197:0x05c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x05c6 A[PHI: r3
  0x05c6: PHI (r3v67 java.lang.Object) = (r3v60 java.lang.Object), (r3v1 java.lang.Object) binds: [B:196:0x05c3, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:199:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:201:0x0619 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:202:0x061a A[PHI: r3
  0x061a: PHI (r3v68 java.lang.Object) = (r3v59 java.lang.Object), (r3v1 java.lang.Object) binds: [B:200:0x0617, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:203:0x061b  */
    /* JADX WARN: Code duplicated, block: B:205:0x061f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0629  */
    /* JADX WARN: Code duplicated, block: B:209:0x062c  */
    /* JADX WARN: Code duplicated, block: B:210:0x062f  */
    /* JADX WARN: Code duplicated, block: B:212:0x0631  */
    /* JADX WARN: Code duplicated, block: B:215:0x0672  */
    /* JADX WARN: Code duplicated, block: B:217:0x0675  */
    /* JADX WARN: Code duplicated, block: B:219:0x067b  */
    /* JADX WARN: Code duplicated, block: B:220:0x067f  */
    /* JADX WARN: Code duplicated, block: B:223:0x068b  */
    /* JADX WARN: Code duplicated, block: B:225:0x0696  */
    /* JADX WARN: Code duplicated, block: B:227:0x069c  */
    /* JADX WARN: Code duplicated, block: B:229:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:230:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:235:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:237:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:241:0x0377 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x0212 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0213  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x021d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0220  */
    /* JADX WARN: Code duplicated, block: B:83:0x0235 A[PHI: r0 r4 r8 r9 r10 r11 r12
  0x0235: PHI (r0v36 boolean) = (r0v18 boolean), (r0v40 boolean) binds: [B:74:0x01f1, B:81:0x021d] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r4v6 long) = (r4v3 long), (r4v8 long) binds: [B:74:0x01f1, B:81:0x021d] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r8v12 Hq1) = (r8v8 Hq1), (r8v14 Hq1) binds: [B:74:0x01f1, B:81:0x021d] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r9v12 java.lang.String) = (r9v8 java.lang.String), (r9v14 java.lang.String) binds: [B:74:0x01f1, B:81:0x021d] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r10v13 java.lang.String) = (r10v11 java.lang.String), (r10v14 java.lang.String) binds: [B:74:0x01f1, B:81:0x021d] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r11v11 UP2) = (r11v8 UP2), (r11v13 UP2) binds: [B:74:0x01f1, B:81:0x021d] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r12v11 boolean) = (r12v8 boolean), (r12v12 boolean) binds: [B:74:0x01f1, B:81:0x021d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0248 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:163:0x0449, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:189:0x0537, please report this as an issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        GP2 gp2;
        String str2;
        UP2 up2;
        String str3;
        long j;
        C0796Hq1 c0796Hq1;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        boolean z;
        boolean z2;
        String str4;
        C0796Hq1 c0796Hq2;
        long j2;
        boolean z3;
        UP2 up3;
        String str5;
        boolean z4;
        int i;
        int i2;
        int i3;
        boolean z5;
        Long l;
        UP2 up4;
        boolean z6;
        C0796Hq1 c0796Hq3;
        String str6;
        String str7;
        boolean z7;
        int i4;
        XU xu;
        Object objO;
        boolean z8;
        boolean z9;
        C0796Hq1 c0796Hq4;
        String str8;
        UP2 up5;
        int i5;
        GO2 go2;
        String strD;
        long jCurrentTimeMillis;
        C0379Dq0 c0379Dq0;
        long j3;
        C8791wi c8791wi;
        EO2 eo2;
        int i6;
        String strConcat;
        String strH;
        String str9;
        String strJ;
        JSONObject jSONObjectR;
        W73 w73J;
        int i7;
        String str10;
        String strG;
        int iC;
        String strE;
        String strE2;
        JSONObject jSONObjectR2;
        String strE3;
        String strE4;
        boolean z10;
        LO2 lo2A;
        JSONObject jSONObjectR3;
        String strC;
        String strF;
        JSONObject jSONObject2 = jSONObject;
        if (interfaceC4174fU instanceof GP2) {
            gp2 = (GP2) interfaceC4174fU;
            int i8 = gp2.b0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                gp2.b0 = i8 - Integer.MIN_VALUE;
            } else {
                gp2 = new GP2(this, interfaceC4174fU);
            }
        } else {
            gp2 = new GP2(this, interfaceC4174fU);
        }
        Object objH = gp2.Z;
        XU xu2 = XU.O;
        switch (gp2.b0) {
            case 0:
                Gg3.i(objH);
                if (!AbstractC2894ag3.b(str, "whatsapp_send_voice_note")) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String strJ2 = AbstractC0094Ax.j("name", jSONObject2);
                String strOptString = jSONObject2.optString("text");
                StringBuilder sb = new StringBuilder(strOptString.length());
                int length = strOptString.length();
                int i9 = 0;
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = strOptString.charAt(i10);
                    if (cCharAt == '[') {
                        i9++;
                    } else if (cCharAt == ']') {
                        if (i9 > 0) {
                            i9--;
                        }
                    } else if (i9 <= 0 && !Character.isSurrogate(cCharAt)) {
                        if (Character.isISOControl(cCharAt)) {
                            sb.append(' ');
                        } else {
                            sb.append(cCharAt);
                        }
                    }
                }
                StringBuilder sb2 = new StringBuilder(sb.length());
                boolean z11 = false;
                for (int i11 = 0; i11 < sb.length(); i11++) {
                    char cCharAt2 = sb.charAt(i11);
                    if (Qg3.j(cCharAt2)) {
                        if (!z11 && sb2.length() > 0) {
                            sb2.append(' ');
                        }
                        z11 = true;
                    } else {
                        sb2.append(cCharAt2);
                        z11 = false;
                    }
                }
                String strL = AbstractC6494o8.l(sb2);
                if (strJ2.length() == 0 || strL.length() == 0) {
                    JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Kisko bhejna hai aur voice note me kya bolna hai - dono chahiye, kuch bheja NAHI.").toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR4.put("_reason", "needs_input");
                    }
                    return jSONObjectR4;
                }
                if (strL.length() > 600) {
                    JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Itna lamba voice note nahi banati (" + strL.length() + " akshar, had 600 - lagbhag 40 second). Chhota karke dobara likho, kuch bheja NAHI.").toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR5.put("_reason", "needs_input");
                    }
                    return jSONObjectR5;
                }
                gp2.R = this;
                gp2.S = jSONObject2;
                gp2.T = strJ2;
                gp2.U = strL;
                gp2.V = jCurrentTimeMillis2;
                gp2.b0 = 1;
                Object objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new TP2(this, null), gp2);
                if (objH2 == xu2) {
                    return xu2;
                }
                str2 = strJ2;
                up2 = this;
                str3 = strL;
                j = jCurrentTimeMillis2;
                objH = objH2;
                c0796Hq1 = (C0796Hq1) objH;
                zOptBoolean = jSONObject2.optBoolean("confirmed", false);
                zOptBoolean2 = jSONObject2.optBoolean("business", false);
                if (jSONObject2.optBoolean("is_group", false)) {
                    str4 = str3;
                    z4 = zOptBoolean2;
                    C0796Hq1 c0796Hq5 = c0796Hq1;
                    z3 = zOptBoolean;
                    i = 1;
                    UP2 up6 = up2;
                    c0796Hq2 = c0796Hq5;
                    long j4 = j;
                    str5 = str2;
                    j2 = j4;
                    up3 = up6;
                } else {
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    KP2 kp2 = new KP2(up2, str2, null);
                    gp2.R = up2;
                    gp2.S = str2;
                    gp2.T = str3;
                    gp2.U = c0796Hq1;
                    gp2.V = j;
                    gp2.W = zOptBoolean;
                    gp2.X = zOptBoolean2;
                    gp2.b0 = 2;
                    objH = AbstractC5030if3.h(executorC8203uX, kp2, gp2);
                    if (objH == xu2) {
                        return xu2;
                    }
                    z = zOptBoolean;
                    z2 = zOptBoolean2;
                    if (((Boolean) objH).booleanValue()) {
                        zOptBoolean2 = z2;
                        zOptBoolean = z;
                        str4 = str3;
                        z4 = zOptBoolean2;
                        C0796Hq1 c0796Hq6 = c0796Hq1;
                        z3 = zOptBoolean;
                        i = 1;
                        UP2 up7 = up2;
                        c0796Hq2 = c0796Hq6;
                        long j5 = j;
                        str5 = str2;
                        j2 = j5;
                        up3 = up7;
                    } else {
                        str4 = str3;
                        boolean z12 = z;
                        z4 = z2;
                        i = 0;
                        C0796Hq1 c0796Hq7 = c0796Hq1;
                        z3 = z12;
                        UP2 up8 = up2;
                        c0796Hq2 = c0796Hq7;
                        long j6 = j;
                        str5 = str2;
                        j2 = j6;
                        up3 = up8;
                    }
                }
                if (i == 0 && z3) {
                    K42 k42 = K42.a;
                    String strH2 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str5).toString());
                    gp2.R = up3;
                    gp2.S = str5;
                    gp2.T = str4;
                    gp2.U = c0796Hq2;
                    gp2.V = j2;
                    gp2.W = z3;
                    gp2.X = z4;
                    gp2.Y = i;
                    gp2.b0 = 3;
                    String strK = K42.k(strH2);
                    LinkedHashMap linkedHashMap = K42.b;
                    synchronized (linkedHashMap) {
                        try {
                            K42.m(System.currentTimeMillis());
                            Collection collectionValues = linkedHashMap.values();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : collectionValues) {
                                int i12 = i;
                                G42 g42 = (G42) obj;
                                if (AbstractC2894ag3.b(g42.c, strK)) {
                                    C4133fJ2 c4133fJ2 = C4133fJ2.a;
                                    if (!C4133fJ2.b(g42.b)) {
                                        arrayList.add(obj);
                                    }
                                }
                                i = i12;
                            }
                            i2 = i;
                            Iterator it = arrayList.iterator();
                            if (it.hasNext()) {
                                l = new Long(((G42) it.next()).b);
                                while (it.hasNext()) {
                                    Long l2 = new Long(((G42) it.next()).b);
                                    if (l.compareTo(l2) < 0) {
                                        l = l2;
                                    }
                                }
                            } else {
                                l = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    if ((l != null ? Rg3.y(l.longValue(), gp2, "whatsapp_send_voice_note") : Boolean.TRUE) == xu2) {
                        return xu2;
                    }
                } else {
                    i2 = i;
                    z4 = z4;
                }
                i3 = i2;
                z5 = z4;
                up4 = up3;
                z6 = z3;
                c0796Hq3 = c0796Hq2;
                str6 = str5;
                str7 = str4;
                if (i3 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                JP2 jp2 = new JP2(str6, up4, c0796Hq3, z7, z6, str7, null);
                C7091qM2 c7091qM2 = C7091qM2.i0;
                gp2.R = up4;
                gp2.S = str6;
                gp2.T = str7;
                gp2.U = c0796Hq3;
                gp2.W = z6;
                gp2.X = z5;
                gp2.Y = i3;
                gp2.b0 = 4;
                i4 = i3;
                xu = xu2;
                objO = Ki3.e0.O("whatsapp_send_voice_note", j2, jp2, c7091qM2, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, gp2);
                if (objO == xu) {
                    return xu;
                }
                z8 = z6;
                z9 = z5;
                c0796Hq4 = c0796Hq3;
                str8 = str6;
                up5 = up4;
                objH = objO;
                i5 = i4;
                go2 = (GO2) objH;
                strD = UH0.d(UH0.a, 0L, 3);
                jCurrentTimeMillis = System.currentTimeMillis();
                up5.getClass();
                c0379Dq0 = AbstractC9514zP2.a;
                j3 = C4133fJ2.b.get();
                synchronized (c0379Dq0) {
                    if (!AbstractC8011tn2.o(str8)) {
                        c0379Dq0.b.h(new C7866tF2(str8, Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis)));
                        while (true) {
                            c8791wi = c0379Dq0.b;
                            if (c8791wi.Q > c0379Dq0.a) {
                                c8791wi.o();
                            }
                        }
                    }
                }
                if (go2 instanceof CO2) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("VOICENOTE ask why=follow_up via=".concat(AbstractC7055qD2.l(((CO2) go2).a).toLowerCase(Locale.ROOT)));
                } else if (go2 instanceof EO2) {
                    File file2 = AbstractC3806e6.a;
                    eo2 = (EO2) go2;
                    i6 = eo2.a;
                    if (i6 != 0 || (strConcat = " would=".concat(AbstractC7055qD2.l(i6).toLowerCase(Locale.ROOT))) == null) {
                        strConcat = "";
                    }
                    if (eo2.b.length() == 0) {
                        strH = "";
                    } else {
                        strH = AbstractC1329Mu.h(" gate=", eo2.b);
                    }
                    AbstractC0094Ax.v("VOICENOTE refused why=not_asked", strConcat, strH);
                    str9 = eo2.b;
                    if (AbstractC2894ag3.b(str9, "cancelled")) {
                        if (strD == null) {
                            strD = "";
                        }
                        strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Voice note NAHI banaya, kuch bheja nahi: user ne mana kar diya (suna: \"" + AbstractC5868ln2.p0(60, strD) + "\"). '" + AbstractC5868ln2.p0(40, str8) + "' ko kuch mat bhejo aur dobara mat poochho; bas haan me haan milao, jaise \"theek hai, nahi bhejti\".").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                    } else if (AbstractC2894ag3.b(str9, "already_sent")) {
                        strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Dusra voice note NAHI banaya, kuch bheja nahi: '" + AbstractC5868ln2.p0(40, str8) + "' ko is baat ka voice note abhi-abhi ja chuka hai (send dab chuka hai). User ko bas itna batao. Ek aur note tabhi bhejo jab wo saaf bolein 'ek aur voice note bhejo' - aur bhejne se pehle WhatsApp me dekhne ko kaho, warna do baar jayega.").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                    } else {
                        if (strD == null) {
                            strD = "";
                        }
                        String strP0 = AbstractC5868ln2.p0(40, str8);
                        String strP1 = AbstractC5868ln2.p0(60, strD);
                        String strP2 = AbstractC5868ln2.p0(40, str8);
                        StringBuilder sbN = AbstractC0094Ax.n("Voice note abhi NAHI banaya, kuch bheja nahi - ye koi kharabi nahi hai: user ke abhi ke shabdon me '", strP0, "' ke liye voice note ki baat nahi mili (suna: \"", strP1, "\"). 'Nahi gaya' ya koi kharabi mat batana; user se ek chhoti line me poochho: \"");
                        sbN.append(strP2);
                        sbN.append(" ko voice note bhejun? Kya bolna hai?\" - unke jawab ke baad hi dobara call karo.");
                        strJ = AbstractC3708dj.j(AbstractC5868ln2.u0(sbN.toString()).toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", strJ, false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR.put("_own_words", true).put("_words_gate", true);
                }
                w73J = AbstractC0900Iq1.j(str7, c0796Hq4, str8);
                if (w73J instanceof C0484Eq1) {
                    strE4 = w73J.e();
                } else {
                    if (!(w73J instanceof C0692Gq1)) {
                        if (!(w73J instanceof C0588Fq1)) {
                            throw new C6288nN();
                        }
                        File file3 = AbstractC3806e6.a;
                        C0588Fq1 c0588Fq1 = (C0588Fq1) w73J;
                        i7 = c0588Fq1.a;
                        if (i7 == 1) {
                            str10 = "NO_NAME";
                        } else {
                            if (i7 != 2) {
                                throw null;
                            }
                            str10 = "UNSURE";
                        }
                        AbstractC0094Ax.y(AbstractC0094Ax.n("VOICENOTE on_behalf=refused why=", str10.toLowerCase(Locale.ROOT), " trigger=\"", AbstractC0900Iq1.a(0, c0588Fq1.c, 20), "\""), AbstractC6079mb1.e(" ctx=\"", AbstractC0900Iq1.a(c0588Fq1.d, w73J.e(), 40), "\""));
                        int i13 = c0588Fq1.a;
                        strG = AbstractC0094Ax.g(c0588Fq1.c, 40);
                        iC = AbstractC0094Ax.C(i13);
                        if (iC == 0) {
                            if (strG.length() == 0) {
                                strE = "user ki apni boli hai ('main ... aaunga', 'mera')";
                            } else {
                                strE = AbstractC6079mb1.e("'", strG, "' user ki apni boli me hai");
                            }
                            strE2 = AbstractC6079mb1.e("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE, ", aur app me user ka naam save nahi hai. Note tum unki taraf se bolti ho, to wo unke naam se third person me jaana chahiye ('<naam> 10 minute me aa rahe hain'), warna sunne wala samjhega ki tum khud aa rahi ho. User se bas itna poochho: \"Note aapke naam se jayega - aapka naam kya save karun?\" Phir set_user_name se save karo aur naam ke saath dobara likh ke bhejo.");
                        } else {
                            if (iC != 1) {
                                throw new C6288nN();
                            }
                            if (strG.length() == 0) {
                                strE3 = "user ka apna 'I ...' hai";
                            } else {
                                strE3 = AbstractC6079mb1.e("'", strG, "' user ki apni zubaan me hai (jaise wo khud bol rahe hon)");
                            }
                            if (strG.length() == 0) {
                                strG = "I";
                            }
                            strE2 = AbstractC6079mb1.f("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE3, ", aur main use theek se third person me nahi badal payi. Ye user se poochhne ki baat nahi: note unki taraf se, unke naam se dobara likho ('<naam> will be there in 10 minutes', ya '<naam> 10 minute me aa rahe hain') aur phir bhejo. Agar '", strG, "' kisi ka naam ya tumhara apna parichay hai, to naam bina dots ke likho ('Jarvis', 'J.A.R.V.I.S.' nahi).");
                        }
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0(strE2).toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR2.put("_reason", "needs_input");
                        }
                        return jSONObjectR2;
                    }
                    AbstractC3806e6.c("VOICENOTE on_behalf=rewritten");
                    strE4 = w73J.e();
                }
                z10 = !AbstractC2894ag3.b(strE4, str7);
                lo2A = EP2.a.a(C4133fJ2.b.get(), System.currentTimeMillis(), str8);
                if (lo2A != null) {
                    File file4 = AbstractC3806e6.a;
                    AbstractC6079mb1.k("VOICENOTE refused why=already_sent went=", lo2A.c);
                    boolean z13 = lo2A.c;
                    P42 p42 = P42.a;
                    strC = P42.c(lo2A.b);
                    if (lo2A.c) {
                        strF = AbstractC6079mb1.f("Voice note '", str8, "' ko is baat pe pehle hi ja chuka hai (", strC, ") — dobara NAHI bheja, ek hi kaafi hai. User ko bas 'bhej diya' bolo. Naya note tabhi jab user khud dobara bolein.");
                    } else {
                        strF = AbstractC6079mb1.f("Voice note '", str8, "' ke liye Send pehle hi dab chuka hai (", strC, "), par confirm nahi hua tha ki gaya — dobara NAHI bheja, warna do baar ja sakta hai. User ko bolo WhatsApp me dekh lein; nahi gaya ho to wo khud dobara bolein.");
                    }
                    return AbstractC0094Ax.r("success", "message", strF, z13);
                }
                if (strE4.length() > 600) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Itna lamba voice note nahi banati (" + strE4.length() + " akshar, had 600). Chhota karke dobara likho, kuch bheja NAHI.").toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                    return jSONObjectR3;
                }
                if (i5 == 0) {
                    String string = AbstractC5868ln2.s0(str8).toString();
                    Locale locale = Locale.ROOT;
                    String strJ3 = AbstractC1258Mc0.j("voice\u0001", string.toLowerCase(locale), "\u0001", AbstractC5868ln2.s0(strE4).toString().toLowerCase(locale));
                    CQ1 cq1 = up5.d;
                    String strH3 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                    HP2 hp2 = new HP2(strJ3, str8, up5, strE4, z9, z10, null);
                    gp2.R = null;
                    gp2.S = null;
                    gp2.T = null;
                    gp2.U = null;
                    gp2.b0 = 5;
                    objH = cq1.b(strH3, hp2, gp2);
                    if (objH == xu) {
                        return xu;
                    }
                    return objH;
                }
                String strH4 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                String lowerCase = strE4.toLowerCase(Locale.ROOT);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strH4);
                sb3.append("\u0001");
                sb3.append(lowerCase);
                sb3.append("\u0001confirmed=");
                boolean z14 = z8;
                sb3.append(z14);
                String string2 = sb3.toString();
                CQ1 cq2 = up5.d;
                IP2 ip2 = new IP2(up5, str8, strE4, z14, z9, null);
                gp2.R = null;
                gp2.S = null;
                gp2.T = null;
                gp2.U = null;
                gp2.b0 = 6;
                objH = cq2.b(string2, ip2, gp2);
                if (objH == xu) {
                    return xu;
                }
                return objH;
            case 1:
                j = gp2.V;
                String str11 = (String) gp2.U;
                String str12 = gp2.T;
                JSONObject jSONObject3 = (JSONObject) gp2.S;
                UP2 up9 = gp2.R;
                Gg3.i(objH);
                str2 = str12;
                jSONObject2 = jSONObject3;
                up2 = up9;
                str3 = str11;
                c0796Hq1 = (C0796Hq1) objH;
                zOptBoolean = jSONObject2.optBoolean("confirmed", false);
                zOptBoolean2 = jSONObject2.optBoolean("business", false);
                if (jSONObject2.optBoolean("is_group", false)) {
                    ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                    KP2 kp3 = new KP2(up2, str2, null);
                    gp2.R = up2;
                    gp2.S = str2;
                    gp2.T = str3;
                    gp2.U = c0796Hq1;
                    gp2.V = j;
                    gp2.W = zOptBoolean;
                    gp2.X = zOptBoolean2;
                    gp2.b0 = 2;
                    objH = AbstractC5030if3.h(executorC8203uX2, kp3, gp2);
                    if (objH == xu2) {
                        return xu2;
                    }
                    z = zOptBoolean;
                    z2 = zOptBoolean2;
                    if (((Boolean) objH).booleanValue()) {
                        zOptBoolean2 = z2;
                        zOptBoolean = z;
                        str4 = str3;
                        z4 = zOptBoolean2;
                        C0796Hq1 c0796Hq8 = c0796Hq1;
                        z3 = zOptBoolean;
                        i = 1;
                        UP2 up10 = up2;
                        c0796Hq2 = c0796Hq8;
                        long j7 = j;
                        str5 = str2;
                        j2 = j7;
                        up3 = up10;
                    } else {
                        str4 = str3;
                        boolean z15 = z;
                        z4 = z2;
                        i = 0;
                        C0796Hq1 c0796Hq9 = c0796Hq1;
                        z3 = z15;
                        UP2 up11 = up2;
                        c0796Hq2 = c0796Hq9;
                        long j8 = j;
                        str5 = str2;
                        j2 = j8;
                        up3 = up11;
                    }
                } else {
                    str4 = str3;
                    z4 = zOptBoolean2;
                    C0796Hq1 c0796Hq10 = c0796Hq1;
                    z3 = zOptBoolean;
                    i = 1;
                    UP2 up12 = up2;
                    c0796Hq2 = c0796Hq10;
                    long j9 = j;
                    str5 = str2;
                    j2 = j9;
                    up3 = up12;
                }
                if (i == 0) {
                    i2 = i;
                    z4 = z4;
                } else {
                    i2 = i;
                    z4 = z4;
                }
                i3 = i2;
                z5 = z4;
                up4 = up3;
                z6 = z3;
                c0796Hq3 = c0796Hq2;
                str6 = str5;
                str7 = str4;
                if (i3 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                JP2 jp3 = new JP2(str6, up4, c0796Hq3, z7, z6, str7, null);
                C7091qM2 c7091qM3 = C7091qM2.i0;
                gp2.R = up4;
                gp2.S = str6;
                gp2.T = str7;
                gp2.U = c0796Hq3;
                gp2.W = z6;
                gp2.X = z5;
                gp2.Y = i3;
                gp2.b0 = 4;
                i4 = i3;
                xu = xu2;
                objO = Ki3.e0.O("whatsapp_send_voice_note", j2, jp3, c7091qM3, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, gp2);
                if (objO == xu) {
                    return xu;
                }
                z8 = z6;
                z9 = z5;
                c0796Hq4 = c0796Hq3;
                str8 = str6;
                up5 = up4;
                objH = objO;
                i5 = i4;
                go2 = (GO2) objH;
                strD = UH0.d(UH0.a, 0L, 3);
                jCurrentTimeMillis = System.currentTimeMillis();
                up5.getClass();
                c0379Dq0 = AbstractC9514zP2.a;
                j3 = C4133fJ2.b.get();
                synchronized (c0379Dq0) {
                    if (!AbstractC8011tn2.o(str8)) {
                        c0379Dq0.b.h(new C7866tF2(str8, Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis)));
                        while (true) {
                            c8791wi = c0379Dq0.b;
                            if (c8791wi.Q > c0379Dq0.a) {
                                c8791wi.o();
                            }
                        }
                    }
                    if (go2 instanceof CO2) {
                        File file5 = AbstractC3806e6.a;
                        AbstractC3806e6.c("VOICENOTE ask why=follow_up via=".concat(AbstractC7055qD2.l(((CO2) go2).a).toLowerCase(Locale.ROOT)));
                    } else if (go2 instanceof EO2) {
                        File file6 = AbstractC3806e6.a;
                        eo2 = (EO2) go2;
                        i6 = eo2.a;
                        if (i6 != 0) {
                            strConcat = "";
                        } else {
                            strConcat = "";
                        }
                        if (eo2.b.length() == 0) {
                            strH = "";
                        } else {
                            strH = AbstractC1329Mu.h(" gate=", eo2.b);
                        }
                        AbstractC0094Ax.v("VOICENOTE refused why=not_asked", strConcat, strH);
                        str9 = eo2.b;
                        if (AbstractC2894ag3.b(str9, "cancelled")) {
                            if (strD == null) {
                                strD = "";
                            }
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Voice note NAHI banaya, kuch bheja nahi: user ne mana kar diya (suna: \"" + AbstractC5868ln2.p0(60, strD) + "\"). '" + AbstractC5868ln2.p0(40, str8) + "' ko kuch mat bhejo aur dobara mat poochho; bas haan me haan milao, jaise \"theek hai, nahi bhejti\".").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        } else if (AbstractC2894ag3.b(str9, "already_sent")) {
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Dusra voice note NAHI banaya, kuch bheja nahi: '" + AbstractC5868ln2.p0(40, str8) + "' ko is baat ka voice note abhi-abhi ja chuka hai (send dab chuka hai). User ko bas itna batao. Ek aur note tabhi bhejo jab wo saaf bolein 'ek aur voice note bhejo' - aur bhejne se pehle WhatsApp me dekhne ko kaho, warna do baar jayega.").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        } else {
                            if (strD == null) {
                                strD = "";
                            }
                            String strP3 = AbstractC5868ln2.p0(40, str8);
                            String strP4 = AbstractC5868ln2.p0(60, strD);
                            String strP5 = AbstractC5868ln2.p0(40, str8);
                            StringBuilder sbN2 = AbstractC0094Ax.n("Voice note abhi NAHI banaya, kuch bheja nahi - ye koi kharabi nahi hai: user ke abhi ke shabdon me '", strP3, "' ke liye voice note ki baat nahi mili (suna: \"", strP4, "\"). 'Nahi gaya' ya koi kharabi mat batana; user se ek chhoti line me poochho: \"");
                            sbN2.append(strP5);
                            sbN2.append(" ko voice note bhejun? Kya bolna hai?\" - unke jawab ke baad hi dobara call karo.");
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0(sbN2.toString()).toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", strJ, false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                        return jSONObjectR.put("_own_words", true).put("_words_gate", true);
                    }
                    w73J = AbstractC0900Iq1.j(str7, c0796Hq4, str8);
                    if (w73J instanceof C0484Eq1) {
                        strE4 = w73J.e();
                    } else {
                        if (!(w73J instanceof C0692Gq1)) {
                            if (!(w73J instanceof C0588Fq1)) {
                                throw new C6288nN();
                            }
                            File file7 = AbstractC3806e6.a;
                            C0588Fq1 c0588Fq2 = (C0588Fq1) w73J;
                            i7 = c0588Fq2.a;
                            if (i7 == 1) {
                                str10 = "NO_NAME";
                            } else {
                                if (i7 != 2) {
                                    throw null;
                                }
                                str10 = "UNSURE";
                            }
                            AbstractC0094Ax.y(AbstractC0094Ax.n("VOICENOTE on_behalf=refused why=", str10.toLowerCase(Locale.ROOT), " trigger=\"", AbstractC0900Iq1.a(0, c0588Fq2.c, 20), "\""), AbstractC6079mb1.e(" ctx=\"", AbstractC0900Iq1.a(c0588Fq2.d, w73J.e(), 40), "\""));
                            int i14 = c0588Fq2.a;
                            strG = AbstractC0094Ax.g(c0588Fq2.c, 40);
                            iC = AbstractC0094Ax.C(i14);
                            if (iC == 0) {
                                if (strG.length() == 0) {
                                    strE = "user ki apni boli hai ('main ... aaunga', 'mera')";
                                } else {
                                    strE = AbstractC6079mb1.e("'", strG, "' user ki apni boli me hai");
                                }
                                strE2 = AbstractC6079mb1.e("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE, ", aur app me user ka naam save nahi hai. Note tum unki taraf se bolti ho, to wo unke naam se third person me jaana chahiye ('<naam> 10 minute me aa rahe hain'), warna sunne wala samjhega ki tum khud aa rahi ho. User se bas itna poochho: \"Note aapke naam se jayega - aapka naam kya save karun?\" Phir set_user_name se save karo aur naam ke saath dobara likh ke bhejo.");
                            } else {
                                if (iC != 1) {
                                    throw new C6288nN();
                                }
                                if (strG.length() == 0) {
                                    strE3 = "user ka apna 'I ...' hai";
                                } else {
                                    strE3 = AbstractC6079mb1.e("'", strG, "' user ki apni zubaan me hai (jaise wo khud bol rahe hon)");
                                }
                                if (strG.length() == 0) {
                                    strG = "I";
                                }
                                strE2 = AbstractC6079mb1.f("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE3, ", aur main use theek se third person me nahi badal payi. Ye user se poochhne ki baat nahi: note unki taraf se, unke naam se dobara likho ('<naam> will be there in 10 minutes', ya '<naam> 10 minute me aa rahe hain') aur phir bhejo. Agar '", strG, "' kisi ka naam ya tumhara apna parichay hai, to naam bina dots ke likho ('Jarvis', 'J.A.R.V.I.S.' nahi).");
                            }
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0(strE2).toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR2.put("_reason", "needs_input");
                            }
                            return jSONObjectR2;
                        }
                        AbstractC3806e6.c("VOICENOTE on_behalf=rewritten");
                        strE4 = w73J.e();
                    }
                    z10 = !AbstractC2894ag3.b(strE4, str7);
                    lo2A = EP2.a.a(C4133fJ2.b.get(), System.currentTimeMillis(), str8);
                    if (lo2A != null) {
                        File file8 = AbstractC3806e6.a;
                        AbstractC6079mb1.k("VOICENOTE refused why=already_sent went=", lo2A.c);
                        boolean z16 = lo2A.c;
                        P42 p43 = P42.a;
                        strC = P42.c(lo2A.b);
                        if (lo2A.c) {
                            strF = AbstractC6079mb1.f("Voice note '", str8, "' ko is baat pe pehle hi ja chuka hai (", strC, ") — dobara NAHI bheja, ek hi kaafi hai. User ko bas 'bhej diya' bolo. Naya note tabhi jab user khud dobara bolein.");
                        } else {
                            strF = AbstractC6079mb1.f("Voice note '", str8, "' ke liye Send pehle hi dab chuka hai (", strC, "), par confirm nahi hua tha ki gaya — dobara NAHI bheja, warna do baar ja sakta hai. User ko bolo WhatsApp me dekh lein; nahi gaya ho to wo khud dobara bolein.");
                        }
                        return AbstractC0094Ax.r("success", "message", strF, z16);
                    }
                    if (strE4.length() > 600) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Itna lamba voice note nahi banati (" + strE4.length() + " akshar, had 600). Chhota karke dobara likho, kuch bheja NAHI.").toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3;
                    }
                    if (i5 == 0) {
                        String string3 = AbstractC5868ln2.s0(str8).toString();
                        Locale locale2 = Locale.ROOT;
                        String strJ4 = AbstractC1258Mc0.j("voice\u0001", string3.toLowerCase(locale2), "\u0001", AbstractC5868ln2.s0(strE4).toString().toLowerCase(locale2));
                        CQ1 cq3 = up5.d;
                        String strH5 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                        HP2 hp3 = new HP2(strJ4, str8, up5, strE4, z9, z10, null);
                        gp2.R = null;
                        gp2.S = null;
                        gp2.T = null;
                        gp2.U = null;
                        gp2.b0 = 5;
                        objH = cq3.b(strH5, hp3, gp2);
                        if (objH == xu) {
                            return xu;
                        }
                        return objH;
                    }
                    String strH6 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                    String lowerCase2 = strE4.toLowerCase(Locale.ROOT);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(strH6);
                    sb4.append("\u0001");
                    sb4.append(lowerCase2);
                    sb4.append("\u0001confirmed=");
                    boolean z17 = z8;
                    sb4.append(z17);
                    String string4 = sb4.toString();
                    CQ1 cq4 = up5.d;
                    IP2 ip3 = new IP2(up5, str8, strE4, z17, z9, null);
                    gp2.R = null;
                    gp2.S = null;
                    gp2.T = null;
                    gp2.U = null;
                    gp2.b0 = 6;
                    objH = cq4.b(string4, ip3, gp2);
                    if (objH == xu) {
                        return xu;
                    }
                    return objH;
                }
            case 2:
                z2 = gp2.X;
                z = gp2.W;
                j = gp2.V;
                c0796Hq1 = (C0796Hq1) gp2.U;
                str3 = gp2.T;
                str2 = (String) gp2.S;
                up2 = gp2.R;
                Gg3.i(objH);
                if (((Boolean) objH).booleanValue()) {
                    zOptBoolean2 = z2;
                    zOptBoolean = z;
                    str4 = str3;
                    z4 = zOptBoolean2;
                    C0796Hq1 c0796Hq11 = c0796Hq1;
                    z3 = zOptBoolean;
                    i = 1;
                    UP2 up13 = up2;
                    c0796Hq2 = c0796Hq11;
                    long j10 = j;
                    str5 = str2;
                    j2 = j10;
                    up3 = up13;
                } else {
                    str4 = str3;
                    boolean z18 = z;
                    z4 = z2;
                    i = 0;
                    C0796Hq1 c0796Hq12 = c0796Hq1;
                    z3 = z18;
                    UP2 up14 = up2;
                    c0796Hq2 = c0796Hq12;
                    long j11 = j;
                    str5 = str2;
                    j2 = j11;
                    up3 = up14;
                }
                if (i == 0) {
                    i2 = i;
                    z4 = z4;
                } else {
                    i2 = i;
                    z4 = z4;
                }
                i3 = i2;
                z5 = z4;
                up4 = up3;
                z6 = z3;
                c0796Hq3 = c0796Hq2;
                str6 = str5;
                str7 = str4;
                if (i3 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                JP2 jp4 = new JP2(str6, up4, c0796Hq3, z7, z6, str7, null);
                C7091qM2 c7091qM4 = C7091qM2.i0;
                gp2.R = up4;
                gp2.S = str6;
                gp2.T = str7;
                gp2.U = c0796Hq3;
                gp2.W = z6;
                gp2.X = z5;
                gp2.Y = i3;
                gp2.b0 = 4;
                i4 = i3;
                xu = xu2;
                objO = Ki3.e0.O("whatsapp_send_voice_note", j2, jp4, c7091qM4, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, gp2);
                if (objO == xu) {
                    return xu;
                }
                z8 = z6;
                z9 = z5;
                c0796Hq4 = c0796Hq3;
                str8 = str6;
                up5 = up4;
                objH = objO;
                i5 = i4;
                go2 = (GO2) objH;
                strD = UH0.d(UH0.a, 0L, 3);
                jCurrentTimeMillis = System.currentTimeMillis();
                up5.getClass();
                c0379Dq0 = AbstractC9514zP2.a;
                j3 = C4133fJ2.b.get();
                synchronized (c0379Dq0) {
                    if (!AbstractC8011tn2.o(str8)) {
                        c0379Dq0.b.h(new C7866tF2(str8, Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis)));
                        while (true) {
                            c8791wi = c0379Dq0.b;
                            if (c8791wi.Q > c0379Dq0.a) {
                                c8791wi.o();
                            }
                        }
                    }
                    if (go2 instanceof CO2) {
                        File file9 = AbstractC3806e6.a;
                        AbstractC3806e6.c("VOICENOTE ask why=follow_up via=".concat(AbstractC7055qD2.l(((CO2) go2).a).toLowerCase(Locale.ROOT)));
                    } else if (go2 instanceof EO2) {
                        File file10 = AbstractC3806e6.a;
                        eo2 = (EO2) go2;
                        i6 = eo2.a;
                        if (i6 != 0) {
                            strConcat = "";
                        } else {
                            strConcat = "";
                        }
                        if (eo2.b.length() == 0) {
                            strH = "";
                        } else {
                            strH = AbstractC1329Mu.h(" gate=", eo2.b);
                        }
                        AbstractC0094Ax.v("VOICENOTE refused why=not_asked", strConcat, strH);
                        str9 = eo2.b;
                        if (AbstractC2894ag3.b(str9, "cancelled")) {
                            if (strD == null) {
                                strD = "";
                            }
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Voice note NAHI banaya, kuch bheja nahi: user ne mana kar diya (suna: \"" + AbstractC5868ln2.p0(60, strD) + "\"). '" + AbstractC5868ln2.p0(40, str8) + "' ko kuch mat bhejo aur dobara mat poochho; bas haan me haan milao, jaise \"theek hai, nahi bhejti\".").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        } else if (AbstractC2894ag3.b(str9, "already_sent")) {
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Dusra voice note NAHI banaya, kuch bheja nahi: '" + AbstractC5868ln2.p0(40, str8) + "' ko is baat ka voice note abhi-abhi ja chuka hai (send dab chuka hai). User ko bas itna batao. Ek aur note tabhi bhejo jab wo saaf bolein 'ek aur voice note bhejo' - aur bhejne se pehle WhatsApp me dekhne ko kaho, warna do baar jayega.").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        } else {
                            if (strD == null) {
                                strD = "";
                            }
                            String strP6 = AbstractC5868ln2.p0(40, str8);
                            String strP7 = AbstractC5868ln2.p0(60, strD);
                            String strP8 = AbstractC5868ln2.p0(40, str8);
                            StringBuilder sbN3 = AbstractC0094Ax.n("Voice note abhi NAHI banaya, kuch bheja nahi - ye koi kharabi nahi hai: user ke abhi ke shabdon me '", strP6, "' ke liye voice note ki baat nahi mili (suna: \"", strP7, "\"). 'Nahi gaya' ya koi kharabi mat batana; user se ek chhoti line me poochho: \"");
                            sbN3.append(strP8);
                            sbN3.append(" ko voice note bhejun? Kya bolna hai?\" - unke jawab ke baad hi dobara call karo.");
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0(sbN3.toString()).toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", strJ, false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                        return jSONObjectR.put("_own_words", true).put("_words_gate", true);
                    }
                    w73J = AbstractC0900Iq1.j(str7, c0796Hq4, str8);
                    if (w73J instanceof C0484Eq1) {
                        strE4 = w73J.e();
                    } else {
                        if (!(w73J instanceof C0692Gq1)) {
                            if (!(w73J instanceof C0588Fq1)) {
                                throw new C6288nN();
                            }
                            File file11 = AbstractC3806e6.a;
                            C0588Fq1 c0588Fq3 = (C0588Fq1) w73J;
                            i7 = c0588Fq3.a;
                            if (i7 == 1) {
                                str10 = "NO_NAME";
                            } else {
                                if (i7 != 2) {
                                    throw null;
                                }
                                str10 = "UNSURE";
                            }
                            AbstractC0094Ax.y(AbstractC0094Ax.n("VOICENOTE on_behalf=refused why=", str10.toLowerCase(Locale.ROOT), " trigger=\"", AbstractC0900Iq1.a(0, c0588Fq3.c, 20), "\""), AbstractC6079mb1.e(" ctx=\"", AbstractC0900Iq1.a(c0588Fq3.d, w73J.e(), 40), "\""));
                            int i15 = c0588Fq3.a;
                            strG = AbstractC0094Ax.g(c0588Fq3.c, 40);
                            iC = AbstractC0094Ax.C(i15);
                            if (iC == 0) {
                                if (strG.length() == 0) {
                                    strE = "user ki apni boli hai ('main ... aaunga', 'mera')";
                                } else {
                                    strE = AbstractC6079mb1.e("'", strG, "' user ki apni boli me hai");
                                }
                                strE2 = AbstractC6079mb1.e("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE, ", aur app me user ka naam save nahi hai. Note tum unki taraf se bolti ho, to wo unke naam se third person me jaana chahiye ('<naam> 10 minute me aa rahe hain'), warna sunne wala samjhega ki tum khud aa rahi ho. User se bas itna poochho: \"Note aapke naam se jayega - aapka naam kya save karun?\" Phir set_user_name se save karo aur naam ke saath dobara likh ke bhejo.");
                            } else {
                                if (iC != 1) {
                                    throw new C6288nN();
                                }
                                if (strG.length() == 0) {
                                    strE3 = "user ka apna 'I ...' hai";
                                } else {
                                    strE3 = AbstractC6079mb1.e("'", strG, "' user ki apni zubaan me hai (jaise wo khud bol rahe hon)");
                                }
                                if (strG.length() == 0) {
                                    strG = "I";
                                }
                                strE2 = AbstractC6079mb1.f("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE3, ", aur main use theek se third person me nahi badal payi. Ye user se poochhne ki baat nahi: note unki taraf se, unke naam se dobara likho ('<naam> will be there in 10 minutes', ya '<naam> 10 minute me aa rahe hain') aur phir bhejo. Agar '", strG, "' kisi ka naam ya tumhara apna parichay hai, to naam bina dots ke likho ('Jarvis', 'J.A.R.V.I.S.' nahi).");
                            }
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0(strE2).toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR2.put("_reason", "needs_input");
                            }
                            return jSONObjectR2;
                        }
                        AbstractC3806e6.c("VOICENOTE on_behalf=rewritten");
                        strE4 = w73J.e();
                    }
                    z10 = !AbstractC2894ag3.b(strE4, str7);
                    lo2A = EP2.a.a(C4133fJ2.b.get(), System.currentTimeMillis(), str8);
                    if (lo2A != null) {
                        File file12 = AbstractC3806e6.a;
                        AbstractC6079mb1.k("VOICENOTE refused why=already_sent went=", lo2A.c);
                        boolean z19 = lo2A.c;
                        P42 p44 = P42.a;
                        strC = P42.c(lo2A.b);
                        if (lo2A.c) {
                            strF = AbstractC6079mb1.f("Voice note '", str8, "' ko is baat pe pehle hi ja chuka hai (", strC, ") — dobara NAHI bheja, ek hi kaafi hai. User ko bas 'bhej diya' bolo. Naya note tabhi jab user khud dobara bolein.");
                        } else {
                            strF = AbstractC6079mb1.f("Voice note '", str8, "' ke liye Send pehle hi dab chuka hai (", strC, "), par confirm nahi hua tha ki gaya — dobara NAHI bheja, warna do baar ja sakta hai. User ko bolo WhatsApp me dekh lein; nahi gaya ho to wo khud dobara bolein.");
                        }
                        return AbstractC0094Ax.r("success", "message", strF, z19);
                    }
                    if (strE4.length() > 600) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Itna lamba voice note nahi banati (" + strE4.length() + " akshar, had 600). Chhota karke dobara likho, kuch bheja NAHI.").toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3;
                    }
                    if (i5 == 0) {
                        String string5 = AbstractC5868ln2.s0(str8).toString();
                        Locale locale3 = Locale.ROOT;
                        String strJ5 = AbstractC1258Mc0.j("voice\u0001", string5.toLowerCase(locale3), "\u0001", AbstractC5868ln2.s0(strE4).toString().toLowerCase(locale3));
                        CQ1 cq5 = up5.d;
                        String strH7 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                        HP2 hp4 = new HP2(strJ5, str8, up5, strE4, z9, z10, null);
                        gp2.R = null;
                        gp2.S = null;
                        gp2.T = null;
                        gp2.U = null;
                        gp2.b0 = 5;
                        objH = cq5.b(strH7, hp4, gp2);
                        if (objH == xu) {
                            return xu;
                        }
                        return objH;
                    }
                    String strH8 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                    String lowerCase3 = strE4.toLowerCase(Locale.ROOT);
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(strH8);
                    sb5.append("\u0001");
                    sb5.append(lowerCase3);
                    sb5.append("\u0001confirmed=");
                    boolean z110 = z8;
                    sb5.append(z110);
                    String string6 = sb5.toString();
                    CQ1 cq6 = up5.d;
                    IP2 ip4 = new IP2(up5, str8, strE4, z110, z9, null);
                    gp2.R = null;
                    gp2.S = null;
                    gp2.T = null;
                    gp2.U = null;
                    gp2.b0 = 6;
                    objH = cq6.b(string6, ip4, gp2);
                    if (objH == xu) {
                        return xu;
                    }
                    return objH;
                }
            case 3:
                i3 = gp2.Y;
                z5 = gp2.X;
                z3 = gp2.W;
                j2 = gp2.V;
                c0796Hq2 = (C0796Hq1) gp2.U;
                str4 = gp2.T;
                str5 = (String) gp2.S;
                up3 = gp2.R;
                Gg3.i(objH);
                up4 = up3;
                z6 = z3;
                c0796Hq3 = c0796Hq2;
                str6 = str5;
                str7 = str4;
                if (i3 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                JP2 jp5 = new JP2(str6, up4, c0796Hq3, z7, z6, str7, null);
                C7091qM2 c7091qM5 = C7091qM2.i0;
                gp2.R = up4;
                gp2.S = str6;
                gp2.T = str7;
                gp2.U = c0796Hq3;
                gp2.W = z6;
                gp2.X = z5;
                gp2.Y = i3;
                gp2.b0 = 4;
                i4 = i3;
                xu = xu2;
                objO = Ki3.e0.O("whatsapp_send_voice_note", j2, jp5, c7091qM5, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, gp2);
                if (objO == xu) {
                    return xu;
                }
                z8 = z6;
                z9 = z5;
                c0796Hq4 = c0796Hq3;
                str8 = str6;
                up5 = up4;
                objH = objO;
                i5 = i4;
                go2 = (GO2) objH;
                strD = UH0.d(UH0.a, 0L, 3);
                jCurrentTimeMillis = System.currentTimeMillis();
                up5.getClass();
                c0379Dq0 = AbstractC9514zP2.a;
                j3 = C4133fJ2.b.get();
                synchronized (c0379Dq0) {
                    if (!AbstractC8011tn2.o(str8)) {
                        c0379Dq0.b.h(new C7866tF2(str8, Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis)));
                        while (true) {
                            c8791wi = c0379Dq0.b;
                            if (c8791wi.Q > c0379Dq0.a) {
                                c8791wi.o();
                            }
                        }
                    }
                    if (go2 instanceof CO2) {
                        File file13 = AbstractC3806e6.a;
                        AbstractC3806e6.c("VOICENOTE ask why=follow_up via=".concat(AbstractC7055qD2.l(((CO2) go2).a).toLowerCase(Locale.ROOT)));
                    } else if (go2 instanceof EO2) {
                        File file14 = AbstractC3806e6.a;
                        eo2 = (EO2) go2;
                        i6 = eo2.a;
                        if (i6 != 0) {
                            strConcat = "";
                        } else {
                            strConcat = "";
                        }
                        if (eo2.b.length() == 0) {
                            strH = "";
                        } else {
                            strH = AbstractC1329Mu.h(" gate=", eo2.b);
                        }
                        AbstractC0094Ax.v("VOICENOTE refused why=not_asked", strConcat, strH);
                        str9 = eo2.b;
                        if (AbstractC2894ag3.b(str9, "cancelled")) {
                            if (strD == null) {
                                strD = "";
                            }
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Voice note NAHI banaya, kuch bheja nahi: user ne mana kar diya (suna: \"" + AbstractC5868ln2.p0(60, strD) + "\"). '" + AbstractC5868ln2.p0(40, str8) + "' ko kuch mat bhejo aur dobara mat poochho; bas haan me haan milao, jaise \"theek hai, nahi bhejti\".").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        } else if (AbstractC2894ag3.b(str9, "already_sent")) {
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Dusra voice note NAHI banaya, kuch bheja nahi: '" + AbstractC5868ln2.p0(40, str8) + "' ko is baat ka voice note abhi-abhi ja chuka hai (send dab chuka hai). User ko bas itna batao. Ek aur note tabhi bhejo jab wo saaf bolein 'ek aur voice note bhejo' - aur bhejne se pehle WhatsApp me dekhne ko kaho, warna do baar jayega.").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        } else {
                            if (strD == null) {
                                strD = "";
                            }
                            String strP9 = AbstractC5868ln2.p0(40, str8);
                            String strP10 = AbstractC5868ln2.p0(60, strD);
                            String strP11 = AbstractC5868ln2.p0(40, str8);
                            StringBuilder sbN4 = AbstractC0094Ax.n("Voice note abhi NAHI banaya, kuch bheja nahi - ye koi kharabi nahi hai: user ke abhi ke shabdon me '", strP9, "' ke liye voice note ki baat nahi mili (suna: \"", strP10, "\"). 'Nahi gaya' ya koi kharabi mat batana; user se ek chhoti line me poochho: \"");
                            sbN4.append(strP11);
                            sbN4.append(" ko voice note bhejun? Kya bolna hai?\" - unke jawab ke baad hi dobara call karo.");
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0(sbN4.toString()).toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", strJ, false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                        return jSONObjectR.put("_own_words", true).put("_words_gate", true);
                    }
                    w73J = AbstractC0900Iq1.j(str7, c0796Hq4, str8);
                    if (w73J instanceof C0484Eq1) {
                        strE4 = w73J.e();
                    } else {
                        if (!(w73J instanceof C0692Gq1)) {
                            if (!(w73J instanceof C0588Fq1)) {
                                throw new C6288nN();
                            }
                            File file15 = AbstractC3806e6.a;
                            C0588Fq1 c0588Fq4 = (C0588Fq1) w73J;
                            i7 = c0588Fq4.a;
                            if (i7 == 1) {
                                str10 = "NO_NAME";
                            } else {
                                if (i7 != 2) {
                                    throw null;
                                }
                                str10 = "UNSURE";
                            }
                            AbstractC0094Ax.y(AbstractC0094Ax.n("VOICENOTE on_behalf=refused why=", str10.toLowerCase(Locale.ROOT), " trigger=\"", AbstractC0900Iq1.a(0, c0588Fq4.c, 20), "\""), AbstractC6079mb1.e(" ctx=\"", AbstractC0900Iq1.a(c0588Fq4.d, w73J.e(), 40), "\""));
                            int i16 = c0588Fq4.a;
                            strG = AbstractC0094Ax.g(c0588Fq4.c, 40);
                            iC = AbstractC0094Ax.C(i16);
                            if (iC == 0) {
                                if (strG.length() == 0) {
                                    strE = "user ki apni boli hai ('main ... aaunga', 'mera')";
                                } else {
                                    strE = AbstractC6079mb1.e("'", strG, "' user ki apni boli me hai");
                                }
                                strE2 = AbstractC6079mb1.e("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE, ", aur app me user ka naam save nahi hai. Note tum unki taraf se bolti ho, to wo unke naam se third person me jaana chahiye ('<naam> 10 minute me aa rahe hain'), warna sunne wala samjhega ki tum khud aa rahi ho. User se bas itna poochho: \"Note aapke naam se jayega - aapka naam kya save karun?\" Phir set_user_name se save karo aur naam ke saath dobara likh ke bhejo.");
                            } else {
                                if (iC != 1) {
                                    throw new C6288nN();
                                }
                                if (strG.length() == 0) {
                                    strE3 = "user ka apna 'I ...' hai";
                                } else {
                                    strE3 = AbstractC6079mb1.e("'", strG, "' user ki apni zubaan me hai (jaise wo khud bol rahe hon)");
                                }
                                if (strG.length() == 0) {
                                    strG = "I";
                                }
                                strE2 = AbstractC6079mb1.f("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE3, ", aur main use theek se third person me nahi badal payi. Ye user se poochhne ki baat nahi: note unki taraf se, unke naam se dobara likho ('<naam> will be there in 10 minutes', ya '<naam> 10 minute me aa rahe hain') aur phir bhejo. Agar '", strG, "' kisi ka naam ya tumhara apna parichay hai, to naam bina dots ke likho ('Jarvis', 'J.A.R.V.I.S.' nahi).");
                            }
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0(strE2).toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR2.put("_reason", "needs_input");
                            }
                            return jSONObjectR2;
                        }
                        AbstractC3806e6.c("VOICENOTE on_behalf=rewritten");
                        strE4 = w73J.e();
                    }
                    z10 = !AbstractC2894ag3.b(strE4, str7);
                    lo2A = EP2.a.a(C4133fJ2.b.get(), System.currentTimeMillis(), str8);
                    if (lo2A != null) {
                        File file16 = AbstractC3806e6.a;
                        AbstractC6079mb1.k("VOICENOTE refused why=already_sent went=", lo2A.c);
                        boolean z111 = lo2A.c;
                        P42 p45 = P42.a;
                        strC = P42.c(lo2A.b);
                        if (lo2A.c) {
                            strF = AbstractC6079mb1.f("Voice note '", str8, "' ko is baat pe pehle hi ja chuka hai (", strC, ") — dobara NAHI bheja, ek hi kaafi hai. User ko bas 'bhej diya' bolo. Naya note tabhi jab user khud dobara bolein.");
                        } else {
                            strF = AbstractC6079mb1.f("Voice note '", str8, "' ke liye Send pehle hi dab chuka hai (", strC, "), par confirm nahi hua tha ki gaya — dobara NAHI bheja, warna do baar ja sakta hai. User ko bolo WhatsApp me dekh lein; nahi gaya ho to wo khud dobara bolein.");
                        }
                        return AbstractC0094Ax.r("success", "message", strF, z111);
                    }
                    if (strE4.length() > 600) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Itna lamba voice note nahi banati (" + strE4.length() + " akshar, had 600). Chhota karke dobara likho, kuch bheja NAHI.").toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3;
                    }
                    if (i5 == 0) {
                        String string7 = AbstractC5868ln2.s0(str8).toString();
                        Locale locale4 = Locale.ROOT;
                        String strJ6 = AbstractC1258Mc0.j("voice\u0001", string7.toLowerCase(locale4), "\u0001", AbstractC5868ln2.s0(strE4).toString().toLowerCase(locale4));
                        CQ1 cq7 = up5.d;
                        String strH9 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                        HP2 hp5 = new HP2(strJ6, str8, up5, strE4, z9, z10, null);
                        gp2.R = null;
                        gp2.S = null;
                        gp2.T = null;
                        gp2.U = null;
                        gp2.b0 = 5;
                        objH = cq7.b(strH9, hp5, gp2);
                        if (objH == xu) {
                            return xu;
                        }
                        return objH;
                    }
                    String strH10 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                    String lowerCase4 = strE4.toLowerCase(Locale.ROOT);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(strH10);
                    sb6.append("\u0001");
                    sb6.append(lowerCase4);
                    sb6.append("\u0001confirmed=");
                    boolean z112 = z8;
                    sb6.append(z112);
                    String string8 = sb6.toString();
                    CQ1 cq8 = up5.d;
                    IP2 ip5 = new IP2(up5, str8, strE4, z112, z9, null);
                    gp2.R = null;
                    gp2.S = null;
                    gp2.T = null;
                    gp2.U = null;
                    gp2.b0 = 6;
                    objH = cq8.b(string8, ip5, gp2);
                    if (objH == xu) {
                        return xu;
                    }
                    return objH;
                }
            case 4:
                int i17 = gp2.Y;
                boolean z20 = gp2.X;
                boolean z21 = gp2.W;
                c0796Hq4 = (C0796Hq1) gp2.U;
                String str13 = gp2.T;
                String str14 = (String) gp2.S;
                up5 = gp2.R;
                Gg3.i(objH);
                i5 = i17;
                z9 = z20;
                z8 = z21;
                str7 = str13;
                str8 = str14;
                xu = xu2;
                go2 = (GO2) objH;
                strD = UH0.d(UH0.a, 0L, 3);
                jCurrentTimeMillis = System.currentTimeMillis();
                up5.getClass();
                c0379Dq0 = AbstractC9514zP2.a;
                j3 = C4133fJ2.b.get();
                synchronized (c0379Dq0) {
                    if (!AbstractC8011tn2.o(str8)) {
                        c0379Dq0.b.h(new C7866tF2(str8, Long.valueOf(j3), Long.valueOf(jCurrentTimeMillis)));
                        while (true) {
                            c8791wi = c0379Dq0.b;
                            if (c8791wi.Q > c0379Dq0.a) {
                                c8791wi.o();
                            }
                        }
                    }
                    if (go2 instanceof CO2) {
                        File file17 = AbstractC3806e6.a;
                        AbstractC3806e6.c("VOICENOTE ask why=follow_up via=".concat(AbstractC7055qD2.l(((CO2) go2).a).toLowerCase(Locale.ROOT)));
                    } else if (go2 instanceof EO2) {
                        File file18 = AbstractC3806e6.a;
                        eo2 = (EO2) go2;
                        i6 = eo2.a;
                        if (i6 != 0) {
                            strConcat = "";
                        } else {
                            strConcat = "";
                        }
                        if (eo2.b.length() == 0) {
                            strH = "";
                        } else {
                            strH = AbstractC1329Mu.h(" gate=", eo2.b);
                        }
                        AbstractC0094Ax.v("VOICENOTE refused why=not_asked", strConcat, strH);
                        str9 = eo2.b;
                        if (AbstractC2894ag3.b(str9, "cancelled")) {
                            if (strD == null) {
                                strD = "";
                            }
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Voice note NAHI banaya, kuch bheja nahi: user ne mana kar diya (suna: \"" + AbstractC5868ln2.p0(60, strD) + "\"). '" + AbstractC5868ln2.p0(40, str8) + "' ko kuch mat bhejo aur dobara mat poochho; bas haan me haan milao, jaise \"theek hai, nahi bhejti\".").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        } else if (AbstractC2894ag3.b(str9, "already_sent")) {
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0("Dusra voice note NAHI banaya, kuch bheja nahi: '" + AbstractC5868ln2.p0(40, str8) + "' ko is baat ka voice note abhi-abhi ja chuka hai (send dab chuka hai). User ko bas itna batao. Ek aur note tabhi bhejo jab wo saaf bolein 'ek aur voice note bhejo' - aur bhejne se pehle WhatsApp me dekhne ko kaho, warna do baar jayega.").toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        } else {
                            if (strD == null) {
                                strD = "";
                            }
                            String strP12 = AbstractC5868ln2.p0(40, str8);
                            String strP13 = AbstractC5868ln2.p0(60, strD);
                            String strP14 = AbstractC5868ln2.p0(40, str8);
                            StringBuilder sbN5 = AbstractC0094Ax.n("Voice note abhi NAHI banaya, kuch bheja nahi - ye koi kharabi nahi hai: user ke abhi ke shabdon me '", strP12, "' ke liye voice note ki baat nahi mili (suna: \"", strP13, "\"). 'Nahi gaya' ya koi kharabi mat batana; user se ek chhoti line me poochho: \"");
                            sbN5.append(strP14);
                            sbN5.append(" ko voice note bhejun? Kya bolna hai?\" - unke jawab ke baad hi dobara call karo.");
                            strJ = AbstractC3708dj.j(AbstractC5868ln2.u0(sbN5.toString()).toString(), " Koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - inme se kuch nahi hua), aur us chat me apne aap text message bhi mat bhejna.");
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", strJ, false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                        return jSONObjectR.put("_own_words", true).put("_words_gate", true);
                    }
                    w73J = AbstractC0900Iq1.j(str7, c0796Hq4, str8);
                    if (w73J instanceof C0484Eq1) {
                        strE4 = w73J.e();
                    } else {
                        if (!(w73J instanceof C0692Gq1)) {
                            if (!(w73J instanceof C0588Fq1)) {
                                throw new C6288nN();
                            }
                            File file19 = AbstractC3806e6.a;
                            C0588Fq1 c0588Fq5 = (C0588Fq1) w73J;
                            i7 = c0588Fq5.a;
                            if (i7 == 1) {
                                str10 = "NO_NAME";
                            } else {
                                if (i7 != 2) {
                                    throw null;
                                }
                                str10 = "UNSURE";
                            }
                            AbstractC0094Ax.y(AbstractC0094Ax.n("VOICENOTE on_behalf=refused why=", str10.toLowerCase(Locale.ROOT), " trigger=\"", AbstractC0900Iq1.a(0, c0588Fq5.c, 20), "\""), AbstractC6079mb1.e(" ctx=\"", AbstractC0900Iq1.a(c0588Fq5.d, w73J.e(), 40), "\""));
                            int i18 = c0588Fq5.a;
                            strG = AbstractC0094Ax.g(c0588Fq5.c, 40);
                            iC = AbstractC0094Ax.C(i18);
                            if (iC == 0) {
                                if (strG.length() == 0) {
                                    strE = "user ki apni boli hai ('main ... aaunga', 'mera')";
                                } else {
                                    strE = AbstractC6079mb1.e("'", strG, "' user ki apni boli me hai");
                                }
                                strE2 = AbstractC6079mb1.e("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE, ", aur app me user ka naam save nahi hai. Note tum unki taraf se bolti ho, to wo unke naam se third person me jaana chahiye ('<naam> 10 minute me aa rahe hain'), warna sunne wala samjhega ki tum khud aa rahi ho. User se bas itna poochho: \"Note aapke naam se jayega - aapka naam kya save karun?\" Phir set_user_name se save karo aur naam ke saath dobara likh ke bhejo.");
                            } else {
                                if (iC != 1) {
                                    throw new C6288nN();
                                }
                                if (strG.length() == 0) {
                                    strE3 = "user ka apna 'I ...' hai";
                                } else {
                                    strE3 = AbstractC6079mb1.e("'", strG, "' user ki apni zubaan me hai (jaise wo khud bol rahe hon)");
                                }
                                if (strG.length() == 0) {
                                    strG = "I";
                                }
                                strE2 = AbstractC6079mb1.f("Voice note NAHI banaya, kuch bheja nahi - note ke text me ", strE3, ", aur main use theek se third person me nahi badal payi. Ye user se poochhne ki baat nahi: note unki taraf se, unke naam se dobara likho ('<naam> will be there in 10 minutes', ya '<naam> 10 minute me aa rahe hain') aur phir bhejo. Agar '", strG, "' kisi ka naam ya tumhara apna parichay hai, to naam bina dots ke likho ('Jarvis', 'J.A.R.V.I.S.' nahi).");
                            }
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0(strE2).toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR2.put("_reason", "needs_input");
                            }
                            return jSONObjectR2;
                        }
                        AbstractC3806e6.c("VOICENOTE on_behalf=rewritten");
                        strE4 = w73J.e();
                    }
                    z10 = !AbstractC2894ag3.b(strE4, str7);
                    lo2A = EP2.a.a(C4133fJ2.b.get(), System.currentTimeMillis(), str8);
                    if (lo2A != null) {
                        File file110 = AbstractC3806e6.a;
                        AbstractC6079mb1.k("VOICENOTE refused why=already_sent went=", lo2A.c);
                        boolean z113 = lo2A.c;
                        P42 p46 = P42.a;
                        strC = P42.c(lo2A.b);
                        if (lo2A.c) {
                            strF = AbstractC6079mb1.f("Voice note '", str8, "' ko is baat pe pehle hi ja chuka hai (", strC, ") — dobara NAHI bheja, ek hi kaafi hai. User ko bas 'bhej diya' bolo. Naya note tabhi jab user khud dobara bolein.");
                        } else {
                            strF = AbstractC6079mb1.f("Voice note '", str8, "' ke liye Send pehle hi dab chuka hai (", strC, "), par confirm nahi hua tha ki gaya — dobara NAHI bheja, warna do baar ja sakta hai. User ko bolo WhatsApp me dekh lein; nahi gaya ho to wo khud dobara bolein.");
                        }
                        return AbstractC0094Ax.r("success", "message", strF, z113);
                    }
                    if (strE4.length() > 600) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Itna lamba voice note nahi banati (" + strE4.length() + " akshar, had 600). Chhota karke dobara likho, kuch bheja NAHI.").toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3;
                    }
                    if (i5 == 0) {
                        String string9 = AbstractC5868ln2.s0(str8).toString();
                        Locale locale5 = Locale.ROOT;
                        String strJ7 = AbstractC1258Mc0.j("voice\u0001", string9.toLowerCase(locale5), "\u0001", AbstractC5868ln2.s0(strE4).toString().toLowerCase(locale5));
                        CQ1 cq9 = up5.d;
                        String strH11 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                        HP2 hp6 = new HP2(strJ7, str8, up5, strE4, z9, z10, null);
                        gp2.R = null;
                        gp2.S = null;
                        gp2.T = null;
                        gp2.U = null;
                        gp2.b0 = 5;
                        objH = cq9.b(strH11, hp6, gp2);
                        if (objH == xu) {
                            return xu;
                        }
                        return objH;
                    }
                    String strH12 = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str8).toString());
                    String lowerCase5 = strE4.toLowerCase(Locale.ROOT);
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(strH12);
                    sb7.append("\u0001");
                    sb7.append(lowerCase5);
                    sb7.append("\u0001confirmed=");
                    boolean z114 = z8;
                    sb7.append(z114);
                    String string10 = sb7.toString();
                    CQ1 cq10 = up5.d;
                    IP2 ip6 = new IP2(up5, str8, strE4, z114, z9, null);
                    gp2.R = null;
                    gp2.S = null;
                    gp2.T = null;
                    gp2.U = null;
                    gp2.b0 = 6;
                    objH = cq10.b(string10, ip6, gp2);
                    if (objH == xu) {
                        return xu;
                    }
                    return objH;
                }
            case 5:
                Gg3.i(objH);
                return objH;
            case 6:
                Gg3.i(objH);
                return objH;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return Collections.singletonList(C7854tC2.a("whatsapp_send_voice_note"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object f(String str, String str2, boolean z, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        PP2 pp2;
        String strH;
        Object objH;
        UP2 up2;
        String str3;
        if (interfaceC4174fU instanceof PP2) {
            pp2 = (PP2) interfaceC4174fU;
            int i = pp2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                pp2.Y = i - Integer.MIN_VALUE;
            } else {
                pp2 = new PP2(this, interfaceC4174fU);
            }
        } else {
            pp2 = new PP2(this, interfaceC4174fU);
        }
        Object obj = pp2.W;
        XU xu = XU.O;
        int i2 = pp2.Y;
        if (i2 == 0) {
            Gg3.i(obj);
            strH = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str).toString());
            pp2.R = this;
            pp2.S = str;
            pp2.T = str2;
            pp2.U = strH;
            pp2.V = z;
            pp2.Y = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new OP2(this, str2, null), pp2);
            if (objH == xu) {
                return xu;
            }
            up2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = pp2.V;
            String str4 = pp2.U;
            str2 = pp2.T;
            String str5 = pp2.S;
            UP2 up3 = pp2.R;
            Gg3.i(obj);
            strH = str4;
            str = str5;
            up2 = up3;
            objH = obj;
        }
        DP2 dp2 = (DP2) objH;
        if (!(dp2 instanceof BP2)) {
            if (!(dp2 instanceof CP2)) {
                throw new C6288nN();
            }
            CP2 cp2 = (CP2) dp2;
            MO2 mo2 = cp2.a;
            up2.getClass();
            return h(mo2, str, cp2.b);
        }
        FP2 fp2 = ((BP2) dp2).a;
        AP2.c(strH, str2, fp2);
        K42 k42 = K42.a;
        StringBuilder sbI = AbstractC6079mb1.i(AbstractC5868ln2.s0(str2).toString(), "\n[voice:");
        String str6 = fp2.c;
        K42.o(k42, strH, NK.h(sbI, str6, "]"), true, 4);
        long j = (fp2.b + ((long) 500)) / ((long) 1000);
        File file = AbstractC3806e6.a;
        int i3 = fp2.d;
        if (i3 == 1) {
            str3 = "SAME";
        } else if (i3 == 2) {
            str3 = "SAME_NAME";
        } else {
            if (i3 != 3) {
                throw null;
            }
            str3 = "OTHER";
        }
        StringBuilder sbN = AbstractC0094Ax.n("VOICENOTE staged voice=", str6, " match=", str3.toLowerCase(Locale.ROOT), " s=");
        sbN.append(j);
        AbstractC3806e6.c(sbN.toString());
        String str7 = z ? " (confirmed=true pehle hi aa gaya tha par user ne ye preview suna hi nahi tha — isliye roka.)" : "";
        StringBuilder sbM = AbstractC0094Ax.m("CONFIRM_REQUIRED — '", str, "' ek GROUP hai, isliye voice note abhi bheja NAHI hai. Group me ye ", j);
        sbM.append(" second ka voice note jayega, ");
        AbstractC0707Gu0.p(sbM, fp2.e, ":\n\n\"", str2, "\"\n\nYe shabd user ko sunao, kaunsi awaaz hai wo bhi batao, aur poochho \"bhej dun?\". Unke saaf 'haan' ke baad wahi tool same name aur same text ke saath confirmed=true se dobara call karo.");
        sbM.append(str7);
        return AbstractC0094Ax.r("success", "message", sbM.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x023e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0251  */
    /* JADX WARN: Code duplicated, block: B:119:0x0258  */
    /* JADX WARN: Code duplicated, block: B:122:0x0262  */
    /* JADX WARN: Code duplicated, block: B:125:0x0270 A[LOOP:11: B:110:0x0238->B:125:0x0270, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:250:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x024d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[LOOP:12: B:120:0x025c->B:255:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:224:0x0405 -> B:13:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(defpackage.ET2 r24, long r25, defpackage.InterfaceC4174fU r27) {
        /*
            Method dump skipped, instruction units count: 1040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.UP2.g(ET2, long, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:102:0x0300  */
    /* JADX WARN: Code duplicated, block: B:104:0x0305  */
    /* JADX WARN: Code duplicated, block: B:105:0x0308  */
    /* JADX WARN: Code duplicated, block: B:107:0x030b  */
    /* JADX WARN: Code duplicated, block: B:108:0x030e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0314  */
    /* JADX WARN: Code duplicated, block: B:124:0x0333  */
    /* JADX WARN: Code duplicated, block: B:126:0x0339  */
    /* JADX WARN: Code duplicated, block: B:129:0x033f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0362  */
    /* JADX WARN: Code duplicated, block: B:133:0x0366  */
    /* JADX WARN: Code duplicated, block: B:135:0x0369  */
    /* JADX WARN: Code duplicated, block: B:137:0x036d  */
    /* JADX WARN: Code duplicated, block: B:140:0x03a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:141:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:144:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:146:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:148:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:149:0x0400  */
    /* JADX WARN: Code duplicated, block: B:152:0x0409 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:153:0x040a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0428  */
    /* JADX WARN: Code duplicated, block: B:160:0x0431  */
    /* JADX WARN: Code duplicated, block: B:163:0x0438 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x043e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0441 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x0445  */
    /* JADX WARN: Code duplicated, block: B:172:0x0448 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x044c  */
    /* JADX WARN: Code duplicated, block: B:176:0x044f  */
    /* JADX WARN: Code duplicated, block: B:184:0x048e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0498  */
    /* JADX WARN: Code duplicated, block: B:187:0x04a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:189:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:192:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:197:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:200:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:202:0x0507  */
    /* JADX WARN: Code duplicated, block: B:204:0x0513  */
    /* JADX WARN: Code duplicated, block: B:207:0x0522 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x056a A[Catch: all -> 0x056e, TRY_LEAVE, TryCatch #3 {all -> 0x056e, blocks: (B:215:0x0562, B:217:0x056a), top: B:243:0x0562 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0573  */
    /* JADX WARN: Code duplicated, block: B:224:0x057d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x057f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0588  */
    /* JADX WARN: Code duplicated, block: B:231:0x0595  */
    /* JADX WARN: Code duplicated, block: B:241:0x0466 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0277  */
    /* JADX WARN: Code duplicated, block: B:80:0x029c  */
    /* JADX WARN: Code duplicated, block: B:82:0x029f  */
    /* JADX WARN: Code duplicated, block: B:84:0x02c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code duplicated, block: B:90:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:92:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:95:0x02f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x02f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x02f8  */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:117)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52, types: [int] */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    public final Object j(String str, String str2, FP2 fp2, boolean z, boolean z2, boolean z3, InterfaceC4174fU interfaceC4174fU) {
        RP2 rp2;
        String strH;
        String strK;
        Object nu1;
        Object nu2;
        XU xu;
        RP2 rp3;
        boolean z4;
        String str3;
        ET2 et2;
        UP2 up2;
        TS2 ts2;
        boolean z5;
        ?? r0;
        RP2 rp4;
        boolean z6;
        String str4;
        TS2 ts3;
        String str5;
        UP2 up3;
        ?? r2;
        JO2 jo2;
        Object objG;
        String str6;
        String str7;
        String str8;
        ?? r3;
        int i;
        String lowerCase;
        ?? r4;
        boolean z7;
        boolean z8;
        int i2;
        int i3;
        MO2 mo2;
        String lowerCase2;
        boolean z9;
        SS2 ss2;
        String str9;
        boolean z10;
        long j;
        int i4;
        Boolean boolJ;
        MO2 mo3;
        XU xu2;
        XU xu3;
        String str10;
        boolean z11;
        String str11;
        MO2 mo4;
        String str12;
        String str13;
        int i5;
        String str14;
        boolean zBooleanValue;
        Ki3 ki3;
        String str15;
        N42 n42;
        int iW0;
        boolean z12;
        XU xu4;
        RP2 rp5;
        XU xu5;
        MO2 mo5;
        String str16;
        boolean z13;
        String str17;
        Ki3 ki4;
        boolean z14;
        String str18;
        int i6;
        boolean zBooleanValue2;
        boolean z15;
        MO2 mo6;
        boolean z16;
        boolean z17;
        boolean z18;
        String strI;
        String strA;
        String str19;
        TS2 ts4;
        String str20;
        TS2 ts5;
        ZS1 zs1;
        long j2;
        long jCurrentTimeMillis;
        boolean z19;
        boolean z20;
        String str21;
        JSONObject jSONObjectR;
        MayaAccessibilityService mayaAccessibilityService;
        String str22 = str;
        String str23 = str2;
        FP2 fp3 = fp2;
        boolean z21 = z3;
        if (interfaceC4174fU instanceof RP2) {
            rp2 = (RP2) interfaceC4174fU;
            int i7 = rp2.k0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                rp2.k0 = i7 - Integer.MIN_VALUE;
            } else {
                rp2 = new RP2(this, interfaceC4174fU);
            }
        } else {
            rp2 = new RP2(this, interfaceC4174fU);
        }
        RP2 rp6 = rp2;
        Object objF = rp6.i0;
        XU xu6 = XU.O;
        switch (rp6.k0) {
            case 0:
                Gg3.i(objF);
                strH = AbstractC1329Mu.h("voicenote:", AbstractC5868ln2.s0(str).toString());
                strK = AbstractC7055qD2.k(AbstractC5868ln2.s0(str2).toString(), "\n[voice:", fp3.c, "]");
                if (!fp3.a.exists()) {
                    AP2.d(strH, str23);
                    if (!z21) {
                        return AbstractC0094Ax.r("success", "message", Cf3.a(MO2.NOT_SENT, str22, 0L, "Note ki file mit gayi — dobara bolo."), false);
                    }
                    rp6.k0 = 1;
                    objF = f(str22, str23, false, rp6);
                    if (objF == xu6) {
                        return xu6;
                    }
                    return (JSONObject) objF;
                }
                if (!AbstractC4510gi3.j(this.a)) {
                    if (z21) {
                        K42.o(K42.a, strH, strK, true, 4);
                    } else {
                        AP2.c(strH, str23, fp3);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC5868ln2.u0("Phone lock hai - voice note bhejne ke liye WhatsApp kholna padta hai. Kuch bheja NAHI; unlock karke ".concat(z21 ? "'haan bhejo' bolo." : "dobara bolo.")).toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein."), false);
                }
                try {
                    Context context = this.a;
                    nu1 = FileProvider.d(context, context.getPackageName() + ".fileprovider", fp3.a);
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                Uri uri = (Uri) nu1;
                if (uri == null) {
                    return AbstractC0094Ax.r("success", "message", Cf3.a(MO2.NOT_SENT, str22, 0L, "File share nahi ho payi."), false);
                }
                ET2 et3 = z ? this.c : this.b;
                try {
                    C3775e c3775e = C3775e.a;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
                    MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.V;
                    nu2 = mayaAccessibilityService3 != null ? mayaAccessibilityService3.k() : null;
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                String str24 = (String) nu2;
                rp6.R = this;
                rp6.S = str22;
                rp6.T = str23;
                rp6.U = fp3;
                rp6.V = strH;
                rp6.W = strK;
                rp6.X = et3;
                rp6.Y = str24;
                rp6.d0 = z21;
                rp6.k0 = 2;
                xu = xu6;
                rp3 = rp6;
                z4 = false;
                Object objO = et3.O(str, uri, "audio/ogg", "", z2, rp3);
                if (objO == xu) {
                    return xu;
                }
                str3 = str24;
                objF = objO;
                et2 = et3;
                up2 = this;
                ts2 = (TS2) objF;
                z5 = ts2 instanceof SS2;
                if (ts2 instanceof RS2) {
                    lowerCase = ((RS2) ts2).a.toLowerCase(Locale.ROOT);
                    if (!AbstractC5868ln2.x(lowerCase, "pakka nahi", z4) || AbstractC5868ln2.x(lowerCase, "pakka nahi keh", z4) || AbstractC5868ln2.x(lowerCase, "gaya ya nahi", z4)) {
                        r0 = 1;
                    } else {
                        r0 = z4;
                    }
                } else {
                    r0 = z4;
                }
                if (z5) {
                    long j3 = fp3.b;
                    rp4 = rp3;
                    rp4.R = up2;
                    rp4.S = str22;
                    rp4.T = str23;
                    rp4.U = fp3;
                    rp4.V = strH;
                    rp4.W = strK;
                    rp4.X = str3;
                    rp4.Y = ts2;
                    rp4.d0 = z21;
                    rp4.f0 = z5 ? 1 : 0;
                    rp4.g0 = r0;
                    rp4.k0 = 3;
                    objG = up2.g(et2, j3, rp4);
                    if (objG == xu) {
                        return xu;
                    }
                    z6 = z21;
                    str4 = str23;
                    str6 = strH;
                    str7 = str22;
                    str8 = strK;
                    up3 = up2;
                    r3 = r0;
                    objF = objG;
                    i = z5 ? 1 : 0;
                    jo2 = (JO2) objF;
                    String str25 = str6;
                    ts3 = ts2;
                    str5 = str8;
                    str22 = str7;
                    strH = str25;
                    r2 = r3;
                    r4 = i;
                } else {
                    rp4 = rp3;
                    z6 = z21;
                    str4 = str23;
                    ts3 = ts2;
                    str5 = strK;
                    up3 = up2;
                    r2 = r0;
                    jo2 = null;
                    r4 = z5;
                }
                if (r4 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (r2 != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z7 && z8) {
                    mo2 = MO2.SENT_UNSURE;
                } else if (!z7) {
                    mo2 = MO2.NOT_SENT;
                } else {
                    if (jo2 != null) {
                        i2 = jo2.a;
                        if (i2 == 1) {
                            mo2 = MO2.SENT_VOICE_NOTE;
                        } else {
                            i3 = 2;
                            if (i2 == 2) {
                                mo2 = MO2.SENT_AS_AUDIO_FILE;
                            } else {
                                mo2 = MO2.SENT_UNVERIFIED;
                            }
                        }
                        File file = AbstractC3806e6.a;
                        if (jo2 != null || (i5 = jo2.a) == 0) {
                            lowerCase2 = "none";
                        } else {
                            if (i5 == 1) {
                                str14 = "VOICE_NOTE";
                            } else if (i5 == i3) {
                                str14 = "AUDIO_FILE";
                            } else {
                                if (i5 != 3) {
                                    throw null;
                                }
                                str14 = "UNKNOWN";
                            }
                            lowerCase2 = str14.toLowerCase(Locale.ROOT);
                        }
                        if (jo2 == null && jo2.c) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        String str26 = mo2.O;
                        ?? r29 = r4;
                        StringBuilder sb = new StringBuilder("WA voice bubble kind=");
                        sb.append(lowerCase2);
                        sb.append(" dur_ok=");
                        sb.append(z9);
                        sb.append(" outcome=");
                        AbstractC0094Ax.y(sb, str26);
                        if (ts3 instanceof SS2) {
                            ss2 = (SS2) ts3;
                        } else {
                            ss2 = null;
                        }
                        if (ss2 != null || (str9 = ss2.b) == null) {
                            str9 = str22;
                        }
                        z10 = z6;
                        j = (fp3.b + ((long) 500)) / ((long) 1000);
                        P42 p42 = P42.a;
                        rp4.R = up3;
                        rp4.S = str22;
                        rp4.T = str4;
                        rp4.U = fp3;
                        rp4.V = strH;
                        rp4.W = str5;
                        rp4.X = str3;
                        rp4.Y = ts3;
                        rp4.Z = mo2;
                        rp4.a0 = str9;
                        rp4.d0 = z10;
                        i4 = r29 == true ? 1 : 0;
                        rp4.f0 = i4 == true ? 1 : 0;
                        rp4.h0 = j;
                        rp4.k0 = 4;
                        boolJ = P42.j(rp4);
                        mo3 = mo2;
                        xu2 = xu;
                        if (boolJ == xu2) {
                            return xu2;
                        }
                        xu3 = xu2;
                        str10 = str5;
                        z11 = z10;
                        str11 = str3;
                        mo4 = mo3;
                        String str27 = strH;
                        str12 = str9;
                        objF = boolJ;
                        str13 = str27;
                        zBooleanValue = ((Boolean) objF).booleanValue();
                        ki3 = Ki3.g0;
                        P42 p43 = P42.a;
                        rp4.R = up3;
                        rp4.S = str22;
                        rp4.T = str4;
                        rp4.U = fp3;
                        rp4.V = str13;
                        rp4.W = str10;
                        rp4.X = str11;
                        rp4.Y = ts3;
                        rp4.Z = mo4;
                        rp4.a0 = str12;
                        rp4.b0 = ki3;
                        rp4.c0 = mo4;
                        rp4.d0 = z11;
                        rp4.f0 = i4;
                        rp4.h0 = j;
                        rp4.e0 = zBooleanValue;
                        rp4.k0 = 5;
                        str15 = str10;
                        n42 = (N42) rp4.P.N(N42.f0);
                        if (n42 != null) {
                            iW0 = n42.w0();
                        } else {
                            iW0 = 0;
                        }
                        if (iW0 == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objF = Boolean.valueOf(z12);
                        xu4 = xu3;
                        if (objF == xu4) {
                            return xu4;
                        }
                        rp5 = rp4;
                        xu5 = xu4;
                        mo5 = mo4;
                        str16 = str12;
                        z13 = z11;
                        str17 = str15;
                        ki4 = ki3;
                        int i8 = i4;
                        z14 = zBooleanValue;
                        str18 = str11;
                        i6 = i8 == true ? 1 : 0;
                        zBooleanValue2 = ((Boolean) objF).booleanValue();
                        ki4.getClass();
                        if (!zBooleanValue2 || mo5.Q) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        mo6 = MO2.NOT_SENT;
                        if (mo5 == mo6 || z15 || z14) {
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        if (z16 || z13) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        if (z16 || !z13) {
                            z18 = false;
                        } else {
                            z18 = true;
                        }
                        if (z15) {
                            zs1 = EP2.a;
                            j2 = C4133fJ2.b.get();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            z19 = mo4.P;
                            synchronized (zs1.b) {
                                zs1.d(jCurrentTimeMillis);
                                zs1.b.put(AbstractC5868ln2.s0(str22).toString().toLowerCase(Locale.ROOT), new LO2(j2, jCurrentTimeMillis, z19));
                            }
                        }
                        if (z18) {
                            K42.o(K42.a, str13, str17, true, 4);
                        } else if (z17) {
                            AP2.c(str13, str4, fp3);
                        } else {
                            AP2.d(str13, str4);
                            fp3.a.delete();
                        }
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("VOICENOTE after send outcome=" + mo4.O + " remember=" + z15 + " keep=" + z17 + " restage=" + z18);
                        if (mo4 != mo6 || mo4 == MO2.SENT_UNSURE) {
                            up3.getClass();
                            strI = i(ts3);
                        } else {
                            strI = "";
                        }
                        strA = Cf3.a(mo4, str16, j, strI);
                        if (i6 != 0) {
                            up3.getClass();
                            if (AbstractC5868ln2.x(i(ts3), "DHYAN", false) || AbstractC5868ln2.x(i(ts3), "Retry", false)) {
                                strA = NK.g(strA, " ", i(ts3));
                            }
                        }
                        str19 = strA;
                        if (mo4.P || (str18 != null && AbstractC8011tn2.u(str18, "com.whatsapp", false))) {
                            ts4 = ts3;
                            str20 = null;
                        } else {
                            RP2 rp7 = rp5;
                            rp7.R = up3;
                            TS2 ts6 = ts3;
                            rp7.S = ts6;
                            rp7.T = mo4;
                            rp7.U = str19;
                            str20 = null;
                            rp7.V = null;
                            rp7.W = null;
                            rp7.X = null;
                            rp7.Y = null;
                            rp7.Z = null;
                            rp7.a0 = null;
                            rp7.b0 = null;
                            rp7.c0 = null;
                            rp7.k0 = 6;
                            Object objB = R03.b(1500L, rp7);
                            XU xu7 = xu5;
                            if (objB == xu7) {
                                return xu7;
                            }
                            ts5 = ts6;
                            try {
                                C3775e c3775e2 = C3775e.a;
                                MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
                                mayaAccessibilityService = MayaAccessibilityService.V;
                                if (mayaAccessibilityService != null) {
                                    mayaAccessibilityService.performGlobalAction(2);
                                }
                                break;
                            } catch (Throwable unused) {
                            }
                            ts4 = ts5;
                        }
                        z20 = ts4 instanceof RS2;
                        if (!z20 && ((RS2) ts4).d) {
                            str21 = "ambiguous";
                        } else if (z20 || !((RS2) ts4).b) {
                            str21 = str20;
                        } else {
                            str21 = "needs_input";
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", str19, mo4.P);
                        if (str21 != null && !AbstractC8011tn2.o(str21)) {
                            jSONObjectR.put("_reason", str21);
                        }
                        return jSONObjectR;
                    }
                    mo2 = MO2.SENT_UNVERIFIED;
                }
                i3 = 2;
                File file3 = AbstractC3806e6.a;
                if (jo2 != null) {
                    lowerCase2 = "none";
                } else {
                    lowerCase2 = "none";
                }
                if (jo2 == null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                String str28 = mo2.O;
                ?? r210 = r4;
                StringBuilder sb2 = new StringBuilder("WA voice bubble kind=");
                sb2.append(lowerCase2);
                sb2.append(" dur_ok=");
                sb2.append(z9);
                sb2.append(" outcome=");
                AbstractC0094Ax.y(sb2, str28);
                if (ts3 instanceof SS2) {
                    ss2 = (SS2) ts3;
                } else {
                    ss2 = null;
                }
                if (ss2 != null) {
                    str9 = str22;
                } else {
                    str9 = str22;
                }
                z10 = z6;
                j = (fp3.b + ((long) 500)) / ((long) 1000);
                P42 p44 = P42.a;
                rp4.R = up3;
                rp4.S = str22;
                rp4.T = str4;
                rp4.U = fp3;
                rp4.V = strH;
                rp4.W = str5;
                rp4.X = str3;
                rp4.Y = ts3;
                rp4.Z = mo2;
                rp4.a0 = str9;
                rp4.d0 = z10;
                i4 = r210 == true ? 1 : 0;
                rp4.f0 = i4 == true ? 1 : 0;
                rp4.h0 = j;
                rp4.k0 = 4;
                boolJ = P42.j(rp4);
                mo3 = mo2;
                xu2 = xu;
                if (boolJ == xu2) {
                    return xu2;
                }
                xu3 = xu2;
                str10 = str5;
                z11 = z10;
                str11 = str3;
                mo4 = mo3;
                String str29 = strH;
                str12 = str9;
                objF = boolJ;
                str13 = str29;
                zBooleanValue = ((Boolean) objF).booleanValue();
                ki3 = Ki3.g0;
                P42 p45 = P42.a;
                rp4.R = up3;
                rp4.S = str22;
                rp4.T = str4;
                rp4.U = fp3;
                rp4.V = str13;
                rp4.W = str10;
                rp4.X = str11;
                rp4.Y = ts3;
                rp4.Z = mo4;
                rp4.a0 = str12;
                rp4.b0 = ki3;
                rp4.c0 = mo4;
                rp4.d0 = z11;
                rp4.f0 = i4;
                rp4.h0 = j;
                rp4.e0 = zBooleanValue;
                rp4.k0 = 5;
                str15 = str10;
                n42 = (N42) rp4.P.N(N42.f0);
                if (n42 != null) {
                    iW0 = n42.w0();
                } else {
                    iW0 = 0;
                }
                if (iW0 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objF = Boolean.valueOf(z12);
                xu4 = xu3;
                if (objF == xu4) {
                    return xu4;
                }
                rp5 = rp4;
                xu5 = xu4;
                mo5 = mo4;
                str16 = str12;
                z13 = z11;
                str17 = str15;
                ki4 = ki3;
                int i9 = i4;
                z14 = zBooleanValue;
                str18 = str11;
                i6 = i9 == true ? 1 : 0;
                zBooleanValue2 = ((Boolean) objF).booleanValue();
                ki4.getClass();
                if (zBooleanValue2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                mo6 = MO2.NOT_SENT;
                if (mo5 == mo6) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z16) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z15) {
                    zs1 = EP2.a;
                    j2 = C4133fJ2.b.get();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    z19 = mo4.P;
                    synchronized (zs1.b) {
                        zs1.d(jCurrentTimeMillis);
                        zs1.b.put(AbstractC5868ln2.s0(str22).toString().toLowerCase(Locale.ROOT), new LO2(j2, jCurrentTimeMillis, z19));
                    }
                }
                if (z18) {
                    K42.o(K42.a, str13, str17, true, 4);
                } else if (z17) {
                    AP2.c(str13, str4, fp3);
                } else {
                    AP2.d(str13, str4);
                    fp3.a.delete();
                }
                File file4 = AbstractC3806e6.a;
                AbstractC3806e6.c("VOICENOTE after send outcome=" + mo4.O + " remember=" + z15 + " keep=" + z17 + " restage=" + z18);
                if (mo4 != mo6) {
                    up3.getClass();
                    strI = i(ts3);
                } else {
                    up3.getClass();
                    strI = i(ts3);
                }
                strA = Cf3.a(mo4, str16, j, strI);
                if (i6 != 0) {
                    up3.getClass();
                    if (AbstractC5868ln2.x(i(ts3), "DHYAN", false)) {
                        strA = NK.g(strA, " ", i(ts3));
                    } else {
                        strA = NK.g(strA, " ", i(ts3));
                    }
                }
                str19 = strA;
                if (mo4.P) {
                }
                ts4 = ts3;
                str20 = null;
                z20 = ts4 instanceof RS2;
                if (!z20) {
                    if (z20) {
                        str21 = str20;
                    } else {
                        str21 = str20;
                    }
                } else if (z20) {
                    str21 = str20;
                } else {
                    str21 = str20;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", str19, mo4.P);
                if (str21 != null) {
                    jSONObjectR.put("_reason", str21);
                }
                return jSONObjectR;
            case 1:
                Gg3.i(objF);
                return (JSONObject) objF;
            case 2:
                boolean z22 = rp6.d0;
                String str30 = (String) rp6.Y;
                et2 = (ET2) rp6.X;
                String str31 = rp6.W;
                String str32 = rp6.V;
                FP2 fp4 = (FP2) rp6.U;
                str23 = (String) rp6.T;
                String str33 = (String) rp6.S;
                UP2 up4 = rp6.R;
                Gg3.i(objF);
                strK = str31;
                xu = xu6;
                rp3 = rp6;
                strH = str32;
                z4 = false;
                str3 = str30;
                z21 = z22;
                up2 = up4;
                fp3 = fp4;
                str22 = str33;
                ts2 = (TS2) objF;
                z5 = ts2 instanceof SS2;
                if (ts2 instanceof RS2) {
                    lowerCase = ((RS2) ts2).a.toLowerCase(Locale.ROOT);
                    if (AbstractC5868ln2.x(lowerCase, "pakka nahi", z4)) {
                    }
                    r0 = 1;
                    break;
                } else {
                    r0 = z4;
                }
                if (z5) {
                    long j4 = fp3.b;
                    rp4 = rp3;
                    rp4.R = up2;
                    rp4.S = str22;
                    rp4.T = str23;
                    rp4.U = fp3;
                    rp4.V = strH;
                    rp4.W = strK;
                    rp4.X = str3;
                    rp4.Y = ts2;
                    rp4.d0 = z21;
                    rp4.f0 = z5 ? 1 : 0;
                    rp4.g0 = r0;
                    rp4.k0 = 3;
                    objG = up2.g(et2, j4, rp4);
                    if (objG == xu) {
                        return xu;
                    }
                    z6 = z21;
                    str4 = str23;
                    str6 = strH;
                    str7 = str22;
                    str8 = strK;
                    up3 = up2;
                    r3 = r0;
                    objF = objG;
                    i = z5 ? 1 : 0;
                    jo2 = (JO2) objF;
                    String str210 = str6;
                    ts3 = ts2;
                    str5 = str8;
                    str22 = str7;
                    strH = str210;
                    r2 = r3;
                    r4 = i;
                } else {
                    rp4 = rp3;
                    z6 = z21;
                    str4 = str23;
                    ts3 = ts2;
                    str5 = strK;
                    up3 = up2;
                    r2 = r0;
                    jo2 = null;
                    r4 = z5;
                }
                if (r4 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (r2 != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z7) {
                    if (!z7) {
                        mo2 = MO2.NOT_SENT;
                    } else if (jo2 != null) {
                        mo2 = MO2.SENT_UNVERIFIED;
                    } else {
                        i2 = jo2.a;
                        if (i2 == 1) {
                            mo2 = MO2.SENT_VOICE_NOTE;
                        } else {
                            i3 = 2;
                            if (i2 == 2) {
                                mo2 = MO2.SENT_AS_AUDIO_FILE;
                            } else {
                                mo2 = MO2.SENT_UNVERIFIED;
                            }
                        }
                    }
                    i3 = 2;
                } else {
                    if (!z7) {
                        mo2 = MO2.NOT_SENT;
                    } else if (jo2 != null) {
                        mo2 = MO2.SENT_UNVERIFIED;
                    } else {
                        i2 = jo2.a;
                        if (i2 == 1) {
                            mo2 = MO2.SENT_VOICE_NOTE;
                        } else {
                            i3 = 2;
                            if (i2 == 2) {
                                mo2 = MO2.SENT_AS_AUDIO_FILE;
                            } else {
                                mo2 = MO2.SENT_UNVERIFIED;
                            }
                        }
                    }
                    i3 = 2;
                }
                File file5 = AbstractC3806e6.a;
                if (jo2 != null) {
                    lowerCase2 = "none";
                } else {
                    lowerCase2 = "none";
                }
                if (jo2 == null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                String str211 = mo2.O;
                ?? r211 = r4;
                StringBuilder sb3 = new StringBuilder("WA voice bubble kind=");
                sb3.append(lowerCase2);
                sb3.append(" dur_ok=");
                sb3.append(z9);
                sb3.append(" outcome=");
                AbstractC0094Ax.y(sb3, str211);
                if (ts3 instanceof SS2) {
                    ss2 = (SS2) ts3;
                } else {
                    ss2 = null;
                }
                if (ss2 != null) {
                    str9 = str22;
                } else {
                    str9 = str22;
                }
                z10 = z6;
                j = (fp3.b + ((long) 500)) / ((long) 1000);
                P42 p46 = P42.a;
                rp4.R = up3;
                rp4.S = str22;
                rp4.T = str4;
                rp4.U = fp3;
                rp4.V = strH;
                rp4.W = str5;
                rp4.X = str3;
                rp4.Y = ts3;
                rp4.Z = mo2;
                rp4.a0 = str9;
                rp4.d0 = z10;
                i4 = r211 == true ? 1 : 0;
                rp4.f0 = i4 == true ? 1 : 0;
                rp4.h0 = j;
                rp4.k0 = 4;
                boolJ = P42.j(rp4);
                mo3 = mo2;
                xu2 = xu;
                if (boolJ == xu2) {
                    return xu2;
                }
                xu3 = xu2;
                str10 = str5;
                z11 = z10;
                str11 = str3;
                mo4 = mo3;
                String str212 = strH;
                str12 = str9;
                objF = boolJ;
                str13 = str212;
                zBooleanValue = ((Boolean) objF).booleanValue();
                ki3 = Ki3.g0;
                P42 p47 = P42.a;
                rp4.R = up3;
                rp4.S = str22;
                rp4.T = str4;
                rp4.U = fp3;
                rp4.V = str13;
                rp4.W = str10;
                rp4.X = str11;
                rp4.Y = ts3;
                rp4.Z = mo4;
                rp4.a0 = str12;
                rp4.b0 = ki3;
                rp4.c0 = mo4;
                rp4.d0 = z11;
                rp4.f0 = i4;
                rp4.h0 = j;
                rp4.e0 = zBooleanValue;
                rp4.k0 = 5;
                str15 = str10;
                n42 = (N42) rp4.P.N(N42.f0);
                if (n42 != null) {
                    iW0 = n42.w0();
                } else {
                    iW0 = 0;
                }
                if (iW0 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objF = Boolean.valueOf(z12);
                xu4 = xu3;
                if (objF == xu4) {
                    return xu4;
                }
                rp5 = rp4;
                xu5 = xu4;
                mo5 = mo4;
                str16 = str12;
                z13 = z11;
                str17 = str15;
                ki4 = ki3;
                int i10 = i4;
                z14 = zBooleanValue;
                str18 = str11;
                i6 = i10 == true ? 1 : 0;
                zBooleanValue2 = ((Boolean) objF).booleanValue();
                ki4.getClass();
                if (zBooleanValue2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                mo6 = MO2.NOT_SENT;
                if (mo5 == mo6) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z16) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z15) {
                    zs1 = EP2.a;
                    j2 = C4133fJ2.b.get();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    z19 = mo4.P;
                    synchronized (zs1.b) {
                        zs1.d(jCurrentTimeMillis);
                        zs1.b.put(AbstractC5868ln2.s0(str22).toString().toLowerCase(Locale.ROOT), new LO2(j2, jCurrentTimeMillis, z19));
                    }
                }
                if (z18) {
                    K42.o(K42.a, str13, str17, true, 4);
                } else if (z17) {
                    AP2.c(str13, str4, fp3);
                } else {
                    AP2.d(str13, str4);
                    fp3.a.delete();
                }
                File file6 = AbstractC3806e6.a;
                AbstractC3806e6.c("VOICENOTE after send outcome=" + mo4.O + " remember=" + z15 + " keep=" + z17 + " restage=" + z18);
                if (mo4 != mo6) {
                    up3.getClass();
                    strI = i(ts3);
                } else {
                    up3.getClass();
                    strI = i(ts3);
                }
                strA = Cf3.a(mo4, str16, j, strI);
                if (i6 != 0) {
                    up3.getClass();
                    if (AbstractC5868ln2.x(i(ts3), "DHYAN", false)) {
                        strA = NK.g(strA, " ", i(ts3));
                    } else {
                        strA = NK.g(strA, " ", i(ts3));
                    }
                }
                str19 = strA;
                if (mo4.P) {
                    break;
                }
                ts4 = ts3;
                str20 = null;
                z20 = ts4 instanceof RS2;
                if (!z20) {
                    if (z20) {
                        str21 = str20;
                    } else {
                        str21 = str20;
                    }
                } else if (z20) {
                    str21 = str20;
                } else {
                    str21 = str20;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", str19, mo4.P);
                if (str21 != null) {
                    jSONObjectR.put("_reason", str21);
                }
                return jSONObjectR;
            case 3:
                int i11 = rp6.g0;
                int i12 = rp6.f0;
                z6 = rp6.d0;
                ts2 = (TS2) rp6.Y;
                str3 = (String) rp6.X;
                str8 = rp6.W;
                str6 = rp6.V;
                fp3 = (FP2) rp6.U;
                str4 = (String) rp6.T;
                str7 = (String) rp6.S;
                up3 = rp6.R;
                Gg3.i(objF);
                xu = xu6;
                rp4 = rp6;
                r3 = i11;
                i = i12;
                jo2 = (JO2) objF;
                String str213 = str6;
                ts3 = ts2;
                str5 = str8;
                str22 = str7;
                strH = str213;
                r2 = r3;
                r4 = i;
                if (r4 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (r2 != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z7) {
                    if (!z7) {
                        mo2 = MO2.NOT_SENT;
                    } else if (jo2 != null) {
                        mo2 = MO2.SENT_UNVERIFIED;
                    } else {
                        i2 = jo2.a;
                        if (i2 == 1) {
                            mo2 = MO2.SENT_VOICE_NOTE;
                        } else {
                            i3 = 2;
                            if (i2 == 2) {
                                mo2 = MO2.SENT_AS_AUDIO_FILE;
                            } else {
                                mo2 = MO2.SENT_UNVERIFIED;
                            }
                        }
                    }
                    i3 = 2;
                } else {
                    if (!z7) {
                        mo2 = MO2.NOT_SENT;
                    } else if (jo2 != null) {
                        mo2 = MO2.SENT_UNVERIFIED;
                    } else {
                        i2 = jo2.a;
                        if (i2 == 1) {
                            mo2 = MO2.SENT_VOICE_NOTE;
                        } else {
                            i3 = 2;
                            if (i2 == 2) {
                                mo2 = MO2.SENT_AS_AUDIO_FILE;
                            } else {
                                mo2 = MO2.SENT_UNVERIFIED;
                            }
                        }
                    }
                    i3 = 2;
                }
                File file7 = AbstractC3806e6.a;
                if (jo2 != null) {
                    lowerCase2 = "none";
                } else {
                    lowerCase2 = "none";
                }
                if (jo2 == null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                String str214 = mo2.O;
                ?? r212 = r4;
                StringBuilder sb4 = new StringBuilder("WA voice bubble kind=");
                sb4.append(lowerCase2);
                sb4.append(" dur_ok=");
                sb4.append(z9);
                sb4.append(" outcome=");
                AbstractC0094Ax.y(sb4, str214);
                if (ts3 instanceof SS2) {
                    ss2 = (SS2) ts3;
                } else {
                    ss2 = null;
                }
                if (ss2 != null) {
                    str9 = str22;
                } else {
                    str9 = str22;
                }
                z10 = z6;
                j = (fp3.b + ((long) 500)) / ((long) 1000);
                P42 p48 = P42.a;
                rp4.R = up3;
                rp4.S = str22;
                rp4.T = str4;
                rp4.U = fp3;
                rp4.V = strH;
                rp4.W = str5;
                rp4.X = str3;
                rp4.Y = ts3;
                rp4.Z = mo2;
                rp4.a0 = str9;
                rp4.d0 = z10;
                i4 = r212 == true ? 1 : 0;
                rp4.f0 = i4 == true ? 1 : 0;
                rp4.h0 = j;
                rp4.k0 = 4;
                boolJ = P42.j(rp4);
                mo3 = mo2;
                xu2 = xu;
                if (boolJ == xu2) {
                    return xu2;
                }
                xu3 = xu2;
                str10 = str5;
                z11 = z10;
                str11 = str3;
                mo4 = mo3;
                String str215 = strH;
                str12 = str9;
                objF = boolJ;
                str13 = str215;
                zBooleanValue = ((Boolean) objF).booleanValue();
                ki3 = Ki3.g0;
                P42 p49 = P42.a;
                rp4.R = up3;
                rp4.S = str22;
                rp4.T = str4;
                rp4.U = fp3;
                rp4.V = str13;
                rp4.W = str10;
                rp4.X = str11;
                rp4.Y = ts3;
                rp4.Z = mo4;
                rp4.a0 = str12;
                rp4.b0 = ki3;
                rp4.c0 = mo4;
                rp4.d0 = z11;
                rp4.f0 = i4;
                rp4.h0 = j;
                rp4.e0 = zBooleanValue;
                rp4.k0 = 5;
                str15 = str10;
                n42 = (N42) rp4.P.N(N42.f0);
                if (n42 != null) {
                    iW0 = n42.w0();
                } else {
                    iW0 = 0;
                }
                if (iW0 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objF = Boolean.valueOf(z12);
                xu4 = xu3;
                if (objF == xu4) {
                    return xu4;
                }
                rp5 = rp4;
                xu5 = xu4;
                mo5 = mo4;
                str16 = str12;
                z13 = z11;
                str17 = str15;
                ki4 = ki3;
                int i13 = i4;
                z14 = zBooleanValue;
                str18 = str11;
                i6 = i13 == true ? 1 : 0;
                zBooleanValue2 = ((Boolean) objF).booleanValue();
                ki4.getClass();
                if (zBooleanValue2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                mo6 = MO2.NOT_SENT;
                if (mo5 == mo6) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z16) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z15) {
                    zs1 = EP2.a;
                    j2 = C4133fJ2.b.get();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    z19 = mo4.P;
                    synchronized (zs1.b) {
                        zs1.d(jCurrentTimeMillis);
                        zs1.b.put(AbstractC5868ln2.s0(str22).toString().toLowerCase(Locale.ROOT), new LO2(j2, jCurrentTimeMillis, z19));
                    }
                }
                if (z18) {
                    K42.o(K42.a, str13, str17, true, 4);
                } else if (z17) {
                    AP2.c(str13, str4, fp3);
                } else {
                    AP2.d(str13, str4);
                    fp3.a.delete();
                }
                File file8 = AbstractC3806e6.a;
                AbstractC3806e6.c("VOICENOTE after send outcome=" + mo4.O + " remember=" + z15 + " keep=" + z17 + " restage=" + z18);
                if (mo4 != mo6) {
                    up3.getClass();
                    strI = i(ts3);
                } else {
                    up3.getClass();
                    strI = i(ts3);
                }
                strA = Cf3.a(mo4, str16, j, strI);
                if (i6 != 0) {
                    up3.getClass();
                    if (AbstractC5868ln2.x(i(ts3), "DHYAN", false)) {
                        strA = NK.g(strA, " ", i(ts3));
                    } else {
                        strA = NK.g(strA, " ", i(ts3));
                    }
                }
                str19 = strA;
                if (mo4.P) {
                    break;
                }
                ts4 = ts3;
                str20 = null;
                z20 = ts4 instanceof RS2;
                if (!z20) {
                    if (z20) {
                        str21 = str20;
                    } else {
                        str21 = str20;
                    }
                } else if (z20) {
                    str21 = str20;
                } else {
                    str21 = str20;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", str19, mo4.P);
                if (str21 != null) {
                    jSONObjectR.put("_reason", str21);
                }
                return jSONObjectR;
            case 4:
                long j5 = rp6.h0;
                int i14 = rp6.f0;
                z11 = rp6.d0;
                String str34 = rp6.a0;
                MO2 mo7 = rp6.Z;
                ts3 = (TS2) rp6.Y;
                String str35 = (String) rp6.X;
                String str36 = rp6.W;
                str13 = rp6.V;
                FP2 fp5 = (FP2) rp6.U;
                String str37 = (String) rp6.T;
                String str38 = (String) rp6.S;
                UP2 up5 = rp6.R;
                Gg3.i(objF);
                xu3 = xu6;
                rp4 = rp6;
                j = j5;
                str22 = str38;
                str10 = str36;
                str4 = str37;
                up3 = up5;
                i4 = i14;
                str11 = str35;
                fp3 = fp5;
                str12 = str34;
                mo4 = mo7;
                zBooleanValue = ((Boolean) objF).booleanValue();
                ki3 = Ki3.g0;
                P42 p410 = P42.a;
                rp4.R = up3;
                rp4.S = str22;
                rp4.T = str4;
                rp4.U = fp3;
                rp4.V = str13;
                rp4.W = str10;
                rp4.X = str11;
                rp4.Y = ts3;
                rp4.Z = mo4;
                rp4.a0 = str12;
                rp4.b0 = ki3;
                rp4.c0 = mo4;
                rp4.d0 = z11;
                rp4.f0 = i4;
                rp4.h0 = j;
                rp4.e0 = zBooleanValue;
                rp4.k0 = 5;
                str15 = str10;
                n42 = (N42) rp4.P.N(N42.f0);
                if (n42 != null) {
                    iW0 = n42.w0();
                } else {
                    iW0 = 0;
                }
                if (iW0 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objF = Boolean.valueOf(z12);
                xu4 = xu3;
                if (objF == xu4) {
                    return xu4;
                }
                rp5 = rp4;
                xu5 = xu4;
                mo5 = mo4;
                str16 = str12;
                z13 = z11;
                str17 = str15;
                ki4 = ki3;
                int i15 = i4;
                z14 = zBooleanValue;
                str18 = str11;
                i6 = i15 == true ? 1 : 0;
                zBooleanValue2 = ((Boolean) objF).booleanValue();
                ki4.getClass();
                if (zBooleanValue2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                mo6 = MO2.NOT_SENT;
                if (mo5 == mo6) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z16) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z15) {
                    zs1 = EP2.a;
                    j2 = C4133fJ2.b.get();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    z19 = mo4.P;
                    synchronized (zs1.b) {
                        zs1.d(jCurrentTimeMillis);
                        zs1.b.put(AbstractC5868ln2.s0(str22).toString().toLowerCase(Locale.ROOT), new LO2(j2, jCurrentTimeMillis, z19));
                    }
                }
                if (z18) {
                    K42.o(K42.a, str13, str17, true, 4);
                } else if (z17) {
                    AP2.c(str13, str4, fp3);
                } else {
                    AP2.d(str13, str4);
                    fp3.a.delete();
                }
                File file9 = AbstractC3806e6.a;
                AbstractC3806e6.c("VOICENOTE after send outcome=" + mo4.O + " remember=" + z15 + " keep=" + z17 + " restage=" + z18);
                if (mo4 != mo6) {
                    up3.getClass();
                    strI = i(ts3);
                } else {
                    up3.getClass();
                    strI = i(ts3);
                }
                strA = Cf3.a(mo4, str16, j, strI);
                if (i6 != 0) {
                    up3.getClass();
                    if (AbstractC5868ln2.x(i(ts3), "DHYAN", false)) {
                        strA = NK.g(strA, " ", i(ts3));
                    } else {
                        strA = NK.g(strA, " ", i(ts3));
                    }
                }
                str19 = strA;
                if (mo4.P) {
                    break;
                }
                ts4 = ts3;
                str20 = null;
                z20 = ts4 instanceof RS2;
                if (!z20) {
                    if (z20) {
                        str21 = str20;
                    } else {
                        str21 = str20;
                    }
                } else if (z20) {
                    str21 = str20;
                } else {
                    str21 = str20;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", str19, mo4.P);
                if (str21 != null) {
                    jSONObjectR.put("_reason", str21);
                }
                return jSONObjectR;
            case 5:
                boolean z23 = rp6.e0;
                long j6 = rp6.h0;
                int i16 = rp6.f0;
                boolean z24 = rp6.d0;
                MO2 mo8 = rp6.c0;
                Ki3 ki5 = rp6.b0;
                String str39 = rp6.a0;
                mo4 = rp6.Z;
                TS2 ts7 = (TS2) rp6.Y;
                String str40 = (String) rp6.X;
                String str41 = rp6.W;
                String str42 = rp6.V;
                FP2 fp6 = (FP2) rp6.U;
                String str43 = (String) rp6.T;
                String str44 = (String) rp6.S;
                UP2 up6 = rp6.R;
                Gg3.i(objF);
                xu5 = xu6;
                ki4 = ki5;
                str16 = str39;
                str13 = str42;
                z13 = z24;
                fp3 = fp6;
                z14 = z23;
                str18 = str40;
                i6 = i16;
                str4 = str43;
                rp5 = rp6;
                j = j6;
                str22 = str44;
                ts3 = ts7;
                str17 = str41;
                up3 = up6;
                mo5 = mo8;
                zBooleanValue2 = ((Boolean) objF).booleanValue();
                ki4.getClass();
                if (zBooleanValue2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                mo6 = MO2.NOT_SENT;
                if (mo5 == mo6) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z16) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z15) {
                    zs1 = EP2.a;
                    j2 = C4133fJ2.b.get();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    z19 = mo4.P;
                    synchronized (zs1.b) {
                        zs1.d(jCurrentTimeMillis);
                        zs1.b.put(AbstractC5868ln2.s0(str22).toString().toLowerCase(Locale.ROOT), new LO2(j2, jCurrentTimeMillis, z19));
                    }
                }
                if (z18) {
                    K42.o(K42.a, str13, str17, true, 4);
                } else if (z17) {
                    AP2.c(str13, str4, fp3);
                } else {
                    AP2.d(str13, str4);
                    fp3.a.delete();
                }
                File file10 = AbstractC3806e6.a;
                AbstractC3806e6.c("VOICENOTE after send outcome=" + mo4.O + " remember=" + z15 + " keep=" + z17 + " restage=" + z18);
                if (mo4 != mo6) {
                    up3.getClass();
                    strI = i(ts3);
                } else {
                    up3.getClass();
                    strI = i(ts3);
                }
                strA = Cf3.a(mo4, str16, j, strI);
                if (i6 != 0) {
                    up3.getClass();
                    if (AbstractC5868ln2.x(i(ts3), "DHYAN", false)) {
                        strA = NK.g(strA, " ", i(ts3));
                    } else {
                        strA = NK.g(strA, " ", i(ts3));
                    }
                }
                str19 = strA;
                if (mo4.P) {
                    break;
                }
                ts4 = ts3;
                str20 = null;
                z20 = ts4 instanceof RS2;
                if (!z20) {
                    if (z20) {
                        str21 = str20;
                    } else {
                        str21 = str20;
                    }
                } else if (z20) {
                    str21 = str20;
                } else {
                    str21 = str20;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", str19, mo4.P);
                if (str21 != null) {
                    jSONObjectR.put("_reason", str21);
                }
                return jSONObjectR;
            case 6:
                str19 = (String) rp6.U;
                MO2 mo9 = (MO2) rp6.T;
                ts5 = (TS2) rp6.S;
                Gg3.i(objF);
                mo4 = mo9;
                str20 = null;
                C3775e c3775e3 = C3775e.a;
                MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
                mayaAccessibilityService = MayaAccessibilityService.V;
                if (mayaAccessibilityService != null) {
                    mayaAccessibilityService.performGlobalAction(2);
                    break;
                }
                ts4 = ts5;
                z20 = ts4 instanceof RS2;
                if (!z20) {
                    if (z20) {
                        str21 = str20;
                    } else {
                        str21 = str20;
                    }
                } else if (z20) {
                    str21 = str20;
                } else {
                    str21 = str20;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", str19, mo4.P);
                if (str21 != null) {
                    jSONObjectR.put("_reason", str21);
                }
                return jSONObjectR;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
