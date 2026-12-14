package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: uj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8263uj2 implements Cloneable {
    public /* synthetic */ boolean O;
    public /* synthetic */ int[] P;
    public /* synthetic */ Object[] Q;
    public /* synthetic */ int R;

    public C8263uj2() {
        this(0);
    }

    public final void a(int i, Object obj) {
        int i2 = this.R;
        if (i2 != 0 && i <= this.P[i2 - 1]) {
            f(i, obj);
            return;
        }
        if (this.O && i2 >= this.P.length) {
            O63.a(this);
        }
        int i3 = this.R;
        if (i3 >= this.P.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            this.P = Arrays.copyOf(this.P, i7);
            this.Q = Arrays.copyOf(this.Q, i7);
        }
        this.P[i3] = i;
        this.Q[i3] = obj;
        this.R = i3 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C8263uj2 clone() {
        C8263uj2 c8263uj2 = (C8263uj2) super.clone();
        c8263uj2.P = (int[]) this.P.clone();
        c8263uj2.Q = (Object[]) this.Q.clone();
        return c8263uj2;
    }

    public final boolean c(int i) {
        if (this.O) {
            O63.a(this);
        }
        return AbstractC6190n03.o(this.R, i, this.P) >= 0;
    }

    public final Object d(int i) {
        Object obj;
        int iO = AbstractC6190n03.o(this.R, i, this.P);
        if (iO < 0 || (obj = this.Q[iO]) == O63.a) {
            return null;
        }
        return obj;
    }

    public final int e(int i) {
        if (this.O) {
            O63.a(this);
        }
        return this.P[i];
    }

    public final void f(int i, Object obj) {
        int iO = AbstractC6190n03.o(this.R, i, this.P);
        if (iO >= 0) {
            this.Q[iO] = obj;
            return;
        }
        int i2 = ~iO;
        int i3 = this.R;
        if (i2 < i3) {
            Object[] objArr = this.Q;
            if (objArr[i2] == O63.a) {
                this.P[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.O && i3 >= this.P.length) {
            O63.a(this);
            i2 = ~AbstractC6190n03.o(this.R, i, this.P);
        }
        int i4 = this.R;
        if (i4 >= this.P.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.P = Arrays.copyOf(this.P, i8);
            this.Q = Arrays.copyOf(this.Q, i8);
        }
        int i9 = this.R;
        if (i9 - i2 != 0) {
            int[] iArr = this.P;
            int i10 = i2 + 1;
            AbstractC0450Ei.l(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.Q;
            AbstractC0450Ei.n(objArr2, objArr2, i10, i2, this.R);
        }
        this.P[i2] = i;
        this.Q[i2] = obj;
        this.R++;
    }

    public final int g() {
        if (this.O) {
            O63.a(this);
        }
        return this.R;
    }

    public final Object h(int i) {
        if (this.O) {
            O63.a(this);
        }
        return this.Q[i];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.R * 28);
        sb.append('{');
        int i = this.R;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(e(i2));
            sb.append('=');
            Object objH = h(i2);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C8263uj2(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.P = new int[i5];
        this.Q = new Object[i5];
    }
}
