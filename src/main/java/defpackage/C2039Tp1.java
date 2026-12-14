package defpackage;

/* JADX INFO: renamed from: Tp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2039Tp1 implements InterfaceC5041ii {
    public final InterfaceC5041ii a;
    public final int b;
    public int c;

    public C2039Tp1(InterfaceC5041ii interfaceC5041ii, int i) {
        this.a = interfaceC5041ii;
        this.b = i;
    }

    @Override // defpackage.InterfaceC5041ii
    public final void a(int i, Object obj) {
        this.a.a(i + (this.c == 0 ? this.b : 0), obj);
    }

    @Override // defpackage.InterfaceC5041ii
    public final void b(Object obj) {
        this.c++;
        this.a.b(obj);
    }

    @Override // defpackage.InterfaceC5041ii
    public final void c(int i, Object obj) {
        this.a.c(i + (this.c == 0 ? this.b : 0), obj);
    }

    @Override // defpackage.InterfaceC5041ii
    public final void clear() {
        AbstractC5255jW2.c("Clear is not valid on OffsetApplier");
        throw null;
    }

    @Override // defpackage.InterfaceC5041ii
    public final void e(int i, int i2, int i3) {
        int i4 = this.c == 0 ? this.b : 0;
        this.a.e(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.InterfaceC5041ii
    public final Object f() {
        return this.a.f();
    }

    @Override // defpackage.InterfaceC5041ii
    public final void g(int i, int i2) {
        this.a.g(i + (this.c == 0 ? this.b : 0), i2);
    }

    @Override // defpackage.InterfaceC5041ii
    public final void h() {
        int i = this.c;
        if (!(i > 0)) {
            AbstractC5255jW2.c("OffsetApplier up called with no corresponding down");
            throw null;
        }
        this.c = i - 1;
        this.a.h();
    }
}
