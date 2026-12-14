package defpackage;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: uL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8155uL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ML T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8155uL(ML ml, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ml;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8155uL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8155uL(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x029a  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        String str2;
        List listQ0;
        NJ nj;
        Iterator it;
        String str3;
        String strConcat;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return obj;
        }
        Gg3.i(obj);
        SimpleDateFormat simpleDateFormat = ML.i;
        ML ml = this.T;
        JSONObject jSONObject = this.U;
        String strP = ml.p(jSONObject, true);
        C4410gM c4410gM = ml.e;
        C3064bK c3064bKE = c4410gM.e(strP);
        if (c3064bKE == null) {
            this.S = 1;
            Object objN = ml.n(strP, this);
            return objN == xu ? xu : objN;
        }
        String strJ = AbstractC0094Ax.j("file", jSONObject);
        if (AbstractC8011tn2.o(strJ)) {
            strJ = c3064bKE.e;
        }
        int iOptInt = jSONObject.optInt("from", 0);
        int iOptInt2 = jSONObject.optInt("to", 0);
        File file = AbstractC3806e6.a;
        StringBuilder sbB = AbstractC2868ab2.b("  read_website_code: project='", strP, "' -> '");
        String str4 = c3064bKE.a;
        AbstractC0707Gu0.p(sbB, str4, "', file='", strJ, "', range=");
        sbB.append(iOptInt);
        sbB.append("-");
        sbB.append(iOptInt2);
        AbstractC3806e6.c(sbB.toString());
        String str5 = "message";
        String str6 = "success";
        String str7 = "'";
        String str8 = c3064bKE.b;
        if (iOptInt > 0 && iOptInt2 >= iOptInt) {
            String strN = c4410gM.n(iOptInt, iOptInt2, str4, strJ);
            if (strN == null) {
                return ML.d(ml, c3064bKE, strJ);
            }
            String strP0 = AbstractC5868ln2.p0(8000, strN);
            StringBuilder sbN = AbstractC0094Ax.n("'", str8, "' / ", strJ, ", line ");
            AbstractC0094Ax.x(sbN, iOptInt, "-", iOptInt2, ":\n");
            sbN.append(strP0);
            return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
        }
        InterfaceC3874eM interfaceC3874eMM = c4410gM.m(str4, strJ);
        if (!(interfaceC3874eMM instanceof C3072bM)) {
            return ML.d(ml, c3064bKE, strJ);
        }
        String str9 = ((C3072bM) interfaceC3874eMM).a;
        if (str9.length() == 0) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str8, "' / ", strJ, " maujood hai par bilkul khaali hai (0 characters). Isme abhi kuch likha hi nahi gaya."), true);
        }
        if (str9.length() <= 8000) {
            StringBuilder sbN2 = AbstractC0094Ax.n("'", str8, "' / ", strJ, ":\n");
            sbN2.append(str9);
            return AbstractC0094Ax.r("success", "message", sbN2.toString(), true);
        }
        LQ1 lq1 = OJ.a;
        if (str9.length() == 0) {
            nj = new NJ(strJ, 0, 0, Q50.O, false);
            str7 = "'";
            str2 = "' / ";
            str = "message";
            str6 = "success";
        } else {
            String str10 = "' / ";
            List listE0 = AbstractC5868ln2.e0(str9, new String[]{"\n"});
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listE0.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                String string = AbstractC5868ln2.u0((String) next).toString();
                if (AbstractC8011tn2.o(string)) {
                    it = it2;
                    str3 = str5;
                } else {
                    C6869pY0 c6869pY0B = LQ1.b(OJ.b, string);
                    if (c6869pY0B != null) {
                        strConcat = AbstractC6079mb1.f("<", ((String) ((C6333nY0) c6869pY0B.a()).get(1)).toLowerCase(Locale.ROOT), " id=", AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B.a()).get(2)).toString(), ">");
                        it = it2;
                        str3 = str5;
                    } else {
                        C6869pY0 c6869pY0B2 = LQ1.b(OJ.c, string);
                        if (c6869pY0B2 != null) {
                            it = it2;
                            str3 = str5;
                            String str11 = (String) AbstractC6552oM.K(AbstractC5868ln2.e0(AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B2.a()).get(2)).toString(), new String[]{" "}));
                            if (str11 == null) {
                                str11 = "";
                            }
                            if (str11.length() > 0) {
                                strConcat = AbstractC6079mb1.f("<", ((String) ((C6333nY0) c6869pY0B2.a()).get(1)).toLowerCase(Locale.ROOT), " .", str11, ">");
                            }
                        } else {
                            it = it2;
                            str3 = str5;
                        }
                        C6869pY0 c6869pY0B3 = LQ1.b(OJ.a, string);
                        if (c6869pY0B3 != null) {
                            strConcat = AbstractC6079mb1.e("<", ((String) ((C6333nY0) c6869pY0B3.a()).get(1)).toLowerCase(Locale.ROOT), ">");
                        } else {
                            C6869pY0 c6869pY0B4 = LQ1.b(OJ.d, string);
                            if (c6869pY0B4 != null) {
                                strConcat = "function " + ((C6333nY0) c6869pY0B4.a()).get(1) + "()";
                            } else {
                                C6869pY0 c6869pY0B5 = LQ1.b(OJ.e, string);
                                if (c6869pY0B5 != null) {
                                    strConcat = ((C6333nY0) c6869pY0B5.a()).get(1) + " = (…) =>";
                                } else {
                                    C6869pY0 c6869pY0B6 = LQ1.b(OJ.f, string);
                                    if (c6869pY0B6 != null) {
                                        strConcat = ((C6333nY0) c6869pY0B6.a()).get(1) + " " + ((C6333nY0) c6869pY0B6.a()).get(2);
                                    } else {
                                        C6869pY0 c6869pY0B7 = LQ1.b(OJ.g, string);
                                        if (c6869pY0B7 != null) {
                                            String string2 = AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B7.a()).get(1)).toString();
                                            if (string2.length() <= 0 || string2.length() > 80) {
                                                strConcat = null;
                                            } else {
                                                strConcat = string2.concat(" {");
                                            }
                                        } else {
                                            strConcat = null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (strConcat != null) {
                        arrayList.add(new MJ(i3, strConcat));
                    }
                }
                i2 = i3;
                str5 = str3;
                it2 = it;
            }
            str = str5;
            boolean z = arrayList.size() > 60;
            int size = listE0.size();
            int length = str9.length();
            if (z) {
                int i4 = 59;
                double size2 = ((double) arrayList.size()) / ((double) 59);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                double d = 0.0d;
                while (true) {
                    if (linkedHashSet.size() >= i4) {
                        str2 = str10;
                        break;
                    }
                    str2 = str10;
                    if (d >= arrayList.size()) {
                        break;
                    }
                    linkedHashSet.add(arrayList.get((int) d));
                    d += size2;
                    str10 = str2;
                    i4 = 59;
                }
                linkedHashSet.add(AbstractC6552oM.R(arrayList));
                listQ0 = AbstractC6552oM.q0(linkedHashSet);
            } else {
                str2 = str10;
                listQ0 = arrayList;
            }
            nj = new NJ(strJ, size, length, listQ0, z);
        }
        int length2 = str9.length();
        StringBuilder sb = new StringBuilder();
        sb.append(nj.a);
        sb.append(" — ");
        sb.append(nj.b);
        sb.append(" lines, ");
        sb.append(nj.c);
        sb.append(" characters\n");
        List<MJ> list = nj.d;
        if (list.isEmpty()) {
            sb.append("(koi landmark nahi mila — poori file chhoti hai ya plain text hai)\n");
        } else {
            for (MJ mj : list) {
                sb.append("  ");
                sb.append(AbstractC5868ln2.U(String.valueOf(mj.a), 5, ' '));
                sb.append("  ");
                sb.append(mj.b);
                sb.append('\n');
            }
            if (nj.e) {
                sb.append("  … (aur bhi landmark hain — LINES <from> <to> se beech ka hissa padho)\n");
            }
        }
        String string3 = sb.toString();
        String strP1 = AbstractC5868ln2.p0(2500, str9);
        StringBuilder sbN3 = AbstractC0094Ax.n(str7, str8, str2, strJ, " badi file hai (");
        AbstractC0094Ax.s(length2, " characters), isliye poori nahi bheji.\n\n", string3, "\nSHURU KA HISSA:\n", sbN3);
        return AbstractC0094Ax.r(str6, str, NK.h(sbN3, strP1, "\n\n(Aur chahiye to `read_website_code` ko 'from' aur 'to' line number ke saath dobara chalao.)"), true);
    }
}
