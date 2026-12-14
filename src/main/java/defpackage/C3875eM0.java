package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: eM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3875eM0 {
    public C0729Gz2 a;
    public final BO1 b;
    public final InterfaceC0141Bi2 c;
    public final NY d;
    public AA2 e;
    public final C9126xy1 f;
    public final C9126xy1 g;
    public InterfaceC7876tI0 h;
    public final C9126xy1 i;
    public C0950Jd j;
    public final C9126xy1 k;
    public final C9126xy1 l;
    public final C9126xy1 m;
    public final C9126xy1 n;
    public final C9126xy1 o;
    public boolean p;
    public final C9126xy1 q;
    public final C8672wG0 r;
    public InterfaceC0139Bi0 s;
    public final C9263yU t;
    public final C9263yU u;
    public final C0734Hb v;
    public long w;
    public final C9126xy1 x;
    public final C9126xy1 y;

    public C3875eM0(C0729Gz2 c0729Gz2, BO1 bo1, InterfaceC0141Bi2 interfaceC0141Bi2) {
        this.a = c0729Gz2;
        this.b = bo1;
        this.c = interfaceC0141Bi2;
        NY ny = new NY(7);
        C0950Jd c0950Jd = AbstractC1054Kd.a;
        long j = SA2.b;
        C6775pA2 c6775pA2 = new C6775pA2(c0950Jd, j, (SA2) null);
        ny.P = c6775pA2;
        ny.Q = new E40(c0950Jd, c6775pA2.b);
        this.d = ny;
        Boolean bool = Boolean.FALSE;
        H53 h53 = H53.Y;
        this.f = T03.h(bool, h53);
        this.g = T03.h(new K10(0), h53);
        this.i = T03.h(null, h53);
        this.k = T03.h(EnumC6410np0.O, h53);
        this.l = T03.h(bool, h53);
        this.m = T03.h(bool, h53);
        this.n = T03.h(bool, h53);
        this.o = T03.h(bool, h53);
        this.p = true;
        this.q = T03.h(Boolean.TRUE, h53);
        this.r = new C8672wG0(interfaceC0141Bi2);
        this.s = C7872tH0.i0;
        this.t = new C9263yU(this, 5);
        this.u = new C9263yU(this, 4);
        this.v = AbstractC5808la3.a();
        this.w = C8427vM.h;
        this.x = T03.h(new SA2(j), h53);
        this.y = T03.h(new SA2(j), h53);
    }

    public final EnumC6410np0 a() {
        return (EnumC6410np0) this.k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final InterfaceC7876tI0 c() {
        InterfaceC7876tI0 interfaceC7876tI0 = this.h;
        if (interfaceC7876tI0 == null || !interfaceC7876tI0.J()) {
            return null;
        }
        return interfaceC7876tI0;
    }

    public final HA2 d() {
        return (HA2) this.i.getValue();
    }

    public final boolean e() {
        return (SA2.b(((SA2) this.x.getValue()).a) && SA2.b(((SA2) this.y.getValue()).a)) ? false : true;
    }

    public final void f(long j) {
        this.y.setValue(new SA2(j));
    }

    public final void g(long j) {
        this.x.setValue(new SA2(j));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    public final void h(C0950Jd c0950Jd, C0950Jd c0950Jd2, ZA2 za2, boolean z, GY gy, InterfaceC7175qg0 interfaceC7175qg0, InterfaceC0139Bi0 interfaceC0139Bi0, C8940xG0 c8940xG0, InterfaceC9045xf0 interfaceC9045xf0, long j) {
        this.s = interfaceC0139Bi0;
        this.w = j;
        C8672wG0 c8672wG0 = this.r;
        c8672wG0.b = c8940xG0;
        c8672wG0.c = interfaceC9045xf0;
        this.j = c0950Jd;
        C0729Gz2 c0729Gz2 = this.a;
        Q50 q50 = Q50.O;
        if (AbstractC2894ag3.b(c0729Gz2.a, c0950Jd2) && AbstractC2894ag3.b(c0729Gz2.b, za2)) {
            if (c0729Gz2.e == z && Ma3.m(c0729Gz2.f, 1) && c0729Gz2.c == Integer.MAX_VALUE && c0729Gz2.d == 1) {
                if (AbstractC2894ag3.b(c0729Gz2.g, gy) && AbstractC2894ag3.b(c0729Gz2.i, q50)) {
                    if (c0729Gz2.h != interfaceC7175qg0) {
                    }
                    if (this.a != c0729Gz2) {
                        this.p = true;
                    }
                    this.a = c0729Gz2;
                }
                c0729Gz2 = new C0729Gz2(c0950Jd2, za2, Reader.READ_DONE, 1, z, 1, gy, interfaceC7175qg0, q50);
                if (this.a != c0729Gz2) {
                    this.p = true;
                }
                this.a = c0729Gz2;
            }
            c0729Gz2 = new C0729Gz2(c0950Jd2, za2, Reader.READ_DONE, 1, z, 1, gy, interfaceC7175qg0, q50);
            if (this.a != c0729Gz2) {
                this.p = true;
            }
            this.a = c0729Gz2;
        }
        c0729Gz2 = new C0729Gz2(c0950Jd2, za2, Reader.READ_DONE, 1, z, 1, gy, interfaceC7175qg0, q50);
        if (this.a != c0729Gz2) {
            this.p = true;
        }
        this.a = c0729Gz2;
    }
}
