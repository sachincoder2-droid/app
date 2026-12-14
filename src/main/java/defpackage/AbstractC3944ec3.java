package defpackage;

/* JADX INFO: renamed from: ec3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3944ec3 {
    public static final long a(C3875eM0 c3875eM0, C6298nP1 c6298nP1, C6298nP1 c6298nP2, int i) {
        long jH = h(c3875eM0, c6298nP1, i);
        if (SA2.b(jH)) {
            return SA2.b;
        }
        long jH2 = h(c3875eM0, c6298nP2, i);
        if (SA2.b(jH2)) {
            return SA2.b;
        }
        int i2 = (int) (jH >> 32);
        int i3 = (int) (jH2 & 4294967295L);
        return Pa3.b(Math.min(i2, i2), Math.max(i3, i3));
    }

    public static final Object[] b(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        AbstractC0450Ei.q(objArr, objArr2, 0, i, 6);
        AbstractC0450Ei.n(objArr, objArr2, i + 2, i, objArr.length);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final boolean c(GA2 ga2, int i) {
        int iF = ga2.f(i);
        if (i == ga2.i(iF) || i == ga2.e(iF, false)) {
            if (ga2.j(i) == ga2.a(i)) {
                return false;
            }
        } else if (ga2.a(i) == ga2.a(i - 1)) {
            return false;
        }
        return true;
    }

    public static final Object[] d(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 2];
        AbstractC0450Ei.q(objArr, objArr2, 0, i, 6);
        AbstractC0450Ei.n(objArr, objArr2, i, i + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] e(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC0450Ei.q(objArr, objArr2, 0, i, 6);
        AbstractC0450Ei.n(objArr, objArr2, i, i + 1, objArr.length);
        return objArr2;
    }

    public static final void f(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                AbstractC4887i73.a(th, th2);
            }
        }
    }

    public static final int g(C7994tj1 c7994tj1, long j, JL2 jl2) {
        float f = jl2 != null ? jl2.f() : 0.0f;
        int iC = c7994tj1.c(C1935Sp1.f(j));
        if (C1935Sp1.f(j) < c7994tj1.d(iC) - f || C1935Sp1.f(j) > c7994tj1.b(iC) + f || C1935Sp1.e(j) < (-f) || C1935Sp1.e(j) > c7994tj1.d + f) {
            return -1;
        }
        return iC;
    }

    public static final long h(C3875eM0 c3875eM0, C6298nP1 c6298nP1, int i) {
        GA2 ga2;
        HA2 ha2D = c3875eM0.d();
        C7994tj1 c7994tj1 = (ha2D == null || (ga2 = ha2D.a) == null) ? null : ga2.b;
        InterfaceC7876tI0 interfaceC7876tI0C = c3875eM0.c();
        return (c7994tj1 == null || interfaceC7876tI0C == null) ? SA2.b : c7994tj1.f(c6298nP1.l(interfaceC7876tI0C.v(0L)), i, C7191qj1.g0);
    }

    public static final int i(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final boolean j(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean k(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    public static final boolean l(int i) {
        int type;
        return (!k(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }
}
