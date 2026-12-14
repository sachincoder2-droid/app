package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class FU0 implements Map, Serializable, XE0 {
    public static final FU0 b0;
    public Object[] O;
    public Object[] P;
    public int[] Q;
    public int[] R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public GU0 X;
    public HU0 Y;
    public GU0 Z;
    public boolean a0;

    static {
        FU0 fu0 = new FU0(0);
        fu0.a0 = true;
        b0 = fu0;
    }

    public FU0() {
        this(8);
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iH = h(obj);
            int i = this.S * 2;
            int length = this.R.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.R;
                int i3 = iArr[iH];
                if (i3 <= 0) {
                    int i4 = this.T;
                    Object[] objArr = this.O;
                    if (i4 >= objArr.length) {
                        e(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.T = i5;
                    objArr[i4] = obj;
                    this.Q[i4] = iH;
                    iArr[iH] = i5;
                    this.W++;
                    this.V++;
                    if (i2 > this.S) {
                        this.S = i2;
                    }
                    return i4;
                }
                if (AbstractC2894ag3.b(this.O[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    i(this.R.length * 2);
                    break;
                }
                iH = iH == 0 ? this.R.length - 1 : iH - 1;
            }
        }
    }

    public final FU0 b() {
        c();
        this.a0 = true;
        return this.W > 0 ? this : b0;
    }

    public final void c() {
        if (this.a0) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        YB0 it = new ZB0(0, this.T - 1, 1).iterator();
        while (it.Q) {
            int iA = it.a();
            int[] iArr = this.Q;
            int i = iArr[iA];
            if (i >= 0) {
                this.R[i] = 0;
                iArr[iA] = -1;
            }
        }
        Gh3.b(this.O, 0, this.T);
        Object[] objArr = this.P;
        if (objArr != null) {
            Gh3.b(objArr, 0, this.T);
        }
        this.W = 0;
        this.T = 0;
        this.V++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        int i;
        int i2 = this.T;
        while (true) {
            i = -1;
            i2--;
            if (i2 >= 0) {
                if (this.Q[i2] >= 0 && AbstractC2894ag3.b(this.P[i2], obj)) {
                    i = i2;
                    break;
                }
            } else {
                break;
            }
        }
        return i >= 0;
    }

    public final boolean d(Collection collection) {
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iF = f(entry.getKey());
                    if (!(iF < 0 ? false : AbstractC2894ag3.b(this.P[iF], entry.getValue()))) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final void e(int i) {
        Object[] objArr = this.O;
        int length = objArr.length;
        int i2 = this.T;
        int i3 = length - i2;
        int i4 = i2 - this.W;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            i(this.R.length);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Reader.READ_DONE : 2147483639;
            }
            this.O = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.P;
            this.P = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.Q = Arrays.copyOf(this.Q, i6);
            if (i6 < 1) {
                i6 = 1;
            }
            int iHighestOneBit = Integer.highestOneBit(i6 * 3);
            if (iHighestOneBit > this.R.length) {
                i(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        GU0 gu0 = this.Z;
        if (gu0 != null) {
            return gu0;
        }
        GU0 gu1 = new GU0(this, 0);
        this.Z = gu1;
        return gu1;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.W != map.size() || !d(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final int f(Object obj) {
        int iH = h(obj);
        int i = this.S;
        while (true) {
            int i2 = this.R[iH];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (AbstractC2894ag3.b(this.O[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iH = iH == 0 ? this.R.length - 1 : iH - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iF = f(obj);
        if (iF < 0) {
            return null;
        }
        return this.P[iF];
    }

    public final int h(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.U;
    }

    @Override // java.util.Map
    public final int hashCode() {
        DU0 du0 = new DU0(this, 0);
        int i = 0;
        while (du0.hasNext()) {
            int i2 = du0.O;
            FU0 fu0 = (FU0) du0.R;
            if (i2 >= fu0.T) {
                throw new NoSuchElementException();
            }
            du0.O = i2 + 1;
            du0.P = i2;
            Object obj = fu0.O[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object obj2 = fu0.P[du0.P];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            du0.e();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final void i(int i) {
        int[] iArr;
        int i2;
        this.V++;
        int i3 = 0;
        if (this.T > this.W) {
            Object[] objArr = this.P;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i2 = this.T;
                if (i4 >= i2) {
                    break;
                }
                if (this.Q[i4] >= 0) {
                    Object[] objArr2 = this.O;
                    objArr2[i5] = objArr2[i4];
                    if (objArr != null) {
                        objArr[i5] = objArr[i4];
                    }
                    i5++;
                }
                i4++;
            }
            Gh3.b(this.O, i5, i2);
            if (objArr != null) {
                Gh3.b(objArr, i5, this.T);
            }
            this.T = i5;
        }
        int[] iArr2 = this.R;
        if (i != iArr2.length) {
            this.R = new int[i];
            this.U = Integer.numberOfLeadingZeros(i) + 1;
        } else {
            Arrays.fill(iArr2, 0, iArr2.length, 0);
        }
        while (i3 < this.T) {
            int i6 = i3 + 1;
            int iH = h(this.O[i3]);
            int i7 = this.S;
            while (true) {
                iArr = this.R;
                if (iArr[iH] == 0) {
                    break;
                }
                i7--;
                if (i7 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iH = iH == 0 ? iArr.length - 1 : iH - 1;
            }
            iArr[iH] = i6;
            this.Q[i3] = iH;
            i3 = i6;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.W == 0;
    }

    public final void j(int i) {
        this.O[i] = null;
        int length = this.Q[i];
        int i2 = this.S * 2;
        int length2 = this.R.length / 2;
        if (i2 > length2) {
            i2 = length2;
        }
        int i3 = i2;
        int i4 = 0;
        int i5 = length;
        do {
            length = length == 0 ? this.R.length - 1 : length - 1;
            i4++;
            if (i4 > this.S) {
                this.R[i5] = 0;
            } else {
                int[] iArr = this.R;
                int i6 = iArr[length];
                if (i6 == 0) {
                    iArr[i5] = 0;
                } else {
                    if (i6 < 0) {
                        iArr[i5] = -1;
                    } else {
                        int i7 = i6 - 1;
                        int iH = h(this.O[i7]) - length;
                        int[] iArr2 = this.R;
                        if ((iH & (iArr2.length - 1)) >= i4) {
                            iArr2[i5] = i6;
                            this.Q[i7] = i5;
                        }
                        i3--;
                    }
                    i5 = length;
                    i4 = 0;
                    i3--;
                }
            }
            this.Q[i] = -1;
            this.W--;
            this.V++;
        } while (i3 >= 0);
        this.R[i5] = -1;
        this.Q[i] = -1;
        this.W--;
        this.V++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        GU0 gu0 = this.X;
        if (gu0 != null) {
            return gu0;
        }
        GU0 gu1 = new GU0(this, 1);
        this.X = gu1;
        return gu1;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.P;
        if (objArr == null) {
            int length = this.O.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            this.P = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        e(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.P;
            if (objArr == null) {
                int length = this.O.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.".toString());
                }
                objArr = new Object[length];
                this.P = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!AbstractC2894ag3.b(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iF = f(obj);
        if (iF < 0) {
            iF = -1;
        } else {
            j(iF);
        }
        if (iF < 0) {
            return null;
        }
        Object[] objArr = this.P;
        Object obj2 = objArr[iF];
        objArr[iF] = null;
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.W;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.W * 3) + 2);
        sb.append("{");
        DU0 du0 = new DU0(this, 0);
        int i = 0;
        while (du0.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = du0.O;
            FU0 fu0 = (FU0) du0.R;
            if (i2 >= fu0.T) {
                throw new NoSuchElementException();
            }
            du0.O = i2 + 1;
            du0.P = i2;
            Object obj = fu0.O[i2];
            if (obj == fu0) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object obj2 = fu0.P[du0.P];
            if (obj2 == fu0) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            du0.e();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        HU0 hu0 = this.Y;
        if (hu0 != null) {
            return hu0;
        }
        HU0 hu1 = new HU0(this, 0);
        this.Y = hu1;
        return hu1;
    }

    public FU0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.".toString());
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.O = objArr;
        this.P = null;
        this.Q = iArr;
        this.R = new int[iHighestOneBit];
        this.S = 2;
        this.T = 0;
        this.U = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
