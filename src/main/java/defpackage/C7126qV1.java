package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: qV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7126qV1 extends AbstractC3776e0 implements RandomAccess {
    public final Object[] O;
    public final int P;
    public int Q;
    public int R;

    public C7126qV1(Object[] objArr, int i) {
        this.O = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("ring buffer filled size should not be negative but it is ", i).toString());
        }
        if (i <= objArr.length) {
            this.P = objArr.length;
            this.R = i;
        } else {
            StringBuilder sbH = AbstractC6079mb1.h("ring buffer filled size: ", i, " cannot be larger than the buffer size: ");
            sbH.append(objArr.length);
            throw new IllegalArgumentException(sbH.toString().toString());
        }
    }

    @Override // defpackage.J
    public final int d() {
        return this.R;
    }

    public final void e(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("n shouldn't be negative but it is ", i).toString());
        }
        if (i > this.R) {
            StringBuilder sbH = AbstractC6079mb1.h("n shouldn't be greater than the buffer size: n = ", i, ", size = ");
            sbH.append(this.R);
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        if (i > 0) {
            int i2 = this.Q;
            int i3 = this.P;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.O;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.Q = i4;
            this.R -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int iD = d();
        if (i < 0 || i >= iD) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, iD, "index: ", ", size: "));
        }
        return this.O[(this.Q + i) % this.P];
    }

    @Override // defpackage.AbstractC3776e0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C6858pV1(this);
    }

    @Override // defpackage.J, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // defpackage.J, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        int length = objArr.length;
        int i = this.R;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.R;
        int i3 = this.Q;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.O;
            if (i5 >= i2 || i3 >= this.P) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
