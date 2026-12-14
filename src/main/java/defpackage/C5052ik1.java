package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: ik1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5052ik1 extends CY1 implements YE0 {
    public final /* synthetic */ C5319jk1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5052ik1(C5319jk1 c5319jk1) {
        super(c5319jk1);
        this.P = c5319jk1;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.P.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        C5319jk1 c5319jk1 = this.P;
        int i = c5319jk1.d;
        for (Object obj : collection) {
            c5319jk1.b[c5319jk1.d(obj)] = obj;
        }
        return i != c5319jk1.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.P.b();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1083Kk0(this.P);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.P.j(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iHashCode;
        int iNumberOfTrailingZeros;
        C5319jk1 c5319jk1 = this.P;
        int i = c5319jk1.d;
        Iterator it = collection.iterator();
        while (true) {
            int i2 = 1;
            int i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                c5319jk1.getClass();
                iHashCode = next.hashCode();
            } else {
                iHashCode = 0;
            }
            int i4 = iHashCode * (-862048943);
            int i5 = i4 ^ (i4 << 16);
            int i6 = i5 & 127;
            int i7 = c5319jk1.c;
            int i8 = (i5 >>> 7) & i7;
            while (true) {
                long[] jArr = c5319jk1.a;
                int i9 = i8 >> 3;
                int i10 = (i8 & 7) << 3;
                int i11 = i3;
                long j = (((-i10) >> 63) & (jArr[i9 + i2] << (64 - i10))) | (jArr[i9] >>> i10);
                long j2 = (((long) i6) * 72340172838076673L) ^ j;
                for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i8) & i7;
                    if (AbstractC2894ag3.b(c5319jk1.b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                }
                if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i3 = i11 + 8;
                i8 = (i8 + i3) & i7;
                i2 = 1;
            }
            if (iNumberOfTrailingZeros >= 0) {
                c5319jk1.k(iNumberOfTrailingZeros);
            }
        }
        return i != c5319jk1.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C5319jk1 c5319jk1 = this.P;
        long[] jArr = c5319jk1.a;
        int length = jArr.length - 2;
        boolean z = false;
        if (length >= 0) {
            int i = 0;
            boolean z2 = false;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (!collection.contains(c5319jk1.b[i4])) {
                                c5319jk1.k(i4);
                                z2 = true;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return z2;
                    }
                }
                if (i != length) {
                    i++;
                } else {
                    z = z2;
                }
            }
        }
        return z;
    }
}
