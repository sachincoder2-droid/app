package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class PC implements InterfaceC3035bC2 {
    public static final C1799Rh1 c = new C1799Rh1(22);
    public static final List d = AbstractC6820pM.i("easy", "aasaan", "asaan", "simple", "medium", "normal", "hard", "mushkil", "tough", "expert", "level");
    public static final List e = AbstractC6820pM.i("carrom_status", "carrom_play_for_me", "carrom_suggest");
    public final Context a;
    public final List b = AbstractC6820pM.i("carrom_start", "carrom_status", "carrom_play_for_me", "carrom_suggest", "carrom_resign");

    public PC(Context context) {
        this.a = context;
    }

    public static JSONObject g(AbstractC9321yg3 abstractC9321yg3, String str) throws JSONException {
        JSONObject jSONObjectR;
        if (abstractC9321yg3 instanceof C7044qB) {
            C7044qB c7044qB = (C7044qB) abstractC9321yg3;
            int iC = AbstractC0094Ax.C(c7044qB.a);
            if (iC != 3) {
                int i = c7044qB.a;
                switch (iC) {
                    case 6:
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Board ka hisaab mel nahi kha raha, shot NAHI gaya.", false);
                        if (!AbstractC8011tn2.o("error")) {
                            jSONObjectR.put("_reason", "error");
                        }
                        break;
                    case 7:
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Ye rated game hai: tum Boss ki jagah shot nahi maar sakti.", false);
                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                            jSONObjectR.put("_reason", "blocked_by_policy");
                        }
                        break;
                    case 8:
                    case 9:
                        boolean z = i == 10;
                        String string = AbstractC5868ln2.s0(str).toString();
                        String str2 = "dost";
                        if (string.length() != 0) {
                            if (Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string).find()) {
                                string = "dost";
                            }
                            str2 = string;
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str2, " ke phone pe Carrom ka ", z ? "naya" : "purana", " version hai: ye game is phone pe nahi khel sakte, dono phone pe shot ka hisaab alag aayega (koi shot nahi gaya). Dono phone update karo, phir dobara khelo."), false);
                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                            jSONObjectR.put("_reason", "blocked_by_policy");
                        }
                        break;
                    default:
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Shot nahi ja sakta (", AbstractC1329Mu.n(i).toLowerCase(Locale.ROOT), ")."), false);
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR.put("_reason", "nothing_to_do");
                        }
                        break;
                }
            } else {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi ", str, " ki baari hai, Boss ki nahi."), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
            }
        } else if (AbstractC2894ag3.b(abstractC9321yg3, C6776pB.b)) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Games server se connection nahi: shot NAHI gaya.", false);
            if (!AbstractC8011tn2.o("unreachable")) {
                jSONObjectR.put("_reason", "unreachable");
            }
        } else if (AbstractC2894ag3.b(abstractC9321yg3, C6776pB.c)) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Shot bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi. 'Ho gaya' mat bolo; carrom_status dekho.", false);
            if (!AbstractC8011tn2.o("unverified")) {
                jSONObjectR.put("_reason", "unverified");
            }
        } else if (AbstractC2894ag3.b(abstractC9321yg3, C6776pB.a)) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Koi shot nahi ban paya. Kuch nahi gaya.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
        } else {
            if (!(abstractC9321yg3 instanceof C7311rB)) {
                throw new C6288nN();
            }
            C7311rB c7311rB = (C7311rB) abstractC9321yg3;
            String str3 = c7311rB.a;
            if (AbstractC2894ag3.b(str3, "bad_seq")) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Beech me board badal gaya: shot NAHI gaya. carrom_status dekho.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
            } else if (AbstractC2894ag3.b(str3, "not_your_turn")) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Server ke hisaab se abhi Boss ki baari nahi: shot NAHI gaya.", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
            } else {
                jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Server ne shot nahi liya ("), c7311rB.a, "). Kuch nahi gaya."), false);
                if (!AbstractC8011tn2.o("error")) {
                    jSONObjectR.put("_reason", "error");
                }
            }
        }
        return jSONObjectR;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d A[PHI: r7
  0x008d: PHI (r7v14 java.lang.Object) = (r7v12 java.lang.Object), (r7v1 java.lang.Object) binds: [B:30:0x008a, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7 A[PHI: r7
  0x00a7: PHI (r7v16 java.lang.Object) = (r7v9 java.lang.Object), (r7v1 java.lang.Object) binds: [B:37:0x00a4, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1 A[PHI: r7
  0x00c1: PHI (r7v15 java.lang.Object) = (r7v8 java.lang.Object), (r7v1 java.lang.Object) binds: [B:44:0x00be, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00db A[PHI: r7
  0x00db: PHI (r7v18 java.lang.Object) = (r7v7 java.lang.Object), (r7v1 java.lang.Object) binds: [B:51:0x00d8, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0104 A[PHI: r7
  0x0104: PHI (r7v17 java.lang.Object) = (r7v6 java.lang.Object), (r7v1 java.lang.Object) binds: [B:59:0x0101, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        JC jc;
        PC pc;
        if (interfaceC4174fU instanceof JC) {
            jc = (JC) interfaceC4174fU;
            int i = jc.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                jc.W = i - Integer.MIN_VALUE;
            } else {
                jc = new JC(this, interfaceC4174fU);
            }
        } else {
            jc = new JC(this, interfaceC4174fU);
        }
        Object objJ = jc.U;
        XU xu = XU.O;
        switch (jc.W) {
            case 0:
                Gg3.i(objJ);
                C4098fB c4098fB = C4098fB.a;
                jc.R = this;
                jc.S = str;
                jc.T = jSONObject;
                jc.W = 1;
                if (c4098fB.b(this.a, jc) == xu) {
                    return xu;
                }
                pc = this;
                try {
                    HB.a.f(pc.a);
                    break;
                } catch (Throwable unused) {
                }
                switch (str.hashCode()) {
                    case -1646783551:
                        if (str.equals("carrom_suggest")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 5;
                            objJ = pc.j(jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 735115923:
                        if (str.equals("carrom_resign")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 6;
                            objJ = pc.f(jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 777072661:
                        if (str.equals("carrom_status")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 3;
                            objJ = pc.i(jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 864563702:
                        if (str.equals("carrom_play_for_me")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 4;
                            objJ = pc.d(jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1826182111:
                        if (str.equals("carrom_start")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 2;
                            objJ = pc.h(jSONObject, jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 1:
                jSONObject = jc.T;
                str = jc.S;
                pc = jc.R;
                Gg3.i(objJ);
                HB.a.f(pc.a);
                switch (str.hashCode()) {
                    case -1646783551:
                        if (str.equals("carrom_suggest")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 5;
                            objJ = pc.j(jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 735115923:
                        if (str.equals("carrom_resign")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 6;
                            objJ = pc.f(jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 777072661:
                        if (str.equals("carrom_status")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 3;
                            objJ = pc.i(jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 864563702:
                        if (str.equals("carrom_play_for_me")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 4;
                            objJ = pc.d(jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1826182111:
                        if (str.equals("carrom_start")) {
                            jc.R = null;
                            jc.S = null;
                            jc.T = null;
                            jc.W = 2;
                            objJ = pc.h(jSONObject, jc);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 2:
                Gg3.i(objJ);
                return objJ;
            case 3:
                Gg3.i(objJ);
                return objJ;
            case 4:
                Gg3.i(objJ);
                return objJ;
            case 5:
                Gg3.i(objJ);
                return objJ;
            case 6:
                Gg3.i(objJ);
                return objJ;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        List list = this.b;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C7854tC2.a((String) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0163  */
    /* JADX WARN: Code duplicated, block: B:77:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x016b  */
    /* JADX WARN: Code duplicated, block: B:82:0x016e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0171  */
    /* JADX WARN: Code duplicated, block: B:86:0x0175  */
    /* JADX WARN: Code duplicated, block: B:88:0x017b  */
    /* JADX WARN: Code duplicated, block: B:89:0x017e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0181  */
    /* JADX WARN: Code duplicated, block: B:91:0x0184  */
    /* JADX WARN: Code duplicated, block: B:92:0x0187  */
    /* JADX WARN: Code duplicated, block: B:95:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x019c  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        KC kc;
        MA ma;
        PC pc;
        C3834eC c3834eC;
        PC pc2;
        String str;
        C8201uW1 c8201uW1;
        C7579sB c7579sB;
        AbstractC9321yg3 abstractC9321yg3;
        int iB;
        String str2;
        C8201uW1 c8201uW2;
        LA la;
        int i;
        C7414ra2 c7414ra2;
        C8387vC c8387vC;
        Object objY;
        C8387vC c8387vC2;
        MA ma2;
        C7414ra2 c7414ra3;
        PC pc3;
        int iC;
        String str3;
        String str4;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof KC) {
            kc = (KC) interfaceC4174fU;
            int i2 = kc.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kc.X = i2 - Integer.MIN_VALUE;
            } else {
                kc = new KC(this, interfaceC4174fU);
            }
        } else {
            kc = new KC(this, interfaceC4174fU);
        }
        Object objI = kc.V;
        XU xu = XU.O;
        int i3 = kc.X;
        String str5 = "";
        if (i3 == 0) {
            Gg3.i(objI);
            JSONObject jSONObjectE = e();
            if (jSONObjectE != null) {
                return jSONObjectE;
            }
            HB hb = HB.a;
            boolean zB = HB.b();
            List list = e;
            if (zB) {
                C7051qC2 c7051qC2 = C7051qC2.a;
                C7051qC2.a(list);
                c3834eC = (C3834eC) HB.h.getValue();
                String str6 = (c3834eC == null || (c8201uW1 = c3834eC.e) == null) ? null : c8201uW1.b;
                if (str6 == null) {
                    str6 = "";
                }
                String string = AbstractC5868ln2.s0(str6).toString();
                if (string.length() == 0 || Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string).find()) {
                    string = "dost";
                }
                kc.R = this;
                kc.S = c3834eC;
                kc.T = string;
                kc.X = 1;
                objI = hb.j(true, kc);
                if (objI == xu) {
                    return xu;
                }
                pc2 = this;
                str = string;
                c7579sB = (C7579sB) objI;
                abstractC9321yg3 = c7579sB.a;
                if (abstractC9321yg3 != null) {
                    pc2.getClass();
                    return g(abstractC9321yg3, str);
                }
                C4102fC c4102fC = c7579sB.b.g;
                C8387vC c8387vC3 = c4102fC.a;
                C7414ra2 c7414ra4 = c4102fC.b;
                String strC = Gg3.c(c7414ra4.b);
                String strF = Gg3.f("Shot", c7414ra4);
                if (c3834eC != null) {
                    iB = c3834eC.b();
                } else {
                    iB = 0;
                }
                if (c3834eC != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("Boss ki jagah tumne shot maara (tumhara bot, simulator se; ", str, " ki screen pe tumhara mark): ", strC, ". "), strF, " ", Gg3.g(c8387vC3, iB, str2 != null ? str2 : ""), " Ek chhoti mazedaar line bolo (pocket pe khushi, foul pe halki chhed-chhaad, queen pe josh), lamba commentary nahi. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai."), true);
            }
            C4098fB c4098fB = C4098fB.a;
            ma = (MA) C4098fB.i.O.getValue();
            if (ma.b == null) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Abhi koi carrom game nahi chal rahi. carrom_start se shuru karo.", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR2.put("_reason", "nothing_to_do");
                }
                return jSONObjectR2;
            }
            C7051qC2 c7051qC3 = C7051qC2.a;
            C7051qC2.a(list);
            kc.R = this;
            kc.S = ma;
            kc.X = 2;
            objI = c4098fB.i(true, kc);
            if (objI == xu) {
                return xu;
            }
            pc = this;
            la = (LA) objI;
            i = la.a;
            if (i != 0) {
                pc.getClass();
                iC = AbstractC0094Ax.C(i);
                if (iC != 0) {
                    str3 = "Abhi koi carrom game nahi chal rahi.";
                } else if (iC != 1) {
                    str3 = "Abhi Boss ki baari nahi (tumhara shot chal raha hai ya soch rahi ho). carrom_status dekho.";
                } else if (iC != 2) {
                    str3 = "Game khatam ho chuki. Nayi ke liye carrom_start.";
                } else if (iC != 3) {
                    str3 = "Striker goti ke upar tha, shot nahi gaya.";
                } else if (iC != 4) {
                    str3 = "Shot nahi bana.";
                } else {
                    if (iC == 5) {
                        throw new C6288nN();
                    }
                    str3 = "Pichhla shot abhi chal raha hai, ek second ruk ke.";
                }
                if (i != 1) {
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", str3, false);
                if (!AbstractC8011tn2.o(str4)) {
                    jSONObjectR.put("_reason", str4);
                }
                return jSONObjectR;
            }
            C1799Rh1 c1799Rh1 = c;
            Context context = pc.a;
            kc.R = pc;
            kc.S = ma;
            c7414ra2 = la.b;
            kc.T = c7414ra2;
            c8387vC = la.c;
            kc.U = c8387vC;
            kc.X = 3;
            objY = c1799Rh1.y(context, kc);
            if (objY == xu) {
                return xu;
            }
            c8387vC2 = c8387vC;
            objI = objY;
            ma2 = ma;
            c7414ra3 = c7414ra2;
            pc3 = pc;
        } else {
            if (i3 == 1) {
                str = (String) kc.T;
                c3834eC = (C3834eC) kc.S;
                pc2 = kc.R;
                Gg3.i(objI);
                c7579sB = (C7579sB) objI;
                abstractC9321yg3 = c7579sB.a;
                if (abstractC9321yg3 != null) {
                    pc2.getClass();
                    return g(abstractC9321yg3, str);
                }
                C4102fC c4102fC2 = c7579sB.b.g;
                C8387vC c8387vC4 = c4102fC2.a;
                C7414ra2 c7414ra5 = c4102fC2.b;
                String strC2 = Gg3.c(c7414ra5.b);
                String strF2 = Gg3.f("Shot", c7414ra5);
                if (c3834eC != null) {
                    iB = c3834eC.b();
                } else {
                    iB = 0;
                }
                if (c3834eC != null || (c8201uW2 = c3834eC.e) == null) {
                    str2 = null;
                } else {
                    str2 = c8201uW2.b;
                }
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("Boss ki jagah tumne shot maara (tumhara bot, simulator se; ", str, " ki screen pe tumhara mark): ", strC2, ". "), strF2, " ", Gg3.g(c8387vC4, iB, str2 != null ? str2 : ""), " Ek chhoti mazedaar line bolo (pocket pe khushi, foul pe halki chhed-chhaad, queen pe josh), lamba commentary nahi. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai."), true);
            }
            if (i3 == 2) {
                ma = (MA) kc.S;
                pc = kc.R;
                Gg3.i(objI);
                la = (LA) objI;
                i = la.a;
                if (i != 0) {
                    pc.getClass();
                    iC = AbstractC0094Ax.C(i);
                    if (iC != 0) {
                        str3 = "Abhi koi carrom game nahi chal rahi.";
                    } else if (iC != 1) {
                        str3 = "Abhi Boss ki baari nahi (tumhara shot chal raha hai ya soch rahi ho). carrom_status dekho.";
                    } else if (iC != 2) {
                        str3 = "Game khatam ho chuki. Nayi ke liye carrom_start.";
                    } else if (iC != 3) {
                        str3 = "Striker goti ke upar tha, shot nahi gaya.";
                    } else if (iC != 4) {
                        str3 = "Shot nahi bana.";
                    } else {
                        if (iC == 5) {
                            throw new C6288nN();
                        }
                        str3 = "Pichhla shot abhi chal raha hai, ek second ruk ke.";
                    }
                    str4 = i != 1 ? "needs_input" : "nothing_to_do";
                    jSONObjectR = AbstractC0094Ax.r("success", "message", str3, false);
                    if (!AbstractC8011tn2.o(str4)) {
                        jSONObjectR.put("_reason", str4);
                    }
                    return jSONObjectR;
                }
                C1799Rh1 c1799Rh2 = c;
                Context context2 = pc.a;
                kc.R = pc;
                kc.S = ma;
                c7414ra2 = la.b;
                kc.T = c7414ra2;
                c8387vC = la.c;
                kc.U = c8387vC;
                kc.X = 3;
                objY = c1799Rh2.y(context2, kc);
                if (objY == xu) {
                    return xu;
                }
                c8387vC2 = c8387vC;
                objI = objY;
                ma2 = ma;
                c7414ra3 = c7414ra2;
                pc3 = pc;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8387vC2 = kc.U;
                c7414ra3 = (C7414ra2) kc.T;
                ma2 = (MA) kc.S;
                pc3 = kc.R;
                Gg3.i(objI);
            }
        }
        boolean zBooleanValue = ((Boolean) objI).booleanValue();
        String strC3 = Gg3.c(c7414ra3.b);
        String strF3 = Gg3.f("Shot", c7414ra3);
        String strG = Gg3.g(c8387vC2, ma2.c, null);
        pc3.getClass();
        String str7 = zBooleanValue ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ";
        if (!c8387vC2.b() && c8387vC2.f != ma2.c) {
            str5 = "Ab tumhara apna shot app khud maarega, uske baad batayega. ";
        }
        StringBuilder sbN = AbstractC0094Ax.n("Boss ki jagah tumne shot maara: ", strC3, ". ", strF3, " ");
        AbstractC0707Gu0.p(sbN, strG, " ", str7, str5);
        sbN.append("Ek chhoti mazedaar line bolo (pocket pe khushi, foul pe halki chhed-chhaad, queen pe josh), lamba commentary nahi. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
        return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
    }

    public final JSONObject e() throws JSONException {
        FW1 fw1;
        HB hb = HB.a;
        if (HB.b() && (fw1 = (FW1) C5730lH1.Y.k(this.a).i.O.getValue()) != null && fw1.c()) {
            if (fw1.h == GW1.PLAYING) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                if (AbstractC8011tn2.o("blocked_by_policy")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "blocked_by_policy");
                return jSONObjectR;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        LC lc;
        if (interfaceC4174fU instanceof LC) {
            lc = (LC) interfaceC4174fU;
            int i = lc.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                lc.T = i - Integer.MIN_VALUE;
            } else {
                lc = new LC(this, interfaceC4174fU);
            }
        } else {
            lc = new LC(this, interfaceC4174fU);
        }
        Object objF = lc.R;
        XU xu = XU.O;
        int i2 = lc.T;
        if (i2 == 0) {
            Gg3.i(objF);
            HB hb = HB.a;
            if (HB.b()) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Dost ke saath game me haar maanna Boss khud screen pe 'Resign' se karein; aawaz se nahi.", false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR;
            }
            C4098fB c4098fB = C4098fB.a;
            lc.T = 1;
            objF = c4098fB.f(lc);
            if (objF == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objF);
        }
        if (((Boolean) objF).booleanValue()) {
            return AbstractC0094Ax.r("success", "message", "Boss ne carrom game chhod di, tum jeet gayi. Pyaar se lo, aur poochho nayi game?", true);
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi carrom game chal hi nahi rahi.", false);
        if (AbstractC8011tn2.o("nothing_to_do")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "nothing_to_do");
        return jSONObjectR2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object h(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        MC mc;
        EnumC4366gB enumC4366gB;
        EnumC4366gB enumC4366gB2;
        PC pc;
        C8201uW1 c8201uW1;
        EnumC4366gB enumC4366gB3;
        MA ma;
        PC pc2;
        boolean zBooleanValue;
        StringBuilder sb;
        String str;
        int iOrdinal;
        String str2;
        String str3;
        if (interfaceC4174fU instanceof MC) {
            mc = (MC) interfaceC4174fU;
            int i = mc.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                mc.X = i - Integer.MIN_VALUE;
            } else {
                mc = new MC(this, interfaceC4174fU);
            }
        } else {
            mc = new MC(this, interfaceC4174fU);
        }
        Object obj = mc.V;
        XU xu = XU.O;
        int i2 = mc.X;
        if (i2 != 0) {
            if (i2 == 1) {
                enumC4366gB2 = mc.T;
                enumC4366gB = mc.S;
                pc = mc.R;
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ma = mc.U;
                enumC4366gB3 = mc.T;
                enumC4366gB = mc.S;
                pc2 = mc.R;
                Gg3.i(obj);
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            sb = new StringBuilder("Carrom shuru, Boss ke saath. ");
            if (ma.c == 0) {
                str = "Boss safed goti se hain aur pehla shot (break) Boss ka. ";
            } else {
                str = "Tum safed ho aur break tum karogi (app abhi tumhara shot maarega); Boss kaali goti se hain. ";
            }
            sb.append(str);
            pc2.getClass();
            iOrdinal = ma.d.ordinal();
            if (iOrdinal != 0) {
                str2 = "aasaan";
            } else if (iOrdinal != 1) {
                str2 = "medium";
            } else {
                if (iOrdinal == 2) {
                    throw new C6288nN();
                }
                str2 = "mushkil";
            }
            AbstractC2951au1.i("Tumhara level: ", str2, ". ", sb);
            if (enumC4366gB != null && enumC4366gB3 == null) {
                sb.append("Level wahi raha: Boss ne koi level nahi bola, khud mat chuno. ");
            }
            if (zBooleanValue) {
                str3 = "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). ";
            } else {
                str3 = "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ";
            }
            return AbstractC0094Ax.r("success", "message", NK.h(sb, str3, "Boss shot ungli se maarte hain: striker baseline pe khiskao, peeche kheencho, chhodo. 'Tu chal de' pe carrom_play_for_me, 'shot batao' pe carrom_suggest. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai."), true);
        }
        Gg3.i(obj);
        HB hb = HB.a;
        boolean z = false;
        EnumC4366gB enumC4366gB4 = null;
        str = null;
        String str4 = null;
        enumC4366gB4 = null;
        if (HB.b()) {
            C3834eC c3834eC = (C3834eC) HB.h.getValue();
            if (c3834eC != null && (c8201uW1 = c3834eC.e) != null) {
                str4 = c8201uW1.b;
            }
            if (str4 == null) {
                str4 = "";
            }
            String string = AbstractC5868ln2.s0(str4).toString();
            String str5 = "dost";
            if (string.length() != 0) {
                if (Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string).find()) {
                    string = "dost";
                }
                str5 = string;
            }
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi ", str5, " ke saath carrom chal raha hai. Nayi game ke liye pehle wo khatam ho."), false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        C8289uq0 c8289uq0 = EnumC4366gB.T;
        String strOptString = jSONObject.optString("level");
        c8289uq0.getClass();
        EnumC4366gB enumC4366gBY = C8289uq0.y(strOptString);
        ArrayList<String> arrayListC0 = AbstractC6552oM.c0(AbstractC0450Ei.A(new String[]{UH0.d(UH0.a, 30000L, 2), UH0.g(2, 30000L)}), UH0.b(3, 0L));
        if (arrayListC0.isEmpty()) {
            arrayListC0 = null;
        }
        if (arrayListC0 == null) {
            enumC4366gB4 = enumC4366gBY;
            break loop0;
        }
        if (!arrayListC0.isEmpty()) {
            loop0: for (String str6 : arrayListC0) {
                List list = d;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (AbstractC5868ln2.x(str6.toLowerCase(Locale.ROOT), (String) it.next(), false)) {
                                enumC4366gB4 = enumC4366gBY;
                                break loop0;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        String lowerCase = AbstractC0094Ax.j("first", jSONObject).toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case 103189:
                if (!lowerCase.equals("her")) {
                    z = true;
                }
                break;
            case 113840:
                if (!lowerCase.equals("she")) {
                    z = true;
                }
                break;
            case 115212:
                if (!lowerCase.equals("tum")) {
                    z = true;
                }
                break;
            case 119839:
                if (!lowerCase.equals("you")) {
                    z = true;
                }
                break;
            case 3344284:
                if (!lowerCase.equals("maya")) {
                    z = true;
                }
                break;
            default:
                z = true;
                break;
        }
        C4098fB c4098fB = C4098fB.a;
        Boolean boolValueOf = Boolean.valueOf(z);
        mc.R = this;
        mc.S = enumC4366gBY;
        mc.T = enumC4366gB4;
        mc.X = 1;
        Object objC = c4098fB.c(enumC4366gB4, boolValueOf, mc);
        if (objC == xu) {
            return xu;
        }
        enumC4366gB = enumC4366gBY;
        obj = objC;
        enumC4366gB2 = enumC4366gB4;
        pc = this;
        MA ma2 = (MA) obj;
        pc.getClass();
        C7051qC2 c7051qC2 = C7051qC2.a;
        C7051qC2.a(e);
        C1799Rh1 c1799Rh1 = c;
        mc.R = pc;
        mc.S = enumC4366gB;
        mc.T = enumC4366gB2;
        mc.U = ma2;
        mc.X = 2;
        Object objY = c1799Rh1.y(pc.a, mc);
        if (objY == xu) {
            return xu;
        }
        enumC4366gB3 = enumC4366gB2;
        ma = ma2;
        obj = objY;
        pc2 = pc;
        zBooleanValue = ((Boolean) obj).booleanValue();
        sb = new StringBuilder("Carrom shuru, Boss ke saath. ");
        if (ma.c == 0) {
            str = "Boss safed goti se hain aur pehla shot (break) Boss ka. ";
        } else {
            str = "Tum safed ho aur break tum karogi (app abhi tumhara shot maarega); Boss kaali goti se hain. ";
        }
        sb.append(str);
        pc2.getClass();
        iOrdinal = ma.d.ordinal();
        if (iOrdinal != 0) {
            str2 = "aasaan";
        } else if (iOrdinal != 1) {
            str2 = "medium";
        } else {
            if (iOrdinal == 2) {
                throw new C6288nN();
            }
            str2 = "mushkil";
        }
        AbstractC2951au1.i("Tumhara level: ", str2, ". ", sb);
        if (enumC4366gB != null) {
            sb.append("Level wahi raha: Boss ne koi level nahi bola, khud mat chuno. ");
        }
        if (zBooleanValue) {
            str3 = "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). ";
        } else {
            str3 = "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ";
        }
        return AbstractC0094Ax.r("success", "message", NK.h(sb, str3, "Boss shot ungli se maarte hain: striker baseline pe khiskao, peeche kheencho, chhodo. 'Tu chal de' pe carrom_play_for_me, 'shot batao' pe carrom_suggest. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai."), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(InterfaceC4174fU interfaceC4174fU) {
        NC nc;
        MA ma;
        C8387vC c8387vC;
        PC pc;
        String strConcat;
        String str;
        String str2;
        if (interfaceC4174fU instanceof NC) {
            nc = (NC) interfaceC4174fU;
            int i = nc.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                nc.W = i - Integer.MIN_VALUE;
            } else {
                nc = new NC(this, interfaceC4174fU);
            }
        } else {
            nc = new NC(this, interfaceC4174fU);
        }
        Object obj = nc.U;
        XU xu = XU.O;
        int i2 = nc.W;
        if (i2 == 0) {
            Gg3.i(obj);
            HB hb = HB.a;
            C3834eC c3834eC = (C3834eC) HB.h.getValue();
            if (c3834eC != null) {
                if (!c3834eC.a() && c3834eC.j == null) {
                    c3834eC = null;
                }
                if (c3834eC != null) {
                    C8201uW1 c8201uW1 = c3834eC.e;
                    String str3 = c8201uW1 != null ? c8201uW1.b : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String strD = Gg3.d(str3);
                    StringBuilder sb = new StringBuilder("Dost ke saath carrom: ");
                    int i3 = c3834eC.q;
                    if (i3 != 0) {
                        boolean z = i3 == 10;
                        String str4 = c8201uW1 != null ? c8201uW1.b : null;
                        if (str4 == null) {
                            str4 = "";
                        }
                        sb.append(Gg3.d(str4) + " ke phone pe Carrom ka " + (z ? "naya" : "purana") + " version hai: ye game is phone pe nahi khel sakte, dono phone pe shot ka hisaab alag aayega (koi shot nahi gaya). Dono phone update karo, phir dobara khelo.");
                        sb.append(' ');
                    }
                    int iB = c3834eC.b();
                    String str5 = c8201uW1 != null ? c8201uW1.b : null;
                    sb.append(Gg3.g(c3834eC.f, iB, str5 != null ? str5 : ""));
                    sb.append(' ');
                    C3567dC c3567dC = c3834eC.j;
                    if (c3567dC != null) {
                        int iC = AbstractC0094Ax.C(c3567dC.a);
                        if (iC == 0) {
                            strConcat = "Boss jeet gaye. ";
                        } else if (iC != 1) {
                            String str6 = c3567dC.b;
                            if (iC == 2) {
                                str = "Game ruk gayi (";
                            } else {
                                if (iC != 3) {
                                    throw new C6288nN();
                                }
                                str = "Game khatam (";
                            }
                            strConcat = AbstractC6079mb1.e(str, str6, "). ");
                        } else {
                            strConcat = strD.concat(" jeet gaye. ");
                        }
                        sb.append(strConcat);
                    }
                    if (c3834eC.k) {
                        sb.append(strD.concat(" abhi offline hain. "));
                    }
                    if (c3834eC.p) {
                        sb.append("Rated game: tum Boss ki jagah shot nahi maar sakti. ");
                    }
                    sb.append("Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati. Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
                    return AbstractC0094Ax.r("success", "message", sb.toString(), true);
                }
            }
            ma = (MA) C4098fB.i.O.getValue();
            C8387vC c8387vC2 = ma.b;
            if (c8387vC2 == null) {
                StringBuilder sb2 = new StringBuilder("Abhi koi carrom game nahi chal rahi. Record: Boss ");
                sb2.append(ma.j);
                sb2.append(" jeete, ");
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(sb2, ma.k, " haare. carrom_start se shuru karo."), true);
            }
            C1799Rh1 c1799Rh1 = c;
            nc.R = this;
            nc.S = ma;
            nc.T = c8387vC2;
            nc.W = 1;
            Object objY = c1799Rh1.y(this.a, nc);
            if (objY == xu) {
                return xu;
            }
            c8387vC = c8387vC2;
            obj = objY;
            pc = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8387vC = nc.T;
            ma = nc.S;
            pc = nc.R;
            Gg3.i(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        EnumC4366gB enumC4366gB = ma.d;
        pc.getClass();
        int iOrdinal = enumC4366gB.ordinal();
        if (iOrdinal == 0) {
            str2 = "aasaan";
        } else if (iOrdinal == 1) {
            str2 = "medium";
        } else {
            if (iOrdinal != 2) {
                throw new C6288nN();
            }
            str2 = "mushkil";
        }
        StringBuilder sb3 = new StringBuilder(AbstractC6079mb1.e("Carrom, Boss ke saath (tum ", str2, " level pe). "));
        sb3.append(Gg3.g(c8387vC, ma.c, null));
        sb3.append(' ');
        if (ma.e) {
            sb3.append("(Abhi tum shot soch rahi ho.) ");
        }
        sb3.append(zBooleanValue ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. ");
        sb3.append("Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
        C4098fB.v.d();
        return AbstractC0094Ax.r("success", "message", sb3.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x014e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0152  */
    /* JADX WARN: Code duplicated, block: B:87:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0165  */
    public final Object j(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        OC oc;
        MA ma;
        PC pc;
        C3834eC c3834eC;
        HA ha;
        JSONObject jSONObjectR;
        HA ha2;
        Object objY;
        HA ha3;
        PC pc2;
        JSONObject jSONObjectR2;
        if (interfaceC4174fU instanceof OC) {
            oc = (OC) interfaceC4174fU;
            int i = oc.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                oc.W = i - Integer.MIN_VALUE;
            } else {
                oc = new OC(this, interfaceC4174fU);
            }
        } else {
            oc = new OC(this, interfaceC4174fU);
        }
        Object objL = oc.U;
        XU xu = XU.O;
        int i2 = oc.W;
        if (i2 == 0) {
            Gg3.i(objL);
            JSONObject jSONObjectE = e();
            if (jSONObjectE != null) {
                return jSONObjectE;
            }
            HB hb = HB.a;
            if (HB.b()) {
                C3834eC c3834eC2 = (C3834eC) HB.h.getValue();
                int i3 = c3834eC2.q;
                if (i3 != 0) {
                    C7044qB c7044qB = new C7044qB(i3);
                    C8201uW1 c8201uW1 = c3834eC2.e;
                    String str = c8201uW1 != null ? c8201uW1.b : null;
                    if (str == null) {
                        str = "";
                    }
                    String string = AbstractC5868ln2.s0(str).toString();
                    String str2 = "dost";
                    if (string.length() != 0) {
                        if (Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string).find()) {
                            string = "dost";
                        }
                        str2 = string;
                    }
                    return g(c7044qB, str2);
                }
                if (!c3834eC2.h) {
                    JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Abhi Boss ki baari nahi, suggestion nahi.", false);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR3.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR3;
                }
                oc.R = c3834eC2;
                oc.W = 1;
                objL = hb.l(oc);
                if (objL == xu) {
                    return xu;
                }
                c3834eC = c3834eC2;
                ha = (HA) objL;
                if (ha == null) {
                    return AbstractC0094Ax.r("success", "message", Gg3.h(ha, c3834eC.b()).concat(" Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati."), true);
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi suggestion nahi ban paya.", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
            C4098fB c4098fB = C4098fB.a;
            ma = (MA) C4098fB.i.O.getValue();
            if (ma.b == null) {
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Abhi koi carrom game nahi chal rahi.", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR4.put("_reason", "nothing_to_do");
                }
                return jSONObjectR4;
            }
            if (!ma.a()) {
                JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Abhi Boss ki baari nahi, suggestion nahi.", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR5.put("_reason", "nothing_to_do");
                }
                return jSONObjectR5;
            }
            oc.R = this;
            oc.S = ma;
            oc.W = 2;
            objL = c4098fB.l(oc);
            if (objL == xu) {
                return xu;
            }
            pc = this;
            ha2 = (HA) objL;
            if (ha2 == null) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Abhi suggestion nahi ban paya.", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR2.put("_reason", "nothing_to_do");
                }
                return jSONObjectR2;
            }
            C1799Rh1 c1799Rh1 = c;
            Context context = pc.a;
            oc.R = pc;
            oc.S = ma;
            oc.T = ha2;
            oc.W = 3;
            objY = c1799Rh1.y(context, oc);
            if (objY == xu) {
                return xu;
            }
            ha3 = ha2;
            objL = objY;
            pc2 = pc;
        } else {
            if (i2 == 1) {
                c3834eC = (C3834eC) oc.R;
                Gg3.i(objL);
                ha = (HA) objL;
                if (ha == null) {
                    return AbstractC0094Ax.r("success", "message", Gg3.h(ha, c3834eC.b()).concat(" Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati."), true);
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi suggestion nahi ban paya.", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
            if (i2 == 2) {
                ma = oc.S;
                pc = (PC) oc.R;
                Gg3.i(objL);
                ha2 = (HA) objL;
                if (ha2 == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Abhi suggestion nahi ban paya.", false);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR2.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR2;
                }
                C1799Rh1 c1799Rh2 = c;
                Context context2 = pc.a;
                oc.R = pc;
                oc.S = ma;
                oc.T = ha2;
                oc.W = 3;
                objY = c1799Rh2.y(context2, oc);
                if (objY == xu) {
                    return xu;
                }
                ha3 = ha2;
                objL = objY;
                pc2 = pc;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ha3 = oc.T;
                ma = oc.S;
                pc2 = (PC) oc.R;
                Gg3.i(objL);
            }
        }
        boolean zBooleanValue = ((Boolean) objL).booleanValue();
        String strH = Gg3.h(ha3, ma.c);
        pc2.getClass();
        return AbstractC0094Ax.r("success", "message", NK.g(strH, " ", zBooleanValue ? "Carrom board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein. "), true);
    }
}
