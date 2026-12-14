package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: dO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3618dO2 implements InterfaceC3035bC2 {
    public static volatile C5911ly1 g;
    public final Context a;
    public final A11 b;
    public volatile SF2 d;
    public final C6938pn0 f;
    public final List c = AbstractC6820pM.i("enroll_voice", "list_voices", "remove_voice", "set_voice_role", "arm_guard", "disarm_guard", "whose_voice", "set_listen_mode");
    public final Object e = new Object();

    public C3618dO2(Context context, A11 a11) {
        this.a = context;
        this.b = a11;
        C6938pn0 c6938pn0 = new C6938pn0();
        c6938pn0.a = -1L;
        this.f = c6938pn0;
    }

    public static final String e(long j, long j2) {
        List list = AbstractC7741sn0.a;
        UH0 uh0 = UH0.a;
        String strC = UH0.c(j, j2);
        return AbstractC7741sn0.c(UH0.c, UH0.f, strC, UH0.f(j, j2));
    }

    public static String i() {
        C9238yN2 c9238yN2 = C9238yN2.a;
        List listR0 = C9238yN2.r0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (!((C8702wN2) obj).f) {
                arrayList.add(obj);
            }
        }
        return arrayList.isEmpty() ? "" : AbstractC6552oM.Q(arrayList, " ", null, null, C7091qM2.e0, 30);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        String string;
        switch (str.hashCode()) {
            case -1640380670:
                if (str.equals("arm_guard")) {
                    return d(interfaceC4174fU);
                }
                break;
            case -1212809026:
                if (str.equals("set_listen_mode")) {
                    String strOptString = jSONObject.optString("mode");
                    if (AbstractC6552oM.B(C6931pl1.v, (strOptString == null || (string = AbstractC5868ln2.s0(strOptString).toString()) == null) ? null : string.toLowerCase(Locale.ROOT))) {
                        return Kh3.d(this.a, "name", null);
                    }
                    if (!AbstractC5868ln2.s0(strOptString).toString().toLowerCase(Locale.ROOT).equals("everyone")) {
                        C9238yN2 c9238yN2 = C9238yN2.a;
                        if (!C9238yN2.y()) {
                            return AbstractC0094Ax.r("success", "message", "Pehle apni awaaz save karo ('meri awaaz save karlo') — tabhi main pehchan paungi ki sirf kiski sunni hai.", false);
                        }
                    }
                    C9238yN2 c9238yN3 = C9238yN2.a;
                    String strL0 = C9238yN2.l0(strOptString);
                    if (strL0 == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Do hi mode hain: sabki suno (everyone) ya sirf ", C9238yN2.f(), " ki (boss). Family wala alag mode ab nahi hai — kaunsa chahiye?"), false);
                    }
                    if (!C9238yN2.F() && !strL0.equals("everyone")) {
                        C9238yN2.k0(true);
                    }
                    return strL0.equals("boss") ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ho gaya 🎧 — ab main SIRF ", C9238yN2.f(), " ki awaaz sunungi. Baaki log kitna bhi bolein, unki awaaz mujh tak aayegi hi nahi. Wapas normal karne ke liye 'sabki suno' bol dena."), true) : AbstractC0094Ax.r("success", "message", "Ab main sabki awaaz sun rahi hoon — filter off.", true);
                }
                break;
            case -508114505:
                if (str.equals("remove_voice")) {
                    String strOptString2 = jSONObject.optString("name");
                    if (AbstractC8011tn2.o(strOptString2)) {
                        return AbstractC0094Ax.r("success", "message", "Kiski awaaz hataun? Naam batao.", false);
                    }
                    C9238yN2 c9238yN4 = C9238yN2.a;
                    return C9238yN2.d0(strOptString2) ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString2, "' ki awaaz meri yaad se hata di."), true) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString2, "' naam ki koi enrolled awaaz nahi mili."), false);
                }
                break;
            case -492126119:
                if (str.equals("enroll_voice")) {
                    return g(jSONObject.optString("name"), jSONObject.optString("role"), interfaceC4174fU);
                }
                break;
            case -274924861:
                if (str.equals("whose_voice")) {
                    return j(interfaceC4174fU);
                }
                break;
            case -211505312:
                if (str.equals("set_voice_role")) {
                    String strOptString3 = jSONObject.optString("name");
                    String strOptString4 = jSONObject.optString("role");
                    if (AbstractC8011tn2.o(strOptString3) || AbstractC8011tn2.o(strOptString4)) {
                        return AbstractC0094Ax.r("success", "message", "Naam aur naya role dono batao.", false);
                    }
                    C9238yN2 c9238yN5 = C9238yN2.a;
                    C9238yN2.s();
                    synchronized (C9238yN2.j) {
                        try {
                            int iD = C9238yN2.D(strOptString3);
                            if (iD < 0) {
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString3, "' naam ki koi enrolled awaaz nahi mili."), false);
                            }
                            ((JSONObject) C9238yN2.k.get(iD)).put("role", C9238yN2.U(strOptString4));
                            C9238yN2.j();
                            if (C9238yN2.U(strOptString4).equals("boss")) {
                                C9238yN2.p = ((JSONObject) C9238yN2.k.get(iD)).optString("name");
                                C9238yN2.j0();
                            }
                            C9238yN2.i0();
                            C9238yN2.b0();
                            C9238yN2.f0();
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", strOptString3, "' ka role ab ", C9238yN2.U(strOptString4), " kar diya."), true);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                break;
            case 544883778:
                if (str.equals("list_voices")) {
                    C9238yN2 c9238yN6 = C9238yN2.a;
                    ArrayList arrayListI = C9238yN2.I();
                    if (arrayListI.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", "Abhi koi awaaz enrolled nahi hai. 'meri awaaz save karlo' bolo.", true);
                    }
                    String strQ = AbstractC6552oM.Q(arrayListI, "\n", null, null, C7091qM2.d0, 30);
                    String str2 = C9238yN2.o ? " · Guard mode ON 🔴" : "";
                    String strI = i();
                    return AbstractC0094Ax.r("success", "message", "Enrolled voices:\n" + strQ + str2 + ((Object) (strI.length() != 0 ? "\n".concat(strI) : "")), true);
                }
                break;
            case 1852408372:
                if (str.equals("disarm_guard")) {
                    C9238yN2 c9238yN7 = C9238yN2.a;
                    C9238yN2.o();
                    C9238yN2.B = 0L;
                    C9238yN2.C = 0;
                    C9238yN2.V = 0L;
                    return AbstractC0094Ax.r("success", "message", "Guard mode OFF — welcome back boss 🥰. Ab sab normal hai.", true);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("enroll_voice"), C7854tC2.a("list_voices"), C7854tC2.a("remove_voice"), C7854tC2.a("set_voice_role"), C7854tC2.a("arm_guard"), C7854tC2.a("disarm_guard"), C7854tC2.a("whose_voice"), C7854tC2.a("set_listen_mode"));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        XN2 xn2;
        C3618dO2 c3618dO2;
        long j;
        boolean z;
        String strE;
        if (interfaceC4174fU instanceof XN2) {
            xn2 = (XN2) interfaceC4174fU;
            int i = xn2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                xn2.V = i - Integer.MIN_VALUE;
            } else {
                xn2 = new XN2(this, interfaceC4174fU);
            }
        } else {
            xn2 = new XN2(this, interfaceC4174fU);
        }
        XN2 xn3 = xn2;
        Object obj = xn3.T;
        XU xu = XU.O;
        int i2 = xn3.V;
        if (i2 == 0) {
            Gg3.i(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            YN2 yn2 = new YN2(this, null);
            C7091qM2 c7091qM2 = C7091qM2.b0;
            SK2 sk2 = new SK2(0, 10);
            xn3.R = this;
            xn3.S = 90000L;
            xn3.V = 1;
            if (Ki3.e0.O("arm_guard", jCurrentTimeMillis, yn2, c7091qM2, (496 & 16) != 0 ? C8823wp2.l0 : sk2, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, xn3) == xu) {
                return xu;
            }
            c3618dO2 = this;
            j = 90000;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = xn3.S;
            c3618dO2 = xn3.R;
            Gg3.i(obj);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j2 = C4133fJ2.b.get();
        String strE2 = e(j, jCurrentTimeMillis2);
        List list = AbstractC7741sn0.a;
        UH0 uh0 = UH0.a;
        EnumC7473rn0 enumC7473rn0A = AbstractC7741sn0.a(strE2, UH0.a(j, jCurrentTimeMillis2), c3618dO2.f.a(j2, jCurrentTimeMillis2));
        File file = AbstractC3806e6.a;
        AbstractC0094Ax.v("GUARD arm gate=", enumC7473rn0A.name().toLowerCase(Locale.ROOT), " live=true");
        if (enumC7473rn0A.O) {
            C6938pn0 c6938pn0 = c3618dO2.f;
            c6938pn0.a = -1L;
            c6938pn0.b = 0L;
            C9238yN2 c9238yN2 = C9238yN2.a;
            if (!C9238yN2.y()) {
                return AbstractC0094Ax.r("success", "message", "Pehle apni awaaz boss ke roop me save karo ('meri awaaz save karlo'), tabhi guard mode ka matlab banega.", false);
            }
            if (C9238yN2.F()) {
                z = true;
            } else {
                z = true;
                C9238yN2.k0(true);
            }
            C9238yN2.d();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", z);
            jSONObject.put("message", "Guard mode ON 🔴 — main phone ki nigrani kar rahi hoon. Koi anjaan aawaz chhedchhad karegi to pehle warning dungi, phir phone lock kar dungi. Aaram se jao boss 😎.");
            return jSONObject;
        }
        if (enumC7473rn0A == EnumC7473rn0.NOT_ASKED) {
            C6938pn0 c6938pn1 = c3618dO2.f;
            c6938pn1.a = j2;
            c6938pn1.b = jCurrentTimeMillis2;
        } else {
            C6938pn0 c6938pn2 = c3618dO2.f;
            c6938pn2.a = -1L;
            c6938pn2.b = 0L;
        }
        if (strE2 == null) {
            strE2 = "";
        }
        int iOrdinal = enumC7473rn0A.ordinal();
        if (iOrdinal != 4) {
            strE = iOrdinal != 5 ? AbstractC6079mb1.e("User ke shabdon me guard ya bahar jaane ki baat nahi mili (suna: \"", AbstractC5868ln2.p0(60, strE2), "\"). Guard mode me phone ke paas koi anjaan awaaz bole to pehle warning, phir phone LOCK ho jata hai. User se ek line me poochho: \"Guard mode on karun? Isme anjaan awaaz pe phone lock ho jata hai.\" Wo haan kahein tabhi arm_guard dobara chalao. Agar unhe Voice Guardian chahiye tha: Voice Guardian (jo user ki awaaz pehchanta hai) ON karna ho to khud karo: run_tool se maya_settings action=set key=voice_guardian value=on. OFF awaaz se nahi hota: maya_settings action=open key=voice_guardian se uska page kholo aur user ko bolo wahan main switch off kar dein.") : AbstractC6079mb1.e("User ne mana kiya / band karne ko kaha (suna: \"", AbstractC5868ln2.p0(60, strE2), "\") - guard mode on mat karo, dobara mat poochho. Guard mode band karna ho to disarm_guard hai.");
        } else {
            strE = "User ne Voice Guardian kaha hai - wo guard mode nahi hai. Voice Guardian (jo user ki awaaz pehchanta hai) ON karna ho to khud karo: run_tool se maya_settings action=set key=voice_guardian value=on. OFF awaaz se nahi hota: maya_settings action=open key=voice_guardian se uska page kholo aur user ko bolo wahan main switch off kar dein. Guard mode me phone ke paas koi anjaan awaaz bole to pehle warning, phir phone LOCK ho jata hai. arm_guard dobara tabhi chalao jab user saaf 'guard mode on karo' bole; unka 'haan' ya 'on karo' Voice Guardian ke baare me hai, guard mode ke liye nahi.";
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Guard mode ON NAHI kiya, kuch nahi badla. ", strE, " Koi aur wajah mat banana."), false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR.put("_reason", "needs_input");
        }
        return jSONObjectR.put("_own_words", true).put("_words_gate", true);
    }

    public final boolean f(SF2 sf2) {
        boolean z;
        synchronized (this.e) {
            if (this.d == sf2) {
                this.d = null;
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0223  */
    /* JADX WARN: Code duplicated, block: B:103:0x0226  */
    /* JADX WARN: Code duplicated, block: B:106:0x0260  */
    /* JADX WARN: Code duplicated, block: B:111:0x027c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0285 A[Catch: all -> 0x0289, TRY_LEAVE, TryCatch #0 {, blocks: (B:113:0x027f, B:115:0x0285, B:120:0x028b, B:126:0x0299, B:123:0x0294), top: B:225:0x027f }] */
    /* JADX WARN: Code duplicated, block: B:120:0x028b A[Catch: all -> 0x0289, TRY_ENTER, TryCatch #0 {, blocks: (B:113:0x027f, B:115:0x0285, B:120:0x028b, B:126:0x0299, B:123:0x0294), top: B:225:0x027f }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0292  */
    /* JADX WARN: Code duplicated, block: B:123:0x0294 A[Catch: all -> 0x0289, TryCatch #0 {, blocks: (B:113:0x027f, B:115:0x0285, B:120:0x028b, B:126:0x0299, B:123:0x0294), top: B:225:0x027f }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0299 A[Catch: all -> 0x0289, TRY_LEAVE, TryCatch #0 {, blocks: (B:113:0x027f, B:115:0x0285, B:120:0x028b, B:126:0x0299, B:123:0x0294), top: B:225:0x027f }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:140:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:145:0x030e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0314  */
    /* JADX WARN: Code duplicated, block: B:149:0x0318  */
    /* JADX WARN: Code duplicated, block: B:151:0x0320  */
    /* JADX WARN: Code duplicated, block: B:152:0x0322  */
    /* JADX WARN: Code duplicated, block: B:155:0x0326  */
    /* JADX WARN: Code duplicated, block: B:157:0x032e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0339  */
    /* JADX WARN: Code duplicated, block: B:161:0x033b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0342  */
    /* JADX WARN: Code duplicated, block: B:166:0x034d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x034f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0377  */
    /* JADX WARN: Code duplicated, block: B:172:0x038d  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:177:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:181:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:185:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:193:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:197:0x0413  */
    /* JADX WARN: Code duplicated, block: B:198:0x0427  */
    /* JADX WARN: Code duplicated, block: B:199:0x0433  */
    /* JADX WARN: Code duplicated, block: B:202:0x044d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0454  */
    /* JADX WARN: Code duplicated, block: B:206:0x0462  */
    /* JADX WARN: Code duplicated, block: B:212:0x0477  */
    /* JADX WARN: Code duplicated, block: B:213:0x047c  */
    /* JADX WARN: Code duplicated, block: B:215:0x047f  */
    /* JADX WARN: Code duplicated, block: B:219:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:220:0x04db  */
    /* JADX WARN: Code duplicated, block: B:222:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:225:0x027f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x03ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:? A[LOOP:1: B:183:0x03d7->B:234:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0124  */
    /* JADX WARN: Code duplicated, block: B:49:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x013c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0158  */
    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
    /* JADX WARN: Code duplicated, block: B:61:0x017d  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:83:0x01de  */
    /* JADX WARN: Code duplicated, block: B:89:0x0200  */
    /* JADX WARN: Code duplicated, block: B:90:0x0202  */
    /* JADX WARN: Code duplicated, block: B:93:0x020d  */
    public final Object g(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        ZN2 zn2;
        String str3;
        C0561Fj2 c0561Fj2;
        String str4;
        long j;
        C3618dO2 c3618dO2;
        int i;
        String str5;
        C0561Fj2 c0561Fj3;
        C3618dO2 c3618dO3;
        String str6;
        EnumC6124mk2 enumC6124mk2;
        String strD;
        EnumC6124mk2 enumC6124mk3;
        C1496Oj2 c1496Oj2;
        float[] fArr;
        float[] fArrB;
        float length;
        boolean z;
        C0561Fj2 c0561Fj4;
        float[] fArrE;
        EnumC7362rN2 enumC7362rN2;
        String str7;
        int iOrdinal;
        Iterator it;
        Object next;
        C7866tF2 c7866tF2;
        String str8;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        Iterator it2;
        Object obj;
        C7866tF2 c7866tF3;
        String str9;
        Object next2;
        String strQ;
        C0561Fj2 c0561Fj2E;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        int i2;
        float[] fArr2;
        int i3;
        int i4;
        String string;
        boolean z2;
        JSONObject jSONObject;
        List listD0;
        Iterator it3;
        int i5;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        int i6 = 5;
        if (interfaceC4174fU instanceof ZN2) {
            zn2 = (ZN2) interfaceC4174fU;
            int i7 = zn2.Y;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                zn2.Y = i7 - Integer.MIN_VALUE;
            } else {
                zn2 = new ZN2(this, interfaceC4174fU);
            }
        } else {
            zn2 = new ZN2(this, interfaceC4174fU);
        }
        Object objJ = zn2.W;
        XU xu = XU.O;
        int i8 = zn2.Y;
        InterfaceC4174fU interfaceC4174fU2 = null;
        if (i8 != 0) {
            if (i8 == 1) {
                long j2 = zn2.V;
                String str10 = zn2.U;
                String str11 = zn2.T;
                C0561Fj2 c0561Fj5 = zn2.S;
                C3618dO2 c3618dO4 = zn2.R;
                Gg3.i(objJ);
                str3 = str10;
                j = j2;
                c3618dO2 = c3618dO4;
                str4 = str11;
                c0561Fj2 = c0561Fj5;
            } else {
                if (i8 == 2) {
                    String str12 = zn2.U;
                    String str13 = zn2.T;
                    c0561Fj3 = zn2.S;
                    C3618dO2 c3618dO5 = zn2.R;
                    Gg3.i(objJ);
                    str5 = str12;
                    c3618dO3 = c3618dO5;
                    i = 3;
                    str6 = str13;
                    enumC6124mk2 = (EnumC6124mk2) objJ;
                    strD = UH0.d(UH0.a, 0L, i);
                    if (enumC6124mk2 == EnumC6124mk2.Q) {
                        C9238yN2 c9238yN2 = C9238yN2.a;
                        if (C9238yN2.y()) {
                            zn2.R = null;
                            zn2.S = null;
                            zn2.T = null;
                            zn2.U = null;
                            zn2.Y = i;
                            objJ = c3618dO3.j(zn2);
                            if (objJ == xu) {
                                return xu;
                            }
                        }
                    }
                    enumC6124mk3 = EnumC6124mk2.R;
                    if (enumC6124mk2 == enumC6124mk3) {
                        if (AbstractC6392nk2.p(strD)) {
                            AbstractC3806e6.c("ENROLL gate not_asked voice=1");
                            jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", "Awaaz save NAHI ki: user ki abhi ki baat me awaaz save karne ka zikr nahi tha. Agar unhone yahi maanga tha to ek line me poochho: \"Aapki awaaz save karun? To bolo 'meri awaaz save karo'.\" Warna is baat ko chhod do aur unki asli baat ka jawab do.");
                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                jSONObject2.put("_reason", "blocked_by_policy");
                            }
                            return jSONObject2.put("_words_gate", true);
                        }
                        AbstractC3806e6.c("ENROLL gate not_asked voice=0");
                        jSONObject3 = new JSONObject();
                        jSONObject3.put("success", false);
                        jSONObject3.put("message", "Awaaz save NAHI ki: user ki abhi ki baat me awaaz ka koi zikr nahi tha - ye tool galti se chala. Awaaz save karne ya is tool ka zikr mat karo; user ki baat ka jawab do jaise ye tool chala hi nahi.");
                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                            jSONObject3.put("_reason", "blocked_by_policy");
                        }
                        return jSONObject3.put("_quiet", true).put("_words_gate", true);
                    }
                    if (enumC6124mk2 == EnumC6124mk2.O) {
                        List list = Y60.a;
                        if (strD != null) {
                            string = AbstractC5868ln2.s0(strD).toString();
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            string = "";
                        }
                        if (string.length() == 0 && BX2.a(string) && AbstractC6392nk2.o(string) == enumC6124mk3) {
                            listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(string)), new char[]{' '}, 0, 6);
                            if (listD0.isEmpty()) {
                                i5 = 0;
                            } else {
                                it3 = listD0.iterator();
                                i5 = 0;
                                while (it3.hasNext()) {
                                    if (((String) it3.next()).length() <= 0 && (i5 = i5 + 1) < 0) {
                                        AbstractC6820pM.p();
                                        throw null;
                                    }
                                }
                            }
                            if (i5 <= 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            g = new C5911ly1(new Long(C4133fJ2.b.get()), new Long(System.currentTimeMillis()));
                            AbstractC3806e6.c("ENROLL yes kept, asked for a sentence");
                            jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", "Awaaz abhi save NAHI ki: sirf 'haan' se awaaz ka sample nahi banta. User se ek line me kaho: \"Theek hai, ab 2-3 second ka ek poora vaakya boliye.\" Unke wo vaakya bolne ke baad enroll_voice dobara chalao (wahi naam/role) - usi vaakya se awaaz save hogi. 'Meri awaaz save karo' dobara bolne ko mat kehna.");
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObject.put("_reason", "needs_input");
                            }
                            return jSONObject.put("_own_words", true).put("_words_gate", true);
                        }
                    }
                    g = null;
                    c1496Oj2 = c3618dO3.b.a.W1;
                    if (c1496Oj2 != null) {
                        synchronized (c1496Oj2.e) {
                            i2 = c1496Oj2.h;
                            if (i2 < 32000) {
                                fArr = new float[0];
                            } else {
                                fArr2 = new float[i2];
                                if (i2 < 160000) {
                                    i3 = 0;
                                } else {
                                    i3 = c1496Oj2.g;
                                }
                                for (i4 = 0; i4 < i2; i4++) {
                                    fArr2[i4] = c1496Oj2.f[(i3 + i4) % 160000];
                                }
                                fArr = fArr2;
                            }
                        }
                    } else {
                        fArr = new float[0];
                    }
                    if (fArr.length < 8000) {
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Abhi thodi der aur bolo phir se — main tumhari awaaz theek se sun ke save karungi. (2-3 second saaf bolo, phir dobara 'meri awaaz save karlo' bolo.)", false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR4.put("_reason", "needs_input");
                        }
                        return jSONObjectR4;
                    }
                    fArrB = C2912ak2.d.k(c3618dO3.a).b(fArr);
                    length = fArrB.length / 16000.0f;
                    if (length < 1.5f) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Tumhari awaaz theek se sunayi nahi di (sirf ", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length)}, 1)), "s). Ek poora vaakya bolo, phir dobara 'meri awaaz save karlo' bolo."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3;
                    }
                    if (enumC6124mk2 == EnumC6124mk2.P) {
                        C9238yN2 c9238yN3 = C9238yN2.a;
                        if (C9238yN2.Q(str6) != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        c0561Fj4 = c0561Fj3;
                    } else {
                        C9238yN2 c9238yN4 = C9238yN2.a;
                        strQ = C9238yN2.Q(str6);
                        if (strQ != null) {
                            C0457Ej2 c0457Ej2 = C0561Fj2.g;
                            c0561Fj2E = C0457Ej2.e(c3618dO3.a, strQ);
                            if (c0561Fj2E == null) {
                                c0561Fj4 = c0561Fj3;
                            } else {
                                c0561Fj4 = c0561Fj2E;
                            }
                        } else {
                            c0561Fj4 = c0561Fj3;
                        }
                    }
                    fArrE = c0561Fj4.e(fArrB);
                    if (fArrE == null) {
                        return AbstractC0094Ax.r("success", "message", "Voiceprint nahi ban paayi — thoda saaf aur zyada bolo, phir try karo.", false);
                    }
                    if (z) {
                        C9238yN2 c9238yN5 = C9238yN2.a;
                        C9238yN2.i(str6);
                        C5911ly1 c5911ly1R = C9238yN2.r(str6, str5, Collections.singletonList(fArrE), c0561Fj3.d, 0.4f, "");
                        String str14 = (String) c5911ly1R.O;
                        String str15 = (String) c5911ly1R.P;
                        C9238yN2.g0(str14, fArrB);
                        if (!C9238yN2.F()) {
                            C9238yN2.k0(true);
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Ho gaya — '", str14, "' ki purani awaaz hata ke nayi save kar di (role: ", str15, "). Aur pakka karne ke liye Settings → Voice Guardian me 'Add samples' se 4-5 aur recordings jod do."), true);
                    }
                    C5911ly1 c5911ly1B = C9238yN2.a.b(str6, str5, Collections.singletonList(fArrE), c0561Fj4.d, false);
                    enumC7362rN2 = (EnumC7362rN2) c5911ly1B.O;
                    str7 = (String) c5911ly1B.P;
                    iOrdinal = enumC7362rN2.ordinal();
                    if (iOrdinal != 2) {
                        C9238yN2.g0(str7, fArrB);
                        C9238yN2.O();
                        if (!C9238yN2.F()) {
                            C9238yN2.k0(true);
                        }
                        return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Ye awaaz pehle se '", str7, "' ke naam se save hai, isliye '", str6, "' alag se nahi banaya — usi me jod diya. User ko ek baar yahi bata do: \"Ye awaaz pehle se '"), str7, "' ke naam se save hai, usi me jod diya.\""), true);
                    }
                    if (iOrdinal != i) {
                        it = C9238yN2.I().iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!AbstractC2894ag3.b(((C7866tF2) next).O, str7));
                        c7866tF2 = (C7866tF2) next;
                        if (c7866tF2 != null) {
                            str8 = (String) c7866tF2.P;
                        } else {
                            str8 = null;
                        }
                        if (str8 == null) {
                            str8 = "";
                        }
                        c3618dO3.d = new SF2(str6, str5, str7, str8, C4133fJ2.b.get(), System.currentTimeMillis(), new WN2(fArrE, fArrB, c0561Fj4.d));
                        AbstractC3806e6.c("ENROLL twin asked");
                        List list2 = TF2.a;
                        jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Awaaz abhi save NAHI ki. Ye awaaz pehle se '", str7, "' (role: ", str8, ") ke naam se save hai. User se ek hi sawaal poochho, EXACTLY: \""), AbstractC6079mb1.f("Ye awaaz to '", str7, "' se bilkul milti hai. Kya ye ", str7, " hi hai?"), "\" Unka jawab aane ke baad enroll_voice dobara chalao (wahi naam/role); jawab main khud padh lungi. Koi aur baat mat jodo."), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "needs_input");
                        return jSONObjectR;
                    }
                    if (iOrdinal != 4) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye awaaz '", str7, "' ki saved awaaz se nahi mil rahi, isliye kuch nahi badla. Agar ye koi aur hai to uska naam batao; agar tum hi ho aur awaaz naye sire se save karni hai to bolo 'meri awaaz naye sire se save karo'."), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR2;
                        }
                        jSONObjectR2.put("_reason", "needs_input");
                        return jSONObjectR2;
                    }
                    if (iOrdinal != 5) {
                        return AbstractC0094Ax.r("success", "message", "Voiceprint nahi ban paayi — thoda saaf aur zyada bolo.", false);
                    }
                    C9238yN2.g0(str7, fArrB);
                    C9238yN2.O();
                    if (!C9238yN2.F()) {
                        C9238yN2.k0(true);
                    }
                    int iIntValue = ((Number) C9238yN2.W(str7).O).intValue();
                    it2 = C9238yN2.I().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        next2 = it2.next();
                        if (AbstractC2894ag3.b(((C7866tF2) next2).O, str7)) {
                            obj = next2;
                            break;
                        }
                    }
                    c7866tF3 = (C7866tF2) obj;
                    if (c7866tF3 != null || (str9 = (String) c7866tF3.P) == null) {
                        str9 = str5;
                    }
                    return enumC7362rN2 == EnumC7362rN2.O ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Ho gaya — '", str7, "' ki awaaz save ho gayi (role: ", str9, "). Pehchan aur pakki karne ke liye Settings → Voice Guardian me 'Add samples' se kuch aur recordings jod dena."), true) : AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("Ho gaya — '", str7, "' ki awaaz me ek aur sample jod diya (ab ", iIntValue, "/10). Purane samples bhi rakhe hain, isliye pehchan pehle se pakki hogi."), true);
                }
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objJ);
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("User ne awaaz PEHCHANNE ko kaha tha, save karne ko nahi — isliye kuch save nahi kiya. ", ((JSONObject) objJ).optString("message")), true);
        }
        Gg3.i(objJ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0561Fj2 c0561Fj2G = C0561Fj2.g.g(this.a);
        if (c0561Fj2G == null) {
            return AbstractC0094Ax.r("success", "message", "Speaker recognition model abhi is phone pe nahi hai — Settings → Voice Guardian me 'Recognition model' se download hota hai (Powerful ya Light). Tab tak awaaz save nahi ho sakti.", false);
        }
        String string2 = AbstractC5868ln2.s0(str).toString();
        if (string2.length() == 0) {
            C9238yN2 c9238yN6 = C9238yN2.a;
            string2 = !C9238yN2.y() ? "Boss" : "Someone";
        }
        String string3 = AbstractC5868ln2.s0(str2).toString();
        if (string3.length() == 0) {
            C9238yN2 c9238yN7 = C9238yN2.a;
            string3 = !C9238yN2.y() ? "boss" : "guest";
        }
        zn2.R = this;
        zn2.S = c0561Fj2G;
        zn2.T = string2;
        zn2.U = string3;
        zn2.V = jCurrentTimeMillis;
        zn2.Y = 1;
        Object objH = h(str, zn2);
        if (objH == xu) {
            return xu;
        }
        str3 = string3;
        c0561Fj2 = c0561Fj2G;
        objJ = objH;
        str4 = string2;
        j = jCurrentTimeMillis;
        c3618dO2 = this;
        JSONObject jSONObject4 = (JSONObject) objJ;
        if (jSONObject4 != null) {
            return jSONObject4;
        }
        C4923iG0 c4923iG0 = new C4923iG0(g, interfaceC4174fU2, i6);
        C7091qM2 c7091qM2 = C7091qM2.c0;
        zn2.R = c3618dO2;
        zn2.S = c0561Fj2;
        zn2.T = str4;
        zn2.U = str3;
        zn2.Y = 2;
        C3618dO2 c3618dO6 = c3618dO2;
        C0561Fj2 c0561Fj6 = c0561Fj2;
        String str16 = str4;
        String str17 = str3;
        i = 3;
        Object objO = Ki3.e0.O("enroll_voice", j, c4923iG0, c7091qM2, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, zn2);
        if (objO == xu) {
            return xu;
        }
        str5 = str17;
        objJ = objO;
        c0561Fj3 = c0561Fj6;
        c3618dO3 = c3618dO6;
        str6 = str16;
        enumC6124mk2 = (EnumC6124mk2) objJ;
        strD = UH0.d(UH0.a, 0L, i);
        if (enumC6124mk2 == EnumC6124mk2.Q) {
            C9238yN2 c9238yN8 = C9238yN2.a;
            if (C9238yN2.y()) {
                zn2.R = null;
                zn2.S = null;
                zn2.T = null;
                zn2.U = null;
                zn2.Y = i;
                objJ = c3618dO3.j(zn2);
                if (objJ == xu) {
                    return xu;
                }
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("User ne awaaz PEHCHANNE ko kaha tha, save karne ko nahi — isliye kuch save nahi kiya. ", ((JSONObject) objJ).optString("message")), true);
            }
        }
        enumC6124mk3 = EnumC6124mk2.R;
        if (enumC6124mk2 == enumC6124mk3) {
            if (AbstractC6392nk2.p(strD)) {
                AbstractC3806e6.c("ENROLL gate not_asked voice=0");
                jSONObject3 = new JSONObject();
                jSONObject3.put("success", false);
                jSONObject3.put("message", "Awaaz save NAHI ki: user ki abhi ki baat me awaaz ka koi zikr nahi tha - ye tool galti se chala. Awaaz save karne ya is tool ka zikr mat karo; user ki baat ka jawab do jaise ye tool chala hi nahi.");
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObject3.put("_reason", "blocked_by_policy");
                }
                return jSONObject3.put("_quiet", true).put("_words_gate", true);
            }
            AbstractC3806e6.c("ENROLL gate not_asked voice=1");
            jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("message", "Awaaz save NAHI ki: user ki abhi ki baat me awaaz save karne ka zikr nahi tha. Agar unhone yahi maanga tha to ek line me poochho: \"Aapki awaaz save karun? To bolo 'meri awaaz save karo'.\" Warna is baat ko chhod do aur unki asli baat ka jawab do.");
            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                jSONObject2.put("_reason", "blocked_by_policy");
            }
            return jSONObject2.put("_words_gate", true);
        }
        if (enumC6124mk2 == EnumC6124mk2.O) {
            List list3 = Y60.a;
            if (strD != null) {
                string = AbstractC5868ln2.s0(strD).toString();
            } else {
                string = null;
            }
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                z2 = false;
            } else {
                listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(string)), new char[]{' '}, 0, 6);
                if (listD0.isEmpty()) {
                    i5 = 0;
                } else {
                    it3 = listD0.iterator();
                    i5 = 0;
                    while (it3.hasNext()) {
                        if (((String) it3.next()).length() <= 0) {
                        }
                    }
                }
                if (i5 <= 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                g = new C5911ly1(new Long(C4133fJ2.b.get()), new Long(System.currentTimeMillis()));
                AbstractC3806e6.c("ENROLL yes kept, asked for a sentence");
                jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("message", "Awaaz abhi save NAHI ki: sirf 'haan' se awaaz ka sample nahi banta. User se ek line me kaho: \"Theek hai, ab 2-3 second ka ek poora vaakya boliye.\" Unke wo vaakya bolne ke baad enroll_voice dobara chalao (wahi naam/role) - usi vaakya se awaaz save hogi. 'Meri awaaz save karo' dobara bolne ko mat kehna.");
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObject.put("_reason", "needs_input");
                }
                return jSONObject.put("_own_words", true).put("_words_gate", true);
            }
        }
        g = null;
        c1496Oj2 = c3618dO3.b.a.W1;
        if (c1496Oj2 != null) {
            synchronized (c1496Oj2.e) {
                i2 = c1496Oj2.h;
                if (i2 < 32000) {
                    fArr = new float[0];
                } else {
                    fArr2 = new float[i2];
                    if (i2 < 160000) {
                        i3 = 0;
                    } else {
                        i3 = c1496Oj2.g;
                    }
                    while (i4 < i2) {
                        fArr2[i4] = c1496Oj2.f[(i3 + i4) % 160000];
                    }
                    fArr = fArr2;
                }
            }
        } else {
            fArr = new float[0];
        }
        if (fArr.length < 8000) {
            jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Abhi thodi der aur bolo phir se — main tumhari awaaz theek se sun ke save karungi. (2-3 second saaf bolo, phir dobara 'meri awaaz save karlo' bolo.)", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR4.put("_reason", "needs_input");
            }
            return jSONObjectR4;
        }
        fArrB = C2912ak2.d.k(c3618dO3.a).b(fArr);
        length = fArrB.length / 16000.0f;
        if (length < 1.5f) {
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Tumhari awaaz theek se sunayi nahi di (sirf ", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length)}, 1)), "s). Ek poora vaakya bolo, phir dobara 'meri awaaz save karlo' bolo."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3;
        }
        if (enumC6124mk2 == EnumC6124mk2.P) {
            C9238yN2 c9238yN9 = C9238yN2.a;
            if (C9238yN2.Q(str6) != null) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            c0561Fj4 = c0561Fj3;
        } else {
            C9238yN2 c9238yN10 = C9238yN2.a;
            strQ = C9238yN2.Q(str6);
            if (strQ != null) {
                C0457Ej2 c0457Ej3 = C0561Fj2.g;
                c0561Fj2E = C0457Ej2.e(c3618dO3.a, strQ);
                if (c0561Fj2E == null) {
                    c0561Fj4 = c0561Fj3;
                } else {
                    c0561Fj4 = c0561Fj2E;
                }
            } else {
                c0561Fj4 = c0561Fj3;
            }
        }
        fArrE = c0561Fj4.e(fArrB);
        if (fArrE == null) {
            return AbstractC0094Ax.r("success", "message", "Voiceprint nahi ban paayi — thoda saaf aur zyada bolo, phir try karo.", false);
        }
        if (z) {
            C9238yN2 c9238yN11 = C9238yN2.a;
            C9238yN2.i(str6);
            C5911ly1 c5911ly1R2 = C9238yN2.r(str6, str5, Collections.singletonList(fArrE), c0561Fj3.d, 0.4f, "");
            String str18 = (String) c5911ly1R2.O;
            String str19 = (String) c5911ly1R2.P;
            C9238yN2.g0(str18, fArrB);
            if (!C9238yN2.F()) {
                C9238yN2.k0(true);
            }
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Ho gaya — '", str18, "' ki purani awaaz hata ke nayi save kar di (role: ", str19, "). Aur pakka karne ke liye Settings → Voice Guardian me 'Add samples' se 4-5 aur recordings jod do."), true);
        }
        C5911ly1 c5911ly1B2 = C9238yN2.a.b(str6, str5, Collections.singletonList(fArrE), c0561Fj4.d, false);
        enumC7362rN2 = (EnumC7362rN2) c5911ly1B2.O;
        str7 = (String) c5911ly1B2.P;
        iOrdinal = enumC7362rN2.ordinal();
        if (iOrdinal != 2) {
            C9238yN2.g0(str7, fArrB);
            C9238yN2.O();
            if (!C9238yN2.F()) {
                C9238yN2.k0(true);
            }
            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Ye awaaz pehle se '", str7, "' ke naam se save hai, isliye '", str6, "' alag se nahi banaya — usi me jod diya. User ko ek baar yahi bata do: \"Ye awaaz pehle se '"), str7, "' ke naam se save hai, usi me jod diya.\""), true);
        }
        if (iOrdinal != i) {
            it = C9238yN2.I().iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((C7866tF2) next).O, str7));
            c7866tF2 = (C7866tF2) next;
            if (c7866tF2 != null) {
                str8 = (String) c7866tF2.P;
            } else {
                str8 = null;
            }
            if (str8 == null) {
                str8 = "";
            }
            c3618dO3.d = new SF2(str6, str5, str7, str8, C4133fJ2.b.get(), System.currentTimeMillis(), new WN2(fArrE, fArrB, c0561Fj4.d));
            AbstractC3806e6.c("ENROLL twin asked");
            List list4 = TF2.a;
            jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Awaaz abhi save NAHI ki. Ye awaaz pehle se '", str7, "' (role: ", str8, ") ke naam se save hai. User se ek hi sawaal poochho, EXACTLY: \""), AbstractC6079mb1.f("Ye awaaz to '", str7, "' se bilkul milti hai. Kya ye ", str7, " hi hai?"), "\" Unka jawab aane ke baad enroll_voice dobara chalao (wahi naam/role); jawab main khud padh lungi. Koi aur baat mat jodo."), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_input");
            return jSONObjectR;
        }
        if (iOrdinal != 4) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye awaaz '", str7, "' ki saved awaaz se nahi mil rahi, isliye kuch nahi badla. Agar ye koi aur hai to uska naam batao; agar tum hi ho aur awaaz naye sire se save karni hai to bolo 'meri awaaz naye sire se save karo'."), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "needs_input");
            return jSONObjectR2;
        }
        if (iOrdinal != 5) {
            return AbstractC0094Ax.r("success", "message", "Voiceprint nahi ban paayi — thoda saaf aur zyada bolo.", false);
        }
        C9238yN2.g0(str7, fArrB);
        C9238yN2.O();
        if (!C9238yN2.F()) {
            C9238yN2.k0(true);
        }
        int iIntValue2 = ((Number) C9238yN2.W(str7).O).intValue();
        it2 = C9238yN2.I().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = null;
                break;
            }
            next2 = it2.next();
            if (AbstractC2894ag3.b(((C7866tF2) next2).O, str7)) {
                obj = next2;
                break;
            }
        }
        c7866tF3 = (C7866tF2) obj;
        if (c7866tF3 != null) {
            str9 = str5;
        } else {
            str9 = str5;
        }
        if (enumC7362rN2 == EnumC7362rN2.O) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:177:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object h(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C2815aO2 c2815aO2;
        C3618dO2 c3618dO2;
        SF2 sf2;
        int i;
        int i2;
        ArrayList arrayList;
        String str2;
        Object obj;
        String str3;
        if (interfaceC4174fU instanceof C2815aO2) {
            c2815aO2 = (C2815aO2) interfaceC4174fU;
            int i3 = c2815aO2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2815aO2.V = i3 - Integer.MIN_VALUE;
            } else {
                c2815aO2 = new C2815aO2(this, interfaceC4174fU);
            }
        } else {
            c2815aO2 = new C2815aO2(this, interfaceC4174fU);
        }
        Object obj2 = c2815aO2.T;
        XU xu = XU.O;
        int i4 = c2815aO2.V;
        if (i4 == 0) {
            Gg3.i(obj2);
            SF2 sf3 = this.d;
            if (sf3 == null) {
                return null;
            }
            String string = AbstractC5868ln2.s0(str).toString();
            if (string.length() > 0 && !string.equalsIgnoreCase(sf3.a) && !string.equalsIgnoreCase(sf3.c)) {
                f(sf3);
                return null;
            }
            long j = sf3.e;
            c2815aO2.R = this;
            c2815aO2.S = sf3;
            c2815aO2.V = 1;
            if (Rg3.y(j, c2815aO2, "enroll_voice") == xu) {
                return xu;
            }
            c3618dO2 = this;
            sf2 = sf3;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sf2 = c2815aO2.S;
            c3618dO2 = c2815aO2.R;
            Gg3.i(obj2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list = AbstractC7741sn0.a;
        UH0 uh0 = UH0.a;
        String strC = AbstractC7741sn0.c(UH0.c, UH0.f, UH0.c(90000L, jCurrentTimeMillis), UH0.f(90000L, jCurrentTimeMillis));
        List list2 = TF2.a;
        long j2 = C4133fJ2.b.get();
        if (sf2 == null) {
            i = 1;
        } else {
            long j3 = sf2.f;
            if (jCurrentTimeMillis < j3 || jCurrentTimeMillis - j3 > 120000) {
                i = 2;
            } else if (j2 <= sf2.e) {
                i = 3;
            } else {
                i = 6;
                if (strC != null && !AbstractC8011tn2.o(strC)) {
                    String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(strC)), " ");
                    List list3 = TF2.a;
                    if ((list3 instanceof Collection) && list3.isEmpty()) {
                        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(strE).toString(), new char[]{' '}, 0, 6);
                        arrayList = new ArrayList();
                        for (Object obj3 : listD0) {
                            if (((String) obj3).length() > 0) {
                                arrayList.add(obj3);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            i2 = 3;
                        } else {
                            i2 = 3;
                        }
                    } else {
                        Iterator it = list3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                List listD1 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(strE).toString(), new char[]{' '}, 0, 6);
                                arrayList = new ArrayList();
                                while (r9.hasNext()) {
                                    if (((String) obj3).length() > 0) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (arrayList.isEmpty() || arrayList.size() > 8 || AbstractC6392nk2.p(strC)) {
                                    i2 = 3;
                                } else {
                                    if (!BX2.b(arrayList)) {
                                        List list4 = TF2.b;
                                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                            Iterator it2 = list4.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                        i2 = 3;
                                    }
                                    i2 = 1;
                                }
                            } else if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                i2 = 2;
                            }
                        }
                    }
                    int iC = AbstractC0094Ax.C(i2);
                    if (iC == 0) {
                        i = 4;
                    } else if (iC == 1) {
                        i = 5;
                    } else if (iC != 2) {
                        throw new C6288nN();
                    }
                }
            }
        }
        File file = AbstractC3806e6.a;
        switch (i) {
            case 1:
                str2 = "NOT_ASKED";
                break;
            case 2:
                str2 = "EXPIRED";
                break;
            case 3:
                str2 = "NOT_ANSWERED";
                break;
            case 4:
                str2 = "SAME";
                break;
            case 5:
                str2 = "DIFFERENT";
                break;
            case 6:
                str2 = "UNCLEAR";
                break;
            default:
                throw null;
        }
        AbstractC3806e6.c("ENROLL twin answer=".concat(str2.toLowerCase(Locale.ROOT)));
        Object obj4 = sf2.g;
        WN2 wn2 = obj4 instanceof WN2 ? (WN2) obj4 : null;
        int iC2 = AbstractC0094Ax.C(i);
        if (iC2 == 0 || iC2 == 1) {
            c3618dO2.f(sf2);
            return null;
        }
        if (iC2 == 2) {
            List list5 = TF2.a;
            String str4 = sf2.c;
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Kuch save nahi kiya: user ne abhi sawaal ka jawab nahi diya. Pehle poochho: \"", AbstractC6079mb1.f("Ye awaaz to '", str4, "' se bilkul milti hai. Kya ye ", str4, " hi hai?"), "\" aur unka jawab aane do, phir enroll_voice dobara chalao."), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_input");
            return jSONObjectR;
        }
        EnumC7362rN2 enumC7362rN2 = EnumC7362rN2.P;
        if (iC2 == 3) {
            if (!c3618dO2.f(sf2)) {
                return AbstractC0094Ax.r("success", "message", "Ye jawab le liya gaya hai, kaam ho chuka. Dobara kuch mat karo.", true);
            }
            if (wn2 == null) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Awaaz dobara bolo, phir 'meri awaaz save karlo'.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            C5911ly1 c5911ly1B = C9238yN2.a.b(sf2.c, sf2.d, Collections.singletonList(wn2.a), wn2.c, false);
            EnumC7362rN2 enumC7362rN3 = (EnumC7362rN2) c5911ly1B.O;
            String str5 = (String) c5911ly1B.P;
            if (enumC7362rN3 != enumC7362rN2) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", sf2.c, "' me nahi jud paaya, kuch nahi badla. Settings → Voice Guardian se 'Samples add karo' karo."), false);
            }
            C9238yN2.g0(str5, wn2.b);
            C9238yN2.O();
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Theek hai — ye awaaz '", str5, "' ki saved awaaz me jod di (role wahi: ", sf2.d, "). Naya naam nahi banaya."), true);
        }
        if (iC2 != 4) {
            if (iC2 != 5) {
                throw new C6288nN();
            }
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Jawab saaf nahi mila, kuch save nahi kiya. Ek baar poochho: \"Kya ye ", sf2.c, " hi hai? Haan ya nahi?\""), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "needs_input");
            return jSONObjectR3;
        }
        if (!c3618dO2.f(sf2)) {
            return AbstractC0094Ax.r("success", "message", "Ye jawab le liya gaya hai, kaam ho chuka. Dobara kuch mat karo.", true);
        }
        if (wn2 == null) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Awaaz dobara bolo, phir 'meri awaaz save karlo'.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR4.put("_reason", "needs_input");
            }
            return jSONObjectR4;
        }
        C5911ly1 c5911ly1B2 = C9238yN2.a.b(sf2.a, sf2.b, Collections.singletonList(wn2.a), wn2.c, true);
        EnumC7362rN2 enumC7362rN4 = (EnumC7362rN2) c5911ly1B2.O;
        String str6 = (String) c5911ly1B2.P;
        if (enumC7362rN4 != EnumC7362rN2.O && enumC7362rN4 != enumC7362rN2) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", sf2.a, "' save nahi ho paaya, kuch nahi badla. Ek poora vaakya bol ke dobara try karo."), false);
        }
        C9238yN2.g0(str6, wn2.b);
        C9238yN2.G(str6, sf2.c);
        if (!C9238yN2.F()) {
            C9238yN2.k0(true);
        }
        Iterator it3 = C9238yN2.I().iterator();
        while (true) {
            if (it3.hasNext()) {
                Object next = it3.next();
                if (AbstractC2894ag3.b(((C7866tF2) next).O, str6)) {
                    obj = next;
                }
            } else {
                obj = null;
            }
        }
        C7866tF2 c7866tF2 = (C7866tF2) obj;
        if (c7866tF2 == null || (str3 = (String) c7866tF2.P) == null) {
            str3 = sf2.b;
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("'", str6, "' alag se save kar diya (role: ", str3, "). User ko ek baar bata do: \"Theek hai, '"), str6, "' alag save kar diya. Par iski aur '", sf2.c, "' ki awaaz bahut milti hai, isliye kabhi kabhi dono ko alag pehchanna mushkil hoga.\""), true);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0262  */
    /* JADX WARN: Code duplicated, block: B:111:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0102  */
    /* JADX WARN: Code duplicated, block: B:39:0x0108  */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x0118  */
    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0121  */
    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:51:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0155  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:58:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0175  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x0198  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code duplicated, block: B:90:0x0219  */
    /* JADX WARN: Code duplicated, block: B:93:0x0222  */
    /* JADX WARN: Code duplicated, block: B:94:0x0225  */
    /* JADX WARN: Code duplicated, block: B:97:0x0241  */
    /* JADX WARN: Code duplicated, block: B:99:0x0258  */
    public final Object j(InterfaceC4174fU interfaceC4174fU) {
        C3083bO2 c3083bO2;
        C3618dO2 c3618dO2;
        C7898tN2 c7898tN2;
        C9238yN2 c9238yN2;
        C8166uN2 c8166uN2L;
        long jCurrentTimeMillis;
        C3618dO2 c3618dO3;
        C8166uN2 c8166uN2;
        long j;
        C8166uN2 c8166uN3;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        ArrayList arrayList;
        String strI;
        Object nu1;
        Object obj;
        String str7;
        String strE;
        float f;
        boolean z2;
        boolean z3;
        if (interfaceC4174fU instanceof C3083bO2) {
            c3083bO2 = (C3083bO2) interfaceC4174fU;
            int i = c3083bO2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3083bO2.W = i - Integer.MIN_VALUE;
            } else {
                c3083bO2 = new C3083bO2(this, interfaceC4174fU);
            }
        } else {
            c3083bO2 = new C3083bO2(this, interfaceC4174fU);
        }
        Object objH = c3083bO2.U;
        XU xu = XU.O;
        int i2 = c3083bO2.W;
        String str8 = "unknown";
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    c3618dO2 = c3083bO2.R;
                    Gg3.i(objH);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = c3083bO2.T;
                    c8166uN2 = c3083bO2.S;
                    c3618dO3 = c3083bO2.R;
                    Gg3.i(objH);
                }
                C9238yN2 c9238yN3 = C9238yN2.a;
                C8166uN2 c8166uN2L2 = C9238yN2.l();
                f = c8166uN2L2.f;
                z2 = false;
                if (f > 0.0f || f >= 1.0f) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (c8166uN2.f >= 1.0f && !AbstractC7055qD2.a(c8166uN2.e) && 0 <= j && j < 6001) {
                    z2 = true;
                }
                if (z3 || !z2) {
                    str3 = null;
                } else {
                    str3 = null;
                    c8166uN2L2 = C8166uN2.a(c8166uN2, null, true, 119);
                }
                c8166uN3 = c8166uN2L2;
                c3618dO2 = c3618dO3;
                float f2 = 100;
                str4 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(c8166uN3.c * f2)}, 1));
                C9238yN2 c9238yN4 = C9238yN2.a;
                str5 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C9238yN2.q * f2)}, 1));
                str6 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C9238yN2.A() * f2)}, 1));
                c3618dO2.getClass();
                arrayList = new ArrayList();
                strI = i();
                if (strI.length() <= 0) {
                    strI = str3;
                }
                if (strI != null) {
                    arrayList.add(strI);
                }
                nu1 = AbstractC4743hb3.e(C9238yN2.z(), C9238yN2.q);
                if (nu1 instanceof NU1) {
                    obj = str3;
                } else {
                    obj = nu1;
                }
                str7 = (String) obj;
                if (str7 != null) {
                    arrayList.add(str7);
                }
                if (arrayList.isEmpty()) {
                    strE = "";
                } else {
                    strE = AbstractC6079mb1.e(" (Agar user pooche ki pehchan kyun nahi hoti, TABHI ek line me: \"", AbstractC6552oM.Q(arrayList, " ", null, null, null, 62), "\")");
                }
                if (!c8166uN3.d) {
                    StringBuilder sbN = AbstractC0094Ax.n("Sirf itna bolo: 'Thoda aur bolo, pehchan nahi paayi.' (Detail, sirf poochhne par: threshold ", str5, "%, confirm awaaz ", str6, "% tak chalti hai.)");
                    sbN.append(strE);
                    return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
                }
                C8434vN2 c8434vN2 = c8166uN3.g;
                if (!AbstractC2894ag3.b(c8166uN3.a, "Unknown") || AbstractC2894ag3.b(c8166uN3.b, str8)) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str6, "% tak.)", strE, AbstractC0094Ax.n("Sirf itna bolo: 'Pehchan nahi paayi.' (Detail, sirf poochhne par: best match ", str4, "%, chahiye ", str5, "%+, confirm awaaz ")), true);
                }
                if (c8434vN2 == null) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str4, "%).", strE, AbstractC0094Ax.n("Abhi bol rahe hain: ", c8166uN3.a, " (role: ", c8166uN3.b, ", match ")), true);
                }
                String str9 = c8166uN3.a;
                String str10 = c8434vN2.b;
                String str11 = c8166uN3.b;
                StringBuilder sbN2 = AbstractC0094Ax.n("Abhi bol rahe hain: ", str9, " ya ", str10, " — dono ki saved awaaz ek jaisi hai, isliye bharosa kam wala diya (role: ");
                AbstractC0707Gu0.p(sbN2, str11, ", match ", str4, "%).");
                sbN2.append(strE);
                return AbstractC0094Ax.r("success", "message", sbN2.toString(), true);
            }
            Gg3.i(objH);
            C9238yN2 c9238yN5 = C9238yN2.a;
            if (!C9238yN2.F()) {
                return AbstractC0094Ax.r("success", "message", "Voice Guardian abhi off hai.", true);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            byte[] bArr = C6536oI.X;
            if (bArr == null) {
                bArr = null;
            } else {
                long j2 = jCurrentTimeMillis2 - C6536oI.Y;
                if (0 > j2 || j2 > 10000) {
                    bArr = null;
                }
            }
            if (bArr != null) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C3350cO2 c3350cO2 = new C3350cO2(bArr, null);
                c3083bO2.R = this;
                c3083bO2.W = 1;
                objH = AbstractC5030if3.h(executorC8203uX, c3350cO2, c3083bO2);
                if (objH == xu) {
                    return xu;
                }
                c3618dO2 = this;
            } else {
                c3618dO2 = this;
                c7898tN2 = null;
            }
            if (c7898tN2 != null) {
                try {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("GUARD whose from=asked conf=" + AbstractC7055qD2.r(c7898tN2.h).toLowerCase(Locale.ROOT) + " score=" + String.format("%.2f", Arrays.copyOf(new Object[]{new Float(c7898tN2.c)}, 1)) + " speech=" + String.format("%.1f", Arrays.copyOf(new Object[]{new Float(c7898tN2.i)}, 1)) + "s");
                } catch (Throwable unused) {
                }
            }
            c9238yN2 = C9238yN2.a;
            c8166uN2L = C9238yN2.l();
            if (C9238yN2.v <= 0) {
                jCurrentTimeMillis = Long.MAX_VALUE;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - C9238yN2.v;
            }
            if (c7898tN2 != null) {
                z = c7898tN2.d;
                if (z) {
                    str = c7898tN2.a;
                } else {
                    str = "Unknown";
                }
                if (z) {
                    str2 = c7898tN2.b;
                } else {
                    str2 = "unknown";
                }
                c8166uN3 = new C8166uN2(str, str2, c7898tN2.c, true, c7898tN2.h, c7898tN2.i, c7898tN2.j);
                str8 = "unknown";
                str3 = null;
            } else {
                c3083bO2.R = c3618dO2;
                c3083bO2.S = c8166uN2L;
                c3083bO2.T = jCurrentTimeMillis;
                c3083bO2.W = 2;
                if (c9238yN2.u(3000L, c3083bO2) == xu) {
                    return xu;
                }
                c3618dO3 = c3618dO2;
                c8166uN2 = c8166uN2L;
                j = jCurrentTimeMillis;
                C9238yN2 c9238yN6 = C9238yN2.a;
                C8166uN2 c8166uN2L3 = C9238yN2.l();
                f = c8166uN2L3.f;
                z2 = false;
                if (f > 0.0f) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (c8166uN2.f >= 1.0f) {
                    z2 = true;
                }
                if (z3) {
                    str3 = null;
                } else {
                    str3 = null;
                }
                c8166uN3 = c8166uN2L3;
                c3618dO2 = c3618dO3;
            }
            float f3 = 100;
            str4 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(c8166uN3.c * f3)}, 1));
            C9238yN2 c9238yN7 = C9238yN2.a;
            str5 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C9238yN2.q * f3)}, 1));
            str6 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C9238yN2.A() * f3)}, 1));
            c3618dO2.getClass();
            arrayList = new ArrayList();
            strI = i();
            if (strI.length() <= 0) {
                strI = str3;
            }
            if (strI != null) {
                arrayList.add(strI);
            }
            nu1 = AbstractC4743hb3.e(C9238yN2.z(), C9238yN2.q);
            if (nu1 instanceof NU1) {
                obj = str3;
            } else {
                obj = nu1;
            }
            str7 = (String) obj;
            if (str7 != null) {
                arrayList.add(str7);
            }
            if (arrayList.isEmpty()) {
                strE = "";
            } else {
                strE = AbstractC6079mb1.e(" (Agar user pooche ki pehchan kyun nahi hoti, TABHI ek line me: \"", AbstractC6552oM.Q(arrayList, " ", null, null, null, 62), "\")");
            }
            if (!c8166uN3.d) {
                StringBuilder sbN3 = AbstractC0094Ax.n("Sirf itna bolo: 'Thoda aur bolo, pehchan nahi paayi.' (Detail, sirf poochhne par: threshold ", str5, "%, confirm awaaz ", str6, "% tak chalti hai.)");
                sbN3.append(strE);
                return AbstractC0094Ax.r("success", "message", sbN3.toString(), true);
            }
            C8434vN2 c8434vN3 = c8166uN3.g;
            if (AbstractC2894ag3.b(c8166uN3.a, "Unknown")) {
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str6, "% tak.)", strE, AbstractC0094Ax.n("Sirf itna bolo: 'Pehchan nahi paayi.' (Detail, sirf poochhne par: best match ", str4, "%, chahiye ", str5, "%+, confirm awaaz ")), true);
            nu1 = AbstractC4743hb3.e(C9238yN2.z(), C9238yN2.q);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        c7898tN2 = (C7898tN2) objH;
        if (c7898tN2 != null) {
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("GUARD whose from=asked conf=" + AbstractC7055qD2.r(c7898tN2.h).toLowerCase(Locale.ROOT) + " score=" + String.format("%.2f", Arrays.copyOf(new Object[]{new Float(c7898tN2.c)}, 1)) + " speech=" + String.format("%.1f", Arrays.copyOf(new Object[]{new Float(c7898tN2.i)}, 1)) + "s");
        }
        c9238yN2 = C9238yN2.a;
        c8166uN2L = C9238yN2.l();
        if (C9238yN2.v <= 0) {
            jCurrentTimeMillis = Long.MAX_VALUE;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - C9238yN2.v;
        }
        if (c7898tN2 != null) {
            z = c7898tN2.d;
            if (z) {
                str = c7898tN2.a;
            } else {
                str = "Unknown";
            }
            if (z) {
                str2 = c7898tN2.b;
            } else {
                str2 = "unknown";
            }
            c8166uN3 = new C8166uN2(str, str2, c7898tN2.c, true, c7898tN2.h, c7898tN2.i, c7898tN2.j);
            str8 = "unknown";
            str3 = null;
        } else {
            c3083bO2.R = c3618dO2;
            c3083bO2.S = c8166uN2L;
            c3083bO2.T = jCurrentTimeMillis;
            c3083bO2.W = 2;
            if (c9238yN2.u(3000L, c3083bO2) == xu) {
                return xu;
            }
            c3618dO3 = c3618dO2;
            c8166uN2 = c8166uN2L;
            j = jCurrentTimeMillis;
            C9238yN2 c9238yN8 = C9238yN2.a;
            C8166uN2 c8166uN2L4 = C9238yN2.l();
            f = c8166uN2L4.f;
            z2 = false;
            if (f > 0.0f) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (c8166uN2.f >= 1.0f) {
                z2 = true;
            }
            if (z3) {
                str3 = null;
            } else {
                str3 = null;
            }
            c8166uN3 = c8166uN2L4;
            c3618dO2 = c3618dO3;
        }
        float f4 = 100;
        str4 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(c8166uN3.c * f4)}, 1));
        C9238yN2 c9238yN9 = C9238yN2.a;
        str5 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C9238yN2.q * f4)}, 1));
        str6 = String.format("%.0f", Arrays.copyOf(new Object[]{new Float(C9238yN2.A() * f4)}, 1));
        c3618dO2.getClass();
        arrayList = new ArrayList();
        strI = i();
        if (strI.length() <= 0) {
            strI = str3;
        }
        if (strI != null) {
            arrayList.add(strI);
        }
        if (nu1 instanceof NU1) {
            obj = str3;
        } else {
            obj = nu1;
        }
        str7 = (String) obj;
        if (str7 != null) {
            arrayList.add(str7);
        }
        if (arrayList.isEmpty()) {
            strE = "";
        } else {
            strE = AbstractC6079mb1.e(" (Agar user pooche ki pehchan kyun nahi hoti, TABHI ek line me: \"", AbstractC6552oM.Q(arrayList, " ", null, null, null, 62), "\")");
        }
        if (!c8166uN3.d) {
            StringBuilder sbN4 = AbstractC0094Ax.n("Sirf itna bolo: 'Thoda aur bolo, pehchan nahi paayi.' (Detail, sirf poochhne par: threshold ", str5, "%, confirm awaaz ", str6, "% tak chalti hai.)");
            sbN4.append(strE);
            return AbstractC0094Ax.r("success", "message", sbN4.toString(), true);
        }
        C8434vN2 c8434vN4 = c8166uN3.g;
        if (AbstractC2894ag3.b(c8166uN3.a, "Unknown")) {
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str6, "% tak.)", strE, AbstractC0094Ax.n("Sirf itna bolo: 'Pehchan nahi paayi.' (Detail, sirf poochhne par: best match ", str4, "%, chahiye ", str5, "%+, confirm awaaz ")), true);
    }
}
