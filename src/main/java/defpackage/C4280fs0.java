package defpackage;

/* JADX INFO: renamed from: fs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4280fs0 {
    public int a;
    public float b;
    public final Object c;

    public C4280fs0(int i, C4158fQ c4158fQ) {
        this.a = i;
        this.c = c4158fQ;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i2 = 1;
        EA2 ea2 = (EA2) this.c;
        if (z) {
            int i3 = Qg3.i(ea2.f, i, z);
            int lineStart = ea2.f.getLineStart(i3);
            int iF = ea2.f(i3);
            if (i == lineStart || i == iF) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i4 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i5 = i4 + i2;
        if (this.a == i5) {
            return this.b;
        }
        float fH = z3 ? ea2.h(i, z) : ea2.i(i, z);
        if (z2) {
            this.a = i5;
            this.b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f, InterfaceC4174fU interfaceC4174fU) {
        OQ1 oq1;
        C4280fs0 c4280fs0;
        if (interfaceC4174fU instanceof OQ1) {
            oq1 = (OQ1) interfaceC4174fU;
            int i = oq1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                oq1.U = i - Integer.MIN_VALUE;
            } else {
                oq1 = new OQ1(this, interfaceC4174fU);
            }
        } else {
            oq1 = new OQ1(this, interfaceC4174fU);
        }
        Object objJ = oq1.S;
        XU xu = XU.O;
        int i2 = oq1.U;
        if (i2 == 0) {
            Gg3.i(objJ);
            Float f2 = new Float(f);
            oq1.R = this;
            oq1.U = 1;
            objJ = ((InterfaceC0555Fi0) this.c).j(f2, oq1);
            if (objJ == xu) {
                return xu;
            }
            c4280fs0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4280fs0 = oq1.R;
            Gg3.i(objJ);
        }
        c4280fs0.b += ((Number) objJ).floatValue();
        return UG2.a;
    }

    public C4280fs0(EA2 ea2) {
        this.c = ea2;
        this.a = -1;
    }
}
