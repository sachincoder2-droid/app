package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Xu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2475Xu1 extends L83 {
    public int b;
    public int d;
    public int f;
    public int g;
    public int h;
    public AbstractC2371Wu1[] a = new AbstractC2371Wu1[16];
    public int[] c = new int[16];
    public Object[] e = new Object[16];

    public static final int x(C2475Xu1 c2475Xu1, int i) {
        c2475Xu1.getClass();
        if (i == 0) {
            return 0;
        }
        return (-1) >>> (32 - i);
    }

    public final boolean A() {
        return this.b == 0;
    }

    public final boolean B() {
        return this.b != 0;
    }

    public final void C(AbstractC2371Wu1 abstractC2371Wu1) {
        int i = abstractC2371Wu1.a;
        int i2 = abstractC2371Wu1.b;
        if (i == 0 && i2 == 0) {
            D(abstractC2371Wu1);
            return;
        }
        Se3.d("Cannot push " + abstractC2371Wu1 + " without arguments because it expects " + i + " ints and " + i2 + " objects.");
        throw null;
    }

    public final void D(AbstractC2371Wu1 abstractC2371Wu1) {
        this.g = 0;
        this.h = 0;
        int i = this.b;
        AbstractC2371Wu1[] abstractC2371Wu1Arr = this.a;
        if (i == abstractC2371Wu1Arr.length) {
            this.a = (AbstractC2371Wu1[]) Arrays.copyOf(abstractC2371Wu1Arr, i + (i > 1024 ? 1024 : i));
        }
        int i2 = this.d + abstractC2371Wu1.a;
        int[] iArr = this.c;
        int length = iArr.length;
        if (i2 > length) {
            int i3 = length + (length > 1024 ? 1024 : length);
            if (i3 >= i2) {
                i2 = i3;
            }
            this.c = Arrays.copyOf(iArr, i2);
        }
        int i4 = this.f;
        int i5 = abstractC2371Wu1.b;
        int i6 = i4 + i5;
        Object[] objArr = this.e;
        int length2 = objArr.length;
        if (i6 > length2) {
            int i7 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i7 >= i6) {
                i6 = i7;
            }
            this.e = Arrays.copyOf(objArr, i6);
        }
        AbstractC2371Wu1[] abstractC2371Wu1Arr2 = this.a;
        int i8 = this.b;
        this.b = i8 + 1;
        abstractC2371Wu1Arr2[i8] = abstractC2371Wu1;
        this.d += abstractC2371Wu1.a;
        this.f += i5;
    }

    public final void y() {
        this.b = 0;
        this.d = 0;
        Arrays.fill(this.e, 0, this.f, (Object) null);
        this.f = 0;
    }

    public final void z(InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        int i;
        int i2;
        if (B()) {
            C1961Sw c1961Sw = new C1961Sw(this);
            do {
                C2475Xu1 c2475Xu1 = (C2475Xu1) c1961Sw.e;
                c2475Xu1.a[c1961Sw.b].a(c1961Sw, interfaceC5041ii, c2878ad2, c8711wQ);
                int i3 = c1961Sw.b;
                i = c2475Xu1.b;
                if (i3 >= i) {
                    break;
                }
                AbstractC2371Wu1 abstractC2371Wu1 = c2475Xu1.a[i3];
                c1961Sw.c += abstractC2371Wu1.a;
                c1961Sw.d += abstractC2371Wu1.b;
                i2 = i3 + 1;
                c1961Sw.b = i2;
            } while (i2 < i);
        }
        y();
    }
}
