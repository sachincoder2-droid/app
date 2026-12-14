package defpackage;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class HS1 implements InterfaceC3035bC2 {
    public final Context a;
    public final List b = AbstractC6820pM.i("ask_my_pc", "call_my_pc", "duet_call_pc", "end_pc_call", "control_my_pc", "pc_job_status", "stop_pc_job", "send_file_to_pc");

    public HS1(Context context) {
        this.a = context;
    }

    public static JSONObject d(String str) throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str.equals("duet") ? "Duet pehle se chal raha hai (ya lag raha hai) — dobara mat lagao. Bas PC wali Maya se baat karti raho." : "PC se call pehle se chal rahi hai (ya lag rahi hai) — dobara mat lagao.", false);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR.put("_reason", "nothing_to_do");
        }
        return jSONObjectR;
    }

    public static JSONObject f(String str) throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str.concat(" nahi laga payi — PC se relay connection hi nahi hai. PC pe Maya ya link agent chalu karo aur dono devices ka internet check karo."), false);
        if (!AbstractC8011tn2.o("unreachable")) {
            jSONObjectR.put("_reason", "unreachable");
        }
        return jSONObjectR;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:119:0x0284  */
    /* JADX WARN: Code duplicated, block: B:122:0x028e  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:139:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:141:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:147:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:149:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:150:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:159:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:162:0x0306  */
    /* JADX WARN: Code duplicated, block: B:163:0x0309  */
    /* JADX WARN: Code duplicated, block: B:206:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:209:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:211:0x03be  */
    /* JADX WARN: Code duplicated, block: B:213:0x03cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:214:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:220:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:222:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:224:0x0405  */
    /* JADX WARN: Code duplicated, block: B:226:0x0409  */
    /* JADX WARN: Code duplicated, block: B:228:0x0425  */
    /* JADX WARN: Code duplicated, block: B:231:0x042b  */
    /* JADX WARN: Code duplicated, block: B:233:0x043d  */
    /* JADX WARN: Code duplicated, block: B:237:0x0459  */
    /* JADX WARN: Code duplicated, block: B:238:0x045e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0462  */
    /* JADX WARN: Code duplicated, block: B:242:0x046f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x0471  */
    /* JADX WARN: Code duplicated, block: B:246:0x0485  */
    /* JADX WARN: Code duplicated, block: B:247:0x048a  */
    /* JADX WARN: Code duplicated, block: B:248:0x0496  */
    /* JADX WARN: Code duplicated, block: B:250:0x049d  */
    /* JADX WARN: Code duplicated, block: B:252:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:254:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:255:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:257:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:260:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:261:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:263:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:266:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:268:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:276:0x0524 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:277:0x0525 A[PHI: r3
  0x0525: PHI (r3v52 java.lang.Object) = (r3v51 java.lang.Object), (r3v1 java.lang.Object) binds: [B:275:0x0522, B:16:0x0071] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:278:0x02c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:? A[LOOP:0: B:131:0x02ad->B:280:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:? A[LOOP:1: B:120:0x0288->B:283:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0130  */
    /* JADX WARN: Code duplicated, block: B:48:0x013a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0152 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x015b  */
    /* JADX WARN: Code duplicated, block: B:55:0x015e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:60:0x0173  */
    /* JADX WARN: Code duplicated, block: B:61:0x017c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01da  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0207  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        GS1 gs1;
        NR1 nr1J;
        String str2;
        boolean z;
        HS1 hs1;
        NR1 nr1;
        boolean z2;
        Object objK;
        HS1 hs2;
        HS1 hs3;
        NR1 nr2;
        HS1 hs4;
        NR1 nr3;
        String strJ;
        String str3;
        JSONObject jSONObjectR;
        int iOrdinal;
        String str4;
        int iOrdinal2;
        String strConcat;
        String lowerCase;
        List list;
        Iterator it;
        int i;
        int iC;
        boolean z3;
        int iC2;
        String str5;
        JSONObject jSONObjectR2;
        List list2;
        Iterator it2;
        Object objF;
        AbstractC8058tz1 abstractC8058tz1;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        int iOrdinal3;
        String str6;
        JSONObject jSONObjectR5;
        String strV0;
        C9185yA1 c9185yA1;
        String strE;
        JSONObject jSONObjectR6;
        String str7;
        if (interfaceC4174fU instanceof GS1) {
            gs1 = (GS1) interfaceC4174fU;
            int i2 = gs1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gs1.V = i2 - Integer.MIN_VALUE;
            } else {
                gs1 = new GS1(this, interfaceC4174fU);
            }
        } else {
            gs1 = new GS1(this, interfaceC4174fU);
        }
        GS1 gs2 = gs1;
        Object objB = gs2.T;
        XU xu = XU.O;
        int i3 = gs2.V;
        C4100fB1 c4100fB1 = C4100fB1.a;
        String str8 = "";
        String str9 = "unreachable";
        switch (i3) {
            case 0:
                Gg3.i(objB);
                if (!C5124j2.f.l(this.a).i()) {
                    return AbstractC0094Ax.r("success", "message", "Abhi PC se phone link nahi hai. Maya account se dono devices link karo.", false);
                }
                nr1J = NR1.e0.j(this.a);
                switch (str.hashCode()) {
                    case -1235093938:
                        str2 = "_reason";
                        z = false;
                        if (str.equals("stop_pc_job")) {
                            gs2.R = this;
                            gs2.S = nr1J;
                            gs2.V = 7;
                            if (e(nr1J, gs2) == xu) {
                                return xu;
                            }
                            hs1 = this;
                            nr1 = nr1J;
                            Context context = hs1.a;
                            gs2.R = null;
                            gs2.S = null;
                            gs2.V = 8;
                            objB = c4100fB1.d(context, nr1, gs2);
                            if (objB == xu) {
                                return xu;
                            }
                            return objB;
                        }
                        strJ = AbstractC0094Ax.j("question", jSONObject);
                        if (strJ.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put(str2, "needs_input");
                            }
                            return jSONObjectR;
                        }
                        gs2.R = nr1J;
                        gs2.S = strJ;
                        gs2.V = 10;
                        if (e(nr1J, gs2) == xu) {
                            return xu;
                        }
                        str3 = strJ;
                        gs2.R = c4100fB1;
                        gs2.S = null;
                        gs2.V = 11;
                        str9 = str9;
                        objF = nr1J.f(str3, "pc", 45000L, gs2);
                        if (objF == xu) {
                            return xu;
                        }
                        abstractC8058tz1 = (AbstractC8058tz1) objF;
                        c4100fB1.getClass();
                        if (abstractC8058tz1 instanceof C6451nz1) {
                            str7 = ((C6451nz1) abstractC8058tz1).a;
                            if (AbstractC8011tn2.o(str7)) {
                                str7 = "PC ne jawab me kuch nahi likha.";
                            }
                            return AbstractC0094Ax.r("success", "message", str7, true);
                        }
                        if (abstractC8058tz1 instanceof C7255qz1) {
                            C7255qz1 c7255qz1 = (C7255qz1) abstractC8058tz1;
                            strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz1.a).toString(), '.', ' ');
                            if (AbstractC8011tn2.o(strV0)) {
                                strV0 = "(PC ne koi line nahi bheji)";
                            }
                            c9185yA1 = c7255qz1.b;
                            if (c9185yA1 != null || (strE = AbstractC6079mb1.e(" (", C4100fB1.a(c9185yA1, System.currentTimeMillis()), ")")) == null) {
                                strE = "";
                            }
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put(str2, "unverified");
                            return jSONObjectR6;
                        }
                        if (abstractC8058tz1 instanceof C6719oz1) {
                            C6719oz1 c6719oz1 = (C6719oz1) abstractC8058tz1;
                            iOrdinal3 = c6719oz1.b.ordinal();
                            str6 = c6719oz1.a;
                            if (iOrdinal3 != 2) {
                                if (AbstractC8011tn2.o(str6)) {
                                    str6 = "PC pe kaam poora ho gaya.";
                                }
                                return AbstractC0094Ax.r("success", "message", str6, true);
                            }
                            if (iOrdinal3 != 4) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put(str2, "error");
                            return jSONObjectR5;
                        }
                        if (abstractC8058tz1 instanceof C6987pz1) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                        }
                        if (abstractC8058tz1 instanceof C7790sz1) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                            if (AbstractC8011tn2.o(str9)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put(str2, str9);
                            return jSONObjectR4;
                        }
                        if (abstractC8058tz1 instanceof C7522rz1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                        if (AbstractC8011tn2.o(r8)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str2, "pc_timeout");
                        return jSONObjectR3;
                    case -1199777077:
                        str2 = "_reason";
                        z = false;
                        if (str.equals("send_file_to_pc")) {
                            Context context2 = this.a;
                            gs2.V = 9;
                            objB = c4100fB1.b(context2, jSONObject, gs2);
                            return objB == xu ? xu : objB;
                        }
                        strJ = AbstractC0094Ax.j("question", jSONObject);
                        if (strJ.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put(str2, "needs_input");
                            }
                            return jSONObjectR;
                        }
                        gs2.R = nr1J;
                        gs2.S = strJ;
                        gs2.V = 10;
                        if (e(nr1J, gs2) == xu) {
                            return xu;
                        }
                        str3 = strJ;
                        gs2.R = c4100fB1;
                        gs2.S = null;
                        gs2.V = 11;
                        str9 = str9;
                        objF = nr1J.f(str3, "pc", 45000L, gs2);
                        if (objF == xu) {
                            return xu;
                        }
                        abstractC8058tz1 = (AbstractC8058tz1) objF;
                        c4100fB1.getClass();
                        if (abstractC8058tz1 instanceof C6451nz1) {
                            str7 = ((C6451nz1) abstractC8058tz1).a;
                            if (AbstractC8011tn2.o(str7)) {
                                str7 = "PC ne jawab me kuch nahi likha.";
                            }
                            return AbstractC0094Ax.r("success", "message", str7, true);
                        }
                        if (abstractC8058tz1 instanceof C7255qz1) {
                            C7255qz1 c7255qz2 = (C7255qz1) abstractC8058tz1;
                            strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz2.a).toString(), '.', ' ');
                            if (AbstractC8011tn2.o(strV0)) {
                                strV0 = "(PC ne koi line nahi bheji)";
                            }
                            c9185yA1 = c7255qz2.b;
                            if (c9185yA1 != null) {
                                strE = "";
                            } else {
                                strE = "";
                            }
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put(str2, "unverified");
                            return jSONObjectR6;
                        }
                        if (abstractC8058tz1 instanceof C6719oz1) {
                            C6719oz1 c6719oz2 = (C6719oz1) abstractC8058tz1;
                            iOrdinal3 = c6719oz2.b.ordinal();
                            str6 = c6719oz2.a;
                            if (iOrdinal3 != 2) {
                                if (AbstractC8011tn2.o(str6)) {
                                    str6 = "PC pe kaam poora ho gaya.";
                                }
                                return AbstractC0094Ax.r("success", "message", str6, true);
                            }
                            if (iOrdinal3 != 4) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put(str2, "error");
                            return jSONObjectR5;
                        }
                        if (abstractC8058tz1 instanceof C6987pz1) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                        }
                        if (abstractC8058tz1 instanceof C7790sz1) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                            if (AbstractC8011tn2.o(str9)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put(str2, str9);
                            return jSONObjectR4;
                        }
                        if (abstractC8058tz1 instanceof C7522rz1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                        if (AbstractC8011tn2.o(r8)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str2, "pc_timeout");
                        return jSONObjectR3;
                    case 2558406:
                        str2 = "_reason";
                        z = false;
                        if (str.equals("end_pc_call")) {
                            boolean z4 = (nr1J.B instanceof C0922Iw) || nr1J.p();
                            nr1J.l("hangup");
                            if (z4) {
                                return AbstractC0094Ax.r("success", "message", "Call kaat di.", true);
                            }
                            JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "PC se koi call chalu hi nahi thi.", false);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put(str2, "nothing_to_do");
                            return jSONObjectR7;
                        }
                        strJ = AbstractC0094Ax.j("question", jSONObject);
                        if (strJ.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put(str2, "needs_input");
                            }
                            return jSONObjectR;
                        }
                        gs2.R = nr1J;
                        gs2.S = strJ;
                        gs2.V = 10;
                        if (e(nr1J, gs2) == xu) {
                            return xu;
                        }
                        str3 = strJ;
                        gs2.R = c4100fB1;
                        gs2.S = null;
                        gs2.V = 11;
                        str9 = str9;
                        objF = nr1J.f(str3, "pc", 45000L, gs2);
                        if (objF == xu) {
                            return xu;
                        }
                        abstractC8058tz1 = (AbstractC8058tz1) objF;
                        c4100fB1.getClass();
                        if (abstractC8058tz1 instanceof C6451nz1) {
                            str7 = ((C6451nz1) abstractC8058tz1).a;
                            if (AbstractC8011tn2.o(str7)) {
                                str7 = "PC ne jawab me kuch nahi likha.";
                            }
                            return AbstractC0094Ax.r("success", "message", str7, true);
                        }
                        if (abstractC8058tz1 instanceof C7255qz1) {
                            C7255qz1 c7255qz3 = (C7255qz1) abstractC8058tz1;
                            strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz3.a).toString(), '.', ' ');
                            if (AbstractC8011tn2.o(strV0)) {
                                strV0 = "(PC ne koi line nahi bheji)";
                            }
                            c9185yA1 = c7255qz3.b;
                            if (c9185yA1 != null) {
                                strE = "";
                            } else {
                                strE = "";
                            }
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put(str2, "unverified");
                            return jSONObjectR6;
                        }
                        if (abstractC8058tz1 instanceof C6719oz1) {
                            C6719oz1 c6719oz3 = (C6719oz1) abstractC8058tz1;
                            iOrdinal3 = c6719oz3.b.ordinal();
                            str6 = c6719oz3.a;
                            if (iOrdinal3 != 2) {
                                if (AbstractC8011tn2.o(str6)) {
                                    str6 = "PC pe kaam poora ho gaya.";
                                }
                                return AbstractC0094Ax.r("success", "message", str6, true);
                            }
                            if (iOrdinal3 != 4) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put(str2, "error");
                            return jSONObjectR5;
                        }
                        if (abstractC8058tz1 instanceof C6987pz1) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                        }
                        if (abstractC8058tz1 instanceof C7790sz1) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                            if (AbstractC8011tn2.o(str9)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put(str2, str9);
                            return jSONObjectR4;
                        }
                        if (abstractC8058tz1 instanceof C7522rz1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                        if (AbstractC8011tn2.o(r8)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str2, "pc_timeout");
                        return jSONObjectR3;
                    case 879367296:
                        str2 = "_reason";
                        z = false;
                        if (str.equals("pc_job_status")) {
                            Context context3 = this.a;
                            gs2.V = 6;
                            objB = c4100fB1.c(context3, gs2);
                            return objB == xu ? xu : objB;
                        }
                        strJ = AbstractC0094Ax.j("question", jSONObject);
                        if (strJ.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put(str2, "needs_input");
                            }
                            return jSONObjectR;
                        }
                        gs2.R = nr1J;
                        gs2.S = strJ;
                        gs2.V = 10;
                        if (e(nr1J, gs2) == xu) {
                            return xu;
                        }
                        str3 = strJ;
                        gs2.R = c4100fB1;
                        gs2.S = null;
                        gs2.V = 11;
                        str9 = str9;
                        objF = nr1J.f(str3, "pc", 45000L, gs2);
                        if (objF == xu) {
                            return xu;
                        }
                        abstractC8058tz1 = (AbstractC8058tz1) objF;
                        c4100fB1.getClass();
                        if (abstractC8058tz1 instanceof C6451nz1) {
                            str7 = ((C6451nz1) abstractC8058tz1).a;
                            if (AbstractC8011tn2.o(str7)) {
                                str7 = "PC ne jawab me kuch nahi likha.";
                            }
                            return AbstractC0094Ax.r("success", "message", str7, true);
                        }
                        if (abstractC8058tz1 instanceof C7255qz1) {
                            C7255qz1 c7255qz4 = (C7255qz1) abstractC8058tz1;
                            strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz4.a).toString(), '.', ' ');
                            if (AbstractC8011tn2.o(strV0)) {
                                strV0 = "(PC ne koi line nahi bheji)";
                            }
                            c9185yA1 = c7255qz4.b;
                            if (c9185yA1 != null) {
                                strE = "";
                            } else {
                                strE = "";
                            }
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put(str2, "unverified");
                            return jSONObjectR6;
                        }
                        if (abstractC8058tz1 instanceof C6719oz1) {
                            C6719oz1 c6719oz4 = (C6719oz1) abstractC8058tz1;
                            iOrdinal3 = c6719oz4.b.ordinal();
                            str6 = c6719oz4.a;
                            if (iOrdinal3 != 2) {
                                if (AbstractC8011tn2.o(str6)) {
                                    str6 = "PC pe kaam poora ho gaya.";
                                }
                                return AbstractC0094Ax.r("success", "message", str6, true);
                            }
                            if (iOrdinal3 != 4) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put(str2, "error");
                            return jSONObjectR5;
                        }
                        if (abstractC8058tz1 instanceof C6987pz1) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                        }
                        if (abstractC8058tz1 instanceof C7790sz1) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                            if (AbstractC8011tn2.o(str9)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put(str2, str9);
                            return jSONObjectR4;
                        }
                        if (abstractC8058tz1 instanceof C7522rz1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                        if (AbstractC8011tn2.o(r8)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str2, "pc_timeout");
                        return jSONObjectR3;
                    case 1221592068:
                        if (str.equals("control_my_pc")) {
                            String strJ2 = AbstractC0094Ax.j("action", jSONObject);
                            if (strJ2.length() == 0) {
                                JSONObject jSONObjectR8 = AbstractC0094Ax.r("success", "message", "PC pe kya karna hai? Action batao.", false);
                                if (!AbstractC8011tn2.o("needs_input")) {
                                    jSONObjectR8.put("_reason", "needs_input");
                                }
                                return jSONObjectR8;
                            }
                            z2 = false;
                            JSONObject jSONObject2 = new JSONObject();
                            String strOptString = jSONObject.optString("level");
                            if (!(!AbstractC8011tn2.o(strOptString))) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                jSONObject2.put("level", strOptString);
                            }
                            gs2.R = this;
                            gs2.V = 5;
                            objK = nr1J.k(strJ2, jSONObject2, 40000L, gs2);
                            if (objK == xu) {
                                return xu;
                            }
                            hs2 = this;
                            strConcat = (String) objK;
                            hs2.getClass();
                            List list3 = AbstractC7381rS1.a;
                            lowerCase = strConcat.toLowerCase(Locale.ROOT);
                            list = AbstractC7381rS1.a;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        list2 = AbstractC7381rS1.b;
                                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                            it2 = list2.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    i = 1;
                                                } else if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), z2)) {
                                                    i = 2;
                                                }
                                            }
                                        } else {
                                            i = 1;
                                        }
                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it.next(), z2)) {
                                        i = 3;
                                    }
                                }
                            } else {
                                list2 = AbstractC7381rS1.b;
                                if (list2 instanceof Collection) {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            i = 1;
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), z2)) {
                                            i = 2;
                                        }
                                    }
                                } else {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            i = 1;
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), z2)) {
                                            i = 2;
                                        }
                                    }
                                }
                            }
                            iC = AbstractC0094Ax.C(i);
                            if (iC != 0) {
                                if (iC != 1) {
                                    strConcat = strConcat.concat(" PC pe Maya ya link agent chalu hai aur dono devices net pe hain — ye check karo.");
                                } else {
                                    if (iC == 2) {
                                        throw new C6288nN();
                                    }
                                    strConcat = strConcat.concat(" Ho sakta hai PC busy ho ya so gaya ho. Boss ko yahi batao; khud se dobara mat chalao, Boss kahe tabhi.");
                                }
                            }
                            if (i == 1) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            List list4 = AbstractC7381rS1.a;
                            iC2 = AbstractC0094Ax.C(i);
                            if (iC2 != 0) {
                                if (iC2 != 1) {
                                    str8 = str9;
                                } else {
                                    if (iC2 == 2) {
                                        throw new C6288nN();
                                    }
                                    str8 = "pc_timeout";
                                }
                            }
                            if (str8.length() > 0) {
                                str5 = str8;
                            } else {
                                str5 = null;
                            }
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", strConcat, z3);
                            if (str5 != null && !AbstractC8011tn2.o(str5)) {
                                jSONObjectR2.put("_reason", str5);
                            }
                            return jSONObjectR2;
                        }
                        str2 = "_reason";
                        z = false;
                        strJ = AbstractC0094Ax.j("question", jSONObject);
                        if (strJ.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put(str2, "needs_input");
                            }
                            return jSONObjectR;
                        }
                        gs2.R = nr1J;
                        gs2.S = strJ;
                        gs2.V = 10;
                        if (e(nr1J, gs2) == xu) {
                            return xu;
                        }
                        str3 = strJ;
                        gs2.R = c4100fB1;
                        gs2.S = null;
                        gs2.V = 11;
                        str9 = str9;
                        objF = nr1J.f(str3, "pc", 45000L, gs2);
                        if (objF == xu) {
                            return xu;
                        }
                        abstractC8058tz1 = (AbstractC8058tz1) objF;
                        c4100fB1.getClass();
                        if (abstractC8058tz1 instanceof C6451nz1) {
                            str7 = ((C6451nz1) abstractC8058tz1).a;
                            if (AbstractC8011tn2.o(str7)) {
                                str7 = "PC ne jawab me kuch nahi likha.";
                            }
                            return AbstractC0094Ax.r("success", "message", str7, true);
                        }
                        if (abstractC8058tz1 instanceof C7255qz1) {
                            C7255qz1 c7255qz5 = (C7255qz1) abstractC8058tz1;
                            strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz5.a).toString(), '.', ' ');
                            if (AbstractC8011tn2.o(strV0)) {
                                strV0 = "(PC ne koi line nahi bheji)";
                            }
                            c9185yA1 = c7255qz5.b;
                            if (c9185yA1 != null) {
                                strE = "";
                            } else {
                                strE = "";
                            }
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put(str2, "unverified");
                            return jSONObjectR6;
                        }
                        if (abstractC8058tz1 instanceof C6719oz1) {
                            C6719oz1 c6719oz5 = (C6719oz1) abstractC8058tz1;
                            iOrdinal3 = c6719oz5.b.ordinal();
                            str6 = c6719oz5.a;
                            if (iOrdinal3 != 2) {
                                if (AbstractC8011tn2.o(str6)) {
                                    str6 = "PC pe kaam poora ho gaya.";
                                }
                                return AbstractC0094Ax.r("success", "message", str6, true);
                            }
                            if (iOrdinal3 != 4) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put(str2, "error");
                            return jSONObjectR5;
                        }
                        if (abstractC8058tz1 instanceof C6987pz1) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                        }
                        if (abstractC8058tz1 instanceof C7790sz1) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                            if (AbstractC8011tn2.o(str9)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put(str2, str9);
                            return jSONObjectR4;
                        }
                        if (abstractC8058tz1 instanceof C7522rz1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                        if (AbstractC8011tn2.o(r8)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str2, "pc_timeout");
                        return jSONObjectR3;
                    case 1260999477:
                        if (str.equals("duet_call_pc")) {
                            gs2.R = this;
                            gs2.S = nr1J;
                            gs2.V = 3;
                            objB = e(nr1J, gs2);
                            if (objB == xu) {
                                return xu;
                            }
                            hs3 = this;
                            nr2 = nr1J;
                            if (!((Boolean) objB).booleanValue()) {
                                hs3.getClass();
                                return f("Duet");
                            }
                            gs2.R = hs3;
                            gs2.S = nr2;
                            gs2.V = 4;
                            nr2.getClass();
                            objB = AbstractC5030if3.h(nr2.z, new C7913tR1(null, nr2, "duet"), gs2);
                            if (objB == xu) {
                                return xu;
                            }
                            iOrdinal2 = ((EnumC1400Nl2) objB).ordinal();
                            if (iOrdinal2 == 0) {
                                return AbstractC0094Ax.r("success", "message", "Duet laga rahi hoon — main aur PC wali Maya baat karenge, tum suno aur beech me bol dena. Rokne ke liye 'call kaat do' bolna.", true);
                            }
                            if (iOrdinal2 == 1) {
                                hs3.getClass();
                                return d("duet");
                            }
                            if (iOrdinal2 == 2) {
                                return AbstractC0094Ax.r("success", "message", "Isi call ko duet bana rahi hoon — ab main aur PC wali Maya baat karenge, tum beech me bol sakte ho.", true);
                            }
                            if (iOrdinal2 != 3) {
                                throw new C6288nN();
                            }
                            String strR = nr2.r();
                            str4 = strR.length() != 0 ? strR : "call";
                            hs3.getClass();
                            return d(str4);
                        }
                        str2 = "_reason";
                        z = false;
                        strJ = AbstractC0094Ax.j("question", jSONObject);
                        if (strJ.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put(str2, "needs_input");
                            }
                            return jSONObjectR;
                        }
                        gs2.R = nr1J;
                        gs2.S = strJ;
                        gs2.V = 10;
                        if (e(nr1J, gs2) == xu) {
                            return xu;
                        }
                        str3 = strJ;
                        gs2.R = c4100fB1;
                        gs2.S = null;
                        gs2.V = 11;
                        str9 = str9;
                        objF = nr1J.f(str3, "pc", 45000L, gs2);
                        if (objF == xu) {
                            return xu;
                        }
                        abstractC8058tz1 = (AbstractC8058tz1) objF;
                        c4100fB1.getClass();
                        if (abstractC8058tz1 instanceof C6451nz1) {
                            str7 = ((C6451nz1) abstractC8058tz1).a;
                            if (AbstractC8011tn2.o(str7)) {
                                str7 = "PC ne jawab me kuch nahi likha.";
                            }
                            return AbstractC0094Ax.r("success", "message", str7, true);
                        }
                        if (abstractC8058tz1 instanceof C7255qz1) {
                            C7255qz1 c7255qz6 = (C7255qz1) abstractC8058tz1;
                            strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz6.a).toString(), '.', ' ');
                            if (AbstractC8011tn2.o(strV0)) {
                                strV0 = "(PC ne koi line nahi bheji)";
                            }
                            c9185yA1 = c7255qz6.b;
                            if (c9185yA1 != null) {
                                strE = "";
                            } else {
                                strE = "";
                            }
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put(str2, "unverified");
                            return jSONObjectR6;
                        }
                        if (abstractC8058tz1 instanceof C6719oz1) {
                            C6719oz1 c6719oz6 = (C6719oz1) abstractC8058tz1;
                            iOrdinal3 = c6719oz6.b.ordinal();
                            str6 = c6719oz6.a;
                            if (iOrdinal3 != 2) {
                                if (AbstractC8011tn2.o(str6)) {
                                    str6 = "PC pe kaam poora ho gaya.";
                                }
                                return AbstractC0094Ax.r("success", "message", str6, true);
                            }
                            if (iOrdinal3 != 4) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put(str2, "error");
                            return jSONObjectR5;
                        }
                        if (abstractC8058tz1 instanceof C6987pz1) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                        }
                        if (abstractC8058tz1 instanceof C7790sz1) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                            if (AbstractC8011tn2.o(str9)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put(str2, str9);
                            return jSONObjectR4;
                        }
                        if (abstractC8058tz1 instanceof C7522rz1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                        if (AbstractC8011tn2.o(r8)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str2, "pc_timeout");
                        return jSONObjectR3;
                    case 1925813317:
                        if (str.equals("call_my_pc")) {
                            if ((nr1J.B instanceof C0922Iw) && nr1J.r().equals("duet")) {
                                return d("duet");
                            }
                            gs2.R = this;
                            gs2.S = nr1J;
                            gs2.V = 1;
                            objB = e(nr1J, gs2);
                            if (objB == xu) {
                                return xu;
                            }
                            hs4 = this;
                            nr3 = nr1J;
                            if (!((Boolean) objB).booleanValue()) {
                                hs4.getClass();
                                return f("Call");
                            }
                            gs2.R = hs4;
                            gs2.S = nr3;
                            gs2.V = 2;
                            nr3.getClass();
                            objB = AbstractC5030if3.h(nr3.z, new C7913tR1(null, nr3, "call"), gs2);
                            if (objB == xu) {
                                return xu;
                            }
                            iOrdinal = ((EnumC1400Nl2) objB).ordinal();
                            if (iOrdinal == 0) {
                                return AbstractC0094Ax.r("success", "message", "PC pe call laga rahi hoon — agar PC wali Maya band hai to wo start ho rahi hai, thoda ruko, ju jaayegi. Ju jaaye to seedhe baat karna.", true);
                            }
                            if (iOrdinal == 1) {
                                hs4.getClass();
                                return d("call");
                            }
                            String strR2 = nr3.r();
                            str4 = strR2.length() != 0 ? strR2 : "call";
                            hs4.getClass();
                            return d(str4);
                        }
                        str2 = "_reason";
                        z = false;
                        strJ = AbstractC0094Ax.j("question", jSONObject);
                        if (strJ.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put(str2, "needs_input");
                            }
                            return jSONObjectR;
                        }
                        gs2.R = nr1J;
                        gs2.S = strJ;
                        gs2.V = 10;
                        if (e(nr1J, gs2) == xu) {
                            return xu;
                        }
                        str3 = strJ;
                        gs2.R = c4100fB1;
                        gs2.S = null;
                        gs2.V = 11;
                        str9 = str9;
                        objF = nr1J.f(str3, "pc", 45000L, gs2);
                        if (objF == xu) {
                            return xu;
                        }
                        abstractC8058tz1 = (AbstractC8058tz1) objF;
                        c4100fB1.getClass();
                        if (abstractC8058tz1 instanceof C6451nz1) {
                            str7 = ((C6451nz1) abstractC8058tz1).a;
                            if (AbstractC8011tn2.o(str7)) {
                                str7 = "PC ne jawab me kuch nahi likha.";
                            }
                            return AbstractC0094Ax.r("success", "message", str7, true);
                        }
                        if (abstractC8058tz1 instanceof C7255qz1) {
                            C7255qz1 c7255qz7 = (C7255qz1) abstractC8058tz1;
                            strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz7.a).toString(), '.', ' ');
                            if (AbstractC8011tn2.o(strV0)) {
                                strV0 = "(PC ne koi line nahi bheji)";
                            }
                            c9185yA1 = c7255qz7.b;
                            if (c9185yA1 != null) {
                                strE = "";
                            } else {
                                strE = "";
                            }
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put(str2, "unverified");
                            return jSONObjectR6;
                        }
                        if (abstractC8058tz1 instanceof C6719oz1) {
                            C6719oz1 c6719oz7 = (C6719oz1) abstractC8058tz1;
                            iOrdinal3 = c6719oz7.b.ordinal();
                            str6 = c6719oz7.a;
                            if (iOrdinal3 != 2) {
                                if (AbstractC8011tn2.o(str6)) {
                                    str6 = "PC pe kaam poora ho gaya.";
                                }
                                return AbstractC0094Ax.r("success", "message", str6, true);
                            }
                            if (iOrdinal3 != 4) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put(str2, "error");
                            return jSONObjectR5;
                        }
                        if (abstractC8058tz1 instanceof C6987pz1) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                        }
                        if (abstractC8058tz1 instanceof C7790sz1) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                            if (AbstractC8011tn2.o(str9)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put(str2, str9);
                            return jSONObjectR4;
                        }
                        if (abstractC8058tz1 instanceof C7522rz1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                        if (AbstractC8011tn2.o(r8)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str2, "pc_timeout");
                        return jSONObjectR3;
                    default:
                        str2 = "_reason";
                        z = false;
                        strJ = AbstractC0094Ax.j("question", jSONObject);
                        if (strJ.length() == 0) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "PC se kya poochhun? Sawaal batao.", z);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put(str2, "needs_input");
                            }
                            return jSONObjectR;
                        }
                        gs2.R = nr1J;
                        gs2.S = strJ;
                        gs2.V = 10;
                        if (e(nr1J, gs2) == xu) {
                            return xu;
                        }
                        str3 = strJ;
                        gs2.R = c4100fB1;
                        gs2.S = null;
                        gs2.V = 11;
                        str9 = str9;
                        objF = nr1J.f(str3, "pc", 45000L, gs2);
                        if (objF == xu) {
                            return xu;
                        }
                        abstractC8058tz1 = (AbstractC8058tz1) objF;
                        c4100fB1.getClass();
                        if (abstractC8058tz1 instanceof C6451nz1) {
                            str7 = ((C6451nz1) abstractC8058tz1).a;
                            if (AbstractC8011tn2.o(str7)) {
                                str7 = "PC ne jawab me kuch nahi likha.";
                            }
                            return AbstractC0094Ax.r("success", "message", str7, true);
                        }
                        if (abstractC8058tz1 instanceof C7255qz1) {
                            C7255qz1 c7255qz8 = (C7255qz1) abstractC8058tz1;
                            strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz8.a).toString(), '.', ' ');
                            if (AbstractC8011tn2.o(strV0)) {
                                strV0 = "(PC ne koi line nahi bheji)";
                            }
                            c9185yA1 = c7255qz8.b;
                            if (c9185yA1 != null) {
                                strE = "";
                            } else {
                                strE = "";
                            }
                            jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put(str2, "unverified");
                            return jSONObjectR6;
                        }
                        if (abstractC8058tz1 instanceof C6719oz1) {
                            C6719oz1 c6719oz8 = (C6719oz1) abstractC8058tz1;
                            iOrdinal3 = c6719oz8.b.ordinal();
                            str6 = c6719oz8.a;
                            if (iOrdinal3 != 2) {
                                if (AbstractC8011tn2.o(str6)) {
                                    str6 = "PC pe kaam poora ho gaya.";
                                }
                                return AbstractC0094Ax.r("success", "message", str6, true);
                            }
                            if (iOrdinal3 != 4) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put(str2, "error");
                            return jSONObjectR5;
                        }
                        if (abstractC8058tz1 instanceof C6987pz1) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                        }
                        if (abstractC8058tz1 instanceof C7790sz1) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                            if (AbstractC8011tn2.o(str9)) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put(str2, str9);
                            return jSONObjectR4;
                        }
                        if (abstractC8058tz1 instanceof C7522rz1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                        if (AbstractC8011tn2.o(r8)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put(str2, "pc_timeout");
                        return jSONObjectR3;
                }
            case 1:
                nr3 = (NR1) gs2.S;
                hs4 = (HS1) gs2.R;
                Gg3.i(objB);
                if (!((Boolean) objB).booleanValue()) {
                    hs4.getClass();
                    return f("Call");
                }
                gs2.R = hs4;
                gs2.S = nr3;
                gs2.V = 2;
                nr3.getClass();
                objB = AbstractC5030if3.h(nr3.z, new C7913tR1(null, nr3, "call"), gs2);
                if (objB == xu) {
                    return xu;
                }
                iOrdinal = ((EnumC1400Nl2) objB).ordinal();
                if (iOrdinal == 0) {
                    return AbstractC0094Ax.r("success", "message", "PC pe call laga rahi hoon — agar PC wali Maya band hai to wo start ho rahi hai, thoda ruko, ju jaayegi. Ju jaaye to seedhe baat karna.", true);
                }
                if (iOrdinal == 1) {
                    hs4.getClass();
                    return d("call");
                }
                String strR3 = nr3.r();
                if (strR3.length() != 0) {
                }
                hs4.getClass();
                return d(str4);
            case 2:
                nr3 = (NR1) gs2.S;
                hs4 = (HS1) gs2.R;
                Gg3.i(objB);
                iOrdinal = ((EnumC1400Nl2) objB).ordinal();
                if (iOrdinal == 0) {
                    return AbstractC0094Ax.r("success", "message", "PC pe call laga rahi hoon — agar PC wali Maya band hai to wo start ho rahi hai, thoda ruko, ju jaayegi. Ju jaaye to seedhe baat karna.", true);
                }
                if (iOrdinal == 1) {
                    hs4.getClass();
                    return d("call");
                }
                String strR4 = nr3.r();
                if (strR4.length() != 0) {
                }
                hs4.getClass();
                return d(str4);
            case 3:
                nr2 = (NR1) gs2.S;
                hs3 = (HS1) gs2.R;
                Gg3.i(objB);
                if (!((Boolean) objB).booleanValue()) {
                    hs3.getClass();
                    return f("Duet");
                }
                gs2.R = hs3;
                gs2.S = nr2;
                gs2.V = 4;
                nr2.getClass();
                objB = AbstractC5030if3.h(nr2.z, new C7913tR1(null, nr2, "duet"), gs2);
                if (objB == xu) {
                    return xu;
                }
                iOrdinal2 = ((EnumC1400Nl2) objB).ordinal();
                if (iOrdinal2 == 0) {
                    return AbstractC0094Ax.r("success", "message", "Duet laga rahi hoon — main aur PC wali Maya baat karenge, tum suno aur beech me bol dena. Rokne ke liye 'call kaat do' bolna.", true);
                }
                if (iOrdinal2 == 1) {
                    hs3.getClass();
                    return d("duet");
                }
                if (iOrdinal2 == 2) {
                    return AbstractC0094Ax.r("success", "message", "Isi call ko duet bana rahi hoon — ab main aur PC wali Maya baat karenge, tum beech me bol sakte ho.", true);
                }
                if (iOrdinal2 != 3) {
                    throw new C6288nN();
                }
                String strR5 = nr2.r();
                if (strR5.length() != 0) {
                }
                hs3.getClass();
                return d(str4);
            case 4:
                nr2 = (NR1) gs2.S;
                hs3 = (HS1) gs2.R;
                Gg3.i(objB);
                iOrdinal2 = ((EnumC1400Nl2) objB).ordinal();
                if (iOrdinal2 == 0) {
                    return AbstractC0094Ax.r("success", "message", "Duet laga rahi hoon — main aur PC wali Maya baat karenge, tum suno aur beech me bol dena. Rokne ke liye 'call kaat do' bolna.", true);
                }
                if (iOrdinal2 == 1) {
                    hs3.getClass();
                    return d("duet");
                }
                if (iOrdinal2 == 2) {
                    return AbstractC0094Ax.r("success", "message", "Isi call ko duet bana rahi hoon — ab main aur PC wali Maya baat karenge, tum beech me bol sakte ho.", true);
                }
                if (iOrdinal2 != 3) {
                    throw new C6288nN();
                }
                String strR6 = nr2.r();
                if (strR6.length() != 0) {
                }
                hs3.getClass();
                return d(str4);
            case 5:
                HS1 hs5 = (HS1) gs2.R;
                Gg3.i(objB);
                hs2 = hs5;
                objK = objB;
                z2 = false;
                strConcat = (String) objK;
                hs2.getClass();
                List list5 = AbstractC7381rS1.a;
                lowerCase = strConcat.toLowerCase(Locale.ROOT);
                list = AbstractC7381rS1.a;
                if (list instanceof Collection) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            list2 = AbstractC7381rS1.b;
                            if (list2 instanceof Collection) {
                                it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        i = 1;
                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), z2)) {
                                        i = 2;
                                    }
                                }
                            } else {
                                it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        i = 1;
                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), z2)) {
                                        i = 2;
                                    }
                                }
                            }
                        } else if (AbstractC5868ln2.x(lowerCase, (String) it.next(), z2)) {
                            i = 3;
                        }
                    }
                } else {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            list2 = AbstractC7381rS1.b;
                            if (list2 instanceof Collection) {
                                it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        i = 1;
                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), z2)) {
                                        i = 2;
                                    }
                                }
                            } else {
                                it2 = list2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        i = 1;
                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), z2)) {
                                        i = 2;
                                    }
                                }
                            }
                        } else if (AbstractC5868ln2.x(lowerCase, (String) it.next(), z2)) {
                            i = 3;
                        }
                    }
                }
                iC = AbstractC0094Ax.C(i);
                if (iC != 0) {
                    if (iC != 1) {
                        strConcat = strConcat.concat(" PC pe Maya ya link agent chalu hai aur dono devices net pe hain — ye check karo.");
                    } else {
                        if (iC == 2) {
                            throw new C6288nN();
                        }
                        strConcat = strConcat.concat(" Ho sakta hai PC busy ho ya so gaya ho. Boss ko yahi batao; khud se dobara mat chalao, Boss kahe tabhi.");
                    }
                }
                if (i == 1) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                List list6 = AbstractC7381rS1.a;
                iC2 = AbstractC0094Ax.C(i);
                if (iC2 != 0) {
                    if (iC2 != 1) {
                        str8 = str9;
                    } else {
                        if (iC2 == 2) {
                            throw new C6288nN();
                        }
                        str8 = "pc_timeout";
                    }
                }
                if (str8.length() > 0) {
                    str5 = str8;
                } else {
                    str5 = null;
                }
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", strConcat, z3);
                if (str5 != null) {
                    jSONObjectR2.put("_reason", str5);
                }
                return jSONObjectR2;
            case 6:
                Gg3.i(objB);
            case 7:
                nr1 = (NR1) gs2.S;
                hs1 = (HS1) gs2.R;
                Gg3.i(objB);
                Context context4 = hs1.a;
                gs2.R = null;
                gs2.S = null;
                gs2.V = 8;
                objB = c4100fB1.d(context4, nr1, gs2);
                if (objB == xu) {
                    return xu;
                }
                return objB;
            case 8:
                Gg3.i(objB);
                return objB;
            case 9:
                Gg3.i(objB);
            case 10:
                String str10 = (String) gs2.S;
                NR1 nr4 = (NR1) gs2.R;
                Gg3.i(objB);
                str3 = str10;
                nr1J = nr4;
                z = false;
                str2 = "_reason";
                str9 = str9;
                gs2.R = c4100fB1;
                gs2.S = null;
                gs2.V = 11;
                str9 = str9;
                objF = nr1J.f(str3, "pc", 45000L, gs2);
                if (objF == xu) {
                    return xu;
                }
                abstractC8058tz1 = (AbstractC8058tz1) objF;
                c4100fB1.getClass();
                if (abstractC8058tz1 instanceof C6451nz1) {
                    str7 = ((C6451nz1) abstractC8058tz1).a;
                    if (AbstractC8011tn2.o(str7)) {
                        str7 = "PC ne jawab me kuch nahi likha.";
                    }
                    return AbstractC0094Ax.r("success", "message", str7, true);
                }
                if (abstractC8058tz1 instanceof C7255qz1) {
                    C7255qz1 c7255qz9 = (C7255qz1) abstractC8058tz1;
                    strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz9.a).toString(), '.', ' ');
                    if (AbstractC8011tn2.o(strV0)) {
                        strV0 = "(PC ne koi line nahi bheji)";
                    }
                    c9185yA1 = c7255qz9.b;
                    if (c9185yA1 != null) {
                        strE = "";
                    } else {
                        strE = "";
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str2, "unverified");
                    return jSONObjectR6;
                }
                if (abstractC8058tz1 instanceof C6719oz1) {
                    C6719oz1 c6719oz9 = (C6719oz1) abstractC8058tz1;
                    iOrdinal3 = c6719oz9.b.ordinal();
                    str6 = c6719oz9.a;
                    if (iOrdinal3 != 2) {
                        if (AbstractC8011tn2.o(str6)) {
                            str6 = "PC pe kaam poora ho gaya.";
                        }
                        return AbstractC0094Ax.r("success", "message", str6, true);
                    }
                    if (iOrdinal3 != 4) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                    }
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR5;
                    }
                    jSONObjectR5.put(str2, "error");
                    return jSONObjectR5;
                }
                if (abstractC8058tz1 instanceof C6987pz1) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                }
                if (abstractC8058tz1 instanceof C7790sz1) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                    if (AbstractC8011tn2.o(str9)) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put(str2, str9);
                    return jSONObjectR4;
                }
                if (abstractC8058tz1 instanceof C7522rz1) {
                    throw new C6288nN();
                }
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                if (AbstractC8011tn2.o(r8)) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put(str2, "pc_timeout");
                return jSONObjectR3;
            case 11:
                c4100fB1 = (C4100fB1) gs2.R;
                Gg3.i(objB);
                objF = objB;
                z = false;
                str2 = "_reason";
                abstractC8058tz1 = (AbstractC8058tz1) objF;
                c4100fB1.getClass();
                if (abstractC8058tz1 instanceof C6451nz1) {
                    str7 = ((C6451nz1) abstractC8058tz1).a;
                    if (AbstractC8011tn2.o(str7)) {
                        str7 = "PC ne jawab me kuch nahi likha.";
                    }
                    return AbstractC0094Ax.r("success", "message", str7, true);
                }
                if (abstractC8058tz1 instanceof C7255qz1) {
                    C7255qz1 c7255qz10 = (C7255qz1) abstractC8058tz1;
                    strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(c7255qz10.a).toString(), '.', ' ');
                    if (AbstractC8011tn2.o(strV0)) {
                        strV0 = "(PC ne koi line nahi bheji)";
                    }
                    c9185yA1 = c7255qz10.b;
                    if (c9185yA1 != null) {
                        strE = "";
                    } else {
                        strE = "";
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("PC ne kaam le liya hai aur us pe ABHI kaam chal raha hai", strE, ". Kaam abhi poora NAHI hua. PC ki line: ", strV0, ". Jab poora hoga, PC khud khabar bhejega aur main Boss ko bata dungi: iske liye ask_my_pc dobara mat chalao, 'continue' ya 'aage badho' bhi mat bhejo. Boss ko bas itna batao ki kaam PC pe chal raha hai, aur ruk jao. Beech me Boss kuch naya kahe (jaldi karo, kuch badlo, kya hua) to wahi ask_my_pc se bhejna, wo isi chalte kaam me jayega. Rokna ho to stop_pc_job."), true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str2, "unverified");
                    return jSONObjectR6;
                }
                if (abstractC8058tz1 instanceof C6719oz1) {
                    C6719oz1 c6719oz10 = (C6719oz1) abstractC8058tz1;
                    iOrdinal3 = c6719oz10.b.ordinal();
                    str6 = c6719oz10.a;
                    if (iOrdinal3 != 2) {
                        if (AbstractC8011tn2.o(str6)) {
                            str6 = "PC pe kaam poora ho gaya.";
                        }
                        return AbstractC0094Ax.r("success", "message", str6, true);
                    }
                    if (iOrdinal3 != 4) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam rok diya gaya. PC ne kaha: ", str6), true);
                    }
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("PC pe wo kaam poora NAHI ho paya. PC ne kaha: ", str6), z);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR5;
                    }
                    jSONObjectR5.put(str2, "error");
                    return jSONObjectR5;
                }
                if (abstractC8058tz1 instanceof C6987pz1) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Yahi kaam PC pe pehle se chal raha hai (", C4100fB1.a(((C6987pz1) abstractC8058tz1).a, System.currentTimeMillis()), "). Isliye dobara NAHI bheja: PC usse shuru se nahi karta, aur poora hote hi khud khabar bhejega, tab main Boss ko bata dungi. Boss ko bas itna batao ki PC pe kaam chal raha hai, aur ruk jao. ask_my_pc ise aage badhane ke liye mat chalao; Boss kuch NAYA kahe tabhi bhejo."), true);
                }
                if (abstractC8058tz1 instanceof C7790sz1) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), ((C7790sz1) abstractC8058tz1).a, " PC pe Maya ya link agent chalu hai aur dono devices net pe hain, ye check karo."), z);
                    if (AbstractC8011tn2.o(str9)) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put(str2, str9);
                    return jSONObjectR4;
                }
                if (abstractC8058tz1 instanceof C7522rz1) {
                    throw new C6288nN();
                }
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "PC tak baat pahunch gayi, par 45 second me jawab nahi aaya (PC dheema ho sakta hai, ya net/relay atak gaya). Jawab baad me aaya to main khud Boss ko bata dungi. Boss ko yahi batao; ask_my_pc abhi dobara mat chalao.", z);
                if (AbstractC8011tn2.o(r8)) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put(str2, "pc_timeout");
                return jSONObjectR3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("ask_my_pc"), C7854tC2.a("call_my_pc"), C7854tC2.a("duet_call_pc"), C7854tC2.a("end_pc_call"), C7854tC2.a("control_my_pc"), C7854tC2.a("pc_job_status"), C7854tC2.a("stop_pc_job"), C7854tC2.a("send_file_to_pc"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0058 -> B:27:0x005a). Please report as a decompilation issue!!! */
    public final Object e(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        FS1 fs1;
        int i;
        NR1 nr2;
        int i2;
        if (interfaceC4174fU instanceof FS1) {
            fs1 = (FS1) interfaceC4174fU;
            int i3 = fs1.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fs1.V = i3 - Integer.MIN_VALUE;
            } else {
                fs1 = new FS1(this, interfaceC4174fU);
            }
        } else {
            fs1 = new FS1(this, interfaceC4174fU);
        }
        Object obj = fs1.T;
        XU xu = XU.O;
        int i4 = fs1.V;
        if (i4 == 0) {
            Gg3.i(obj);
            if (nr1.v) {
                return Boolean.TRUE;
            }
            nr1.R();
            i = 0;
            if (!nr1.v || i >= 3000) {
                return Boolean.valueOf(nr1.v);
            }
            fs1.R = nr1;
            fs1.S = i;
            fs1.V = 1;
            if (R03.b(150L, fs1) == xu) {
                return xu;
            }
            nr2 = nr1;
            i2 = i;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = fs1.S;
            nr2 = fs1.R;
            Gg3.i(obj);
        }
        i = i2 + 150;
        nr1 = nr2;
        if (nr1.v) {
        }
        return Boolean.valueOf(nr1.v);
    }
}
