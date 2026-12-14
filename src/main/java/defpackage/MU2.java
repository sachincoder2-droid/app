package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class MU2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ NU2 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MU2(String str, NU2 nu2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = nu2;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MU2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new MU2(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0381  */
    /* JADX WARN: Code duplicated, block: B:153:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:154:0x03af  */
    /* JADX WARN: Code duplicated, block: B:156:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:159:0x03de  */
    /* JADX WARN: Code duplicated, block: B:160:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:173:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:69:0x0184  */
    /* JADX WARN: Code duplicated, block: B:70:0x0196  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        KU2 ku2;
        String string;
        int length;
        String str;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        Object nu1;
        String str2;
        Object next;
        C4408gL1 c4408gL1;
        String str3;
        boolean z;
        C4408gL1 c4408gL2;
        Object nu2;
        Object nu3;
        EnumC2606Zb0 enumC2606Zb0;
        C6758p70 c6758p70;
        long j;
        String strJ;
        Gg3.i(obj);
        String str4 = this.S;
        Object obj2 = null;
        switch (str4.hashCode()) {
            case -2028368319:
                if (str4.equals("list_procedures")) {
                    List listB = C5746lL1.f.j(this.T.a).b();
                    return listB.isEmpty() ? AbstractC0094Ax.r("success", "message", "Abhi koi tarika seekha nahi hai. Jab ek hi tarah ka kaam kai baar successfully ho jayega, tab main use yaad rakh lungi.", true) : AbstractC0094Ax.r("success", "message", "Ye tarike seekhe hain:\n".concat(AbstractC6552oM.Q(listB, "\n", null, null, C5779lT2.e0, 30)), true);
                }
                break;
            case -1113567336:
                if (str4.equals("read_page")) {
                    NU2 nu4 = this.T;
                    String strOptString = this.U.optString("name");
                    SimpleDateFormat simpleDateFormat = NU2.c;
                    nu4.getClass();
                    KU2.R.getClass();
                    for (Object obj3 : KU2.b0) {
                        if (AbstractC8011tn2.n(((KU2) obj3).O, AbstractC5868ln2.s0(strOptString).toString())) {
                            obj2 = obj3;
                            ku2 = (KU2) obj2;
                            if (ku2 == null) {
                                KU2.R.getClass();
                                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", strOptString, "' naam ka koi page nahi hai. Ye hain: ", AbstractC6552oM.Q(KU2.b0, ", ", null, null, C5779lT2.a0, 30), "."), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR2;
                                }
                                jSONObjectR2.put("_reason", "not_found");
                                return jSONObjectR2;
                            }
                            string = AbstractC5868ln2.s0(C7398rW2.X.l(nu4.a).K(ku2)).toString();
                            length = string.length();
                            str = ku2.O;
                            if (length == 0) {
                                return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("[", str, "]\n", string), true);
                            }
                            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' page abhi khaali hai — itna data jama nahi hua ki kuch likha ja sake. Jo yaad hai usi se kaam chalao."), false);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectR;
                            }
                            jSONObjectR.put("_reason", "nothing_to_do");
                            return jSONObjectR;
                        }
                    }
                    ku2 = (KU2) obj2;
                    if (ku2 == null) {
                        KU2.R.getClass();
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", strOptString, "' naam ka koi page nahi hai. Ye hain: ", AbstractC6552oM.Q(KU2.b0, ", ", null, null, C5779lT2.a0, 30), "."), false);
                        if (AbstractC8011tn2.o("not_found")) {
                            return jSONObjectR2;
                        }
                        jSONObjectR2.put("_reason", "not_found");
                        return jSONObjectR2;
                    }
                    string = AbstractC5868ln2.s0(C7398rW2.X.l(nu4.a).K(ku2)).toString();
                    length = string.length();
                    str = ku2.O;
                    if (length == 0) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("[", str, "]\n", string), true);
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' page abhi khaali hai — itna data jama nahi hua ki kuch likha ja sake. Jo yaad hai usi se kaam chalao."), false);
                    if (AbstractC8011tn2.o("nothing_to_do")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "nothing_to_do");
                    return jSONObjectR;
                }
                break;
            case 106127174:
                if (str4.equals("recall_episodes")) {
                    NU2 nu5 = this.T;
                    String strOptString2 = this.U.optString("query");
                    Integer numJ = AbstractC7743sn2.j(10, this.U.optString("days"));
                    int iIntValue = numJ != null ? numJ.intValue() : 7;
                    SimpleDateFormat simpleDateFormat2 = NU2.c;
                    nu5.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis() - (((long) AbstractC9316yf3.i(iIntValue, 1, 365)) * 86400000);
                    try {
                        nu1 = C9169y70.h.E(nu5.a).i();
                        break;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj4 = Q50.O;
                    if (nu1 instanceof NU1) {
                        nu1 = obj4;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : (Iterable) nu1) {
                        if (((C6758p70) obj5).b >= jCurrentTimeMillis) {
                            arrayList.add(obj5);
                        }
                    }
                    String lowerCase = AbstractC5868ln2.s0(strOptString2).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj6 : arrayList) {
                            C6758p70 c6758p71 = (C6758p70) obj6;
                            if (!AbstractC5868ln2.x(c6758p71.d.toLowerCase(Locale.ROOT), lowerCase, false)) {
                                List list = c6758p71.f;
                                if ((list instanceof Collection) && list.isEmpty()) {
                                    str2 = c6758p71.g.h;
                                    if (str2 != null) {
                                    }
                                } else {
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            str2 = c6758p71.g.h;
                                            if (str2 != null || !AbstractC5868ln2.x(str2.toLowerCase(Locale.ROOT), lowerCase, false)) {
                                            }
                                        } else if (AbstractC5868ln2.x(((String) it.next()).toLowerCase(Locale.ROOT), lowerCase, false)) {
                                        }
                                    }
                                }
                            }
                            arrayList2.add(obj6);
                        }
                        arrayList = arrayList2;
                    }
                    List listM0 = AbstractC6552oM.m0(25, arrayList);
                    if (listM0.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", lowerCase.length() == 0 ? AbstractC1329Mu.g("Pichhle ", iIntValue, " din me kuch record nahi hua.") : AbstractC0094Ax.i("'", strOptString2, "' se related pichhle ", iIntValue, " din me kuch nahi mila."), true);
                    }
                    String strQ = AbstractC6552oM.Q(listM0, "\n", null, null, C5779lT2.f0, 30);
                    return AbstractC0094Ax.r("success", "message", listM0.size() + " entries (last " + iIntValue + " days):\n" + strQ, true);
                }
                break;
            case 1215142657:
                if (str4.equals("forget_procedure")) {
                    NU2 nu6 = this.T;
                    String strOptString3 = this.U.optString("find");
                    SimpleDateFormat simpleDateFormat3 = NU2.c;
                    nu6.getClass();
                    String lowerCase2 = AbstractC5868ln2.s0(strOptString3).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase2.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", "Kaunsa tarika bhoolna hai? Thoda naam batao.", false);
                    }
                    C5746lL1 c5746lL1J = C5746lL1.f.j(nu6.a);
                    Iterator it2 = c5746lL1J.b().iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                            c4408gL2 = (C4408gL1) next;
                            if (!AbstractC5868ln2.x(c4408gL2.b.toLowerCase(Locale.ROOT), lowerCase2, false)) {
                            }
                        } else {
                            next = null;
                        }
                        c4408gL1 = (C4408gL1) next;
                        if (c4408gL1 == null) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString3, "' se koi seekha hua tarika nahi mila. list_procedures se dekh lo."), false);
                        }
                        str3 = c4408gL1.a;
                        synchronized (c5746lL1J.c) {
                            if (c5746lL1J.c().remove(str3) != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            AbstractC5030if3.f(c5746lL1J.e, null, 0, new C5210jL1(c5746lL1J, null), 3);
                        }
                        return z ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Bhool gayi - '", c4408gL1.b, "' ab naye sire se karungi."), true) : AbstractC0094Ax.r("success", "message", "Hata nahi payi.", false);
                    } while (!AbstractC4676hL1.c(AbstractC4676hL1.d(strOptString3), c4408gL2.c));
                    c4408gL1 = (C4408gL1) next;
                    if (c4408gL1 == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString3, "' se koi seekha hua tarika nahi mila. list_procedures se dekh lo."), false);
                    }
                    str3 = c4408gL1.a;
                    synchronized (c5746lL1J.c) {
                        if (c5746lL1J.c().remove(str3) != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            AbstractC5030if3.f(c5746lL1J.e, null, 0, new C5210jL1(c5746lL1J, null), 3);
                        }
                        if (z) {
                        }
                    }
                }
                break;
            case 1482771461:
                if (str4.equals("note_outcome")) {
                    NU2 nu7 = this.T;
                    JSONObject jSONObject = this.U;
                    SimpleDateFormat simpleDateFormat4 = NU2.c;
                    nu7.getClass();
                    try {
                        nu2 = EnumC2167Uv1.valueOf(AbstractC5868ln2.s0(jSONObject.optString("outcome")).toString().toUpperCase(Locale.ROOT));
                        break;
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    if (nu2 instanceof NU1) {
                        nu2 = null;
                    }
                    EnumC2167Uv1 enumC2167Uv1 = (EnumC2167Uv1) nu2;
                    if (enumC2167Uv1 == null) {
                        return AbstractC0094Ax.r("success", "message", "outcome me se ek do: confirmed, corrected, rejected, undone, failed.", false);
                    }
                    if (enumC2167Uv1 == EnumC2167Uv1.O || enumC2167Uv1 == EnumC2167Uv1.T) {
                        return AbstractC0094Ax.r("success", "message", "Ye apne aap track hota hai — isko manually mat likho.", false);
                    }
                    String upperCase = AbstractC0094Ax.j("reason", jSONObject).toUpperCase(Locale.ROOT);
                    if (upperCase.length() <= 0) {
                        upperCase = null;
                    }
                    if (upperCase != null) {
                        try {
                            nu3 = EnumC2606Zb0.valueOf(upperCase);
                        } catch (Throwable th3) {
                            nu3 = new NU1(th3);
                        }
                        if (nu3 instanceof NU1) {
                            nu3 = null;
                        }
                        enumC2606Zb0 = (EnumC2606Zb0) nu3;
                        break;
                    } else {
                        enumC2606Zb0 = null;
                    }
                    C9169y70 c9169y70E = C9169y70.h.E(nu7.a);
                    List listI = c9169y70E.i();
                    ListIterator listIterator = listI.listIterator(listI.size());
                    while (listIterator.hasPrevious()) {
                        Object objPrevious = listIterator.previous();
                        if (!((C6758p70) objPrevious).f.isEmpty()) {
                            obj2 = objPrevious;
                            c6758p70 = (C6758p70) obj2;
                            if (c6758p70 == null) {
                                return AbstractC0094Ax.r("success", "message", "Abhi koi action record nahi hua jispe ye laga sakein.", false);
                            }
                            j = c6758p70.a;
                            c9169y70E.g(j, enumC2167Uv1, enumC2606Zb0);
                            strJ = AbstractC0094Ax.j("note", jSONObject);
                            if (strJ.length() > 0) {
                                C9169y70.h(c9169y70E, EnumC7293r70.R, AbstractC5868ln2.p0(160, strJ), S2.P, C0675Gm0.R(14, nu7.a, false, false), null, null, null, Collections.singletonList(Long.valueOf(j)), 112);
                            }
                            return AbstractC0094Ax.r("success", "message", "Note kar liya.", true);
                        }
                    }
                    c6758p70 = (C6758p70) obj2;
                    if (c6758p70 == null) {
                        return AbstractC0094Ax.r("success", "message", "Abhi koi action record nahi hua jispe ye laga sakein.", false);
                    }
                    j = c6758p70.a;
                    c9169y70E.g(j, enumC2167Uv1, enumC2606Zb0);
                    strJ = AbstractC0094Ax.j("note", jSONObject);
                    if (strJ.length() > 0) {
                        C9169y70.h(c9169y70E, EnumC7293r70.R, AbstractC5868ln2.p0(160, strJ), S2.P, C0675Gm0.R(14, nu7.a, false, false), null, null, null, Collections.singletonList(Long.valueOf(j)), 112);
                    }
                    return AbstractC0094Ax.r("success", "message", "Note kar liya.", true);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", this.S), false);
    }
}
