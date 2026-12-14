package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: fB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4100fB1 {
    public static final C4100fB1 a = new C4100fB1();

    public static String a(C9185yA1 c9185yA1, long j) {
        long jC = AbstractC9316yf3.c((j - c9185yA1.f) / 60000, 0L);
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.m0(2, AbstractC6552oM.C(c9185yA1.e)), ", ", null, null, null, 62);
        String strE = AbstractC8011tn2.o(strQ) ^ true ? AbstractC6079mb1.e(", abhi ", strQ, " pe") : "";
        StringBuilder sb = new StringBuilder();
        sb.append(c9185yA1.d);
        sb.append(" step ho chuke, ");
        sb.append(jC);
        return NK.h(sb, " minute se", strE);
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:60:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fb  */
    public final Object b(Context context, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3030bB1 c3030bB1;
        String strJ;
        C5434kA1 c5434kA1X;
        C4100fB1 c4100fB1;
        C4100fB1 c4100fB2;
        C4100fB1 c4100fB3;
        C0312Cz1 c0312Cz1;
        KA1 ka1;
        long j;
        String strF;
        String strJ2;
        int iC;
        JSONObject jSONObjectR;
        String strConcat;
        String str;
        JSONObject jSONObjectR2;
        if (interfaceC4174fU instanceof C3030bB1) {
            c3030bB1 = (C3030bB1) interfaceC4174fU;
            int i = c3030bB1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3030bB1.W = i - Integer.MIN_VALUE;
            } else {
                c3030bB1 = new C3030bB1(this, interfaceC4174fU);
            }
        } else {
            c3030bB1 = new C3030bB1(this, interfaceC4174fU);
        }
        Object objH = c3030bB1.U;
        XU xu = XU.O;
        int i2 = c3030bB1.W;
        if (i2 != 0) {
            if (i2 == 1) {
                c5434kA1X = c3030bB1.T;
                strJ = (String) c3030bB1.S;
                c4100fB1 = c3030bB1.R;
                Gg3.i(objH);
            } else if (i2 == 2) {
                c5434kA1X = (C5434kA1) c3030bB1.S;
                c4100fB2 = c3030bB1.R;
                Gg3.i(objH);
                c3030bB1.R = c4100fB2;
                c3030bB1.S = null;
                c3030bB1.W = 3;
                objH = c5434kA1X.f((String) objH, 25000L, c3030bB1);
                if (objH == xu) {
                    return xu;
                }
                c4100fB3 = c4100fB2;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4100fB3 = c3030bB1.R;
                Gg3.i(objH);
            }
            c0312Cz1 = (C0312Cz1) objH;
            if (c0312Cz1 == null) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "File bhejna shuru nahi ho paya.", false);
                if (!AbstractC8011tn2.o("error")) {
                    jSONObjectR2.put("_reason", "error");
                }
                return jSONObjectR2;
            }
            c4100fB3.getClass();
            ka1 = c0312Cz1.a;
            j = ka1.d;
            if (j >= 1048576) {
                strF = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1));
            } else {
                strF = AbstractC1329Mu.f(Math.max(1L, j / ((long) 1024)), " KB");
            }
            strJ2 = AbstractC1329Mu.j(new StringBuilder("'"), ka1.c, "' (", strF, ")");
            iC = AbstractC0094Ax.C(ka1.h);
            if (iC != 0 || iC == 1) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC0707Gu0.l(ka1.b(), strJ2, " bhejna chal raha hai (", "%). Poori pahunchne par main khud Boss ko bata dungi; dobara mat chalao. Rokna ho to PC hub me Cancel."), true);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "unverified");
                return jSONObjectR;
            }
            if (iC == 2) {
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strJ2, " server pe hai, par PC ko khabar bhejne wala relay abhi band hai; relay judte hi khabar chali jayegi aur PC lete hi main bata dungi. Dobara mat bhejna."), true);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "unverified");
                return jSONObjectR3;
            }
            if (iC == 3) {
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strJ2, " server pe chadh gayi aur PC ko khabar chali gayi, par PC ne abhi tak li NAHI (PC band ya offline ho sakta hai; file 24 ghante rakhi rahegi). PC lete hi main Boss ko bata dungi. Abhi 'pahunch gayi' mat bolna, aur dobara mat bhejna."), true);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "unverified");
                return jSONObjectR4;
            }
            if (iC == 4) {
                String str2 = ka1.m;
                String strE = ".";
                if (!AbstractC8011tn2.o(str2)) {
                    strE = AbstractC6079mb1.e(": PC pe yahan rakhi hai: ", str2, ".");
                } else {
                    String str3 = ka1.l;
                    if (!AbstractC8011tn2.o(str3)) {
                        strE = AbstractC6079mb1.e(": PC pe '", str3, "', Downloads/Maya Phone folder me.");
                    }
                }
                return AbstractC0094Ax.r("success", "message", NK.g(strJ2, " PC pe pahunch gayi", strE), true);
            }
            EnumC0323Dc0 enumC0323Dc0 = EnumC0323Dc0.i0;
            EnumC0323Dc0 enumC0323Dc1 = ka1.j;
            if (enumC0323Dc1 == enumC0323Dc0) {
                String str4 = ka1.k;
                if (!AbstractC8011tn2.o(str4)) {
                    strConcat = " PC ne kaha: ".concat(str4);
                } else {
                    strConcat = "";
                }
            } else {
                strConcat = "";
            }
            String strK = AbstractC7055qD2.k(strJ2, " PC tak NAHI gayi: ", Ta3.b(enumC0323Dc1), strConcat);
            if (enumC0323Dc1 == null || (str = enumC0323Dc1.O) == null) {
                str = "failed";
            }
            String strConcat2 = "file_".concat(str);
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", strK, false);
            if (strConcat2 == null || AbstractC8011tn2.o(strConcat2)) {
                return jSONObjectR5;
            }
            jSONObjectR5.put("_reason", strConcat2);
            return jSONObjectR5;
        }
        String strI = AbstractC7896tN0.i(objH, jSONObject, "query");
        String lowerCase = AbstractC0094Ax.j("type", jSONObject).toLowerCase(Locale.ROOT);
        strJ = AbstractC0094Ax.j("note", jSONObject);
        c5434kA1X = C5434kA1.s.x(context);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C3297cB1 c3297cB1 = new C3297cB1(context, c5434kA1X, strI, lowerCase, null);
        c3030bB1.R = this;
        c3030bB1.S = strJ;
        c3030bB1.T = c5434kA1X;
        c3030bB1.W = 1;
        objH = AbstractC5030if3.h(executorC8203uX, c3297cB1, c3030bB1);
        if (objH == xu) {
            return xu;
        }
        c4100fB1 = this;
        AbstractC2762aB1 abstractC2762aB1 = (AbstractC2762aB1) objH;
        if (abstractC2762aB1 instanceof ZA1) {
            return ((ZA1) abstractC2762aB1).a;
        }
        if (!(abstractC2762aB1 instanceof YA1)) {
            throw new C6288nN();
        }
        C0104Az1 c0104Az1 = ((YA1) abstractC2762aB1).a;
        c3030bB1.R = c4100fB1;
        c3030bB1.S = c5434kA1X;
        c3030bB1.T = null;
        c3030bB1.W = 2;
        objH = c5434kA1X.C(c0104Az1, strJ, c3030bB1);
        if (objH == xu) {
            return xu;
        }
        c4100fB2 = c4100fB1;
        c3030bB1.R = c4100fB2;
        c3030bB1.S = null;
        c3030bB1.W = 3;
        objH = c5434kA1X.f((String) objH, 25000L, c3030bB1);
        if (objH == xu) {
            return xu;
        }
        c4100fB3 = c4100fB2;
        c0312Cz1 = (C0312Cz1) objH;
        if (c0312Cz1 == null) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "File bhejna shuru nahi ho paya.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR2.put("_reason", "error");
            }
            return jSONObjectR2;
        }
        c4100fB3.getClass();
        ka1 = c0312Cz1.a;
        j = ka1.d;
        if (j >= 1048576) {
            strF = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1));
        } else {
            strF = AbstractC1329Mu.f(Math.max(1L, j / ((long) 1024)), " KB");
        }
        strJ2 = AbstractC1329Mu.j(new StringBuilder("'"), ka1.c, "' (", strF, ")");
        iC = AbstractC0094Ax.C(ka1.h);
        if (iC != 0) {
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC0707Gu0.l(ka1.b(), strJ2, " bhejna chal raha hai (", "%). Poori pahunchne par main khud Boss ko bata dungi; dobara mat chalao. Rokna ho to PC hub me Cancel."), true);
        if (AbstractC8011tn2.o("unverified")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "unverified");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object c(Context context, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3565dB1 c3565dB1;
        HA1 ha1J;
        C4100fB1 c4100fB1;
        String str;
        String strE;
        String str2;
        Context context2 = context;
        if (interfaceC4174fU instanceof C3565dB1) {
            c3565dB1 = (C3565dB1) interfaceC4174fU;
            int i = c3565dB1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3565dB1.W = i - Integer.MIN_VALUE;
            } else {
                c3565dB1 = new C3565dB1(this, interfaceC4174fU);
            }
        } else {
            c3565dB1 = new C3565dB1(this, interfaceC4174fU);
        }
        Object obj = c3565dB1.U;
        XU xu = XU.O;
        int i2 = c3565dB1.W;
        boolean z = true;
        if (i2 == 0) {
            Gg3.i(obj);
            ha1J = HA1.i.j(context2);
            c3565dB1.R = this;
            c3565dB1.S = context2;
            c3565dB1.T = ha1J;
            c3565dB1.W = 1;
            Object objB = ha1J.b(C7884tK0.d0, c3565dB1);
            if (objB != xu) {
                objB = UG2.a;
            }
            if (objB == xu) {
                return xu;
            }
            c4100fB1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HA1 ha1 = c3565dB1.T;
            Context context3 = c3565dB1.S;
            c4100fB1 = c3565dB1.R;
            Gg3.i(obj);
            ha1J = ha1;
            context2 = context3;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list = (List) ha1J.g.getValue();
        List list2 = (List) C5434kA1.s.x(context2).i.getValue();
        c4100fB1.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((C9185yA1) obj2).c.P) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            str = ".";
            if (!it.hasNext()) {
                break;
            }
            C9185yA1 c9185yA1 = (C9185yA1) it.next();
            boolean z2 = jCurrentTimeMillis - c9185yA1.g > 300000 ? z : false;
            String str3 = c9185yA1.b;
            String str4 = AbstractC8011tn2.o(str3) ? "PC pe ek kaam" : str3;
            String strA = a(c9185yA1, jCurrentTimeMillis);
            String strF = "";
            String str5 = c9185yA1.c == IA1.R ? "; rokne ka kaha gaya hai, PC ke jawab ka intezaar" : "";
            List list3 = list2;
            if (z2) {
                strF = AbstractC2951au1.f((jCurrentTimeMillis - c9185yA1.g) / 60000, "; PC se ", " minute se koi khabar nahi aayi");
            }
            arrayList.add("Chal raha hai: '" + ((Object) str4) + "' (" + strA + ")" + str5 + strF + ".");
            list2 = list3;
            z = true;
        }
        List list4 = list2;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            C9185yA1 c9185yA2 = (C9185yA1) obj3;
            String str6 = str;
            if (!c9185yA2.c.P && jCurrentTimeMillis - c9185yA2.h < 86400000) {
                arrayList3.add(obj3);
            }
            str = str6;
        }
        String str7 = str;
        for (C9185yA1 c9185yA3 : AbstractC6552oM.l0(arrayList3, 3)) {
            int iOrdinal = c9185yA3.c.ordinal();
            if (iOrdinal == 2) {
                str2 = "poora hua";
            } else if (iOrdinal == 3) {
                str2 = "poora nahi ho paya";
            } else if (iOrdinal != 4) {
                str2 = iOrdinal != 5 ? "list se hataya gaya" : "PC pe ab nahi chal raha (khatam kab hua, pata nahi)";
            } else {
                str2 = "rok diya gaya";
            }
            String str8 = c9185yA3.b;
            if (AbstractC8011tn2.o(str8)) {
                str8 = "PC pe ek kaam";
            }
            String str9 = c9185yA3.i;
            arrayList.add("Khatam: '" + ((Object) str8) + "' " + str2 + (AbstractC8011tn2.o(str9) ^ true ? ". PC ne kaha: ".concat(AbstractC5868ln2.p0(200, str9)) : str7));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            KA1 ka1 = (KA1) next;
            Iterator it3 = it2;
            if (AbstractC7055qD2.b(ka1.h) || jCurrentTimeMillis - ka1.s < 86400000) {
                arrayList4.add(next);
            }
            it2 = it3;
        }
        for (KA1 ka2 : AbstractC6552oM.l0(arrayList4, 5)) {
            String str10 = ka2.l;
            if (AbstractC8011tn2.o(str10)) {
                str10 = ka2.c;
            }
            long j = ka2.d;
            String str11 = "'" + ((Object) str10) + "' (" + (j >= 1048576 ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1)) : AbstractC1329Mu.f(Math.max(1L, j / ((long) 1024)), " KB")) + ")";
            int i3 = ka2.b;
            EnumC0323Dc0 enumC0323Dc0 = ka2.j;
            int i4 = ka2.h;
            String str12 = ka2.m;
            if (i3 == 1) {
                int iC = AbstractC0094Ax.C(i4);
                if (iC == 0 || iC == 1) {
                    strE = AbstractC0094Ax.i("File PC ko: ", str11, ", ", ka2.b(), "% gayi.");
                } else if (iC == 2) {
                    strE = AbstractC6079mb1.e("File PC ko: ", str11, " server pe hai, relay judte hi PC ko khabar jayegi.");
                } else if (iC == 3) {
                    strE = AbstractC6079mb1.e("File PC ko: ", str11, " server pe hai, PC ne abhi li nahi.");
                } else if (iC != 4) {
                    strE = AbstractC1258Mc0.j("File PC ko: ", str11, " nahi gayi: ", Ta3.b(enumC0323Dc0));
                } else {
                    strE = AbstractC1258Mc0.j("File PC ko: ", str11, " pahunch gayi", AbstractC8011tn2.o(str12) ^ true ? AbstractC6079mb1.e(", PC pe ", str12, str7) : str7);
                }
            } else {
                int iC2 = AbstractC0094Ax.C(i4);
                if (iC2 == 5) {
                    strE = AbstractC6079mb1.e("File PC se: ", str11, ", Data Saver on hai, Wi-Fi ka intezaar (PC hub me 'Abhi le lo').");
                } else if (iC2 != 6) {
                    strE = iC2 != 7 ? AbstractC1258Mc0.j("File PC se: ", str11, " nahi aa payi: ", Ta3.b(enumC0323Dc0)) : AbstractC6079mb1.f("File PC se: ", str11, " aa gayi, ", str12, " me.");
                } else {
                    strE = AbstractC0094Ax.i("File PC se: ", str11, " aa rahi hai, ", ka2.b(), "%.");
                }
            }
            arrayList.add(strE);
        }
        if (!arrayList.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62).concat("\n(Ye phone pe rakha haal hai. PC se taaza haal chahiye to ask_my_pc se 'kaam ka kya hua' poochho: wo usi chalte kaam me jayega, naya kaam shuru nahi karega.)"), true);
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi PC pe mera diya koi kaam nahi chal raha, aur koi file aa-ja nahi rahi.", false);
        if (AbstractC8011tn2.o("nothing_to_do")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "nothing_to_do");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x0136  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:68:0x014d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0151  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, NR1 nr1, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3832eB1 c3832eB1;
        C4100fB1 c4100fB1;
        C9185yA1 c9185yA1;
        AbstractC9398yz1 abstractC9398yz1;
        String strE;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        String str;
        if (interfaceC4174fU instanceof C3832eB1) {
            c3832eB1 = (C3832eB1) interfaceC4174fU;
            int i = c3832eB1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3832eB1.V = i - Integer.MIN_VALUE;
            } else {
                c3832eB1 = new C3832eB1(this, interfaceC4174fU);
            }
        } else {
            c3832eB1 = new C3832eB1(this, interfaceC4174fU);
        }
        Object objB = c3832eB1.T;
        XU xu = XU.O;
        int i2 = c3832eB1.V;
        if (i2 != 0) {
            if (i2 == 1) {
                nr1 = (NR1) c3832eB1.S;
                c4100fB1 = (C4100fB1) c3832eB1.R;
                Gg3.i(objB);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4100fB1 = (C4100fB1) c3832eB1.S;
                c9185yA1 = (C9185yA1) c3832eB1.R;
                Gg3.i(objB);
            }
            abstractC9398yz1 = (AbstractC9398yz1) objB;
            c4100fB1.getClass();
            if (c9185yA1 != null || (str = c9185yA1.b) == null) {
                strE = "";
            } else {
                String str2 = AbstractC8011tn2.o(str) ^ true ? str : null;
                if (str2 == null || (strE = AbstractC6079mb1.e(" ('", str2, "')")) == null) {
                    strE = "";
                }
            }
            if (abstractC9398yz1 instanceof C8594vz1) {
                StringBuilder sbB = AbstractC2868ab2.b("PC pe kaam", strE, " rok diya. PC ne kaha: ");
                sbB.append(((C8594vz1) abstractC9398yz1).a);
                return AbstractC0094Ax.r("success", "message", sbB.toString(), true);
            }
            if (abstractC9398yz1 instanceof C8862wz1) {
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC2868ab2.b("Stop PC tak pahunch gaya, PC kaam", strE, " rok raha hai: jo tool us pal chal raha hai wo apna kaam poora karke rukega. PC ne kaha: "), ((C8862wz1) abstractC9398yz1).a, ". Ruk jaane ki khabar khud aayegi."), true);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "unverified");
                return jSONObjectR4;
            }
            if (abstractC9398yz1 instanceof C8326uz1) {
                String str3 = ((C8326uz1) abstractC9398yz1).a;
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("PC pe is phone ka diya koi kaam chal hi nahi raha tha", AbstractC8011tn2.o(str3) ^ true ? AbstractC6079mb1.e(" (PC ne kaha: ", str3, ")") : "", "."), false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "nothing_to_do");
                return jSONObjectR3;
            }
            if (abstractC9398yz1.equals(C9130xz1.b)) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Stop PC tak nahi pahuncha: relay se connection nahi hai. Net theek hote hi PC hub me Stop dabana ya Boss phir bole. Kaam shayad abhi bhi chal raha hai.", false);
                if (AbstractC8011tn2.o("unreachable")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "unreachable");
                return jSONObjectR2;
            }
            if (abstractC9398yz1.equals(C9130xz1.a)) {
                throw new C6288nN();
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Stop bhej diya par PC ne 20 second me jawab nahi diya, to pata nahi kaam ruka ya nahi. PC hub me haal dikhega; ruka to khabar khud aayegi.", false);
            if (AbstractC8011tn2.o("pc_timeout")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "pc_timeout");
            return jSONObjectR;
        }
        Gg3.i(objB);
        HA1 ha1J = HA1.i.j(context);
        c3832eB1.R = this;
        c3832eB1.S = nr1;
        c3832eB1.V = 1;
        objB = ha1J.b(C7884tK0.e0, c3832eB1);
        if (objB == xu) {
            return xu;
        }
        c4100fB1 = this;
        C9185yA1 c9185yA2 = (C9185yA1) objB;
        String str4 = c9185yA2 != null ? c9185yA2.a : null;
        c3832eB1.R = c9185yA2;
        c3832eB1.S = c4100fB1;
        c3832eB1.V = 2;
        Object objH = nr1.h(str4, 20000L, c3832eB1);
        if (objH == xu) {
            return xu;
        }
        objB = objH;
        c9185yA1 = c9185yA2;
        abstractC9398yz1 = (AbstractC9398yz1) objB;
        c4100fB1.getClass();
        if (c9185yA1 != null) {
            strE = "";
        } else {
            strE = "";
        }
        if (abstractC9398yz1 instanceof C8594vz1) {
            StringBuilder sbB2 = AbstractC2868ab2.b("PC pe kaam", strE, " rok diya. PC ne kaha: ");
            sbB2.append(((C8594vz1) abstractC9398yz1).a);
            return AbstractC0094Ax.r("success", "message", sbB2.toString(), true);
        }
        if (abstractC9398yz1 instanceof C8862wz1) {
            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC2868ab2.b("Stop PC tak pahunch gaya, PC kaam", strE, " rok raha hai: jo tool us pal chal raha hai wo apna kaam poora karke rukega. PC ne kaha: "), ((C8862wz1) abstractC9398yz1).a, ". Ruk jaane ki khabar khud aayegi."), true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "unverified");
            return jSONObjectR4;
        }
        if (abstractC9398yz1 instanceof C8326uz1) {
            String str5 = ((C8326uz1) abstractC9398yz1).a;
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("PC pe is phone ka diya koi kaam chal hi nahi raha tha", AbstractC8011tn2.o(str5) ^ true ? AbstractC6079mb1.e(" (PC ne kaha: ", str5, ")") : "", "."), false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "nothing_to_do");
            return jSONObjectR3;
        }
        if (abstractC9398yz1.equals(C9130xz1.b)) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Stop PC tak nahi pahuncha: relay se connection nahi hai. Net theek hote hi PC hub me Stop dabana ya Boss phir bole. Kaam shayad abhi bhi chal raha hai.", false);
            if (AbstractC8011tn2.o("unreachable")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "unreachable");
            return jSONObjectR2;
        }
        if (abstractC9398yz1.equals(C9130xz1.a)) {
            throw new C6288nN();
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Stop bhej diya par PC ne 20 second me jawab nahi diya, to pata nahi kaam ruka ya nahi. PC hub me haal dikhega; ruka to khabar khud aayegi.", false);
        if (AbstractC8011tn2.o("pc_timeout")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "pc_timeout");
        return jSONObjectR;
    }
}
