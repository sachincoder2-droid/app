package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FO1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public O2 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ HO1 V;
    public final /* synthetic */ InterfaceC0659Gi0 W;
    public final /* synthetic */ InterfaceC6114mi1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FO1(HO1 ho1, GO1 go1, InterfaceC6114mi1 interfaceC6114mi1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = ho1;
        this.W = go1;
        this.X = interfaceC6114mi1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((FO1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        FO1 fo1 = new FO1(this.V, (GO1) this.W, this.X, interfaceC4174fU);
        fo1.U = obj;
        return fo1;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x011b A[Catch: all -> 0x011e, TryCatch #6 {all -> 0x011e, blocks: (B:53:0x0117, B:55:0x011b, B:58:0x0120), top: B:102:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0141 A[Catch: all -> 0x0144, TryCatch #2 {all -> 0x0144, blocks: (B:69:0x013d, B:71:0x0141, B:74:0x0146), top: B:95:0x013d }] */
    /* JADX WARN: Code duplicated, block: B:95:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C2544Yl2 c2544Yl2;
        NB1 nb1;
        MB1 mb1;
        SD0 sd0;
        Throwable th;
        O2 o2;
        List listX;
        HO1 ho1;
        HO1 ho2;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o2 = this.S;
            sd0 = (SD0) this.U;
            try {
                Gg3.i(obj);
                o2.f();
                ho2 = this.V;
                synchronized (ho2.b) {
                    try {
                        if (ho2.c == sd0) {
                            ho2.c = null;
                        }
                        ho2.u();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C2544Yl2 c2544Yl3 = HO1.v;
                C7781sx0.b(this.V.u);
                return UG2.a;
            } catch (Throwable th3) {
                th = th3;
                o2.f();
                ho1 = this.V;
                synchronized (ho1.b) {
                    try {
                        if (ho1.c == sd0) {
                            ho1.c = null;
                        }
                        ho1.u();
                        C2544Yl2 c2544Yl4 = HO1.v;
                        C7781sx0.b(this.V.u);
                        throw th;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        Gg3.i(obj);
        SD0 sd0I = AbstractC7981tg3.i(((WU) this.U).i());
        HO1 ho3 = this.V;
        synchronized (ho3.b) {
            Throwable th5 = ho3.d;
            if (th5 != null) {
                throw th5;
            }
            if (((CO1) ho3.r.getValue()).compareTo(CO1.P) <= 0) {
                throw new IllegalStateException("Recomposer shut down".toString());
            }
            if (ho3.c != null) {
                throw new IllegalStateException("Recomposer already running".toString());
            }
            ho3.c = sd0I;
            ho3.u();
        }
        K k = new K(this.V, 29);
        C2231Vl1 c2231Vl1 = AbstractC0757Hg2.a;
        AbstractC0757Hg2.f(C0653Gg2.R);
        synchronized (AbstractC0757Hg2.b) {
            AbstractC0757Hg2.g = AbstractC6552oM.d0(k, AbstractC0757Hg2.g);
        }
        O2 o3 = new O2(k, 28);
        C2544Yl2 c2544Yl5 = HO1.v;
        C6718oz0 c6718oz0 = this.V.u;
        do {
            c2544Yl2 = HO1.v;
            nb1 = (NB1) c2544Yl2.getValue();
            mb1 = (MB1) nb1;
            BB1 bb1 = mb1.Q;
            if (!bb1.containsKey(c6718oz0)) {
                boolean zIsEmpty = mb1.isEmpty();
                Ki3 ki3 = Ki3.T;
                if (zIsEmpty) {
                    mb1 = new MB1(c6718oz0, c6718oz0, bb1.b(c6718oz0, new ZN0(ki3, ki3)));
                } else {
                    Object obj2 = mb1.P;
                    mb1 = new MB1(mb1.O, c6718oz0, bb1.b(obj2, new ZN0(((ZN0) bb1.get(obj2)).a, c6718oz0)).b(c6718oz0, new ZN0(obj2, ki3)));
                }
            }
            if (nb1 == mb1) {
                break;
            }
        } while (!c2544Yl2.h(nb1, mb1));
        try {
            HO1 ho4 = this.V;
            synchronized (ho4.b) {
                listX = ho4.x();
            }
            int size = listX.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C8979xQ) listX.get(i2)).r();
            }
            EO1 eo1 = new EO1((GO1) this.W, this.X, null);
            this.U = sd0I;
            this.S = o3;
            this.T = 1;
            if (AbstractC8746wY2.h(eo1, this) == xu) {
                return xu;
            }
            sd0 = sd0I;
            o2 = o3;
            o2.f();
            ho2 = this.V;
            synchronized (ho2.b) {
                if (ho2.c == sd0) {
                    ho2.c = null;
                }
                ho2.u();
                C2544Yl2 c2544Yl6 = HO1.v;
                C7781sx0.b(this.V.u);
                return UG2.a;
            }
        } catch (Throwable th6) {
            sd0 = sd0I;
            th = th6;
            o2 = o3;
            o2.f();
            ho1 = this.V;
            synchronized (ho1.b) {
                if (ho1.c == sd0) {
                    ho1.c = null;
                }
                ho1.u();
            }
            C2544Yl2 c2544Yl7 = HO1.v;
            C7781sx0.b(this.V.u);
            throw th;
        }
    }
}
