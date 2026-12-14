package defpackage;

/* JADX INFO: renamed from: a32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2724a32 implements InterfaceC0937Iz2 {
    public long a = 0;
    public long b = 0;
    public final /* synthetic */ InterfaceC0035Ai0 c;
    public final /* synthetic */ InterfaceC8883x32 d;
    public final /* synthetic */ long e;

    public C2724a32(Y22 y22, InterfaceC8883x32 interfaceC8883x32, long j) {
        this.c = y22;
        this.d = interfaceC8883x32;
        this.e = j;
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void a() {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        InterfaceC8883x32 interfaceC8883x32 = this.d;
        if (!AbstractC9419z32.a(interfaceC8883x32, this.e) || (interfaceC0035Ai0 = ((C9151y32) interfaceC8883x32).h) == null) {
            return;
        }
        interfaceC0035Ai0.a();
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void b() {
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void c(long j) {
        InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) this.c.a();
        InterfaceC8883x32 interfaceC8883x32 = this.d;
        if (interfaceC7876tI0 != null) {
            if (!interfaceC7876tI0.J()) {
                return;
            }
            S22 s22 = C6536oI.i0;
            InterfaceC0763Hi0 interfaceC0763Hi0 = ((C9151y32) interfaceC8883x32).f;
            if (interfaceC0763Hi0 != null) {
                interfaceC0763Hi0.q(Boolean.TRUE, interfaceC7876tI0, new C1935Sp1(j), s22);
            }
            this.a = j;
        }
        if (AbstractC9419z32.a(interfaceC8883x32, this.e)) {
            this.b = 0L;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void d() {
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void e(long j) {
        InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) this.c.a();
        if (interfaceC7876tI0 == null || !interfaceC7876tI0.J()) {
            return;
        }
        long j2 = this.e;
        InterfaceC8883x32 interfaceC8883x32 = this.d;
        if (AbstractC9419z32.a(interfaceC8883x32, j2)) {
            long jI = C1935Sp1.i(this.b, j);
            this.b = jI;
            long jI2 = C1935Sp1.i(this.a, jI);
            if (((C9151y32) interfaceC8883x32).b(interfaceC7876tI0, jI2, this.a, C6536oI.i0, true)) {
                this.a = jI2;
                this.b = 0L;
            }
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void onCancel() {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        InterfaceC8883x32 interfaceC8883x32 = this.d;
        if (!AbstractC9419z32.a(interfaceC8883x32, this.e) || (interfaceC0035Ai0 = ((C9151y32) interfaceC8883x32).h) == null) {
            return;
        }
        interfaceC0035Ai0.a();
    }
}
