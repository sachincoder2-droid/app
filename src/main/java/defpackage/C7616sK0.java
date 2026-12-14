package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.List;

/* JADX INFO: renamed from: sK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7616sK0 implements VJ0 {
    public final int a;
    public final List b;
    public final boolean c;
    public final W8 d;
    public final C1309Mp e;
    public final EnumC8144uI0 f;
    public final boolean g;
    public final int h;
    public final long i;
    public final Object j;
    public final Object k;
    public final a l;
    public int m;
    public final int n;
    public final int o;
    public final int p;
    public int q = Integer.MIN_VALUE;
    public final int[] r;

    public C7616sK0(int i, List list, boolean z, W8 w8, C1309Mp c1309Mp, EnumC8144uI0 enumC8144uI0, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, a aVar, long j2) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = w8;
        this.e = c1309Mp;
        this.f = enumC8144uI0;
        this.g = z2;
        this.h = i4;
        this.i = j;
        this.j = obj;
        this.k = obj2;
        this.l = aVar;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) list.get(i6);
            boolean z3 = this.c;
            i5 += z3 ? abstractC4380gE1.P : abstractC4380gE1.O;
            iMax = Math.max(iMax, !z3 ? abstractC4380gE1.P : abstractC4380gE1.O);
        }
        this.n = i5;
        int i7 = i5 + this.h;
        this.o = i7 >= 0 ? i7 : 0;
        this.p = iMax;
        this.r = new int[this.b.size() * 2];
    }

    public final void a(AbstractC4112fE1 abstractC4112fE1) {
        if (this.q == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first".toString());
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) list.get(i);
            boolean z = this.c;
            if (z) {
                int i2 = abstractC4380gE1.P;
            } else {
                int i3 = abstractC4380gE1.O;
            }
            long jD = d(i);
            this.l.a(i, this.j);
            if (this.g) {
                jD = Kf3.a(z ? (int) (jD >> 32) : (this.q - ((int) (jD >> 32))) - (z ? abstractC4380gE1.P : abstractC4380gE1.O), z ? (this.q - ((int) (jD & 4294967295L))) - (z ? abstractC4380gE1.P : abstractC4380gE1.O) : (int) (jD & 4294967295L));
            }
            long jC = WB0.c(jD, this.i);
            if (z) {
                AbstractC4112fE1.j(abstractC4112fE1, abstractC4380gE1, jC);
            } else {
                AbstractC4112fE1.h(abstractC4112fE1, abstractC4380gE1, jC);
            }
        }
    }

    @Override // defpackage.VJ0
    public final int b() {
        return this.b.size();
    }

    @Override // defpackage.VJ0
    public final int c() {
        return this.o;
    }

    @Override // defpackage.VJ0
    public final long d(int i) {
        int i2 = i * 2;
        int[] iArr = this.r;
        return Kf3.a(iArr[i2], iArr[i2 + 1]);
    }

    @Override // defpackage.VJ0
    public final int e() {
        return 1;
    }

    @Override // defpackage.VJ0
    public final Object f(int i) {
        return ((AbstractC4380gE1) this.b.get(i)).i();
    }

    @Override // defpackage.VJ0
    public final int g() {
        return 0;
    }

    @Override // defpackage.VJ0
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.VJ0
    public final Object getKey() {
        return this.j;
    }

    public final void h(int i, int i2, int i3) {
        int i4;
        this.m = i;
        boolean z = this.c;
        this.q = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.r;
            if (z) {
                W8 w8 = this.d;
                if (w8 == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true".toString());
                }
                iArr[i6] = w8.a(abstractC4380gE1.O, i2, this.f);
                iArr[i6 + 1] = i;
                i4 = abstractC4380gE1.P;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                C1309Mp c1309Mp = this.e;
                if (c1309Mp == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false".toString());
                }
                iArr[i7] = c1309Mp.a(abstractC4380gE1.P, i3);
                i4 = abstractC4380gE1.O;
            }
            i += i4;
        }
    }
}
