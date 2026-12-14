package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: hJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4666hJ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public int T;
    public final /* synthetic */ C5468kJ U;
    public final /* synthetic */ C3064bK V;
    public final /* synthetic */ List W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ C4410gM Z;
    public final /* synthetic */ LJ a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4666hJ(C5468kJ c5468kJ, C3064bK c3064bK, List list, String str, String str2, C4410gM c4410gM, LJ lj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5468kJ;
        this.V = c3064bK;
        this.W = list;
        this.X = str;
        this.Y = str2;
        this.Z = c4410gM;
        this.a0 = lj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4666hJ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4666hJ(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.StringBuilder] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objQ;
        ?? r3;
        Object objS;
        ?? r4;
        String str;
        ?? r5;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            List listE = AbstractC6552oM.E(C5468kJ.d.K(this.U.a, this.V.a));
            List list = this.W;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((C2792aJ) obj2).c.length() > 0) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C2792aJ) it.next()).c);
            }
            boolean z = (arrayList2.isEmpty() ^ true) && this.U.b.m();
            QK qk = QK.a;
            ?? r11 = (QK.d() && AbstractC2894ag3.b(QK.c, this.V.a)) ? 1 : 0;
            C3064bK c3064bK = this.V;
            C4410gM c4410gM = this.Z;
            LJ lj = this.a0;
            List list2 = this.W;
            String str2 = this.X;
            StringBuilder sb = new StringBuilder("PROJECT: ");
            sb.append(c3064bK.b);
            sb.append("\nFILES: ");
            String strQ = AbstractC6552oM.Q(C4410gM.h(c4410gM, c3064bK.a), ", ", null, null, null, 62);
            if (strQ.length() == 0) {
                strQ = "(khaali)";
            }
            sb.append(strQ);
            if (r11 != 0) {
                C3302cC2 c3302cC2 = C3302cC2.a;
                String strC = C3302cC2.c("codeChatBuilding", new C5911ly1("status", AbstractC5868ln2.p0(160, qk.i())));
                if (strC == null) {
                    strC = "";
                }
                sb.append(strC);
            }
            if (lj != null) {
                String strA = lj.b().a();
                if (!(!AbstractC8011tn2.o(strA))) {
                    strA = null;
                }
                if (strA != null) {
                    sb.append("\n\n");
                    sb.append(strA);
                }
            }
            if (!listE.isEmpty()) {
                sb.append("\n\nAB TAK KI BAAT:\n");
                for (C3060bJ c3060bJ : AbstractC6552oM.m0(12, listE)) {
                    sb.append(c3060bJ.b ? "USER: " : "TUM: ");
                    sb.append(AbstractC5868ln2.p0(500, c3060bJ.c));
                    sb.append('\n');
                }
            }
            ArrayList<C2792aJ> arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                if (!(((C2792aJ) obj3).c.length() > 0)) {
                    arrayList3.add(obj3);
                }
            }
            for (C2792aJ c2792aJ : arrayList3) {
                sb.append("\n\n--- ATTACHED FILE: ");
                sb.append(c2792aJ.a);
                sb.append(" ---\n```");
                Set set = XJ.a;
                sb.append(XJ.d(c2792aJ.a));
                sb.append('\n');
                sb.append(c2792aJ.b);
                sb.append("\n```\n");
            }
            if (!arrayList2.isEmpty()) {
                sb.append("\n\nATTACHED IMAGE(S): ");
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list2) {
                    if (((C2792aJ) obj4).c.length() > 0) {
                        arrayList4.add(obj4);
                    }
                }
                sb.append(AbstractC6552oM.Q(arrayList4, ", ", null, null, DG.Z, 30));
                if (!z) {
                    C3302cC2 c3302cC3 = C3302cC2.a;
                    String strC2 = C3302cC2.c("codeChatNoVision", new C5911ly1[0]);
                    sb.append(strC2 != null ? strC2 : "");
                }
            }
            String strH = NK.h(sb, "\n\nUSER: ", str2);
            File file = AbstractC3806e6.a;
            String str3 = this.V.a;
            String strP0 = AbstractC5868ln2.p0(60, this.X);
            int size = this.W.size();
            ?? N = AbstractC0094Ax.n("  CODE chat '", str3, "': ", strP0, " (");
            N.append(size);
            N.append(" attached, vision=");
            N.append(z);
            N.append(", building=");
            N.append(r11);
            N.append(")");
            AbstractC3806e6.c(N.toString());
            if (z) {
                C2240Vn2 c2240Vn2 = this.U.b;
                String str4 = this.Y;
                List listL0 = AbstractC6552oM.l0(arrayList2, 3);
                this.S = r11;
                this.T = 1;
                objS = c2240Vn2.s(str4, strH, listL0, this);
                if (objS == xu) {
                    return xu;
                }
                r4 = r11;
                str = (String) objS;
                r5 = r4;
            } else {
                C2240Vn2 c2240Vn3 = this.U.b;
                String str5 = this.Y;
                this.S = r11;
                this.T = 2;
                objQ = C2240Vn2.q(c2240Vn3, str5, strH, this);
                if (objQ == xu) {
                    return xu;
                }
                r3 = r11;
                str = (String) objQ;
                r5 = r3;
            }
        } else if (i == 1) {
            int i2 = this.S;
            Gg3.i(obj);
            objS = obj;
            r4 = i2;
            str = (String) objS;
            r5 = r4;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.S;
            Gg3.i(obj);
            objQ = obj;
            r3 = i3;
            str = (String) objQ;
            r5 = r3;
        }
        if (str == null || AbstractC8011tn2.o(str)) {
            return new C3862eJ("Brain se jawab nahi aaya. Thodi der baad phir bolo, ya Settings > Sub-agents me provider test karo.");
        }
        C7191qj1 c7191qj1 = C5468kJ.d;
        boolean z2 = this.U.c != null && r5 == 0;
        List listS = AbstractC5868ln2.S(AbstractC5868ln2.s0(str).toString());
        Iterator it2 = listS.iterator();
        int i4 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i4 = -1;
                break;
            }
            if (!AbstractC8011tn2.o((String) it2.next())) {
                break;
            }
            i4++;
        }
        if (i4 < 0) {
            return new C3862eJ("Brain se khaali jawab aaya.");
        }
        String string = AbstractC5868ln2.s0((String) listS.get(i4)).toString();
        if (!AbstractC8011tn2.u(string, "BUILD:", true)) {
            return new C3327cJ(AbstractC5868ln2.s0(str).toString());
        }
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(AbstractC5868ln2.Y(0, string, 6).toString()).toString(), '\"', '*', '`');
        String string2 = AbstractC5868ln2.s0(AbstractC6552oM.Q(AbstractC6552oM.D(listS, i4 + 1), "\n", null, null, null, 62)).toString();
        if (AbstractC8011tn2.o(strT0)) {
            if (AbstractC8011tn2.o(string2)) {
                string2 = AbstractC5868ln2.s0(str).toString();
            }
            return new C3327cJ(string2);
        }
        if (z2) {
            return new C3595dJ(strT0, string2);
        }
        if (AbstractC8011tn2.o(string2)) {
            string2 = AbstractC5868ln2.s0(str).toString();
        }
        return new C3327cJ(string2);
    }
}
