package defpackage;

import android.content.Context;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class HU2 {
    public static final Set b = B52.i(KU2.ABOUT_USER, KU2.PEOPLE, KU2.PREFERENCES, KU2.PROJECTS, KU2.DEVICES);
    public static final SimpleDateFormat c = new SimpleDateFormat("EEE HH:mm", Locale.US);
    public final Context a;

    public HU2(Context context) {
        this.a = context;
    }

    public static String b(C6758p70 c6758p70) {
        String str = c.format(new Date(c6758p70.b));
        EnumC2167Uv1 enumC2167Uv1 = c6758p70.h;
        String strE = enumC2167Uv1 != null ? AbstractC6079mb1.e(" [", enumC2167Uv1.name().toLowerCase(Locale.ROOT), "]") : null;
        if (strE == null) {
            strE = "";
        }
        String str2 = c6758p70.g.h;
        String strConcat = str2 != null ? " in ".concat(str2) : null;
        return AbstractC1329Mu.i(c6758p70.d, strE, strConcat != null ? strConcat : "", AbstractC6079mb1.i(str, " "));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0265 A[Catch: all -> 0x026d, TryCatch #3 {all -> 0x026d, blocks: (B:98:0x025b, B:100:0x0265, B:103:0x0270, B:105:0x02a4, B:106:0x02aa), top: B:126:0x025b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02a4 A[Catch: all -> 0x026d, TryCatch #3 {all -> 0x026d, blocks: (B:98:0x025b, B:100:0x0265, B:103:0x0270, B:105:0x02a4, B:106:0x02aa), top: B:126:0x025b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0316  */
    /* JADX WARN: Code duplicated, block: B:112:0x0317 A[Catch: all -> 0x0328, TryCatch #0 {all -> 0x0328, blocks: (B:94:0x0252, B:109:0x0310, B:113:0x031c, B:112:0x0317, B:108:0x030a, B:98:0x025b, B:100:0x0265, B:103:0x0270, B:105:0x02a4, B:106:0x02aa), top: B:120:0x0252, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x025b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:56:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0148  */
    /* JADX WARN: Code duplicated, block: B:60:0x0151  */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x023d  */
    /* JADX WARN: Code duplicated, block: B:92:0x024b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0258 A[DONT_GENERATE] */
    public final Object a(C2240Vn2 c2240Vn2, C7398rW2 c7398rW2, IU2 iu2, String str, List list, InterfaceC4174fU interfaceC4174fU) {
        FU2 fu2;
        KU2 ku2;
        Object nu1;
        Object objQ;
        Throwable th;
        String str2;
        String string;
        boolean zBooleanValue;
        String strD;
        C6869pY0 c6869pY0A;
        String string2;
        String string3;
        List listS;
        String str3;
        String string4;
        String string5;
        LU2 lu2;
        HE2 he2R;
        Iterator it;
        String string6;
        String str4;
        String str5;
        Object nu2;
        Throwable thA;
        File file;
        File file2;
        C7398rW2 c7398rW3 = c7398rW2;
        if (interfaceC4174fU instanceof FU2) {
            fu2 = (FU2) interfaceC4174fU;
            int i = fu2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                fu2.V = i - Integer.MIN_VALUE;
            } else {
                fu2 = new FU2(this, interfaceC4174fU);
            }
        } else {
            fu2 = new FU2(this, interfaceC4174fU);
        }
        Object obj = fu2.T;
        XU xu = XU.O;
        int i2 = fu2.V;
        if (i2 == 0) {
            Gg3.i(obj);
            ku2 = iu2.a;
            try {
                C3302cC2 c3302cC2 = C3302cC2.a;
                String strC = C3302cC2.c("wikiSystem", new C5911ly1("maxChars", "2400"));
                String strK = c7398rW3.K(ku2);
                List list2 = iu2.b;
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(b((C6758p70) it2.next()));
                }
                String strE = AbstractC9589zg3.e(ku2, str, strK, arrayList, b.contains(ku2) ? list : Q50.O);
                if (strC == null || strE == null) {
                    nu1 = null;
                } else {
                    fu2.R = c7398rW3;
                    fu2.S = ku2;
                    fu2.V = 1;
                    objQ = C2240Vn2.q(c2240Vn2, strC, strE, fu2);
                    if (objQ == xu) {
                        return xu;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            str2 = (String) nu1;
            if (str2 != null) {
                string = AbstractC5868ln2.s0(str2).toString();
            } else {
                string = null;
            }
            if (string == null) {
                string = "";
            }
            zBooleanValue = false;
            if (string.length() == 0) {
                lu2 = new LU2("", "");
            } else {
                strD = AbstractC9589zg3.d(string);
                c6869pY0A = AbstractC3697dg3.a(Pattern.compile("(?im)^\\s*summary\\s*[:\\-]\\s*(.+)$").matcher(strD), 0, strD);
                if (c6869pY0A != null) {
                    string2 = AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0A.a()).get(1)).toString();
                    ZB0 zb0B = c6869pY0A.b();
                    strD = AbstractC5868ln2.s0(AbstractC5868ln2.Y(zb0B.O, strD, zb0B.P + 1).toString()).toString();
                } else {
                    string2 = "";
                }
                string3 = AbstractC5868ln2.s0(AbstractC5868ln2.X("---", strD)).toString();
                listS = AbstractC5868ln2.S(string3);
                str3 = (String) AbstractC6552oM.K(listS);
                if (str3 != null) {
                    string4 = AbstractC5868ln2.s0(str3).toString();
                } else {
                    string4 = null;
                }
                if (string4 == null) {
                    string4 = "";
                }
                if (string4.length() < 80 && AbstractC8011tn2.l(string4, ":", false) && !AbstractC8011tn2.u(string4, "#", false) && !AbstractC8011tn2.u(string4, "-", false) && !AbstractC8011tn2.u(string4, "*", false)) {
                    string3 = AbstractC5868ln2.s0(AbstractC6552oM.Q(AbstractC6552oM.D(listS, 1), "\n", null, null, null, 62)).toString();
                }
                string5 = AbstractC5868ln2.s0(AbstractC9589zg3.d(string3)).toString();
                if (string2.length() == 0) {
                    he2R = AbstractC5868ln2.R(string5);
                    it = he2R.a.iterator();
                    do {
                        if (it.hasNext()) {
                            string6 = null;
                            break;
                        }
                        string6 = AbstractC5868ln2.s0(AbstractC5868ln2.x0(AbstractC5868ln2.s0((String) he2R.b.k(it.next())).toString(), '#', '-', '*', '>')).toString();
                    } while (string6.length() <= 12);
                    string2 = string6 != null ? string6 : "";
                }
                lu2 = new LU2(AbstractC5868ln2.p0(110, AbstractC5868ln2.s0(AbstractC5868ln2.X("-", AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(string2.replace('\n', ' ').replace('\r', ' ')).replaceAll(" ")).toString())).toString()), AbstractC5868ln2.s0(AbstractC5868ln2.p0(2400, string5)).toString());
            }
            if (!(!AbstractC8011tn2.o(lu2.b))) {
                File file3 = AbstractC3806e6.a;
                AbstractC0094Ax.v("WIKI ", ku2.O, " — no usable answer, keeping previous page");
                return Boolean.FALSE;
            }
            str4 = lu2.b;
            str5 = lu2.a;
            synchronized (c7398rW3.R) {
                try {
                    if (AbstractC8011tn2.o(str4)) {
                        try {
                            if (!((File) c7398rW3.P).exists()) {
                                ((File) c7398rW3.P).mkdirs();
                            }
                            file = new File((File) c7398rW3.P, ku2.a() + ".tmp");
                            AbstractC3946ed0.q(file, str4);
                            file2 = new File((File) c7398rW3.P, ku2.a());
                            if (!file.renameTo(file2)) {
                                AbstractC3946ed0.q(file2, str4);
                                file.delete();
                            }
                            JSONObject jSONObjectL = c7398rW3.L();
                            jSONObjectL.put(ku2.O, new JSONObject().put("s", AbstractC5868ln2.p0(110, AbstractC5868ln2.s0(AbstractC5868ln2.X("-", AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(str5.replace('\n', ' ').replace('\r', ' ')).replaceAll(" ")).toString())).toString())).put("at", System.currentTimeMillis()));
                            AbstractC3946ed0.q((File) c7398rW3.Q, jSONObjectL.toString());
                            nu2 = Boolean.TRUE;
                        } catch (Throwable th3) {
                            nu2 = new NU1(th3);
                        }
                        thA = OU1.a(nu2);
                        if (thA == null) {
                            thA.getMessage();
                            nu2 = Boolean.FALSE;
                        }
                        zBooleanValue = ((Boolean) nu2).booleanValue();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return Boolean.valueOf(zBooleanValue);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        KU2 ku3 = fu2.S;
        C7398rW2 c7398rW4 = fu2.R;
        try {
            Gg3.i(obj);
            objQ = obj;
            ku2 = ku3;
            c7398rW3 = c7398rW4;
        } catch (Throwable th5) {
            th = th5;
            ku2 = ku3;
            c7398rW3 = c7398rW4;
            nu1 = new NU1(th);
        }
        nu1 = (String) objQ;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        str2 = (String) nu1;
        if (str2 != null) {
            string = AbstractC5868ln2.s0(str2).toString();
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        zBooleanValue = false;
        if (string.length() == 0) {
            lu2 = new LU2("", "");
        } else {
            strD = AbstractC9589zg3.d(string);
            c6869pY0A = AbstractC3697dg3.a(Pattern.compile("(?im)^\\s*summary\\s*[:\\-]\\s*(.+)$").matcher(strD), 0, strD);
            if (c6869pY0A != null) {
                string2 = AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0A.a()).get(1)).toString();
                ZB0 zb0B2 = c6869pY0A.b();
                strD = AbstractC5868ln2.s0(AbstractC5868ln2.Y(zb0B2.O, strD, zb0B2.P + 1).toString()).toString();
            } else {
                string2 = "";
            }
            string3 = AbstractC5868ln2.s0(AbstractC5868ln2.X("---", strD)).toString();
            listS = AbstractC5868ln2.S(string3);
            str3 = (String) AbstractC6552oM.K(listS);
            if (str3 != null) {
                string4 = AbstractC5868ln2.s0(str3).toString();
            } else {
                string4 = null;
            }
            if (string4 == null) {
                string4 = "";
            }
            if (string4.length() < 80) {
                string3 = AbstractC5868ln2.s0(AbstractC6552oM.Q(AbstractC6552oM.D(listS, 1), "\n", null, null, null, 62)).toString();
            }
            string5 = AbstractC5868ln2.s0(AbstractC9589zg3.d(string3)).toString();
            if (string2.length() == 0) {
                he2R = AbstractC5868ln2.R(string5);
                it = he2R.a.iterator();
                do {
                    if (it.hasNext()) {
                        string6 = null;
                        break;
                    }
                    string6 = AbstractC5868ln2.s0(AbstractC5868ln2.x0(AbstractC5868ln2.s0((String) he2R.b.k(it.next())).toString(), '#', '-', '*', '>')).toString();
                } while (string6.length() <= 12);
                string2 = string6 != null ? string6 : "";
            }
            lu2 = new LU2(AbstractC5868ln2.p0(110, AbstractC5868ln2.s0(AbstractC5868ln2.X("-", AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(string2.replace('\n', ' ').replace('\r', ' ')).replaceAll(" ")).toString())).toString()), AbstractC5868ln2.s0(AbstractC5868ln2.p0(2400, string5)).toString());
        }
        if (!(!AbstractC8011tn2.o(lu2.b))) {
            File file4 = AbstractC3806e6.a;
            AbstractC0094Ax.v("WIKI ", ku2.O, " — no usable answer, keeping previous page");
            return Boolean.FALSE;
        }
        str4 = lu2.b;
        str5 = lu2.a;
        synchronized (c7398rW3.R) {
            if (AbstractC8011tn2.o(str4)) {
                if (!((File) c7398rW3.P).exists()) {
                    ((File) c7398rW3.P).mkdirs();
                }
                file = new File((File) c7398rW3.P, ku2.a() + ".tmp");
                AbstractC3946ed0.q(file, str4);
                file2 = new File((File) c7398rW3.P, ku2.a());
                if (!file.renameTo(file2)) {
                    AbstractC3946ed0.q(file2, str4);
                    file.delete();
                }
                JSONObject jSONObjectL2 = c7398rW3.L();
                jSONObjectL2.put(ku2.O, new JSONObject().put("s", AbstractC5868ln2.p0(110, AbstractC5868ln2.s0(AbstractC5868ln2.X("-", AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(str5.replace('\n', ' ').replace('\r', ' ')).replaceAll(" ")).toString())).toString())).put("at", System.currentTimeMillis()));
                AbstractC3946ed0.q((File) c7398rW3.Q, jSONObjectL2.toString());
                nu2 = Boolean.TRUE;
                thA = OU1.a(nu2);
                if (thA == null) {
                    thA.getMessage();
                    nu2 = Boolean.FALSE;
                }
                zBooleanValue = ((Boolean) nu2).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0287  */
    /* JADX WARN: Code duplicated, block: B:131:0x0290  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ca A[Catch: all -> 0x02d6, TRY_LEAVE, TryCatch #2 {all -> 0x02d6, blocks: (B:133:0x0298, B:134:0x02c4, B:136:0x02ca), top: B:194:0x0298 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:146:0x0304  */
    /* JADX WARN: Code duplicated, block: B:148:0x033a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x033b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0348  */
    /* JADX WARN: Code duplicated, block: B:153:0x0350  */
    /* JADX WARN: Code duplicated, block: B:154:0x0352  */
    /* JADX WARN: Code duplicated, block: B:156:0x0358  */
    /* JADX WARN: Code duplicated, block: B:157:0x035c  */
    /* JADX WARN: Code duplicated, block: B:160:0x036b A[LOOP:0: B:158:0x0365->B:160:0x036b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x0386  */
    /* JADX WARN: Code duplicated, block: B:169:0x039a  */
    /* JADX WARN: Code duplicated, block: B:172:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:181:0x03d0 A[LOOP:3: B:179:0x03ca->B:181:0x03d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:202:0x03e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x039e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [y70] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r12v17, types: [NU1] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r2v41, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v44, types: [Q50] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x033b -> B:150:0x0340). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.InterfaceC4174fU r27) {
        /*
            Method dump skipped, instruction units count: 1055
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.HU2.c(fU):java.lang.Object");
    }
}
