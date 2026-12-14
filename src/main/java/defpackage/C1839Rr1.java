package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Rr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1839Rr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public long T;
    public C2147Uq1 U;
    public Object V;
    public S60 W;
    public C6664ol2 X;
    public C3211bs1 Y;
    public C5592kl2 Z;
    public int a0;
    public final /* synthetic */ C3211bs1 b0;
    public final /* synthetic */ C5592kl2 c0;
    public final /* synthetic */ InterfaceC0035Ai0 d0;
    public final /* synthetic */ long e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1839Rr1(C3211bs1 c3211bs1, C5592kl2 c5592kl2, InterfaceC0035Ai0 interfaceC0035Ai0, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.b0 = c3211bs1;
        this.c0 = c5592kl2;
        this.d0 = interfaceC0035Ai0;
        this.e0 = j;
    }

    public static final long x(long j, C3211bs1 c3211bs1, long j2) {
        return j - (((Number) c3211bs1.i.a()).longValue() - j2);
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1839Rr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1839Rr1(this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029f  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:49:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x027b  */
    /* JADX WARN: Code duplicated, block: B:96:0x027f  */
    /* JADX WARN: Code duplicated, block: B:97:0x028b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x028d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0297  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [S60, bs1, fU, kl2, ol2] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objH;
        C2147Uq1 c2147Uq1;
        C5766lQ1 c5766lQ1;
        long j;
        C3447ck2 c3447ck2D;
        S60 s60;
        C6664ol2 c6664ol2;
        C1839Rr1 c1839Rr1;
        long j2;
        long jC;
        long j3;
        C5592kl2 c5592kl2;
        Object objQ;
        C6664ol2 c6664ol3;
        C3211bs1 c3211bs1;
        Object obj2;
        C7735sl2 c7735sl2;
        String str;
        long j4;
        ?? r7;
        Object objQ2;
        List list;
        boolean zContainsKey;
        Iterator it;
        boolean z;
        List list2;
        InterfaceC8003tl2 interfaceC8003tl2C;
        C3447ck2 c3447ck2D2;
        String strF;
        ?? r8;
        ?? r6;
        String str2;
        int i = 1;
        XU xu = XU.O;
        int i2 = this.a0;
        if (i2 != 0) {
            if (i2 == 1) {
                long j5 = this.S;
                c5766lQ1 = (C5766lQ1) this.V;
                C2147Uq1 c2147Uq2 = this.U;
                Gg3.i(obj);
                objH = obj;
                j = j5;
                c2147Uq1 = c2147Uq2;
            } else if (i2 == 2) {
                jC = this.T;
                long j6 = this.S;
                C5592kl2 c5592kl3 = this.Z;
                c3211bs1 = this.Y;
                c6664ol3 = this.X;
                s60 = this.W;
                c5766lQ1 = (C5766lQ1) this.V;
                c2147Uq1 = this.U;
                Gg3.i(obj);
                j3 = j6;
                c5592kl2 = c5592kl3;
                c1839Rr1 = this;
                objQ = obj;
                list2 = (List) objQ;
                interfaceC8003tl2C = AbstractC8271ul2.c(c5592kl2, new C1527Or1(c3211bs1, 0));
                if (!(interfaceC8003tl2C instanceof C7735sl2)) {
                    if (interfaceC8003tl2C instanceof C7200ql2) {
                        strF = AbstractC1329Mu.h("text: ", ((C7200ql2) interfaceC8003tl2C).a);
                    } else if (list2 == null) {
                        strF = AbstractC2951au1.f(jC, "text: respelling not back in ", "ms");
                    } else {
                        strF = "text: no usable respelling";
                    }
                    return C3211bs1.h(c3211bs1, strF);
                }
                c5766lQ1.O = interfaceC8003tl2C;
                c3447ck2D2 = C3211bs1.d(c3211bs1, ((C7735sl2) interfaceC8003tl2C).a, c2147Uq1.a);
                if (c3447ck2D2 != null) {
                    return new C0904Ir1(c3447ck2D2, true);
                }
                j2 = j3;
                c6664ol2 = c6664ol3;
                obj2 = c5766lQ1.O;
                if (obj2 instanceof C7735sl2) {
                    c7735sl2 = (C7735sl2) obj2;
                } else {
                    c7735sl2 = null;
                }
                if (c7735sl2 != null || (str = c7735sl2.a) == null) {
                    return C3211bs1.h(c1839Rr1.b0, "text: not ready");
                }
                ArrayList arrayListI = AbstractC8271ul2.i(str);
                List listSingletonList = arrayListI.isEmpty() ? Collections.singletonList(str) : arrayListI;
                C3211bs1 c3211bs2 = c1839Rr1.b0;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : listSingletonList) {
                    if (c3211bs2.e.j((String) obj3, c2147Uq1.a) == null) {
                        arrayList.add(obj3);
                    }
                }
                List listC = AbstractC6552oM.C(arrayList);
                C3211bs1 c3211bs3 = c1839Rr1.b0;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = listC.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    String str3 = (String) next;
                    synchronized (c3211bs3.l) {
                        it = it2;
                        z = !c3211bs3.o.containsKey(str3);
                    }
                    if (z) {
                        arrayList2.add(next);
                    } else {
                        arrayList3.add(next);
                    }
                    it2 = it;
                }
                boolean z2 = ((Boolean) c1839Rr1.b0.h.a()).booleanValue() || (arrayList3.isEmpty() ^ true);
                if (arrayList2.isEmpty()) {
                    j4 = 0;
                } else {
                    Iterator it3 = arrayList2.iterator();
                    int length = 0;
                    while (it3.hasNext()) {
                        length += ((String) it3.next()).length();
                    }
                    j4 = ((long) (((long) length) * 80 * c6664ol2.a)) + (z2 ? 0L : c6664ol2.b);
                }
                long j7 = j4;
                long j8 = (long) (j4 * c1839Rr1.b0.r);
                if (j8 > x(c1839Rr1.e0, c1839Rr1.b0, j2)) {
                    C3211bs1 c3211bs4 = c1839Rr1.b0;
                    C5592kl2 c5592kl4 = c1839Rr1.c0;
                    c3211bs4.getClass();
                    if (c5592kl4.a()) {
                        List list3 = c5592kl4.b;
                        if ((list3 instanceof Collection) && list3.isEmpty()) {
                            zContainsKey = true;
                            break;
                        }
                        Iterator it4 = list3.iterator();
                        loop5: while (true) {
                            if (!it4.hasNext()) {
                                zContainsKey = true;
                                break;
                            }
                            Collection collectionValues = ((AD1) it4.next()).b.values();
                            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                Iterator it5 = collectionValues.iterator();
                                while (it5.hasNext()) {
                                    if (((InterfaceC2300Wc2) it5.next()) instanceof C2092Uc2) {
                                        zContainsKey = false;
                                        break loop5;
                                    }
                                }
                            }
                        }
                    } else {
                        zContainsKey = ((Map) AbstractC0777Hl2.a.getValue()).containsKey(c5592kl4.a);
                    }
                    boolean z3 = zContainsKey && (z2 || c6664ol2.b <= 4000);
                    if (z3) {
                        Iterator it6 = arrayList2.iterator();
                        while (it6.hasNext()) {
                            C3211bs1.g(c1839Rr1.b0, (String) it6.next(), s60, c2147Uq1.a, c1839Rr1.d0);
                        }
                    }
                    C3211bs1 c3211bs5 = c1839Rr1.b0;
                    Iterator it7 = arrayList2.iterator();
                    int length2 = 0;
                    while (it7.hasNext()) {
                        length2 += ((String) it7.next()).length();
                    }
                    long jC2 = AbstractC9316yf3.c(x(c1839Rr1.e0, c1839Rr1.b0, j2), 0L);
                    String str4 = z3 ? " - made for next time" : "";
                    StringBuilder sb = new StringBuilder("would not be ready in time (chars=");
                    sb.append(length2);
                    sb.append(" left_ms=");
                    sb.append(jC2);
                    PU1.h(sb, " need_ms=", j8, str4);
                    sb.append(")");
                    return C3211bs1.h(c3211bs5, sb.toString());
                }
                long jLongValue = ((Number) c1839Rr1.b0.i.a()).longValue();
                C3211bs1 c3211bs6 = c1839Rr1.b0;
                InterfaceC0035Ai0 interfaceC0035Ai0 = c1839Rr1.d0;
                ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(listC, 10));
                Iterator it8 = listC.iterator();
                while (it8.hasNext()) {
                    arrayList4.add(C3211bs1.g(c3211bs6, (String) it8.next(), s60, c2147Uq1.a, interfaceC0035Ai0));
                }
                if (j7 > 0) {
                    C3211bs1 c3211bs7 = c1839Rr1.b0;
                    c3211bs7.getClass();
                    r7 = 0;
                    AbstractC5030if3.f(c3211bs7.g, null, 0, new C1943Sr1(c3211bs7, jLongValue, j7, arrayList4, null), 3);
                } else {
                    r7 = 0;
                }
                long jC3 = AbstractC9316yf3.c(x(c1839Rr1.e0, c1839Rr1.b0, j2), 1L);
                C1735Qr1 c1735Qr1 = new C1735Qr1(arrayList4, r7);
                c1839Rr1.U = c2147Uq1;
                c1839Rr1.V = listSingletonList;
                c1839Rr1.W = r7;
                c1839Rr1.X = r7;
                c1839Rr1.Y = r7;
                c1839Rr1.Z = r7;
                c1839Rr1.a0 = 3;
                objQ2 = AbstractC6885pb3.q(jC3, c1735Qr1, c1839Rr1);
                if (objQ2 == xu) {
                    return xu;
                }
                list = listSingletonList;
                r8 = r7;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.V;
                C2147Uq1 c2147Uq3 = this.U;
                Gg3.i(obj);
                objQ2 = obj;
                c2147Uq1 = c2147Uq3;
                r8 = 0;
                c1839Rr1 = this;
            }
            List list4 = (List) objQ2;
            if (list4 == null) {
                return C3211bs1.h(c1839Rr1.b0, "still being made at " + c1839Rr1.e0 + "ms - it will be cached for next time");
            }
            Iterator it9 = list4.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    r6 = r8;
                    break;
                }
                Object next2 = it9.next();
                if (!(((AbstractC4250fk2) next2) instanceof C3447ck2)) {
                    r6 = next2;
                    break;
                }
            }
            AbstractC4250fk2 abstractC4250fk2 = (AbstractC4250fk2) r6;
            if (abstractC4250fk2 == null) {
                C3447ck2 c3447ck2I = c1839Rr1.b0.i(c2147Uq1.a, list);
                return c3447ck2I == null ? C3211bs1.h(c1839Rr1.b0, "made, and could not be put together") : new C0904Ir1(c3447ck2I, false);
            }
            if (abstractC4250fk2 instanceof C3982ek2) {
                str2 = ((C3982ek2) abstractC4250fk2).a;
            } else if (abstractC4250fk2 instanceof C3715dk2) {
                str2 = ((C3715dk2) abstractC4250fk2).a;
            } else {
                if (!(abstractC4250fk2 instanceof C3447ck2)) {
                    throw new C6288nN();
                }
                str2 = "unreachable";
            }
            return new C1112Kr1(str2);
        }
        Gg3.i(obj);
        long jLongValue2 = ((Number) this.b0.i.a()).longValue();
        InterfaceC2355Wq1 interfaceC2355Wq1C = this.b0.a.c();
        C2147Uq1 c2147Uq4 = interfaceC2355Wq1C instanceof C2147Uq1 ? (C2147Uq1) interfaceC2355Wq1C : null;
        if (c2147Uq4 == null) {
            return C1008Jr1.a;
        }
        C5766lQ1 c5766lQ2 = new C5766lQ1();
        Map map = AbstractC8271ul2.a;
        InterfaceC8003tl2 interfaceC8003tl2C2 = AbstractC8271ul2.c(this.c0, new C1527Or1(this.b0, i));
        c5766lQ2.O = interfaceC8003tl2C2;
        C7200ql2 c7200ql2 = interfaceC8003tl2C2 instanceof C7200ql2 ? (C7200ql2) interfaceC8003tl2C2 : null;
        if (c7200ql2 != null) {
            return C3211bs1.h(this.b0, "text: " + c7200ql2.a);
        }
        C7735sl2 c7735sl3 = interfaceC8003tl2C2 instanceof C7735sl2 ? (C7735sl2) interfaceC8003tl2C2 : null;
        if (c7735sl3 != null && (c3447ck2D = C3211bs1.d(this.b0, c7735sl3.a, c2147Uq4.a)) != null) {
            return new C0904Ir1(c3447ck2D, true);
        }
        String strJ = this.b0.j();
        if (strJ != null) {
            return new C1112Kr1(strJ);
        }
        C3211bs1 c3211bs8 = this.b0;
        C7551s50 c7551s50 = c3211bs8.a;
        long jC4 = AbstractC9316yf3.c(Math.min(x(this.e0, c3211bs8, jLongValue2) / ((long) 4), 1500L), 0L);
        this.U = c2147Uq4;
        this.V = c5766lQ2;
        this.S = jLongValue2;
        this.a0 = 1;
        c7551s50.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C6782pC1(c7551s50, jC4, null), this);
        if (objH == xu) {
            return xu;
        }
        c2147Uq1 = c2147Uq4;
        c5766lQ1 = c5766lQ2;
        j = jLongValue2;
        InterfaceC2667Zq1 interfaceC2667Zq1 = (InterfaceC2667Zq1) objH;
        if (!(interfaceC2667Zq1 instanceof C2563Yq1)) {
            if (!(interfaceC2667Zq1 instanceof C2459Xq1)) {
                throw new C6288nN();
            }
            C2459Xq1 c2459Xq1 = (C2459Xq1) interfaceC2667Zq1;
            C3211bs1.c(this.b0, c2459Xq1.a, c2459Xq1.b);
            return new C1112Kr1(c2459Xq1.a);
        }
        C2563Yq1 c2563Yq1 = (C2563Yq1) interfaceC2667Zq1;
        s60 = c2563Yq1.a;
        C6396nl2 c6396nl2 = c2563Yq1.b;
        if (c6396nl2 != null) {
            double d = c6396nl2.a;
            if (d <= 0.0d) {
                c6664ol2 = R63.a;
            } else {
                double dMax = Math.max(d * 2.0d, 0.45d);
                long j9 = c6396nl2.b;
                c6664ol2 = new C6664ol2(dMax, AbstractC9316yf3.j((long) ((j9 > 0 ? j9 : (d * 2200.0d) / 0.3d) * 1.5d), 2200L, 20000L));
            }
        } else {
            c6664ol2 = R63.a;
        }
        Object obj4 = c5766lQ1.O;
        C7467rl2 c7467rl2 = obj4 instanceof C7467rl2 ? (C7467rl2) obj4 : null;
        c1839Rr1 = this;
        if (c7467rl2 != null) {
            C3211bs1 c3211bs9 = c1839Rr1.b0;
            long j10 = c1839Rr1.e0;
            C5592kl2 c5592kl5 = c1839Rr1.c0;
            if (c7467rl2.a.size() > 4) {
                return C3211bs1.h(c3211bs9, "text: " + c7467rl2.a.size() + " things to respell");
            }
            List list5 = c7467rl2.a;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                Iterator it10 = list5.iterator();
                while (it10.hasNext()) {
                    if (C3211bs1.f(c3211bs9, ((C6932pl2) it10.next()).a)) {
                        return C3211bs1.h(c3211bs9, "text: a respelling that just failed");
                    }
                }
            }
            c3211bs9.getClass();
            AbstractC5030if3.f(c3211bs9.g, null, 0, new C2943as1(c3211bs9, s60, null), 3);
            long j11 = j;
            jC = AbstractC9316yf3.c(Math.min(j10 >= 8000 ? Math.min((((long) 5) * j10) / ((long) 8), 5000L) : Math.min((((long) 2) * j10) / ((long) 5), 2500L), x(j10, c3211bs9, j11)), 0L);
            List list6 = c7467rl2.a;
            ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(list6, 10));
            Iterator it11 = list6.iterator();
            while (it11.hasNext()) {
                arrayList5.add(C3211bs1.b(c3211bs9, (C6932pl2) it11.next()));
            }
            C1631Pr1 c1631Pr1 = new C1631Pr1(arrayList5, null);
            j3 = j11;
            c1839Rr1.U = c2147Uq1;
            c1839Rr1.V = c5766lQ1;
            c1839Rr1.W = s60;
            c1839Rr1.X = c6664ol2;
            c1839Rr1.Y = c3211bs9;
            c5592kl2 = c5592kl5;
            c1839Rr1.Z = c5592kl2;
            c1839Rr1.S = j3;
            c1839Rr1.T = jC;
            c1839Rr1.a0 = 2;
            objQ = AbstractC6885pb3.q(jC, c1631Pr1, c1839Rr1);
            if (objQ == xu) {
                return xu;
            }
            c6664ol3 = c6664ol2;
            c3211bs1 = c3211bs9;
            list2 = (List) objQ;
            interfaceC8003tl2C = AbstractC8271ul2.c(c5592kl2, new C1527Or1(c3211bs1, 0));
            if (!(interfaceC8003tl2C instanceof C7735sl2)) {
                if (interfaceC8003tl2C instanceof C7200ql2) {
                    strF = AbstractC1329Mu.h("text: ", ((C7200ql2) interfaceC8003tl2C).a);
                } else if (list2 == null) {
                    strF = AbstractC2951au1.f(jC, "text: respelling not back in ", "ms");
                } else {
                    strF = "text: no usable respelling";
                }
                return C3211bs1.h(c3211bs1, strF);
            }
            c5766lQ1.O = interfaceC8003tl2C;
            c3447ck2D2 = C3211bs1.d(c3211bs1, ((C7735sl2) interfaceC8003tl2C).a, c2147Uq1.a);
            if (c3447ck2D2 != null) {
                return new C0904Ir1(c3447ck2D2, true);
            }
            j2 = j3;
            c6664ol2 = c6664ol3;
        } else {
            j2 = j;
        }
        obj2 = c5766lQ1.O;
        if (obj2 instanceof C7735sl2) {
            c7735sl2 = (C7735sl2) obj2;
        } else {
            c7735sl2 = null;
        }
        if (c7735sl2 != null) {
        }
        return C3211bs1.h(c1839Rr1.b0, "text: not ready");
    }
}
