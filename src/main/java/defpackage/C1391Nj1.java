package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Nj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1391Nj1 {
    public int[] a;
    public int b;

    public C1391Nj1(int i) {
        this.a = i == 0 ? AbstractC3300cC0.a : new int[i];
    }

    public final void a(int i) {
        b(this.b + 1);
        int[] iArr = this.a;
        int i2 = this.b;
        iArr[i2] = i;
        this.b = i2 + 1;
    }

    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            this.a = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
        }
    }

    public final int c(int i) {
        if (i >= 0 && i < this.b) {
            return this.a[i];
        }
        StringBuilder sbH = AbstractC6079mb1.h("Index ", i, " must be in 0..");
        sbH.append(this.b - 1);
        throw new IndexOutOfBoundsException(sbH.toString());
    }

    public final int d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            StringBuilder sbH = AbstractC6079mb1.h("Index ", i, " must be in 0..");
            sbH.append(this.b - 1);
            throw new IndexOutOfBoundsException(sbH.toString());
        }
        int[] iArr = this.a;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            AbstractC0450Ei.l(i, i + 1, i2, iArr, iArr);
        }
        this.b--;
        return i3;
    }

    public final void e(int i, int i2) {
        if (i < 0 || i >= this.b) {
            StringBuilder sbH = AbstractC6079mb1.h("set index ", i, " must be between 0 .. ");
            sbH.append(this.b - 1);
            throw new IndexOutOfBoundsException(sbH.toString());
        }
        int[] iArr = this.a;
        int i3 = iArr[i];
        iArr[i] = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1391Nj1) {
            C1391Nj1 c1391Nj1 = (C1391Nj1) obj;
            int i = c1391Nj1.b;
            int i2 = this.b;
            if (i == i2) {
                int[] iArr = this.a;
                int[] iArr2 = c1391Nj1.a;
                ZB0 zb0O = AbstractC9316yf3.o(0, i2);
                int i3 = zb0O.O;
                int i4 = zb0O.P;
                if (i3 > i4) {
                    return true;
                }
                while (iArr[i3] == iArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += Integer.hashCode(iArr[i2]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i3);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ C1391Nj1() {
        this(16);
    }
}
