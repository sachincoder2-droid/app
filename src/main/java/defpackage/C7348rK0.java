package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: rK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7348rK0 implements InterfaceC2877ad1 {
    public final C7616sK0 a;
    public int b;
    public boolean c;
    public float d;
    public final float e;
    public final boolean f;
    public final WU g;
    public final GY h;
    public final long i;
    public final List j;
    public final int k;
    public final int l;
    public final int m;
    public final EnumC1855Rv1 n;
    public final int o;
    public final int p;
    public final /* synthetic */ InterfaceC2877ad1 q;

    public C7348rK0(C7616sK0 c7616sK0, int i, boolean z, float f, InterfaceC2877ad1 interfaceC2877ad1, float f2, boolean z2, C3639dU c3639dU, GY gy, long j, List list, int i2, int i3, int i4, EnumC1855Rv1 enumC1855Rv1, int i5, int i6) {
        this.a = c7616sK0;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = f2;
        this.f = z2;
        this.g = c3639dU;
        this.h = gy;
        this.i = j;
        this.j = list;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = enumC1855Rv1;
        this.o = i5;
        this.p = i6;
        this.q = interfaceC2877ad1;
    }

    @Override // defpackage.InterfaceC2877ad1
    public final int a() {
        return this.q.a();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final int b() {
        return this.q.b();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final Map c() {
        return this.q.c();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final void d() {
        this.q.d();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final InterfaceC0139Bi0 e() {
        return this.q.e();
    }

    public final boolean f(int i, boolean z) {
        C7616sK0 c7616sK0;
        int i2;
        if (this.f) {
            return false;
        }
        List list = this.j;
        if (list.isEmpty() || (c7616sK0 = this.a) == null || (i2 = this.b - i) < 0 || i2 >= c7616sK0.o) {
            return false;
        }
        C7616sK0 c7616sK1 = (C7616sK0) AbstractC6552oM.I(list);
        C7616sK0 c7616sK2 = (C7616sK0) AbstractC6552oM.R(list);
        c7616sK1.getClass();
        c7616sK2.getClass();
        int i3 = this.l;
        int i4 = this.k;
        if (i < 0) {
            if (Math.min((c7616sK1.m + c7616sK1.o) - i4, (c7616sK2.m + c7616sK2.o) - i3) <= (-i)) {
                return false;
            }
        } else if (Math.min(i4 - c7616sK1.m, i3 - c7616sK2.m) <= i) {
            return false;
        }
        this.b -= i;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            C7616sK0 c7616sK3 = (C7616sK0) list.get(i5);
            c7616sK3.getClass();
            c7616sK3.m += i;
            int[] iArr = c7616sK3.r;
            int length = iArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                boolean z2 = c7616sK3.c;
                if ((z2 && i6 % 2 == 1) || (!z2 && i6 % 2 == 0)) {
                    iArr[i6] = iArr[i6] + i;
                }
            }
            if (z) {
                int size2 = c7616sK3.b.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    c7616sK3.l.a(i7, c7616sK3.j);
                }
            }
        }
        this.d = i;
        if (!this.c && i > 0) {
            this.c = true;
        }
        return true;
    }
}
