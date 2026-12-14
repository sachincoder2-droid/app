package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Ys0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2570Ys0 implements InterfaceC2747a80 {
    public static final List g = AbstractC5471kJ2.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = AbstractC5471kJ2.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final C5490kO1 a;
    public final C9488zJ0 b;
    public final C2466Xs0 c;
    public volatile C4016et0 d;
    public final FM1 e;
    public volatile boolean f;

    public C2570Ys0(C4273fq1 c4273fq1, C5490kO1 c5490kO1, C9488zJ0 c9488zJ0, C2466Xs0 c2466Xs0) {
        this.a = c5490kO1;
        this.b = c9488zJ0;
        this.c = c2466Xs0;
        FM1 fm1 = FM1.H2_PRIOR_KNOWLEDGE;
        this.e = c4273fq1.g0.contains(fm1) ? fm1 : FM1.HTTP_2;
    }

    @Override // defpackage.InterfaceC2747a80
    public final void a(LT1 lt1) throws IOException {
        int i;
        C4016et0 c4016et0;
        boolean z;
        if (this.d != null) {
            return;
        }
        boolean z2 = lt1.d != null;
        C2558Yp0 c2558Yp0 = lt1.c;
        ArrayList arrayList = new ArrayList(c2558Yp0.size() + 4);
        arrayList.add(new C2454Xp0(C2454Xp0.f, lt1.b));
        C1849Ru c1849Ru = C2454Xp0.g;
        C5354jt0 c5354jt0 = lt1.a;
        String strB = c5354jt0.b();
        String strD = c5354jt0.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new C2454Xp0(c1849Ru, strB));
        String strD2 = c2558Yp0.d("Host");
        if (strD2 != null) {
            arrayList.add(new C2454Xp0(C2454Xp0.i, strD2));
        }
        arrayList.add(new C2454Xp0(C2454Xp0.h, c5354jt0.a));
        int size = c2558Yp0.size();
        for (int i2 = 0; i2 < size; i2++) {
            String lowerCase = c2558Yp0.e(i2).toLowerCase(Locale.US);
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && AbstractC2894ag3.b(c2558Yp0.h(i2), "trailers"))) {
                arrayList.add(new C2454Xp0(lowerCase, c2558Yp0.h(i2)));
            }
        }
        C2466Xs0 c2466Xs0 = this.c;
        boolean z3 = !z2;
        synchronized (c2466Xs0.m0) {
            synchronized (c2466Xs0) {
                try {
                    if (c2466Xs0.T > 1073741823) {
                        c2466Xs0.w(8);
                    }
                    if (c2466Xs0.U) {
                        throw new WQ();
                    }
                    i = c2466Xs0.T;
                    c2466Xs0.T = i + 2;
                    c4016et0 = new C4016et0(i, c2466Xs0, z3, false, null);
                    z = !z2 || c2466Xs0.j0 >= c2466Xs0.k0 || c4016et0.e >= c4016et0.f;
                    if (c4016et0.h()) {
                        c2466Xs0.Q.put(Integer.valueOf(i), c4016et0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C4284ft0 c4284ft0 = c2466Xs0.m0;
            synchronized (c4284ft0) {
                if (c4284ft0.S) {
                    throw new IOException("closed");
                }
                c4284ft0.T.d(arrayList);
                long j = c4284ft0.Q.P;
                long jMin = Math.min(c4284ft0.R, j);
                int i3 = j == jMin ? 4 : 0;
                if (z3) {
                    i3 |= 1;
                }
                c4284ft0.g(i, (int) jMin, 1, i3);
                c4284ft0.O.j(c4284ft0.Q, jMin);
                if (j > jMin) {
                    c4284ft0.F(i, j - jMin);
                }
            }
        }
        if (z) {
            c2466Xs0.m0.flush();
        }
        this.d = c4016et0;
        if (this.f) {
            this.d.e(9);
            throw new IOException("Canceled");
        }
        C3748dt0 c3748dt0 = this.d.k;
        long j2 = this.b.d;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c3748dt0.g(j2, timeUnit);
        this.d.l.g(this.b.e, timeUnit);
    }

    @Override // defpackage.InterfaceC2747a80
    public final InterfaceC6656oj2 b(GU1 gu1) {
        return this.d.i;
    }

    @Override // defpackage.InterfaceC2747a80
    public final void c() {
        this.d.f().close();
    }

    @Override // defpackage.InterfaceC2747a80
    public final void cancel() {
        this.f = true;
        C4016et0 c4016et0 = this.d;
        if (c4016et0 != null) {
            c4016et0.e(9);
        }
    }

    @Override // defpackage.InterfaceC2747a80
    public final void d() {
        this.c.flush();
    }

    @Override // defpackage.InterfaceC2747a80
    public final InterfaceC1564Pa2 e(LT1 lt1, long j) {
        return this.d.f();
    }

    @Override // defpackage.InterfaceC2747a80
    public final long f(GU1 gu1) {
        if (AbstractC4552gt0.a(gu1)) {
            return AbstractC5471kJ2.k(gu1);
        }
        return 0L;
    }

    @Override // defpackage.InterfaceC2747a80
    public final FU1 g(boolean z) throws IOException {
        C2558Yp0 c2558Yp0;
        C4016et0 c4016et0 = this.d;
        if (c4016et0 == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (c4016et0) {
            c4016et0.k.i();
            while (c4016et0.g.isEmpty() && c4016et0.m == 0) {
                try {
                    c4016et0.j();
                } catch (Throwable th) {
                    c4016et0.k.m();
                    throw th;
                }
            }
            c4016et0.k.m();
            if (!(!c4016et0.g.isEmpty())) {
                IOException iOException = c4016et0.n;
                if (iOException != null) {
                    throw iOException;
                }
                throw new C4262fn2(c4016et0.m);
            }
            c2558Yp0 = (C2558Yp0) c4016et0.g.removeFirst();
        }
        FM1 fm1 = this.e;
        ArrayList arrayList = new ArrayList(20);
        int size = c2558Yp0.size();
        C0991Jn0 c0991Jn0B = null;
        for (int i = 0; i < size; i++) {
            String strE = c2558Yp0.e(i);
            String strH = c2558Yp0.h(i);
            if (AbstractC2894ag3.b(strE, ":status")) {
                c0991Jn0B = P53.b("HTTP/1.1 " + strH);
            } else if (!h.contains(strE)) {
                arrayList.add(strE);
                arrayList.add(AbstractC5868ln2.s0(strH).toString());
            }
        }
        if (c0991Jn0B == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        FU1 fu1 = new FU1();
        fu1.b = fm1;
        fu1.c = c0991Jn0B.P;
        fu1.d = (String) c0991Jn0B.R;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        KA ka = new KA(1);
        ka.a.addAll(Arrays.asList(strArr));
        fu1.f = ka;
        if (z && fu1.c == 100) {
            return null;
        }
        return fu1;
    }

    @Override // defpackage.InterfaceC2747a80
    public final C5490kO1 h() {
        return this.a;
    }
}
