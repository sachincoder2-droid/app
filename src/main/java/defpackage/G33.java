package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class G33 extends AbstractC8879x23 implements RandomAccess, InterfaceC4068f43 {
    public static final G33 R = new G33(new float[0], 0, false);
    public float[] P;
    public int Q;

    public G33(float[] fArr, int i, boolean z) {
        super(z);
        this.P = fArr;
        this.Q = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i < 0 || i > (i2 = this.Q)) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, this.Q, "Index:", ", Size:"));
        }
        int i3 = i + 1;
        float[] fArr = this.P;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.P, i, fArr2, i3, this.Q - i);
            this.P = fArr2;
        }
        this.P[i] = fFloatValue;
        this.Q++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.AbstractC8879x23, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = AbstractC5674l43.a;
        collection.getClass();
        if (!(collection instanceof G33)) {
            return super.addAll(collection);
        }
        G33 g33 = (G33) collection;
        int i = g33.Q;
        if (i == 0) {
            return false;
        }
        int i2 = this.Q;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.P;
        if (i3 > fArr.length) {
            this.P = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(g33.P, 0, this.P, this.Q, g33.Q);
        this.Q = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // defpackage.InterfaceC5138j43
    public final InterfaceC5138j43 b(int i) {
        if (i >= this.Q) {
            return new G33(Arrays.copyOf(this.P, i), this.Q, true);
        }
        throw new IllegalArgumentException();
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
        if (!(obj instanceof G33)) {
            return super.equals(obj);
        }
        G33 g33 = (G33) obj;
        if (this.Q != g33.Q) {
            return false;
        }
        float[] fArr = g33.P;
        for (int i = 0; i < this.Q; i++) {
            if (Float.floatToIntBits(this.P[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void g(float f) {
        d();
        int i = this.Q;
        float[] fArr = this.P;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.P = fArr2;
        }
        float[] fArr3 = this.P;
        int i2 = this.Q;
        this.Q = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Float.valueOf(this.P[i]);
    }

    public final void h(int i) {
        if (i < 0 || i >= this.Q) {
            throw new IndexOutOfBoundsException(AbstractC1258Mc0.h(i, this.Q, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.AbstractC8879x23, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.Q; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.P[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.Q;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.P[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.AbstractC8879x23, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        h(i);
        float[] fArr = this.P;
        float f = fArr[i];
        int i2 = this.Q;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.Q--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.P;
        System.arraycopy(fArr, i2, fArr, i, this.Q - i2);
        this.Q -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        h(i);
        float[] fArr = this.P;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Float) obj).floatValue());
        return true;
    }
}
