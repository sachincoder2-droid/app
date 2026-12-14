package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Yj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2535Yj1 {
    public Object[] a = new Object[16];
    public int b;

    public final void a(Object obj) {
        int i = this.b + 1;
        Object[] objArr = this.a;
        if (objArr.length < i) {
            this.a = Arrays.copyOf(objArr, Math.max(i, (objArr.length * 3) / 2));
        }
        Object[] objArr2 = this.a;
        int i2 = this.b;
        objArr2[i2] = obj;
        this.b = i2 + 1;
    }

    public final int b(Object obj) {
        int i = 0;
        if (obj == null) {
            Object[] objArr = this.a;
            int i2 = this.b;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        Object[] objArr2 = this.a;
        int i3 = this.b;
        while (i < i3) {
            if (obj.equals(objArr2[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void c(Object obj) {
        int i;
        int iB = b(obj);
        if (iB >= 0) {
            if (iB < 0 || iB >= (i = this.b)) {
                StringBuilder sbH = AbstractC6079mb1.h("Index ", iB, " must be in 0..");
                sbH.append(this.b - 1);
                throw new IndexOutOfBoundsException(sbH.toString());
            }
            Object[] objArr = this.a;
            Object obj2 = objArr[iB];
            if (iB != i - 1) {
                AbstractC0450Ei.n(objArr, objArr, iB, iB + 1, i);
            }
            int i2 = this.b - 1;
            this.b = i2;
            objArr[i2] = null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2535Yj1) {
            C2535Yj1 c2535Yj1 = (C2535Yj1) obj;
            int i = c2535Yj1.b;
            int i2 = this.b;
            if (i == i2) {
                Object[] objArr = this.a;
                Object[] objArr2 = c2535Yj1.a;
                ZB0 zb0O = AbstractC9316yf3.o(0, i2);
                int i3 = zb0O.O;
                int i4 = zb0O.P;
                if (i3 > i4) {
                    return true;
                }
                while (AbstractC2894ag3.b(objArr[i3], objArr2[i3])) {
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
        Object[] objArr = this.a;
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }
}
