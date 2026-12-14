package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Gz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0729Gz2 {
    public final C0950Jd a;
    public final ZA2 b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final GY g;
    public final InterfaceC7175qg0 h;
    public final List i;
    public C8890x5 j;
    public EnumC8144uI0 k;

    public C0729Gz2(C0950Jd c0950Jd, ZA2 za2, int i, int i2, boolean z, int i3, GY gy, InterfaceC7175qg0 interfaceC7175qg0, List list) {
        this.a = c0950Jd;
        this.b = za2;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = gy;
        this.h = interfaceC7175qg0;
        this.i = list;
        if (i <= 0) {
            throw new IllegalArgumentException("no maxLines".toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("no minLines".toString());
        }
        if (i2 > i) {
            throw new IllegalArgumentException("minLines greater than maxLines".toString());
        }
    }

    public final void a(EnumC8144uI0 enumC8144uI0) {
        C8890x5 c8890x5 = this.j;
        if (c8890x5 == null || enumC8144uI0 != this.k || c8890x5.d()) {
            this.k = enumC8144uI0;
            c8890x5 = new C8890x5(this.a, Va3.e(this.b, enumC8144uI0), this.i, this.g, this.h);
        }
        this.j = c8890x5;
    }
}
