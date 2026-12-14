package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: an0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2922an0 extends MJ2 {
    public float[] b;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = C8427vM.h;
    public List f;
    public boolean g;
    public C1461Ob h;
    public InterfaceC0139Bi0 i;
    public final C2650Zm0 j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public C2922an0() {
        int i = ZJ2.a;
        this.f = Q50.O;
        this.g = true;
        this.j = new C2650Zm0(this, 0);
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override // defpackage.MJ2
    public final void a(InterfaceC2990b30 interfaceC2990b30) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = C7672sY0.a();
                this.b = fArrA;
            } else {
                C7672sY0.d(fArrA);
            }
            C7672sY0.h(this.q + this.m, this.r + this.n, 0.0f, fArrA);
            C7672sY0.e(fArrA, this.l);
            C7672sY0.f(this.o, this.p, 1.0f, fArrA);
            C7672sY0.h(-this.m, -this.n, 0.0f, fArrA);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                C1461Ob c1461ObA = this.h;
                if (c1461ObA == null) {
                    c1461ObA = AbstractC7148qa3.a();
                    this.h = c1461ObA;
                }
                Ea3.g(this.f, c1461ObA);
            }
            this.g = false;
        }
        C7398rW2 c7398rW2H = interfaceC2990b30.H();
        long jC = c7398rW2H.C();
        c7398rW2H.t().o();
        try {
            LW1 lw1 = (LW1) c7398rW2H.P;
            float[] fArr = this.b;
            if (fArr != null) {
                ((C7398rW2) lw1.P).t().t(fArr);
            }
            C1461Ob c1461Ob = this.h;
            if ((!this.f.isEmpty()) && c1461Ob != null) {
                ((C7398rW2) lw1.P).t().d(c1461Ob, 1);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((MJ2) arrayList.get(i)).a(interfaceC2990b30);
            }
        } finally {
            AbstractC3708dj.p(c7398rW2H, jC);
        }
    }

    @Override // defpackage.MJ2
    public final InterfaceC0139Bi0 b() {
        return this.i;
    }

    @Override // defpackage.MJ2
    public final void d(C2650Zm0 c2650Zm0) {
        this.i = c2650Zm0;
    }

    public final void e(int i, MJ2 mj2) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, mj2);
        } else {
            arrayList.add(mj2);
        }
        g(mj2);
        mj2.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
                return;
            }
            int i = ZJ2.a;
            if (C8427vM.h(j2) == C8427vM.h(j) && C8427vM.g(j2) == C8427vM.g(j) && C8427vM.e(j2) == C8427vM.e(j)) {
                return;
            }
            this.d = false;
            this.e = C8427vM.h;
        }
    }

    public final void g(MJ2 mj2) {
        if (!(mj2 instanceof C0932Iy1)) {
            if (mj2 instanceof C2922an0) {
                C2922an0 c2922an0 = (C2922an0) mj2;
                if (c2922an0.d && this.d) {
                    f(c2922an0.e);
                    return;
                } else {
                    this.d = false;
                    this.e = C8427vM.h;
                    return;
                }
            }
            return;
        }
        C0932Iy1 c0932Iy1 = (C0932Iy1) mj2;
        AbstractC8032tt abstractC8032tt = c0932Iy1.b;
        if (this.d && abstractC8032tt != null) {
            if (abstractC8032tt instanceof C0453Ei2) {
                f(((C0453Ei2) abstractC8032tt).a);
            } else {
                this.d = false;
                this.e = C8427vM.h;
            }
        }
        AbstractC8032tt abstractC8032tt2 = c0932Iy1.g;
        if (this.d && abstractC8032tt2 != null) {
            if (abstractC8032tt2 instanceof C0453Ei2) {
                f(((C0453Ei2) abstractC8032tt2).a);
            } else {
                this.d = false;
                this.e = C8427vM.h;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            MJ2 mj2 = (MJ2) arrayList.get(i);
            sb.append("\t");
            sb.append(mj2.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
