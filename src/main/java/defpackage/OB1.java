package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class OB1 extends AbstractC5650l0 {
    public final Object[] O;
    public final Object[] P;
    public final int Q;
    public final int R;

    public OB1(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.O = objArr;
        this.P = objArr2;
        this.Q = i;
        this.R = i2;
        if (d() > 32) {
            int length = objArr2.length;
            return;
        }
        Se3.d("Trie-based persistent vector should have at least 33 elements, got " + d());
        throw null;
    }

    public static Object[] n(Object[] objArr, int i, int i2, Object obj, C3514d1 c3514d1) {
        int iF = AbstractC3157bf3.f(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iF == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            AbstractC0450Ei.n(objArr, objArrCopyOf, iF + 1, iF, 31);
            c3514d1.a = objArr[31];
            objArrCopyOf[iF] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        objArrCopyOf2[iF] = n((Object[]) objArr[iF], i3, i2, obj, c3514d1);
        while (true) {
            iF++;
            if (iF >= 32 || objArrCopyOf2[iF] == null) {
                break;
            }
            objArrCopyOf2[iF] = n((Object[]) objArr[iF], i3, 0, c3514d1.a, c3514d1);
        }
        return objArrCopyOf2;
    }

    public static Object[] p(Object[] objArr, int i, int i2, C3514d1 c3514d1) {
        Object[] objArrP;
        int iF = AbstractC3157bf3.f(i2, i);
        if (i == 5) {
            c3514d1.a = objArr[iF];
            objArrP = null;
        } else {
            objArrP = p((Object[]) objArr[iF], i - 5, i2, c3514d1);
        }
        if (objArrP == null && iF == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iF] = objArrP;
        return objArrCopyOf;
    }

    public static Object[] v(Object[] objArr, int i, int i2, Object obj) {
        int iF = AbstractC3157bf3.f(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iF] = obj;
        } else {
            objArrCopyOf[iF] = v((Object[]) objArrCopyOf[iF], i - 5, i2, obj);
        }
        return objArrCopyOf;
    }

    @Override // defpackage.J
    public final int d() {
        return this.Q;
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 e(int i, Object obj) {
        int i2 = this.Q;
        Hh3.b(i, i2);
        if (i == i2) {
            return f(obj);
        }
        int iU = u();
        Object[] objArr = this.O;
        if (i >= iU) {
            return o(i - iU, obj, objArr);
        }
        C3514d1 c3514d1 = new C3514d1(null);
        return o(0, c3514d1.a, n(objArr, this.R, i, obj, c3514d1));
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 f(Object obj) {
        int iU = u();
        int i = this.Q;
        int i2 = i - iU;
        Object[] objArr = this.O;
        Object[] objArr2 = this.P;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new OB1(objArr, objArrCopyOf, i + 1, this.R);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return q(objArr, objArr2, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        Hh3.a(i, d());
        if (u() <= i) {
            objArr = this.P;
        } else {
            objArr = this.O;
            for (int i2 = this.R; i2 > 0; i2 -= 5) {
                objArr = (Object[]) objArr[AbstractC3157bf3.f(i, i2)];
            }
        }
        return objArr[i & 31];
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 j(C5382k0 c5382k0) {
        PB1 pb1I = i();
        pb1I.B(c5382k0);
        return pb1I.f();
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 k(int i) {
        Hh3.a(i, this.Q);
        int iU = u();
        Object[] objArr = this.O;
        int i2 = this.R;
        return i >= iU ? t(objArr, iU, i2, i - iU) : t(s(objArr, i2, i, new C3514d1(this.P[0])), iU, i2, 0);
    }

    @Override // defpackage.AbstractC5650l0
    public final AbstractC5650l0 l(int i, Object obj) {
        int i2 = this.Q;
        Hh3.a(i, i2);
        int iU = u();
        Object[] objArr = this.O;
        Object[] objArr2 = this.P;
        int i3 = this.R;
        if (iU > i) {
            return new OB1(v(objArr, i3, i, obj), objArr2, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new OB1(objArr, objArrCopyOf, i2, i3);
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final ListIterator listIterator(int i) {
        Hh3.b(i, d());
        return new QB1(this.O, this.P, i, d(), (this.R / 5) + 1);
    }

    @Override // defpackage.AbstractC5650l0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final PB1 i() {
        return new PB1(this, this.O, this.P, this.R);
    }

    public final OB1 o(int i, Object obj, Object[] objArr) {
        int iU = u();
        int i2 = this.Q;
        int i3 = i2 - iU;
        Object[] objArr2 = this.P;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            AbstractC0450Ei.n(objArr2, objArrCopyOf, i + 1, i, i3);
            objArrCopyOf[i] = obj;
            return new OB1(objArr, objArrCopyOf, i2 + 1, this.R);
        }
        Object obj2 = objArr2[31];
        AbstractC0450Ei.n(objArr2, objArrCopyOf, i + 1, i, i3 - 1);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return q(objArr, objArrCopyOf, objArr3);
    }

    public final OB1 q(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.Q;
        int i2 = i >> 5;
        int i3 = this.R;
        if (i2 <= (1 << i3)) {
            return new OB1(r(objArr, objArr2, i3), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new OB1(r(objArr4, objArr2, i4), objArr3, i + 1, i4);
    }

    public final Object[] r(Object[] objArr, Object[] objArr2, int i) {
        int iF = AbstractC3157bf3.f(d() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iF] = objArr2;
        } else {
            objArrCopyOf[iF] = r((Object[]) objArrCopyOf[iF], objArr2, i - 5);
        }
        return objArrCopyOf;
    }

    public final Object[] s(Object[] objArr, int i, int i2, C3514d1 c3514d1) {
        int iF = AbstractC3157bf3.f(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iF == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            AbstractC0450Ei.n(objArr, objArrCopyOf, iF, iF + 1, 32);
            objArrCopyOf[31] = c3514d1.a;
            c3514d1.a = objArr[iF];
            return objArrCopyOf;
        }
        int iF2 = objArr[31] == null ? AbstractC3157bf3.f(u() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iF + 1;
        if (i4 <= iF2) {
            while (true) {
                objArrCopyOf2[iF2] = s((Object[]) objArrCopyOf2[iF2], i3, 0, c3514d1);
                if (iF2 == i4) {
                    break;
                }
                iF2--;
            }
        }
        objArrCopyOf2[iF] = s((Object[]) objArrCopyOf2[iF], i3, i2, c3514d1);
        return objArrCopyOf2;
    }

    public final AbstractC5650l0 t(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.Q - i;
        if (i4 != 1) {
            Object[] objArr2 = this.P;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                AbstractC0450Ei.n(objArr2, objArrCopyOf, i3, i3 + 1, i4);
            }
            objArrCopyOf[i5] = null;
            return new OB1(objArr, objArrCopyOf, (i + i4) - 1, i2);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new C3413cd2(objArr);
        }
        C3514d1 c3514d1 = new C3514d1(null);
        Object[] objArrP = p(objArr, i2, i - 1, c3514d1);
        Object[] objArr3 = (Object[]) c3514d1.a;
        return objArrP[1] == null ? new OB1((Object[]) objArrP[0], objArr3, i, i2 - 5) : new OB1(objArrP, objArr3, i, i2);
    }

    public final int u() {
        return (this.Q - 1) & (-32);
    }
}
