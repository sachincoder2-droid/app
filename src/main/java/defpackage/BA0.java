package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BA0 {
    public final C8266uk1 a = new C8266uk1(new C9184yA0[16]);
    public final C9126xy1 b;
    public long c;
    public final C9126xy1 d;

    public BA0() {
        Boolean bool = Boolean.FALSE;
        H53 h53 = H53.Y;
        this.b = T03.h(bool, h53);
        this.c = Long.MIN_VALUE;
        this.d = T03.h(Boolean.TRUE, h53);
    }

    public final void a(int i, C7639sQ c7639sQ) {
        int i2;
        c7639sQ.d0(-318043801);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = T03.h(null, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            if (((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.b.getValue()).booleanValue()) {
                c7639sQ.b0(1719915818);
                boolean zI = c7639sQ.i(this);
                Object objQ2 = c7639sQ.Q();
                if (zI || objQ2 == c6536oI) {
                    objQ2 = new AA0(interfaceC6123mk1, this, null);
                    c7639sQ.l0(objQ2);
                }
                A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, this);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1721436120);
                c7639sQ.r(false);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(this, i, 9);
        }
    }
}
