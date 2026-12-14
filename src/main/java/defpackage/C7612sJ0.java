package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.List;

/* JADX INFO: renamed from: sJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7612sJ0 implements VJ0 {
    public final int a;
    public final Object b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final EnumC8144uI0 f;
    public final List g;
    public final long h;
    public final Object i;
    public final a j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public int o = Integer.MIN_VALUE;
    public final long p;
    public long q;
    public int r;
    public int s;

    public C7612sJ0(int i, Object obj, boolean z, int i2, int i3, boolean z2, EnumC8144uI0 enumC8144uI0, int i4, int i5, List list, long j, Object obj2, a aVar, long j2, int i6, int i7) {
        this.a = i;
        this.b = obj;
        this.c = z;
        this.d = i2;
        this.e = z2;
        this.f = enumC8144uI0;
        this.g = list;
        this.h = j;
        this.i = obj2;
        this.j = aVar;
        this.k = i6;
        this.l = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) list.get(i8);
            iMax = Math.max(iMax, this.c ? abstractC4380gE1.P : abstractC4380gE1.O);
        }
        this.m = iMax;
        int i9 = iMax + i3;
        this.n = i9 >= 0 ? i9 : 0;
        this.p = this.c ? Mf3.a(this.d, iMax) : Mf3.a(iMax, this.d);
        this.q = 0L;
        this.r = -1;
        this.s = -1;
    }

    public final void a(int i, int i2, int i3, int i4) {
        h(i, i2, i3, i4, -1, -1);
    }

    @Override // defpackage.VJ0
    public final int b() {
        return this.g.size();
    }

    @Override // defpackage.VJ0
    public final int c() {
        return this.n;
    }

    @Override // defpackage.VJ0
    public final long d(int i) {
        return this.q;
    }

    @Override // defpackage.VJ0
    public final int e() {
        return this.l;
    }

    @Override // defpackage.VJ0
    public final Object f(int i) {
        return ((AbstractC4380gE1) this.g.get(i)).i();
    }

    @Override // defpackage.VJ0
    public final int g() {
        return this.k;
    }

    @Override // defpackage.VJ0
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.VJ0
    public final Object getKey() {
        return this.b;
    }

    public final void h(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean z = this.c;
        this.o = z ? i4 : i3;
        if (!z) {
            i3 = i4;
        }
        if (z) {
            if (this.f == EnumC8144uI0.P) {
                i2 = (i3 - i2) - this.d;
            }
        }
        this.q = z ? Kf3.a(i2, i) : Kf3.a(i, i2);
        this.r = i5;
        this.s = i6;
    }
}
