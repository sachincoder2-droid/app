package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: cu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3486cu1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C4289fu1 U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3486cu1(C4289fu1 c4289fu1, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c4289fu1;
        this.V = jSONObject;
    }

    public static final String x(CG2 cg2, H52 h52) {
        String strQ;
        if (h52.b == 4) {
            strQ = "phone ki apni settings";
        } else {
            strQ = AbstractC6552oM.Q(O52.b(h52), " > ", null, null, new C8006tm1(cg2, 2), 30);
            if (strQ.length() == 0) {
                strQ = "menu";
            }
        }
        return AbstractC6079mb1.f("'", cg2.a(new Object[0], h52.c), "' (", strQ, ")");
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3486cu1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3486cu1 c3486cu1 = new C3486cu1(this.U, this.V, interfaceC4174fU);
        c3486cu1.T = obj;
        return c3486cu1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object nu1;
        Object l52;
        String strName;
        EnumC8831wr2 enumC8831wr2;
        Object objD;
        String strJ;
        Object objA;
        XU xu = XU.O;
        int i = this.S;
        C4289fu1 c4289fu1 = this.U;
        try {
            if (i != 0) {
                if (i == 1) {
                    strJ = (String) this.T;
                    Gg3.i(obj);
                    objA = obj;
                } else {
                    if (i == 2) {
                        Gg3.i(obj);
                        return obj;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                    objD = obj;
                }
                return (JSONObject) objD;
            }
            Gg3.i(obj);
            Iterator it = C4289fu1.c.iterator();
            do {
                if (!it.hasNext()) {
                    strJ = null;
                    break;
                }
                strJ = AbstractC0094Ax.j((String) it.next(), this.V);
                if (strJ.length() <= 0) {
                    strJ = null;
                }
            } while (strJ == null);
            if (strJ == null) {
                strJ = "";
            }
            if (strJ.length() == 0) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsi setting ya page kholna hai? query me user ke shabd bhejo (jaise 'battery saver').", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            L12 l12 = L12.a;
            Context context = c4289fu1.a;
            this.T = strJ;
            this.S = 1;
            objA = l12.a(context, this);
            if (objA == xu) {
                return xu;
            }
            nu1 = (Z52) objA;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Settings ki search abhi taiyaar nahi ho payi. User ko Settings khud kholne ko bolo.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR2.put("_reason", "error");
            }
            return jSONObjectR2;
        }
        L12 l13 = L12.a;
        List listB = L12.b((Z52) nu1, strJ, 8);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listB) {
            C3208br2 c3208br2 = O52.a;
            H52 h52D = O52.d(((W52) obj2).a);
            if ((h52D != null ? h52D.b : 0) != 3) {
                arrayList.add(obj2);
            }
        }
        CG2 cg2 = new CG2(c4289fu1.a, EnumC8942xG2.HINGLISH);
        H52 h52D2 = O52.d(strJ);
        if (h52D2 != null) {
            if (h52D2.b == 3) {
                h52D2 = null;
            }
            if (h52D2 != null) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("SETTINGS search exact key=" + h52D2.a);
                String strX = x(cg2, h52D2);
                this.T = null;
                this.S = 2;
                Object objD2 = C4289fu1.d(c4289fu1, h52D2, strX, this);
                return objD2 == xu ? xu : objD2;
            }
        }
        File file2 = AbstractC3806e6.a;
        int length = strJ.length();
        int size = arrayList.size();
        W52 w52 = (W52) AbstractC6552oM.K(arrayList);
        String str = w52 != null ? w52.a : null;
        StringBuilder sbK = AbstractC1329Mu.k(length, size, "SETTINGS search q_len=", " hits=", " top=");
        sbK.append(str);
        AbstractC3806e6.c(sbK.toString());
        boolean zIsEmpty = arrayList.isEmpty();
        M52 m52 = M52.b;
        if (zIsEmpty) {
            l52 = m52;
        } else {
            W52 w53 = (W52) arrayList.get(0);
            ArrayList<W52> arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (w53.b - ((W52) obj3).b < 0.06f) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (W52 w54 : arrayList2) {
                C3208br2 c3208br3 = O52.a;
                H52 h52D3 = O52.d(w54.a);
                if (h52D3 == null || (strName = h52D3.g) == null) {
                    H52 h52D4 = O52.d(w54.a);
                    strName = (h52D4 == null || (enumC8831wr2 = h52D4.n) == null) ? null : enumC8831wr2.name();
                }
                if (strName != null) {
                    arrayList3.add(strName);
                }
            }
            boolean z = AbstractC6552oM.C(arrayList3).size() <= 1;
            if (w53.b < 0.75f || !(arrayList2.size() == 1 || z)) {
                List listL0 = AbstractC6552oM.l0(arrayList, 3);
                ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(listL0, 10));
                Iterator it2 = listL0.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((W52) it2.next()).a);
                }
                l52 = new L52(arrayList4);
            } else {
                l52 = new N52(w53.a);
            }
        }
        if (l52.equals(m52)) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' naam ki koi Maya setting ya page nahi mila. Phone ki apni setting ho to open_settings; Maya ki koi setting awaaz se badalni ho to maya_settings. Kuch nahi khula."), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "not_found");
            return jSONObjectR3;
        }
        if (!(l52 instanceof L52)) {
            if (!(l52 instanceof N52)) {
                throw new C6288nN();
            }
            C3208br2 c3208br4 = O52.a;
            String str2 = ((N52) l52).b;
            H52 h52D5 = O52.d(str2);
            String strX2 = x(cg2, O52.d(str2));
            this.T = null;
            this.S = 3;
            objD = C4289fu1.d(c4289fu1, h52D5, strX2, this);
            if (objD == xu) {
                return xu;
            }
            return (JSONObject) objD;
        }
        C3208br2 c3208br5 = O52.a;
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = ((L52) l52).b.iterator();
        while (it3.hasNext()) {
            H52 h52D6 = O52.d((String) it3.next());
            if (h52D6 != null) {
                arrayList5.add(h52D6);
            }
        }
        ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
        int i2 = 0;
        for (Object obj4 : arrayList5) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            arrayList6.add(i3 + ") " + x(cg2, (H52) obj4));
            i2 = i3;
        }
        JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", strJ, "' se ye milte hain: ", AbstractC6552oM.Q(arrayList6, ", ", null, null, null, 62), ". User se poochho kaunsa kholna hai, phir open_setting query=<uska naam> bhejo. Kuch nahi khula."), false);
        if (AbstractC8011tn2.o("ambiguous")) {
            return jSONObjectR4;
        }
        jSONObjectR4.put("_reason", "ambiguous");
        return jSONObjectR4;
    }
}
