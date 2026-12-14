package defpackage;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: vp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8553vp0 implements FM2 {
    public GM2 a;
    public final /* synthetic */ C9357yp0 b;

    public C8553vp0(C9357yp0 c9357yp0) {
        this.b = c9357yp0;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0072 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:15:0x0022, B:19:0x0029, B:23:0x002f, B:25:0x0039, B:27:0x0041, B:29:0x0049, B:33:0x0051, B:37:0x0059, B:40:0x0072), top: B:48:0x0022 }] */
    @Override // defpackage.FM2
    public final void a() {
        GM2 gm2N;
        int iC = AbstractC0094Ax.C(r());
        if (iC == 0) {
            this.b.a.a();
            return;
        }
        if (iC != 1) {
            if (iC != 2) {
                return;
            }
            GM2 gm2 = this.a;
            (gm2 != null ? gm2 : null).close();
            return;
        }
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            try {
                if (this != c9357yp0.g) {
                    return;
                }
                C7131qW2 c7131qW2 = c9357yp0.h;
                if (c7131qW2 == null) {
                    return;
                }
                C0063Ap0 c0063Ap0 = c9357yp0.e;
                C9625zp0 c9625zp0 = (C9625zp0) c7131qW2.P;
                if (c0063Ap0.b || !c0063Ap0.c.isEmpty()) {
                    ((C4682hN) c7131qW2.Q).j0(C0479Ep0.a);
                    gm2N = c9357yp0.n();
                } else {
                    if (c9625zp0.b == c0063Ap0.g) {
                        gm2N = c9357yp0.f.a;
                        if (gm2N == null) {
                            gm2N = null;
                        }
                        c9357yp0.f = this;
                        GM2 gm3 = this.a;
                        if (gm3 == null) {
                            gm3 = null;
                        }
                        c9357yp0.k = gm3;
                        c9357yp0.g = null;
                        c9357yp0.h = null;
                        C0063Ap0 c0063Ap1 = c9357yp0.e;
                        c0063Ap1.d = null;
                        c0063Ap1.e = 0;
                        ((C4682hN) c7131qW2.Q).j0(C0583Fp0.a);
                    } else {
                        ((C4682hN) c7131qW2.Q).j0(C0479Ep0.a);
                        gm2N = c9357yp0.n();
                    }
                }
                if (gm2N != null) {
                    gm2N.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.FM2
    public final void b(String str, String str2, JSONObject jSONObject) {
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            if (s() != 1) {
                return;
            }
            C0063Ap0 c0063Ap0 = c9357yp0.e;
            c0063Ap0.c.add(str2);
            c0063Ap0.b();
            this.b.a.b(str, str2, jSONObject);
        }
    }

    @Override // defpackage.FM2
    public final void c(byte[] bArr) {
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            if (s() != 1) {
                return;
            }
            c9357yp0.e.b();
            this.b.a.c(bArr);
        }
    }

    @Override // defpackage.FM2
    public final void d(long j) {
        if (r() == 1) {
            this.b.a.d(j);
        }
    }

    @Override // defpackage.FM2
    public final void e(long j, long j2) {
        if (r() == 1) {
            this.b.a.e(j, j2);
        }
    }

    @Override // defpackage.FM2
    public final void f(String str) {
        if (r() != 1) {
            return;
        }
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            C0063Ap0 c0063Ap0 = c9357yp0.e;
            c0063Ap0.getClass();
            if (str.length() != 0) {
                c0063Ap0.a();
                c0063Ap0.d = str;
                c0063Ap0.f = ((Number) c0063Ap0.a.a()).longValue();
                if (!c0063Ap0.b) {
                    c0063Ap0.e++;
                }
            }
        }
        this.b.a.f(str);
    }

    @Override // defpackage.FM2
    public final void g(String str, boolean z) {
        if (r() == 1) {
            this.b.a.g(str, z);
        }
    }

    @Override // defpackage.FM2
    public final void h(long j) {
        if (r() == 1) {
            this.b.a.h(j);
        }
    }

    @Override // defpackage.FM2
    public final void i() {
    }

    @Override // defpackage.FM2
    public final void j(String str) {
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            if (s() != 1) {
                return;
            }
            c9357yp0.e.b();
            this.b.a.j(str);
        }
    }

    @Override // defpackage.FM2
    public final void k() {
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            if (s() != 1) {
                return;
            }
            c9357yp0.e.b();
            this.b.a.k();
        }
    }

    @Override // defpackage.FM2
    public final void l(List list) {
        if (r() != 1) {
            return;
        }
        this.b.a.l(list);
    }

    @Override // defpackage.FM2
    public final void m() {
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            if (s() != 1) {
                return;
            }
            C0063Ap0 c0063Ap0 = c9357yp0.e;
            c0063Ap0.b = false;
            c0063Ap0.e = 0;
            this.b.a.m();
        }
    }

    @Override // defpackage.FM2
    public final void n(String str, List list, boolean z) {
    }

    @Override // defpackage.FM2
    public final void o(String str) {
        q(str);
    }

    @Override // defpackage.FM2
    public final void p(int i, long j, String str, boolean z) {
        boolean z2;
        GM2 gm2N;
        C4682hN c4682hN;
        C4682hN c4682hN2;
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            try {
                int iC = AbstractC0094Ax.C(s());
                z2 = true;
                if (iC != 0) {
                    gm2N = null;
                    if (iC == 1) {
                        C7131qW2 c7131qW2 = c9357yp0.h;
                        c9357yp0.n();
                        if (c7131qW2 != null && (c4682hN2 = (C4682hN) c7131qW2.Q) != null) {
                            c4682hN2.j0(i == 0 ? C0791Hp0.a : new C0375Dp0(i, AbstractC5868ln2.p0(160, str)));
                        }
                    } else if (iC != 2) {
                        throw new C6288nN();
                    }
                    z2 = false;
                } else {
                    c9357yp0.j = true;
                    C7131qW2 c7131qW3 = c9357yp0.h;
                    gm2N = c9357yp0.n();
                    if (c7131qW3 != null && (c4682hN = (C4682hN) c7131qW3.Q) != null) {
                        c4682hN.j0(C0167Bp0.a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (gm2N != null) {
            gm2N.close();
        }
        if (z2) {
            this.b.a.p(i, j, str, z);
        }
    }

    @Override // defpackage.FM2
    public final void q(String str) {
        C9357yp0 c9357yp0 = this.b;
        synchronized (c9357yp0.d) {
            if (s() != 1) {
                return;
            }
            c9357yp0.e.b();
            this.b.a.q(str);
        }
    }

    public final int r() {
        int iS;
        synchronized (this.b.d) {
            iS = s();
        }
        return iS;
    }

    public final int s() {
        C9357yp0 c9357yp0 = this.b;
        if (c9357yp0.i) {
            return 3;
        }
        if (this == c9357yp0.f) {
            return 1;
        }
        return this == c9357yp0.g ? 2 : 3;
    }
}
