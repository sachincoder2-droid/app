package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class BM1 extends AbstractC6186n0 implements RandomAccess {
    public static final BM1 R;
    public Object[] P;
    public int Q;

    static {
        BM1 bm1 = new BM1(new Object[0], 0);
        R = bm1;
        bm1.O = false;
    }

    public BM1(Object[] objArr, int i) {
        this.P = objArr;
        this.Q = i;
    }

    @Override // defpackage.AbstractC6186n0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i = this.Q;
        Object[] objArr = this.P;
        if (i == objArr.length) {
            this.P = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.P;
        int i2 = this.Q;
        this.Q = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.Q) {
            StringBuilder sbH = AbstractC6079mb1.h("Index:", i, ", Size:");
            sbH.append(this.Q);
            throw new IndexOutOfBoundsException(sbH.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        e(i);
        return this.P[i];
    }

    @Override // defpackage.InterfaceC6781pC0
    public final InterfaceC6781pC0 mutableCopyWithCapacity(int i) {
        if (i >= this.Q) {
            return new BM1(Arrays.copyOf(this.P, i), this.Q);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.AbstractC6186n0, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        e(i);
        Object[] objArr = this.P;
        Object obj = objArr[i];
        int i2 = this.Q;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.Q--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        e(i);
        Object[] objArr = this.P;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        d();
        if (i >= 0 && i <= (i2 = this.Q)) {
            Object[] objArr = this.P;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.P, i, objArr2, i + 1, this.Q - i);
                this.P = objArr2;
            }
            this.P[i] = obj;
            this.Q++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbH = AbstractC6079mb1.h("Index:", i, ", Size:");
        sbH.append(this.Q);
        throw new IndexOutOfBoundsException(sbH.toString());
    }
}
