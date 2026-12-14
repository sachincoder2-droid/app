package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: oY2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6603oY2 extends AbstractC1362Nc0 {
    public static final C0516Ey1 e;
    public final C0516Ey1 b;
    public final AbstractC1362Nc0 c;
    public final Map d;

    static {
        String str = C0516Ey1.P;
        e = C7057qE0.m("/", false);
    }

    public C6603oY2(C0516Ey1 c0516Ey1, AbstractC1362Nc0 abstractC1362Nc0, LinkedHashMap linkedHashMap) {
        this.b = c0516Ey1;
        this.c = abstractC1362Nc0;
        this.d = linkedHashMap;
    }

    @Override // defpackage.AbstractC1362Nc0
    public final void a(C0516Ey1 c0516Ey1, C0516Ey1 c0516Ey2) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final void b(C0516Ey1 c0516Ey1) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final void c(C0516Ey1 c0516Ey1) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final Z70 e(C0516Ey1 c0516Ey1) throws Throwable {
        Z70 z70H;
        Throwable th;
        C0516Ey1 c0516Ey2 = e;
        c0516Ey2.getClass();
        C6335nY2 c6335nY2 = (C6335nY2) this.d.get(AbstractC3240c.b(c0516Ey2, c0516Ey1, true));
        Throwable th2 = null;
        if (c6335nY2 == null) {
            return null;
        }
        boolean z = c6335nY2.b;
        Z70 z70 = new Z70(!z, z, z ? null : Long.valueOf(c6335nY2.d), null, c6335nY2.f, null);
        long j = c6335nY2.g;
        if (j == -1) {
            return z70;
        }
        PE0 pe0F = this.c.f(this.b);
        try {
            C3349cO1 c3349cO1 = new C3349cO1(pe0F.d(j));
            try {
                z70H = Ug3.h(c3349cO1, z70);
                try {
                    c3349cO1.close();
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                try {
                    c3349cO1.close();
                } catch (Throwable th5) {
                    AbstractC4887i73.a(th4, th5);
                }
                th = th4;
                z70H = null;
            }
            if (th != null) {
                throw th;
            }
            try {
                pe0F.close();
            } catch (Throwable th6) {
                th2 = th6;
            }
        } catch (Throwable th7) {
            if (pe0F != null) {
                try {
                    pe0F.close();
                } catch (Throwable th8) {
                    AbstractC4887i73.a(th7, th8);
                }
            }
            z70H = null;
            th2 = th7;
        }
        if (th2 == null) {
            return z70H;
        }
        throw th2;
    }

    @Override // defpackage.AbstractC1362Nc0
    public final PE0 f(C0516Ey1 c0516Ey1) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final PE0 g(C0516Ey1 c0516Ey1) throws IOException {
        throw new IOException("zip entries are not writable");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final InterfaceC6656oj2 h(C0516Ey1 c0516Ey1) throws Throwable {
        C3349cO1 c3349cO1;
        Throwable th;
        C0516Ey1 c0516Ey2 = e;
        c0516Ey2.getClass();
        C6335nY2 c6335nY2 = (C6335nY2) this.d.get(AbstractC3240c.b(c0516Ey2, c0516Ey1, true));
        if (c6335nY2 == null) {
            throw new FileNotFoundException("no such file: " + c0516Ey1);
        }
        PE0 pe0F = this.c.f(this.b);
        try {
            c3349cO1 = new C3349cO1(pe0F.d(c6335nY2.g));
            try {
                pe0F.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (pe0F != null) {
                try {
                    pe0F.close();
                } catch (Throwable th4) {
                    AbstractC4887i73.a(th3, th4);
                }
            }
            c3349cO1 = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        Ug3.h(c3349cO1, null);
        int i = c6335nY2.e;
        long j = c6335nY2.d;
        return i == 0 ? new C4219fe0(c3349cO1, j, true) : new C4219fe0(new CA0(new C4219fe0(c3349cO1, c6335nY2.c, true), new Inflater(true)), j, false);
    }
}
