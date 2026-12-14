package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WV1 {
    public C1935Sp1 a;
    public final float b;
    public final boolean c;
    public Float d;
    public C1935Sp1 e;
    public final C2505Yc f = PU0.a(0.0f);
    public final C2505Yc g = PU0.a(0.0f);
    public final C2505Yc h = PU0.a(0.0f);
    public final C4682hN i = new C4682hN(null);
    public final C9126xy1 j;
    public final C9126xy1 k;

    public WV1(C1935Sp1 c1935Sp1, float f, boolean z) {
        this.a = c1935Sp1;
        this.b = f;
        this.c = z;
        Boolean bool = Boolean.FALSE;
        H53 h53 = H53.Y;
        this.j = T03.h(bool, h53);
        this.k = T03.h(bool, h53);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(InterfaceC4174fU interfaceC4174fU) {
        PV1 pv1;
        WV1 wv1;
        Object objH;
        if (interfaceC4174fU instanceof PV1) {
            pv1 = (PV1) interfaceC4174fU;
            int i = pv1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                pv1.U = i - Integer.MIN_VALUE;
            } else {
                pv1 = new PV1(this, interfaceC4174fU);
            }
        } else {
            pv1 = new PV1(this, interfaceC4174fU);
        }
        Object obj = pv1.S;
        XU xu = XU.O;
        int i2 = pv1.U;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                wv1 = pv1.R;
                Gg3.i(obj);
            } else if (i2 == 2) {
                wv1 = pv1.R;
                Gg3.i(obj);
                pv1.R = null;
                pv1.U = 3;
                wv1.getClass();
                objH = AbstractC8746wY2.h(new VV1(wv1, null), pv1);
                if (objH != xu) {
                    objH = ug2;
                }
                if (objH == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return ug2;
        }
        Gg3.i(obj);
        pv1.R = this;
        pv1.U = 1;
        Object objH2 = AbstractC8746wY2.h(new TV1(this, null), pv1);
        if (objH2 != xu) {
            objH2 = ug2;
        }
        if (objH2 == xu) {
            return xu;
        }
        wv1 = this;
        wv1.j.setValue(Boolean.TRUE);
        pv1.R = wv1;
        pv1.U = 2;
        if (wv1.i.A(pv1) == xu) {
            return xu;
        }
        pv1.R = null;
        pv1.U = 3;
        wv1.getClass();
        objH = AbstractC8746wY2.h(new VV1(wv1, null), pv1);
        if (objH != xu) {
            objH = ug2;
        }
        if (objH == xu) {
            return xu;
        }
        return ug2;
    }
}
