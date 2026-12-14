package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Md2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1264Md2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C0853Ie2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1264Md2(InterfaceC4174fU interfaceC4174fU, C0853Ie2 c0853Ie2, String str, String str2) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = str2;
        this.W = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1264Md2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1264Md2(interfaceC4174fU, this.W, this.U, this.V);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc A[LOOP:0: B:56:0x00f8->B:58:0x00fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0144  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strG;
        Object next;
        Object objH;
        Object objH2;
        InterfaceC1846Rt0 interfaceC1846Rt0;
        C1430Nt0 c1430Nt0;
        String str;
        ArrayList arrayList;
        YB0 it;
        XU xu = XU.O;
        int i = this.T;
        String str2 = this.V;
        C0853Ie2 c0853Ie2 = this.W;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
                return obj;
            }
            if (i == 2) {
                strG = this.S;
                Gg3.i(obj);
                objH = obj;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                objH2 = obj;
            }
            interfaceC1846Rt0 = (InterfaceC1846Rt0) objH2;
            if (!(interfaceC1846Rt0 instanceof C1430Nt0)) {
                return C0853Ie2.d(c0853Ie2, interfaceC1846Rt0);
            }
            c1430Nt0 = (C1430Nt0) interfaceC1846Rt0;
            String str3 = c1430Nt0.a;
            str = c1430Nt0.c;
            if (AbstractC8011tn2.o(str)) {
                str = c1430Nt0.a;
            }
            String str4 = str;
            ZB0 zb0 = new ZB0(1, c1430Nt0.e, 1);
            arrayList = new ArrayList(AbstractC7088qM.r(zb0, 10));
            it = zb0.iterator();
            while (it.Q) {
                arrayList.add(new C5020id2(it.a(), 56, c1430Nt0.a, "relay", null));
            }
            C5286jd2 c5286jd2 = new C5286jd2(str3, str4, null, null, null, c1430Nt0.d, null, c1430Nt0.b, false, 3, false, null, arrayList, 27996);
            c0853Ie2.b.k(c5286jd2);
            c0853Ie2.I();
            c0853Ie2.u().i();
            return new C7697sd2(c5286jd2, true);
        }
        Gg3.i(obj);
        strG = AbstractC3157bf3.g(this.U);
        if (strG == null) {
            return C6090md2.a;
        }
        if (str2.length() == 0) {
            return C9037xd2.a;
        }
        if (c0853Ie2.b.e(strG) != null) {
            this.T = 1;
            Object objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new C2616Zd2(null, c0853Ie2, strG, str2), this);
            return objH3 == xu ? xu : objH3;
        }
        Iterator it2 = ((Iterable) c0853Ie2.g.getValue()).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!AbstractC8011tn2.n(((C4045f00) next).a.a, strG));
        C4045f00 c4045f00 = (C4045f00) next;
        if (c4045f00 != null && c0853Ie2.F()) {
            this.S = strG;
            this.T = 2;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C1368Nd2(c4045f00, c0853Ie2, str2, null), this);
            if (objH == xu) {
                return xu;
            }
        }
        C7057qE0 c7057qE0 = C0853Ie2.I;
        if (!c0853Ie2.w()) {
            return C8233ud2.a;
        }
        C1526Or0 c1526Or0U = c0853Ie2.u();
        this.S = null;
        this.T = 3;
        objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C0799Hr0(strG, str2, c1526Or0U, null), this);
        if (objH2 == xu) {
            return xu;
        }
        interfaceC1846Rt0 = (InterfaceC1846Rt0) objH2;
        if (!(interfaceC1846Rt0 instanceof C1430Nt0)) {
            return C0853Ie2.d(c0853Ie2, interfaceC1846Rt0);
        }
        c1430Nt0 = (C1430Nt0) interfaceC1846Rt0;
        String str5 = c1430Nt0.a;
        str = c1430Nt0.c;
        if (AbstractC8011tn2.o(str)) {
            str = c1430Nt0.a;
        }
        String str6 = str;
        ZB0 zb1 = new ZB0(1, c1430Nt0.e, 1);
        arrayList = new ArrayList(AbstractC7088qM.r(zb1, 10));
        it = zb1.iterator();
        while (it.Q) {
            arrayList.add(new C5020id2(it.a(), 56, c1430Nt0.a, "relay", null));
        }
        C5286jd2 c5286jd3 = new C5286jd2(str5, str6, null, null, null, c1430Nt0.d, null, c1430Nt0.b, false, 3, false, null, arrayList, 27996);
        c0853Ie2.b.k(c5286jd3);
        c0853Ie2.I();
        c0853Ie2.u().i();
        return new C7697sd2(c5286jd3, true);
        InterfaceC9305yd2 interfaceC9305yd2 = (InterfaceC9305yd2) objH;
        if (!(interfaceC9305yd2 instanceof C8769wd2)) {
            return interfaceC9305yd2;
        }
        C7057qE0 c7057qE1 = C0853Ie2.I;
        if (!c0853Ie2.w()) {
            return C8233ud2.a;
        }
        C1526Or0 c1526Or0U2 = c0853Ie2.u();
        this.S = null;
        this.T = 3;
        objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C0799Hr0(strG, str2, c1526Or0U2, null), this);
        if (objH2 == xu) {
            return xu;
        }
        interfaceC1846Rt0 = (InterfaceC1846Rt0) objH2;
        if (!(interfaceC1846Rt0 instanceof C1430Nt0)) {
            return C0853Ie2.d(c0853Ie2, interfaceC1846Rt0);
        }
        c1430Nt0 = (C1430Nt0) interfaceC1846Rt0;
        String str7 = c1430Nt0.a;
        str = c1430Nt0.c;
        if (AbstractC8011tn2.o(str)) {
            str = c1430Nt0.a;
        }
        String str8 = str;
        ZB0 zb2 = new ZB0(1, c1430Nt0.e, 1);
        arrayList = new ArrayList(AbstractC7088qM.r(zb2, 10));
        it = zb2.iterator();
        while (it.Q) {
            arrayList.add(new C5020id2(it.a(), 56, c1430Nt0.a, "relay", null));
        }
        C5286jd2 c5286jd4 = new C5286jd2(str7, str8, null, null, null, c1430Nt0.d, null, c1430Nt0.b, false, 3, false, null, arrayList, 27996);
        c0853Ie2.b.k(c5286jd4);
        c0853Ie2.I();
        c0853Ie2.u().i();
        return new C7697sd2(c5286jd4, true);
    }
}
