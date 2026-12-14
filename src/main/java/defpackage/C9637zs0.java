package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: zs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9637zs0 {
    public final C0702Gt b;
    public boolean d;
    public int h;
    public int i;
    public final boolean a = true;
    public int c = Reader.READ_DONE;
    public int e = 4096;
    public C2454Xp0[] f = new C2454Xp0[8];
    public int g = 7;

    public C9637zs0(C0702Gt c0702Gt) {
        this.b = c0702Gt;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.f.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.g;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.f[length].c;
                i -= i4;
                this.i -= i4;
                this.h--;
                i3++;
                length--;
            }
            C2454Xp0[] c2454Xp0Arr = this.f;
            int i5 = i2 + 1;
            System.arraycopy(c2454Xp0Arr, i5, c2454Xp0Arr, i5 + i3, this.h);
            C2454Xp0[] c2454Xp0Arr2 = this.f;
            int i6 = this.g + 1;
            Arrays.fill(c2454Xp0Arr2, i6, i6 + i3, (Object) null);
            this.g += i3;
        }
    }

    public final void b(C2454Xp0 c2454Xp0) {
        int i = this.e;
        int i2 = c2454Xp0.c;
        if (i2 > i) {
            AbstractC0450Ei.y(this.f, null);
            this.g = this.f.length - 1;
            this.h = 0;
            this.i = 0;
            return;
        }
        a((this.i + i2) - i);
        int i3 = this.h + 1;
        C2454Xp0[] c2454Xp0Arr = this.f;
        if (i3 > c2454Xp0Arr.length) {
            C2454Xp0[] c2454Xp0Arr2 = new C2454Xp0[c2454Xp0Arr.length * 2];
            System.arraycopy(c2454Xp0Arr, 0, c2454Xp0Arr2, c2454Xp0Arr.length, c2454Xp0Arr.length);
            this.g = this.f.length - 1;
            this.f = c2454Xp0Arr2;
        }
        int i4 = this.g;
        this.g = i4 - 1;
        this.f[i4] = c2454Xp0;
        this.h++;
        this.i += i2;
    }

    public final void c(C1849Ru c1849Ru) throws EOFException {
        boolean z = this.a;
        C0702Gt c0702Gt = this.b;
        if (z) {
            int[] iArr = AbstractC4556gu0.a;
            int iD = c1849Ru.d();
            long j = 0;
            for (int i = 0; i < iD; i++) {
                byte bI = c1849Ru.i(i);
                byte[] bArr = AbstractC5471kJ2.a;
                j += (long) AbstractC4556gu0.b[bI & 255];
            }
            if (((int) ((j + ((long) 7)) >> 3)) < c1849Ru.d()) {
                C0702Gt c0702Gt2 = new C0702Gt();
                int[] iArr2 = AbstractC4556gu0.a;
                int iD2 = c1849Ru.d();
                long j2 = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < iD2; i3++) {
                    byte bI2 = c1849Ru.i(i3);
                    byte[] bArr2 = AbstractC5471kJ2.a;
                    int i4 = bI2 & 255;
                    int i5 = AbstractC4556gu0.a[i4];
                    byte b = AbstractC4556gu0.b[i4];
                    j2 = (j2 << b) | ((long) i5);
                    i2 += b;
                    while (i2 >= 8) {
                        i2 -= 8;
                        c0702Gt2.f0((int) (j2 >> i2));
                    }
                }
                if (i2 > 0) {
                    c0702Gt2.f0((int) ((255 >>> i2) | (j2 << (8 - i2))));
                }
                C1849Ru c1849RuO = c0702Gt2.o(c0702Gt2.P);
                e(c1849RuO.d(), 127, 128);
                c0702Gt.getClass();
                c1849RuO.q(c0702Gt, c1849RuO.d());
                return;
            }
        }
        e(c1849Ru.d(), 127, 0);
        c0702Gt.getClass();
        c1849Ru.q(c0702Gt, c1849Ru.d());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.d) {
            int i = this.c;
            if (i < this.e) {
                e(i, 31, 32);
            }
            this.d = false;
            this.c = Reader.READ_DONE;
            e(this.e, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C2454Xp0 c2454Xp0 = (C2454Xp0) arrayList.get(i2);
            C1849Ru c1849RuO = c2454Xp0.a.o();
            Integer num = (Integer) AbstractC0075As0.b.get(c1849RuO);
            C1849Ru c1849Ru = c2454Xp0.b;
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    C2454Xp0[] c2454Xp0Arr = AbstractC0075As0.a;
                    if (AbstractC2894ag3.b(c2454Xp0Arr[iIntValue].b, c1849Ru)) {
                        length = length2;
                    } else if (AbstractC2894ag3.b(c2454Xp0Arr[length2].b, c1849Ru)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.f.length;
                for (int i3 = this.g + 1; i3 < length3; i3++) {
                    if (AbstractC2894ag3.b(this.f[i3].a, c1849RuO)) {
                        if (AbstractC2894ag3.b(this.f[i3].b, c1849Ru)) {
                            length2 = AbstractC0075As0.a.length + (i3 - this.g);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.g) + AbstractC0075As0.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.b.f0(64);
                c(c1849RuO);
                c(c1849Ru);
                b(c2454Xp0);
            } else {
                C1849Ru c1849Ru2 = C2454Xp0.d;
                c1849RuO.getClass();
                if (!c1849RuO.k(0, c1849Ru2, c1849Ru2.d()) || AbstractC2894ag3.b(C2454Xp0.i, c1849RuO)) {
                    e(length, 63, 64);
                    c(c1849Ru);
                    b(c2454Xp0);
                } else {
                    e(length, 15, 0);
                    c(c1849Ru);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        C0702Gt c0702Gt = this.b;
        if (i < i2) {
            c0702Gt.f0(i | i3);
            return;
        }
        c0702Gt.f0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            c0702Gt.f0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        c0702Gt.f0(i4);
    }
}
