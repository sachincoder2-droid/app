package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: y32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9151y32 implements InterfaceC8883x32 {
    public static final YJ1 l;
    public boolean a;
    public final ArrayList b = new ArrayList();
    public final C2015Tj1 c;
    public final AtomicLong d;
    public InterfaceC0139Bi0 e;
    public InterfaceC0763Hi0 f;
    public InterfaceC0867Ii0 g;
    public InterfaceC0035Ai0 h;
    public InterfaceC0139Bi0 i;
    public InterfaceC0139Bi0 j;
    public final C9126xy1 k;

    static {
        C3924eY1 c3924eY1 = C3924eY1.c0;
        C5395k22 c5395k22 = C5395k22.U;
        YJ1 yj1 = AbstractC3389cY1.a;
        l = new YJ1(16, c3924eY1, c5395k22);
    }

    public C9151y32(long j) {
        C2015Tj1 c2015Tj1 = AbstractC6305nR0.a;
        this.c = new C2015Tj1();
        this.d = new AtomicLong(j);
        this.k = T03.h(AbstractC6305nR0.a, H53.Y);
    }

    public final C2015Tj1 a() {
        return (C2015Tj1) this.k.getValue();
    }

    public final boolean b(InterfaceC7876tI0 interfaceC7876tI0, long j, long j2, S22 s22, boolean z) {
        InterfaceC0867Ii0 interfaceC0867Ii0 = this.g;
        if (interfaceC0867Ii0 != null) {
            return ((Boolean) interfaceC0867Ii0.g(Boolean.valueOf(z), interfaceC7876tI0, new C1935Sp1(j), new C1935Sp1(j2), Boolean.FALSE, s22)).booleanValue();
        }
        return true;
    }

    public final ArrayList c(InterfaceC7876tI0 interfaceC7876tI0) {
        boolean z = this.a;
        ArrayList arrayList = this.b;
        if (!z) {
            AbstractC7891tM.t(arrayList, new C3878eN(new C9009xX1(interfaceC7876tI0, 2), 1));
            this.a = true;
        }
        return arrayList;
    }

    public final void d(C9066xj1 c9066xj1) {
        int iNumberOfTrailingZeros;
        long j = c9066xj1.a;
        C2015Tj1 c2015Tj1 = this.c;
        if (c2015Tj1.b(j)) {
            this.b.remove(c9066xj1);
            long j2 = c9066xj1.a;
            int iHashCode = Long.hashCode(j2) * (-862048943);
            int i = iHashCode ^ (iHashCode << 16);
            int i2 = i & 127;
            int i3 = c2015Tj1.d;
            int i4 = (i >>> 7) & i3;
            int i5 = 0;
            loop0: while (true) {
                long[] jArr = c2015Tj1.a;
                int i6 = i4 >> 3;
                int i7 = (i4 & 7) << 3;
                long j3 = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
                long j4 = (((long) i2) * 72340172838076673L) ^ j3;
                for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i4) & i3;
                    if (c2015Tj1.b[iNumberOfTrailingZeros] == j2) {
                        break loop0;
                    }
                }
                if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                } else {
                    i5 += 8;
                    i4 = (i4 + i5) & i3;
                }
            }
            if (iNumberOfTrailingZeros >= 0) {
                c2015Tj1.e--;
                long[] jArr2 = c2015Tj1.a;
                int i8 = c2015Tj1.d;
                int i9 = iNumberOfTrailingZeros >> 3;
                int i10 = (iNumberOfTrailingZeros & 7) << 3;
                long j6 = (jArr2[i9] & (~(255 << i10))) | (254 << i10);
                jArr2[i9] = j6;
                jArr2[(((iNumberOfTrailingZeros - 7) & i8) + (i8 & 7)) >> 3] = j6;
                Object[] objArr = c2015Tj1.c;
                Object obj = objArr[iNumberOfTrailingZeros];
                objArr[iNumberOfTrailingZeros] = null;
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.j;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(Long.valueOf(j2));
            }
        }
    }
}
