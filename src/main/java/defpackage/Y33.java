package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class Y33 extends AbstractC8879x23 implements RandomAccess, InterfaceC4604h43 {
    public static final Y33 R = new Y33(0, new int[0], false);
    public int[] P;
    public int Q;

    public Y33(int i, int[] iArr, boolean z) {
        super(z);
        this.P = iArr;
        this.Q = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i < 0 || i > (i2 = this.Q)) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, this.Q, "Index:", ", Size:"));
        }
        int i3 = i + 1;
        int[] iArr = this.P;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.P, i, iArr2, i3, this.Q - i);
            this.P = iArr2;
        }
        this.P[i] = iIntValue;
        this.Q++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.AbstractC8879x23, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = AbstractC5674l43.a;
        collection.getClass();
        if (!(collection instanceof Y33)) {
            return super.addAll(collection);
        }
        Y33 y33 = (Y33) collection;
        int i = y33.Q;
        if (i == 0) {
            return false;
        }
        int i2 = this.Q;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.P;
        if (i3 > iArr.length) {
            this.P = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(y33.P, 0, this.P, this.Q, y33.Q);
        this.Q = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // defpackage.InterfaceC5138j43
    public final /* bridge */ /* synthetic */ InterfaceC5138j43 b(int i) {
        if (i < this.Q) {
            throw new IllegalArgumentException();
        }
        return new Y33(this.Q, Arrays.copyOf(this.P, i), true);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.AbstractC8879x23, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y33)) {
            return super.equals(obj);
        }
        Y33 y33 = (Y33) obj;
        if (this.Q != y33.Q) {
            return false;
        }
        int[] iArr = y33.P;
        for (int i = 0; i < this.Q; i++) {
            if (this.P[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int g(int i) {
        i(i);
        return this.P[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Integer.valueOf(this.P[i]);
    }

    public final void h(int i) {
        d();
        int i2 = this.Q;
        int[] iArr = this.P;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.P = iArr2;
        }
        int[] iArr3 = this.P;
        int i3 = this.Q;
        this.Q = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // defpackage.AbstractC8879x23, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.Q; i2++) {
            i = (i * 31) + this.P[i2];
        }
        return i;
    }

    public final void i(int i) {
        if (i < 0 || i >= this.Q) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, this.Q, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.Q;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.P[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.AbstractC8879x23, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        i(i);
        int[] iArr = this.P;
        int i2 = iArr[i];
        int i3 = this.Q;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.Q--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.P;
        System.arraycopy(iArr, i2, iArr, i, this.Q - i2);
        this.Q -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        i(i);
        int[] iArr = this.P;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
