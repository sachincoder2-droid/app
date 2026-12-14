package defpackage;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: renamed from: Iy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0932Iy1 extends MJ2 {
    public AbstractC8032tt b;
    public float c = 1.0f;
    public List d;
    public float e;
    public float f;
    public AbstractC8032tt g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public C8279un2 q;
    public final C1461Ob r;
    public C1461Ob s;
    public final InterfaceC2793aJ0 t;

    public C0932Iy1() {
        int i = ZJ2.a;
        this.d = Q50.O;
        this.e = 1.0f;
        this.h = 0;
        this.i = 0;
        this.j = 4.0f;
        this.l = 1.0f;
        this.n = true;
        this.o = true;
        C1461Ob c1461ObA = AbstractC7148qa3.a();
        this.r = c1461ObA;
        this.s = c1461ObA;
        this.t = AbstractC3969eh3.a(C0828Hy1.Q);
    }

    @Override // defpackage.MJ2
    public final void a(InterfaceC2990b30 interfaceC2990b30) {
        if (this.n) {
            Ea3.g(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        AbstractC8032tt abstractC8032tt = this.b;
        if (abstractC8032tt != null) {
            InterfaceC2990b30.k(interfaceC2990b30, this.s, abstractC8032tt, this.c, null, 56);
        }
        AbstractC8032tt abstractC8032tt2 = this.g;
        if (abstractC8032tt2 != null) {
            C8279un2 c8279un2 = this.q;
            if (this.o || c8279un2 == null) {
                c8279un2 = new C8279un2(this.f, this.j, this.h, this.i, null, 16);
                this.q = c8279un2;
                this.o = false;
            }
            InterfaceC2990b30.k(interfaceC2990b30, this.s, abstractC8032tt2, this.e, c8279un2, 48);
        }
    }

    public final void e() {
        Path path;
        float f = this.k;
        C1461Ob c1461Ob = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = c1461Ob;
            return;
        }
        if (AbstractC2894ag3.b(this.s, c1461Ob)) {
            this.s = AbstractC7148qa3.a();
        } else {
            int i = this.s.a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.s.a.rewind();
            this.s.l(i);
        }
        InterfaceC2793aJ0 interfaceC2793aJ0 = this.t;
        C1669Qb c1669Qb = (C1669Qb) interfaceC2793aJ0.getValue();
        if (c1461Ob != null) {
            c1669Qb.getClass();
            path = c1461Ob.a;
        } else {
            path = null;
        }
        c1669Qb.a.setPath(path, false);
        float length = ((C1669Qb) interfaceC2793aJ0.getValue()).a.getLength();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((C1669Qb) interfaceC2793aJ0.getValue()).a(f4, f5, this.s);
        } else {
            ((C1669Qb) interfaceC2793aJ0.getValue()).a(f4, length, this.s);
            ((C1669Qb) interfaceC2793aJ0.getValue()).a(0.0f, f5, this.s);
        }
    }

    public final String toString() {
        return this.r.toString();
    }
}
