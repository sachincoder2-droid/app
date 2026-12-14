package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Je1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0956Je1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2203Ve1 T;
    public final /* synthetic */ List U;
    public final /* synthetic */ InterfaceC0659Gi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0956Je1(C2203Ve1 c2203Ve1, List list, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2203Ve1;
        this.U = list;
        this.V = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0956Je1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0956Je1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        String strQ;
        Object objQ;
        C5512kU c5512kU;
        String strT0;
        int length;
        XU xu = XU.O;
        int i2 = this.S;
        Long l = null;
        if (i2 == 0) {
            Gg3.i(obj);
            if (!this.T.d()) {
                return new Integer(0);
            }
            LQ1 lq1 = AbstractC6048mU.a;
            List list = this.U;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                C5780lU c5780lU = (C5780lU) obj2;
                if (!AbstractC8011tn2.o(c5780lU.b)) {
                    List list2 = WW2.a;
                    if (!WW2.f(c5780lU.b)) {
                        arrayList.add(obj2);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                i = 0;
            } else {
                Iterator it = arrayList.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((C5780lU) it.next()).a && (i = i + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            if (i < 2) {
                strQ = null;
            } else {
                strQ = AbstractC6552oM.Q(arrayList, "\n", null, null, WR.Y, 30);
                if (strQ.length() > 12000) {
                    String strQ0 = AbstractC5868ln2.q0(12000, strQ);
                    strQ = AbstractC5868ln2.h0(strQ0, '\n', strQ0);
                }
            }
            if (strQ == null) {
                return new Integer(0);
            }
            C3302cC2 c3302cC2 = C3302cC2.a;
            String strC = C3302cC2.c("memoryExtractSystem", new C5911ly1[0]);
            if (strC == null) {
                return new Integer(0);
            }
            C0852Ie1 c0852Ie1 = new C0852Ie1(this.V, strC, strQ, null);
            this.S = 1;
            objQ = AbstractC6885pb3.q(30000L, c0852Ie1, this);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objQ = obj;
        }
        String str = (String) objQ;
        if (str == null) {
            return new Integer(0);
        }
        LQ1 lq2 = AbstractC6048mU.a;
        if (AbstractC8011tn2.o(str)) {
            Q50 q50 = Q50.O;
            c5512kU = new C5512kU(null, q50, q50);
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            String strG = null;
            for (String str2 : AbstractC5868ln2.S(str)) {
                C6869pY0 c6869pY0B = LQ1.b(AbstractC6048mU.a, str2);
                if (c6869pY0B != null && 8 <= (length = (strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B.a()).get(1)).toString(), '\"')).length()) && length < 401 && arrayList2.size() < 12) {
                    arrayList2.add(strT0);
                }
                C6869pY0 c6869pY0B2 = LQ1.b(AbstractC6048mU.b, str2);
                if (c6869pY0B2 != null) {
                    String lowerCase = ((String) ((C6333nY0) c6869pY0B2.a()).get(1)).toLowerCase(Locale.ROOT);
                    String strT1 = AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B2.a()).get(2)).toString(), '\"');
                    if (GL1.b.contains(lowerCase) && !GL1.c.contains(lowerCase) && strT1.length() > 0 && !strT1.equalsIgnoreCase("none")) {
                        arrayList3.add(new IL1(lowerCase, strT1));
                    }
                }
                C6869pY0 c6869pY0B3 = LQ1.b(AbstractC6048mU.c, str2);
                if (c6869pY0B3 != null) {
                    strG = AbstractC0094Ax.g((String) ((C6333nY0) c6869pY0B3.a()).get(1), 300);
                }
            }
            c5512kU = new C5512kU(strG, arrayList2, arrayList3);
        }
        Iterator it2 = c5512kU.a.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            if (C6630oe1.p(this.T.d, (String) it2.next(), "general", 2, "inferred", 8) instanceof C5558ke1) {
                i3++;
            }
        }
        if ((!c5512kU.b.isEmpty()) || c5512kU.c != null) {
            C2203Ve1 c2203Ve1 = this.T;
            synchronized (c2203Ve1.e) {
                try {
                    LJ2 lj2H = c2203Ve1.h();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (IL1 il1 : c5512kU.b) {
                        List list3 = GL1.a;
                        long j = jCurrentTimeMillis;
                        AbstractC2889af3 abstractC2889af3D = GL1.d(lj2H.a, il1.a, il1.b, "inferred", "", jCurrentTimeMillis, false);
                        if (abstractC2889af3D instanceof FL1) {
                            lj2H = LJ2.a(lj2H, ((FL1) abstractC2889af3D).a, null, null, null, null, 62);
                        }
                        jCurrentTimeMillis = j;
                    }
                    long j2 = jCurrentTimeMillis;
                    String str3 = c5512kU.c;
                    if (str3 != null) {
                        Iterator it3 = lj2H.d.iterator();
                        if (it3.hasNext()) {
                            l = new Long(((KJ2) it3.next()).a);
                            while (it3.hasNext()) {
                                Long l2 = new Long(((KJ2) it3.next()).a);
                                if (l.compareTo(l2) < 0) {
                                    l = l2;
                                }
                            }
                        }
                        lj2H = LJ2.a(lj2H, null, null, null, AbstractC6552oM.m0(400, AbstractC6552oM.d0(new KJ2(Math.max(j2, (l != null ? l.longValue() : 0L) + 1), j2, str3), lj2H.d)), null, 55);
                    }
                    c2203Ve1.j(lj2H);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.T.k();
        File file = AbstractC3806e6.a;
        int size = c5512kU.a.size();
        int size2 = c5512kU.b.size();
        boolean z = c5512kU.c != null;
        StringBuilder sbK = AbstractC1329Mu.k(size, i3, "[memory] extract facts=", " stored=", " card=");
        sbK.append(size2);
        sbK.append(" summary=");
        sbK.append(z);
        AbstractC3806e6.c(sbK.toString());
        return new Integer(i3);
    }
}
