package defpackage;

import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* JADX INFO: renamed from: yp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9357yp0 implements GM2 {
    public final FM2 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0659Gi0 c;
    public final Object d;
    public final C0063Ap0 e;
    public C8553vp0 f;
    public C8553vp0 g;
    public C7131qW2 h;
    public boolean i;
    public boolean j;
    public volatile GM2 k;

    public C9357yp0(C9021xa1 c9021xa1, String str, C0940Ja1 c0940Ja1) {
        C9557za1 c9557za1 = C9557za1.S;
        C8285up0 c8285up0 = C8285up0.W;
        this.a = c9021xa1;
        this.b = c9557za1;
        this.c = c0940Ja1;
        this.d = new Object();
        this.e = new C0063Ap0(c8285up0);
        C8553vp0 c8553vp0 = new C8553vp0(this);
        GM2 gm2 = (GM2) c0940Ja1.i(c8553vp0, str, Boolean.FALSE);
        c8553vp0.a = gm2;
        this.f = c8553vp0;
        this.k = gm2;
    }

    @Override // defpackage.GM2
    public final void a(byte[] bArr) {
        this.k.a(bArr);
    }

    @Override // defpackage.GM2
    public final void b(byte[] bArr) {
        this.k.b(bArr);
    }

    @Override // defpackage.GM2
    public final void c() {
        this.k.c();
    }

    @Override // defpackage.GM2
    public final void close() {
        GM2 gm2N;
        GM2 gm2;
        C4682hN c4682hN;
        synchronized (this.d) {
            try {
                this.i = true;
                C7131qW2 c7131qW2 = this.h;
                gm2N = n();
                if (c7131qW2 != null && (c4682hN = (C4682hN) c7131qW2.Q) != null) {
                    c4682hN.j0(C0167Bp0.a);
                }
                gm2 = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (gm2N != null) {
            gm2N.close();
        }
        gm2.close();
    }

    @Override // defpackage.GM2
    public final void d(String str, String str2, String str3, JSONObject jSONObject) {
        synchronized (this.d) {
            C0063Ap0 c0063Ap0 = this.e;
            c0063Ap0.c.remove(str);
            c0063Ap0.b();
        }
        this.k.d(str, str2, str3, jSONObject);
    }

    @Override // defpackage.GM2
    public final void e() {
        this.k.e();
    }

    @Override // defpackage.GM2
    public final void f(byte[] bArr, boolean z) {
        this.k.f(bArr, z);
    }

    @Override // defpackage.GM2
    public final void g(String str) {
        p();
        this.k.g(str);
    }

    @Override // defpackage.GM2
    public final boolean h(String str, byte[] bArr) {
        f(bArr, false);
        return true;
    }

    @Override // defpackage.GM2
    public final void i(String str) {
        p();
        this.k.i(str);
    }

    @Override // defpackage.GM2
    public final void j() {
        this.k.j();
    }

    @Override // defpackage.GM2
    public final void k(String str) {
        this.k.k(str);
    }

    @Override // defpackage.GM2
    public final boolean l(String str) {
        return this.k.l(str);
    }

    @Override // defpackage.GM2
    public final void m(String str, byte[] bArr) {
        p();
        this.k.m(str, bArr);
    }

    public final GM2 n() {
        GM2 gm2;
        C8553vp0 c8553vp0 = this.g;
        if (c8553vp0 == null || (gm2 = c8553vp0.a) == null) {
            gm2 = null;
        }
        this.g = null;
        this.h = null;
        return gm2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117 A[Catch: all -> 0x011c, TRY_LEAVE, TryCatch #4 {, blocks: (B:87:0x0113, B:89:0x0117), top: B:110:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0121  */
    public final Object o(long j, InterfaceC4174fU interfaceC4174fU) {
        C8821wp0 c8821wp0;
        int i;
        C9357yp0 c9357yp0;
        C7131qW2 c7131qW2;
        GM2 gm2N;
        if (interfaceC4174fU instanceof C8821wp0) {
            c8821wp0 = (C8821wp0) interfaceC4174fU;
            int i2 = c8821wp0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8821wp0.V = i2 - Integer.MIN_VALUE;
            } else {
                c8821wp0 = new C8821wp0(this, interfaceC4174fU);
            }
        } else {
            c8821wp0 = new C8821wp0(this, interfaceC4174fU);
        }
        Object objQ = c8821wp0.T;
        XU xu = XU.O;
        int i3 = c8821wp0.V;
        if (i3 == 0) {
            Gg3.i(objQ);
            synchronized (this.d) {
                if (!this.i && !this.j) {
                    if (this.h != null) {
                        return C0271Cp0.a;
                    }
                    C0063Ap0 c0063Ap0 = this.e;
                    c0063Ap0.a();
                    String str = c0063Ap0.d;
                    C9625zp0 c9625zp0 = (str == null || c0063Ap0.b || (c0063Ap0.c.isEmpty() ^ true) || ((i = c0063Ap0.e) < 2 && (i < 1 || ((Number) c0063Ap0.a.a()).longValue() - c0063Ap0.f < 5000))) ? null : new C9625zp0(c0063Ap0.g, str);
                    if (c9625zp0 == null) {
                        return C0271Cp0.a;
                    }
                    C8553vp0 c8553vp0 = new C8553vp0(this);
                    GM2 gm2 = (GM2) this.c.i(c8553vp0, c9625zp0.a, Boolean.TRUE);
                    c8553vp0.a = gm2;
                    this.g = c8553vp0;
                    if (gm2 == null) {
                        gm2 = null;
                    }
                    C7131qW2 c7131qW3 = new C7131qW2(c9625zp0, gm2);
                    this.h = c7131qW3;
                    this.b.k("LIVE handover open");
                    gm2.c();
                    try {
                        C9089xp0 c9089xp0 = new C9089xp0(c7131qW3, null);
                        c8821wp0.R = this;
                        c8821wp0.S = c7131qW3;
                        c8821wp0.V = 1;
                        objQ = AbstractC6885pb3.q(j, c9089xp0, c8821wp0);
                        if (objQ == xu) {
                            return xu;
                        }
                        c9357yp0 = this;
                        c7131qW2 = c7131qW3;
                    } catch (CancellationException e) {
                        e = e;
                        c9357yp0 = this;
                        c7131qW2 = c7131qW3;
                        synchronized (c9357yp0.d) {
                            if (c9357yp0.h == c7131qW2) {
                            }
                        }
                        if (gm2N != null) {
                            gm2N.close();
                        }
                        throw e;
                    }
                }
                return C0167Bp0.a;
            }
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c7131qW2 = c8821wp0.S;
        c9357yp0 = c8821wp0.R;
        try {
            Gg3.i(objQ);
        } catch (CancellationException e2) {
            e = e2;
            synchronized (c9357yp0.d) {
                gm2N = c9357yp0.h == c7131qW2 ? c9357yp0.n() : null;
                if (gm2N != null) {
                    gm2N.close();
                }
                throw e;
            }
        }
        AbstractC0895Ip0 abstractC0895Ip0 = (AbstractC0895Ip0) objQ;
        if (abstractC0895Ip0 != null) {
            return abstractC0895Ip0;
        }
        synchronized (c9357yp0.d) {
            if (((C4682hN) c7131qW2.Q).h0()) {
                return ((C4682hN) c7131qW2.Q).R();
            }
            C4682hN c4682hN = (C4682hN) c7131qW2.Q;
            C0687Gp0 c0687Gp0 = C0687Gp0.a;
            c4682hN.j0(c0687Gp0);
            gm2N = c9357yp0.h == c7131qW2 ? c9357yp0.n() : null;
            if (gm2N != null) {
                gm2N.close();
            }
            return c0687Gp0;
        }
    }

    public final void p() {
        synchronized (this.d) {
            this.e.b();
        }
    }
}
