package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: yR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9252yR0 implements Cloneable {
    public /* synthetic */ boolean O;
    public /* synthetic */ long[] P;
    public /* synthetic */ Object[] Q;
    public /* synthetic */ int R;

    public C9252yR0(int i) {
        if (i == 0) {
            this.P = AbstractC6190n03.b;
            this.Q = AbstractC6190n03.c;
            return;
        }
        int i2 = i * 8;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.P = new long[i5];
        this.Q = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C9252yR0 clone() {
        C9252yR0 c9252yR0 = (C9252yR0) super.clone();
        c9252yR0.P = (long[]) this.P.clone();
        c9252yR0.Q = (Object[]) this.Q.clone();
        return c9252yR0;
    }

    public final long b(int i) {
        if (!(i >= 0 && i < this.R)) {
            Zg3.d("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.O) {
            int i2 = this.R;
            long[] jArr = this.P;
            Object[] objArr = this.Q;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != Y43.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.O = false;
            this.R = i3;
        }
        return this.P[i];
    }

    public final void c(long j, Object obj) {
        int iP = AbstractC6190n03.p(this.P, this.R, j);
        if (iP >= 0) {
            this.Q[iP] = obj;
            return;
        }
        int i = ~iP;
        int i2 = this.R;
        Object obj2 = Y43.a;
        if (i < i2) {
            Object[] objArr = this.Q;
            if (objArr[i] == obj2) {
                this.P[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.O) {
            long[] jArr = this.P;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.Q;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.O = false;
                this.R = i3;
                i = ~AbstractC6190n03.p(this.P, i3, j);
            }
        }
        int i5 = this.R;
        if (i5 >= this.P.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.P = Arrays.copyOf(this.P, i9);
            this.Q = Arrays.copyOf(this.Q, i9);
        }
        int i10 = this.R - i;
        if (i10 != 0) {
            long[] jArr2 = this.P;
            int i11 = i + 1;
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.Q;
            AbstractC0450Ei.n(objArr3, objArr3, i11, i, this.R);
        }
        this.P[i] = j;
        this.Q[i] = obj;
        this.R++;
    }

    public final void d(long j) {
        int iP = AbstractC6190n03.p(this.P, this.R, j);
        if (iP >= 0) {
            Object[] objArr = this.Q;
            Object obj = objArr[iP];
            Object obj2 = Y43.a;
            if (obj != obj2) {
                objArr[iP] = obj2;
                this.O = true;
            }
        }
    }

    public final int e() {
        if (this.O) {
            int i = this.R;
            long[] jArr = this.P;
            Object[] objArr = this.Q;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != Y43.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.O = false;
            this.R = i2;
        }
        return this.R;
    }

    public final Object f(int i) {
        if (!(i >= 0 && i < this.R)) {
            Zg3.d("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.O) {
            int i2 = this.R;
            long[] jArr = this.P;
            Object[] objArr = this.Q;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != Y43.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.O = false;
            this.R = i3;
        }
        return this.Q[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.R * 28);
        sb.append('{');
        int i = this.R;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(b(i2));
            sb.append('=');
            Object objF = f(i2);
            if (objF != sb) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ C9252yR0(Object obj) {
        this(10);
    }
}
