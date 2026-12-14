package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: t53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7822t53 extends AbstractC8879x23 implements RandomAccess {
    public static final C7822t53 R = new C7822t53(new Object[0], 0, false);
    public Object[] P;
    public int Q;

    public C7822t53(Object[] objArr, int i, boolean z) {
        super(z);
        this.P = objArr;
        this.Q = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        d();
        if (i < 0 || i > (i2 = this.Q)) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, this.Q, "Index:", ", Size:"));
        }
        int i3 = i + 1;
        Object[] objArr = this.P;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.P, i, objArr2, i3, this.Q - i);
            this.P = objArr2;
        }
        this.P[i] = obj;
        this.Q++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.InterfaceC5138j43
    public final /* bridge */ /* synthetic */ InterfaceC5138j43 b(int i) {
        if (i >= this.Q) {
            return new C7822t53(Arrays.copyOf(this.P, i), this.Q, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(int i) {
        if (i < 0 || i >= this.Q) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, this.Q, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        g(i);
        return this.P[i];
    }

    @Override // defpackage.AbstractC8879x23, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        g(i);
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
        g(i);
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

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
}
