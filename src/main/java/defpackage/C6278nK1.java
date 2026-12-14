package defpackage;

/* JADX INFO: renamed from: nK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6278nK1 implements InterfaceC9329yi1 {
    public long O;
    public long P;
    public final Object Q;
    public final Object R;

    public C6278nK1() {
        int i = AbstractC9358yp1.a;
        this.Q = new C2639Zj1(6);
        this.R = new C2639Zj1(6);
    }

    public static final long a(C6278nK1 c6278nK1, long j, long j2) {
        c6278nK1.getClass();
        if (j2 == 0) {
            return j;
        }
        long j3 = 4;
        return (j / j3) + ((j2 / j3) * ((long) 3));
    }

    @Override // defpackage.InterfaceC9329yi1
    public void c() {
        InterfaceC0035Ai0 interfaceC0035Ai0 = ((C9151y32) ((InterfaceC8883x32) this.R)).h;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
    }

    @Override // defpackage.InterfaceC9329yi1
    public boolean d(long j, S22 s22) {
        InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) ((InterfaceC0035Ai0) this.Q).a();
        if (interfaceC7876tI0 == null || !interfaceC7876tI0.J()) {
            return false;
        }
        C9151y32 c9151y32 = (C9151y32) ((InterfaceC8883x32) this.R);
        InterfaceC0763Hi0 interfaceC0763Hi0 = c9151y32.f;
        if (interfaceC0763Hi0 != null) {
            interfaceC0763Hi0.q(Boolean.FALSE, interfaceC7876tI0, new C1935Sp1(j), s22);
        }
        this.O = j;
        return AbstractC9419z32.a(c9151y32, this.P);
    }

    @Override // defpackage.InterfaceC9329yi1
    public boolean o(long j, S22 s22) {
        InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) ((InterfaceC0035Ai0) this.Q).a();
        if (interfaceC7876tI0 == null) {
            return true;
        }
        if (!interfaceC7876tI0.J()) {
            return false;
        }
        long j2 = this.P;
        InterfaceC8883x32 interfaceC8883x32 = (InterfaceC8883x32) this.R;
        if (!AbstractC9419z32.a(interfaceC8883x32, j2)) {
            return false;
        }
        if (!((C9151y32) interfaceC8883x32).b(interfaceC7876tI0, j, this.O, s22, false)) {
            return true;
        }
        this.O = j;
        return true;
    }

    public C6278nK1(Y22 y22, InterfaceC8883x32 interfaceC8883x32, long j) {
        this.Q = y22;
        this.R = interfaceC8883x32;
        this.P = j;
        this.O = 0L;
    }

    public C6278nK1(long j, long j2, String str, String str2) {
        this.Q = str;
        this.O = j;
        this.P = j2;
        this.R = str2;
    }
}
