package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* JADX INFO: renamed from: vj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8530vj1 {
    public C0950Jd a;
    public ZA2 b;
    public InterfaceC7175qg0 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public List h;
    public C8783wg1 i;
    public GY k;
    public C8890x5 l;
    public EnumC8144uI0 m;
    public GA2 n;
    public long j = FA0.a;
    public int o = -1;
    public int p = -1;

    public C8530vj1(C0950Jd c0950Jd, ZA2 za2, InterfaceC7175qg0 interfaceC7175qg0, int i, boolean z, int i2, int i3, List list) {
        this.a = c0950Jd;
        this.b = za2;
        this.c = interfaceC7175qg0;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = list;
    }

    public final int a(int i, EnumC8144uI0 enumC8144uI0) {
        int i2 = this.o;
        int i3 = this.p;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iD = Z93.d(b(AbstractC5848li3.a(0, i, 0, Reader.READ_DONE), enumC8144uI0).e);
        this.o = i;
        this.p = iD;
        return iD;
    }

    public final C7994tj1 b(long j, EnumC8144uI0 enumC8144uI0) {
        C8890x5 c8890x5D = d(enumC8144uI0);
        long jA = Yg3.a(c8890x5D.i(), this.d, j, this.e);
        boolean z = this.e;
        int i = this.d;
        int i2 = this.f;
        int i3 = 1;
        if (z || !Ma3.m(i, 2)) {
            if (i2 < 1) {
                i2 = 1;
            }
            i3 = i2;
        }
        return new C7994tj1(c8890x5D, jA, i3, Ma3.m(this.d, 2));
    }

    public final void c(GY gy) {
        long jA;
        GY gy2 = this.k;
        if (gy != null) {
            int i = FA0.b;
            jA = FA0.a(gy.a(), gy.p());
        } else {
            jA = FA0.a;
        }
        if (gy2 == null) {
            this.k = gy;
            this.j = jA;
        } else if (gy == null || this.j != jA) {
            this.k = gy;
            this.j = jA;
            this.l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
    }

    public final C8890x5 d(EnumC8144uI0 enumC8144uI0) {
        C8890x5 c8890x5 = this.l;
        if (c8890x5 == null || enumC8144uI0 != this.m || c8890x5.d()) {
            this.m = enumC8144uI0;
            C0950Jd c0950Jd = this.a;
            ZA2 za2E = Va3.e(this.b, enumC8144uI0);
            GY gy = this.k;
            InterfaceC7175qg0 interfaceC7175qg0 = this.c;
            List list = this.h;
            if (list == null) {
                list = Q50.O;
            }
            c8890x5 = new C8890x5(c0950Jd, za2E, list, gy, interfaceC7175qg0);
        }
        this.l = c8890x5;
        return c8890x5;
    }

    public final GA2 e(EnumC8144uI0 enumC8144uI0, long j, C7994tj1 c7994tj1) {
        float fMin = Math.min(c7994tj1.a.i(), c7994tj1.d);
        C0950Jd c0950Jd = this.a;
        ZA2 za2 = this.b;
        List list = this.h;
        if (list == null) {
            list = Q50.O;
        }
        return new GA2(new FA2(c0950Jd, za2, list, this.f, this.e, this.d, this.k, enumC8144uI0, this.c, j), c7994tj1, AbstractC5848li3.e(j, Mf3.a(Z93.d(fMin), Z93.d(c7994tj1.e))));
    }
}
