package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: qy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7251qy1 {
    public String a;
    public ZA2 b;
    public InterfaceC7175qg0 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public GY i;
    public C0942Jb j;
    public boolean k;
    public C8783wg1 m;
    public InterfaceC6983py1 n;
    public EnumC8144uI0 o;
    public long h = FA0.a;
    public long l = Mf3.a(0, 0);
    public long p = AbstractC5848li3.i(0, 0, 0, 0);
    public int q = -1;
    public int r = -1;

    public C7251qy1(String str, ZA2 za2, InterfaceC7175qg0 interfaceC7175qg0, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = za2;
        this.c = interfaceC7175qg0;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public final int a(int i, EnumC8144uI0 enumC8144uI0) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iD = Z93.d(b(AbstractC5848li3.a(0, i, 0, Reader.READ_DONE), enumC8144uI0).b());
        this.q = i;
        this.r = iD;
        return iD;
    }

    public final C0942Jb b(long j, EnumC8144uI0 enumC8144uI0) {
        int i;
        InterfaceC6983py1 interfaceC6983py1D = d(enumC8144uI0);
        long jA = Yg3.a(interfaceC6983py1D.i(), this.d, j, this.e);
        boolean z = this.e;
        int i2 = this.d;
        int i3 = this.f;
        if (z || !Ma3.m(i2, 2)) {
            if (i3 < 1) {
                i3 = 1;
            }
            i = i3;
        } else {
            i = 1;
        }
        return new C0942Jb((C1357Nb) interfaceC6983py1D, i, Ma3.m(this.d, 2), jA);
    }

    public final void c(GY gy) {
        long jA;
        GY gy2 = this.i;
        if (gy != null) {
            int i = FA0.b;
            jA = FA0.a(gy.a(), gy.p());
        } else {
            jA = FA0.a;
        }
        if (gy2 == null) {
            this.i = gy;
            this.h = jA;
            return;
        }
        if (gy == null || this.h != jA) {
            this.i = gy;
            this.h = jA;
            this.j = null;
            this.n = null;
            this.o = null;
            this.q = -1;
            this.r = -1;
            this.p = AbstractC5848li3.i(0, 0, 0, 0);
            this.l = Mf3.a(0, 0);
            this.k = false;
        }
    }

    public final InterfaceC6983py1 d(EnumC8144uI0 enumC8144uI0) {
        InterfaceC6983py1 c1357Nb = this.n;
        if (c1357Nb == null || enumC8144uI0 != this.o || c1357Nb.d()) {
            this.o = enumC8144uI0;
            String str = this.a;
            ZA2 za2E = Va3.e(this.b, enumC8144uI0);
            GY gy = this.i;
            InterfaceC7175qg0 interfaceC7175qg0 = this.c;
            Q50 q50 = Q50.O;
            c1357Nb = new C1357Nb(str, za2E, q50, q50, interfaceC7175qg0, gy);
        }
        this.n = c1357Nb;
        return c1357Nb;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j = this.h;
        int i = FA0.b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
