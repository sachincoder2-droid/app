package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class NI2 {
    public QI2 d;
    public final QI2 e;
    public QI2 f;
    public C8540vm g;
    public QI2 h;
    public Rect i;
    public InterfaceC1657Py k;
    public final HashSet a = new HashSet();
    public final Object b = new Object();
    public int c = 2;
    public Matrix j = new Matrix();
    public C6750p52 l = C6750p52.a();

    public NI2(QI2 qi2) {
        this.e = qi2;
        this.f = qi2;
    }

    public final void A(InterfaceC1657Py interfaceC1657Py) {
        x();
        AbstractC9355yo2.m(this.f.d(UI2.N, null));
        synchronized (this.b) {
            Re3.c(interfaceC1657Py == this.k);
            this.a.remove(this.k);
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.f = this.e;
        this.d = null;
        this.h = null;
    }

    public final void B(C6750p52 c6750p52) {
        this.l = c6750p52;
        for (SX sx : c6750p52.b()) {
            if (sx.j == null) {
                sx.j = getClass();
            }
        }
    }

    public final void a(InterfaceC1657Py interfaceC1657Py, QI2 qi2, QI2 qi3) {
        synchronized (this.b) {
            this.k = interfaceC1657Py;
            this.a.add(interfaceC1657Py);
        }
        this.d = qi2;
        this.h = qi3;
        QI2 qi2M = m(interfaceC1657Py.h(), this.d, this.h);
        this.f = qi2M;
        AbstractC9355yo2.m(qi2M.d(UI2.N, null));
        q();
    }

    public final int b() {
        return ((Integer) ((InterfaceC0199Bx0) this.f).d(InterfaceC0199Bx0.o, -1)).intValue();
    }

    public final InterfaceC1657Py c() {
        InterfaceC1657Py interfaceC1657Py;
        synchronized (this.b) {
            interfaceC1657Py = this.k;
        }
        return interfaceC1657Py;
    }

    public final InterfaceC0202By d() {
        synchronized (this.b) {
            try {
                InterfaceC1657Py interfaceC1657Py = this.k;
                if (interfaceC1657Py == null) {
                    return InterfaceC0202By.d;
                }
                return interfaceC1657Py.k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String e() {
        InterfaceC1657Py interfaceC1657PyC = c();
        Re3.e(interfaceC1657PyC, "No camera attached to use case: " + this);
        return interfaceC1657PyC.h().e();
    }

    public abstract QI2 f(boolean z, TI2 ti2);

    public final String g() {
        String str = (String) this.f.d(InterfaceC1960Sv2.A, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public int h(InterfaceC1657Py interfaceC1657Py, boolean z) {
        int iH = interfaceC1657Py.h().h(((Integer) ((InterfaceC0199Bx0) this.f).d(InterfaceC0199Bx0.n, 0)).intValue());
        if (interfaceC1657Py.g() || !z) {
            return iH;
        }
        RectF rectF = CE2.a;
        return (((-iH) % 360) + 360) % 360;
    }

    public Set i() {
        return Collections.emptySet();
    }

    public abstract PI2 j(LQ lq);

    public final boolean k(String str) {
        if (c() == null) {
            return false;
        }
        return Objects.equals(str, e());
    }

    public final boolean l(InterfaceC1657Py interfaceC1657Py) {
        int iIntValue = ((Integer) ((InterfaceC0199Bx0) this.f).d(InterfaceC0199Bx0.p, 0)).intValue();
        if (iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return interfaceC1657Py.h().c() == 0;
        }
        throw new AssertionError(AbstractC6494o8.j("Unknown mirrorMode: ", iIntValue));
    }

    public final QI2 m(InterfaceC1449Ny interfaceC1449Ny, QI2 qi2, QI2 qi3) {
        C2911ak1 c2911ak1G;
        if (qi3 != null) {
            c2911ak1G = C2911ak1.i(qi3);
            c2911ak1G.O.remove(InterfaceC1960Sv2.A);
        } else {
            c2911ak1G = C2911ak1.g();
        }
        C0358Dl c0358Dl = InterfaceC0199Bx0.m;
        QI2 qi4 = this.e;
        boolean zA = qi4.a(c0358Dl);
        TreeMap treeMap = c2911ak1G.O;
        if (zA || qi4.a(InterfaceC0199Bx0.q)) {
            C0358Dl c0358Dl2 = InterfaceC0199Bx0.u;
            if (treeMap.containsKey(c0358Dl2)) {
                treeMap.remove(c0358Dl2);
            }
        }
        C0358Dl c0358Dl3 = InterfaceC0199Bx0.u;
        if (qi4.a(c0358Dl3)) {
            C0358Dl c0358Dl4 = InterfaceC0199Bx0.s;
            if (treeMap.containsKey(c0358Dl4) && ((C4980iU1) qi4.h(c0358Dl3)).b != null) {
                treeMap.remove(c0358Dl4);
            }
        }
        Iterator it = qi4.f().iterator();
        while (it.hasNext()) {
            LQ.t(c2911ak1G, c2911ak1G, qi4, (C0358Dl) it.next());
        }
        if (qi2 != null) {
            for (C0358Dl c0358Dl5 : qi2.f()) {
                if (!c0358Dl5.a.equals(InterfaceC1960Sv2.A.a)) {
                    LQ.t(c2911ak1G, c2911ak1G, qi2, c0358Dl5);
                }
            }
        }
        if (treeMap.containsKey(InterfaceC0199Bx0.q)) {
            C0358Dl c0358Dl6 = InterfaceC0199Bx0.m;
            if (treeMap.containsKey(c0358Dl6)) {
                treeMap.remove(c0358Dl6);
            }
        }
        C0358Dl c0358Dl7 = InterfaceC0199Bx0.u;
        if (treeMap.containsKey(c0358Dl7) && ((C4980iU1) c2911ak1G.h(c0358Dl7)).c != 0) {
            c2911ak1G.p(QI2.K, Boolean.TRUE);
        }
        return s(interfaceC1449Ny, j(c2911ak1G));
    }

    public final void n() {
        this.c = 1;
        p();
    }

    public final void o() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1657Py) it.next()).d(this);
        }
    }

    public final void p() {
        int iC = AbstractC0094Ax.C(this.c);
        HashSet hashSet = this.a;
        if (iC == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC1657Py) it.next()).i(this);
            }
        } else {
            if (iC != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1657Py) it2.next()).l(this);
            }
        }
    }

    public void q() {
    }

    public void r() {
    }

    public abstract QI2 s(InterfaceC1449Ny interfaceC1449Ny, PI2 pi2);

    public void t() {
    }

    public void u() {
    }

    public abstract C8540vm v(LQ lq);

    public abstract C8540vm w(C8540vm c8540vm);

    public void x() {
    }

    public void y(Matrix matrix) {
        this.j = new Matrix(matrix);
    }

    public void z(Rect rect) {
        this.i = rect;
    }
}
