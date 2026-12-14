package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: pF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6795pF2 {
    public static final C6795pF2 e = new C6795pF2(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final UF0 c;
    public Object[] d;

    public C6795pF2(int i, int i2, Object[] objArr, UF0 uf0) {
        this.a = i;
        this.b = i2;
        this.c = uf0;
        this.d = objArr;
    }

    public static C6795pF2 j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, UF0 uf0) {
        if (i3 > 30) {
            return new C6795pF2(0, 0, new Object[]{obj, obj2, obj3, obj4}, uf0);
        }
        int i4 = AbstractC3944ec3.i(i, i3);
        int i5 = AbstractC3944ec3.i(i2, i3);
        if (i4 != i5) {
            return new C6795pF2((1 << i4) | (1 << i5), 0, i4 < i5 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, uf0);
        }
        return new C6795pF2(0, 1 << i4, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, uf0)}, uf0);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, UF0 uf0) {
        Object obj3 = this.d[i];
        C6795pF2 c6795pF2J = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, uf0);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC0450Ei.q(objArr, objArr2, 0, i, 6);
        AbstractC0450Ei.n(objArr, objArr2, i, i + 2, i5);
        objArr2[iT - 1] = c6795pF2J;
        AbstractC0450Ei.n(objArr, objArr2, iT, i5, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, this.d.length), 2);
        int i = xb0N.O;
        int i2 = xb0N.P;
        int i3 = xb0N.Q;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!AbstractC2894ag3.b(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(Object obj, int i, int i2) {
        int i3 = 1 << AbstractC3944ec3.i(i, i2);
        if (h(i3)) {
            return AbstractC2894ag3.b(obj, this.d[f(i3)]);
        }
        if (!i(i3)) {
            return false;
        }
        C6795pF2 c6795pF2S = s(t(i3));
        return i2 == 30 ? c6795pF2S.c(obj) : c6795pF2S.d(obj, i, i2 + 5);
    }

    public final boolean e(C6795pF2 c6795pF2) {
        if (this == c6795pF2) {
            return true;
        }
        if (this.b != c6795pF2.b || this.a != c6795pF2.a) {
            return false;
        }
        int length = this.d.length;
        for (int i = 0; i < length; i++) {
            if (this.d[i] != c6795pF2.d[i]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i) {
        return Integer.bitCount((i - 1) & this.a) * 2;
    }

    public final Object g(Object obj, int i, int i2) {
        int i3 = 1 << AbstractC3944ec3.i(i, i2);
        if (h(i3)) {
            int iF = f(i3);
            if (AbstractC2894ag3.b(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(i3)) {
            return null;
        }
        C6795pF2 c6795pF2S = s(t(i3));
        if (i2 != 30) {
            return c6795pF2S.g(obj, i, i2 + 5);
        }
        XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, c6795pF2S.d.length), 2);
        int i4 = xb0N.O;
        int i5 = xb0N.P;
        int i6 = xb0N.Q;
        if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
            return null;
        }
        while (!AbstractC2894ag3.b(obj, c6795pF2S.d[i4])) {
            if (i4 == i5) {
                return null;
            }
            i4 += i6;
        }
        return c6795pF2S.x(i4);
    }

    public final boolean h(int i) {
        return (i & this.a) != 0;
    }

    public final boolean i(int i) {
        return (i & this.b) != 0;
    }

    public final C6795pF2 k(int i, DB1 db1) {
        db1.getClass();
        db1.b(db1.T - 1);
        db1.R = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != db1.P) {
            return new C6795pF2(0, 0, AbstractC3944ec3.d(objArr, i), db1.P);
        }
        this.d = AbstractC3944ec3.d(objArr, i);
        return this;
    }

    public final C6795pF2 l(int i, Object obj, Object obj2, int i2, DB1 db1) {
        C6795pF2 c6795pF2L;
        int i3 = 1 << AbstractC3944ec3.i(i, i2);
        boolean zH = h(i3);
        UF0 uf0 = this.c;
        if (zH) {
            int iF = f(i3);
            if (!AbstractC2894ag3.b(obj, this.d[iF])) {
                db1.getClass();
                db1.b(db1.T + 1);
                UF0 uf1 = db1.P;
                if (uf0 != uf1) {
                    return new C6795pF2(this.a ^ i3, this.b | i3, a(iF, i3, i, obj, obj2, i2, uf1), uf1);
                }
                this.d = a(iF, i3, i, obj, obj2, i2, uf1);
                this.a ^= i3;
                this.b |= i3;
                return this;
            }
            db1.R = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (uf0 == db1.P) {
                this.d[iF + 1] = obj2;
                return this;
            }
            db1.S++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new C6795pF2(this.a, this.b, objArrCopyOf, db1.P);
        }
        if (!i(i3)) {
            db1.getClass();
            db1.b(db1.T + 1);
            UF0 uf2 = db1.P;
            int iF2 = f(i3);
            if (uf0 != uf2) {
                return new C6795pF2(this.a | i3, this.b, AbstractC3944ec3.b(this.d, iF2, obj, obj2), uf2);
            }
            this.d = AbstractC3944ec3.b(this.d, iF2, obj, obj2);
            this.a |= i3;
            return this;
        }
        int iT = t(i3);
        C6795pF2 c6795pF2S = s(iT);
        if (i2 == 30) {
            XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, c6795pF2S.d.length), 2);
            int i4 = xb0N.O;
            int i5 = xb0N.P;
            int i6 = xb0N.Q;
            if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
                db1.getClass();
                db1.b(db1.T + 1);
                c6795pF2L = new C6795pF2(0, 0, AbstractC3944ec3.b(c6795pF2S.d, 0, obj, obj2), db1.P);
            } else {
                while (true) {
                    if (!AbstractC2894ag3.b(obj, c6795pF2S.d[i4])) {
                        if (i4 == i5) {
                            break;
                        }
                        i4 += i6;
                    } else {
                        db1.R = c6795pF2S.x(i4);
                        if (c6795pF2S.c == db1.P) {
                            c6795pF2S.d[i4 + 1] = obj2;
                            c6795pF2L = c6795pF2S;
                        } else {
                            db1.S++;
                            Object[] objArr2 = c6795pF2S.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            objArrCopyOf2[i4 + 1] = obj2;
                            c6795pF2L = new C6795pF2(0, 0, objArrCopyOf2, db1.P);
                        }
                    }
                }
                db1.getClass();
                db1.b(db1.T + 1);
                c6795pF2L = new C6795pF2(0, 0, AbstractC3944ec3.b(c6795pF2S.d, 0, obj, obj2), db1.P);
            }
        } else {
            c6795pF2L = c6795pF2S.l(i, obj, obj2, i2 + 5, db1);
        }
        return c6795pF2S == c6795pF2L ? this : r(iT, c6795pF2L, db1.P);
    }

    public final C6795pF2 m(C6795pF2 c6795pF2, int i, FY fy, DB1 db1) {
        C6795pF2 c6795pF3;
        Object[] objArr;
        int i2;
        C6795pF2 c6795pF2J;
        if (this == c6795pF2) {
            fy.a += b();
            return this;
        }
        int i3 = 0;
        if (i > 30) {
            UF0 uf0 = db1.P;
            int i4 = c6795pF2.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + c6795pF2.d.length);
            int length = this.d.length;
            XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, c6795pF2.d.length), 2);
            int i5 = xb0N.O;
            int i6 = xb0N.P;
            int i7 = xb0N.Q;
            if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
                while (true) {
                    if (c(c6795pF2.d[i5])) {
                        fy.a++;
                    } else {
                        Object[] objArr3 = c6795pF2.d;
                        objArrCopyOf[length] = objArr3[i5];
                        objArrCopyOf[length + 1] = objArr3[i5 + 1];
                        length += 2;
                    }
                    if (i5 == i6) {
                        break;
                    }
                    i5 += i7;
                }
            }
            if (length == this.d.length) {
                return this;
            }
            if (length == c6795pF2.d.length) {
                return c6795pF2;
            }
            return length == objArrCopyOf.length ? new C6795pF2(0, 0, objArrCopyOf, uf0) : new C6795pF2(0, 0, Arrays.copyOf(objArrCopyOf, length), uf0);
        }
        int i8 = this.b | c6795pF2.b;
        int i9 = this.a;
        int i10 = c6795pF2.a;
        int i11 = (i9 ^ i10) & (~i8);
        int i12 = i9 & i10;
        int i13 = i11;
        while (i12 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i12);
            if (AbstractC2894ag3.b(this.d[f(iLowestOneBit)], c6795pF2.d[c6795pF2.f(iLowestOneBit)])) {
                i13 |= iLowestOneBit;
            } else {
                i8 |= iLowestOneBit;
            }
            i12 ^= iLowestOneBit;
        }
        if (!((i8 & i13) == 0)) {
            Se3.e("Check failed.");
            throw null;
        }
        if (AbstractC2894ag3.b(this.c, db1.P) && this.a == i13 && this.b == i8) {
            c6795pF3 = this;
        } else {
            c6795pF3 = new C6795pF2(i13, i8, new Object[Integer.bitCount(i8) + (Integer.bitCount(i13) * 2)], null);
        }
        int i14 = i8;
        int i15 = 0;
        while (i14 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i14);
            Object[] objArr4 = c6795pF3.d;
            int length2 = (objArr4.length - 1) - i15;
            if (i(iLowestOneBit2)) {
                c6795pF2J = s(t(iLowestOneBit2));
                if (c6795pF2.i(iLowestOneBit2)) {
                    c6795pF2J = c6795pF2J.m(c6795pF2.s(c6795pF2.t(iLowestOneBit2)), i + 5, fy, db1);
                } else if (c6795pF2.h(iLowestOneBit2)) {
                    int iF = c6795pF2.f(iLowestOneBit2);
                    Object obj = c6795pF2.d[iF];
                    Object objX = c6795pF2.x(iF);
                    int i16 = db1.T;
                    objArr = objArr4;
                    c6795pF2J = c6795pF2J.l(obj != null ? obj.hashCode() : i3, obj, objX, i + 5, db1);
                    if (db1.T == i16) {
                        fy.a++;
                    }
                    i2 = iLowestOneBit2;
                }
                objArr = objArr4;
                i2 = iLowestOneBit2;
            } else {
                objArr = objArr4;
                i2 = iLowestOneBit2;
                if (c6795pF2.i(i2)) {
                    c6795pF2J = c6795pF2.s(c6795pF2.t(i2));
                    if (h(i2)) {
                        int iF2 = f(i2);
                        Object obj2 = this.d[iF2];
                        int i17 = i + 5;
                        if (c6795pF2J.d(obj2, obj2 != null ? obj2.hashCode() : 0, i17)) {
                            fy.a++;
                        } else {
                            c6795pF2J = c6795pF2J.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i17, db1);
                        }
                    }
                } else {
                    int iF3 = f(i2);
                    Object obj3 = this.d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = c6795pF2.f(i2);
                    Object obj4 = c6795pF2.d[iF4];
                    c6795pF2J = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, c6795pF2.x(iF4), i + 5, db1.P);
                }
            }
            objArr[length2] = c6795pF2J;
            i15++;
            i14 ^= i2;
            i3 = 0;
        }
        int i18 = 0;
        while (i13 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i13);
            int i19 = i18 * 2;
            if (c6795pF2.h(iLowestOneBit3)) {
                int iF5 = c6795pF2.f(iLowestOneBit3);
                Object[] objArr5 = c6795pF3.d;
                objArr5[i19] = c6795pF2.d[iF5];
                objArr5[i19 + 1] = c6795pF2.x(iF5);
                if (h(iLowestOneBit3)) {
                    fy.a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = c6795pF3.d;
                objArr6[i19] = this.d[iF6];
                objArr6[i19 + 1] = x(iF6);
            }
            i18++;
            i13 ^= iLowestOneBit3;
        }
        if (e(c6795pF3)) {
            return this;
        }
        return c6795pF2.e(c6795pF3) ? c6795pF2 : c6795pF3;
    }

    public final C6795pF2 n(int i, Object obj, int i2, DB1 db1) {
        C6795pF2 c6795pF2N;
        int i3 = 1 << AbstractC3944ec3.i(i, i2);
        if (h(i3)) {
            int iF = f(i3);
            return AbstractC2894ag3.b(obj, this.d[iF]) ? p(iF, i3, db1) : this;
        }
        if (!i(i3)) {
            return this;
        }
        int iT = t(i3);
        C6795pF2 c6795pF2S = s(iT);
        if (i2 == 30) {
            XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, c6795pF2S.d.length), 2);
            int i4 = xb0N.O;
            int i5 = xb0N.P;
            int i6 = xb0N.Q;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!AbstractC2894ag3.b(obj, c6795pF2S.d[i4])) {
                        if (i4 == i5) {
                            c6795pF2N = c6795pF2S;
                            break;
                        }
                        i4 += i6;
                    } else {
                        c6795pF2N = c6795pF2S.k(i4, db1);
                        break;
                    }
                }
            } else {
                c6795pF2N = c6795pF2S;
                break;
            }
        } else {
            c6795pF2N = c6795pF2S.n(i, obj, i2 + 5, db1);
        }
        return q(c6795pF2S, c6795pF2N, iT, i3, db1.P);
    }

    public final C6795pF2 o(int i, Object obj, Object obj2, int i2, DB1 db1) {
        C6795pF2 c6795pF2O;
        int i3 = 1 << AbstractC3944ec3.i(i, i2);
        if (h(i3)) {
            int iF = f(i3);
            return (AbstractC2894ag3.b(obj, this.d[iF]) && AbstractC2894ag3.b(obj2, x(iF))) ? p(iF, i3, db1) : this;
        }
        if (!i(i3)) {
            return this;
        }
        int iT = t(i3);
        C6795pF2 c6795pF2S = s(iT);
        if (i2 == 30) {
            XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, c6795pF2S.d.length), 2);
            int i4 = xb0N.O;
            int i5 = xb0N.P;
            int i6 = xb0N.Q;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!AbstractC2894ag3.b(obj, c6795pF2S.d[i4]) || !AbstractC2894ag3.b(obj2, c6795pF2S.x(i4))) {
                        if (i4 == i5) {
                            c6795pF2O = c6795pF2S;
                            break;
                        }
                        i4 += i6;
                    } else {
                        c6795pF2O = c6795pF2S.k(i4, db1);
                        break;
                    }
                }
            } else {
                c6795pF2O = c6795pF2S;
                break;
            }
        } else {
            c6795pF2O = c6795pF2S.o(i, obj, obj2, i2 + 5, db1);
        }
        return q(c6795pF2S, c6795pF2O, iT, i3, db1.P);
    }

    public final C6795pF2 p(int i, int i2, DB1 db1) {
        db1.getClass();
        db1.b(db1.T - 1);
        db1.R = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != db1.P) {
            return new C6795pF2(i2 ^ this.a, this.b, AbstractC3944ec3.d(objArr, i), db1.P);
        }
        this.d = AbstractC3944ec3.d(objArr, i);
        this.a ^= i2;
        return this;
    }

    public final C6795pF2 q(C6795pF2 c6795pF2, C6795pF2 c6795pF3, int i, int i2, UF0 uf0) {
        UF0 uf1 = this.c;
        if (c6795pF3 == null) {
            Object[] objArr = this.d;
            if (objArr.length == 1) {
                return null;
            }
            if (uf1 != uf0) {
                return new C6795pF2(this.a, i2 ^ this.b, AbstractC3944ec3.e(objArr, i), uf0);
            }
            this.d = AbstractC3944ec3.e(objArr, i);
            this.b ^= i2;
        } else if (uf1 == uf0 || c6795pF2 != c6795pF3) {
            return r(i, c6795pF3, uf0);
        }
        return this;
    }

    public final C6795pF2 r(int i, C6795pF2 c6795pF2, UF0 uf0) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && c6795pF2.d.length == 2 && c6795pF2.b == 0) {
            c6795pF2.a = this.b;
            return c6795pF2;
        }
        if (this.c == uf0) {
            objArr[i] = c6795pF2;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = c6795pF2;
        return new C6795pF2(this.a, this.b, objArrCopyOf, uf0);
    }

    public final C6795pF2 s(int i) {
        return (C6795pF2) this.d[i];
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount((i - 1) & this.b);
    }

    public final C5062in u(Object obj, int i, int i2, Object obj2) {
        C5062in c5062inU;
        int i3 = 1;
        int i4 = 1 << AbstractC3944ec3.i(i, i2);
        int i5 = 0;
        if (h(i4)) {
            int iF = f(i4);
            if (!AbstractC2894ag3.b(obj, this.d[iF])) {
                return new C5062in(new C6795pF2(this.a ^ i4, this.b | i4, a(iF, i4, i, obj, obj2, i2, null), null), i3);
            }
            if (x(iF) == obj2) {
                return null;
            }
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new C5062in(new C6795pF2(this.a, this.b, objArrCopyOf, null), i5);
        }
        if (!i(i4)) {
            return new C5062in(new C6795pF2(this.a | i4, this.b, AbstractC3944ec3.b(this.d, f(i4), obj, obj2), null), i3);
        }
        int iT = t(i4);
        C6795pF2 c6795pF2S = s(iT);
        if (i2 == 30) {
            XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, c6795pF2S.d.length), 2);
            int i6 = xb0N.O;
            int i7 = xb0N.P;
            int i8 = xb0N.Q;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (!AbstractC2894ag3.b(obj, c6795pF2S.d[i6])) {
                        if (i6 == i7) {
                            c5062inU = new C5062in(new C6795pF2(0, 0, AbstractC3944ec3.b(c6795pF2S.d, 0, obj, obj2), null), i3);
                            break;
                        }
                        i6 += i8;
                    } else {
                        if (obj2 != c6795pF2S.x(i6)) {
                            Object[] objArr2 = c6795pF2S.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            objArrCopyOf2[i6 + 1] = obj2;
                            c5062inU = new C5062in(new C6795pF2(0, 0, objArrCopyOf2, null), i5);
                            break;
                        }
                        c5062inU = null;
                        break;
                    }
                }
            } else {
                c5062inU = new C5062in(new C6795pF2(0, 0, AbstractC3944ec3.b(c6795pF2S.d, 0, obj, obj2), null), i3);
                break;
            }
            if (c5062inU == null) {
                return null;
            }
        } else {
            c5062inU = c6795pF2S.u(obj, i, i2 + 5, obj2);
            if (c5062inU == null) {
                return null;
            }
        }
        c5062inU.b = w(iT, i4, (C6795pF2) c5062inU.b);
        return c5062inU;
    }

    public final C6795pF2 v(Object obj, int i, int i2) {
        C6795pF2 c6795pF2V;
        int i3 = 1 << AbstractC3944ec3.i(i, i2);
        if (h(i3)) {
            int iF = f(i3);
            if (!AbstractC2894ag3.b(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length == 2) {
                return null;
            }
            return new C6795pF2(this.a ^ i3, this.b, AbstractC3944ec3.d(objArr, iF), null);
        }
        if (!i(i3)) {
            return this;
        }
        int iT = t(i3);
        C6795pF2 c6795pF2S = s(iT);
        if (i2 == 30) {
            XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, c6795pF2S.d.length), 2);
            int i4 = xb0N.O;
            int i5 = xb0N.P;
            int i6 = xb0N.Q;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!AbstractC2894ag3.b(obj, c6795pF2S.d[i4])) {
                        if (i4 == i5) {
                            c6795pF2V = c6795pF2S;
                            break;
                        }
                        i4 += i6;
                    } else {
                        Object[] objArr2 = c6795pF2S.d;
                        if (objArr2.length != 2) {
                            c6795pF2V = new C6795pF2(0, 0, AbstractC3944ec3.d(objArr2, i4), null);
                            break;
                        }
                        c6795pF2V = null;
                        break;
                    }
                }
            } else {
                c6795pF2V = c6795pF2S;
                break;
            }
        } else {
            c6795pF2V = c6795pF2S.v(obj, i, i2 + 5);
        }
        if (c6795pF2V != null) {
            return c6795pF2S != c6795pF2V ? w(iT, i3, c6795pF2V) : this;
        }
        Object[] objArr3 = this.d;
        if (objArr3.length == 1) {
            return null;
        }
        return new C6795pF2(this.a, i3 ^ this.b, AbstractC3944ec3.e(objArr3, iT), null);
    }

    public final C6795pF2 w(int i, int i2, C6795pF2 c6795pF2) {
        Object[] objArr = c6795pF2.d;
        if (objArr.length != 2 || c6795pF2.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = c6795pF2;
            return new C6795pF2(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            c6795pF2.a = this.b;
            return c6795pF2;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        AbstractC0450Ei.n(objArrCopyOf2, objArrCopyOf2, i + 2, i + 1, objArr3.length);
        AbstractC0450Ei.n(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new C6795pF2(this.a ^ i2, i2 ^ this.b, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
