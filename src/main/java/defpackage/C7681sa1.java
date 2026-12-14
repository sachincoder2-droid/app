package defpackage;

import java.util.List;

/* JADX INFO: renamed from: sa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7681sa1 implements InterfaceC7594sE2 {
    public final /* synthetic */ InterfaceC7594sE2 a;
    public final /* synthetic */ InterfaceC7594sE2 b;
    public final /* synthetic */ H7 c;

    public C7681sa1(InterfaceC7594sE2 interfaceC7594sE2, H7 h7) {
        this.b = interfaceC7594sE2;
        this.c = h7;
        this.a = interfaceC7594sE2;
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void c(int i, String str) {
        this.a.c(i, str);
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void d(String str) {
        H7 h7 = this.c;
        if (!h7.t0) {
            long jLongValue = ((Number) h7.x.a()).longValue();
            if (h7.K == 0 || jLongValue - h7.L > 1500) {
                h7.K = jLongValue;
            }
            h7.L = jLongValue;
            C4815hs c4815hs = h7.a;
            c4815hs.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - c4815hs.r >= 1000) {
                c4815hs.r = jCurrentTimeMillis;
                List list = X7.q;
                AbstractC6235n93.g(60000L, c4815hs.f, c4815hs.a);
            }
            h7.V0();
        }
        this.b.d(str);
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void e() {
        this.a.e();
    }

    @Override // defpackage.InterfaceC7594sE2
    public final C7862tE2 f() {
        return this.a.f();
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void g(long j) {
        this.a.g(j);
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void h(String str) {
        this.a.h(str);
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void i(String str) {
        this.a.i(str);
    }

    @Override // defpackage.InterfaceC7594sE2
    public final void j(int i, String str) {
        this.a.j(i, str);
    }
}
