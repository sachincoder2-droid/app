package defpackage;

import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: zj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9602zj1 extends AbstractC5952m63 {
    public static final C0432Ed1 e;
    public static final C0432Ed1 f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public final C1849Ru a;
    public final List b;
    public final C0432Ed1 c;
    public long d;

    static {
        Pattern pattern = C0432Ed1.d;
        e = AbstractC2983b13.b("multipart/mixed");
        AbstractC2983b13.b("multipart/alternative");
        AbstractC2983b13.b("multipart/digest");
        AbstractC2983b13.b("multipart/parallel");
        f = AbstractC2983b13.b("multipart/form-data");
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    public C9602zj1(C1849Ru c1849Ru, C0432Ed1 c0432Ed1, List list) {
        this.a = c1849Ru;
        this.b = list;
        Pattern pattern = C0432Ed1.d;
        this.c = AbstractC2983b13.b(c0432Ed1 + "; boundary=" + c1849Ru.p());
        this.d = -1L;
    }

    @Override // defpackage.AbstractC5952m63
    public final long e() throws EOFException {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        long jL = l(null, true);
        this.d = jL;
        return jL;
    }

    @Override // defpackage.AbstractC5952m63
    public final C0432Ed1 f() {
        return this.c;
    }

    @Override // defpackage.AbstractC5952m63
    public final void k(InterfaceC2365Wt interfaceC2365Wt) throws EOFException {
        l(interfaceC2365Wt, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long l(InterfaceC2365Wt interfaceC2365Wt, boolean z) throws EOFException {
        C0702Gt c0702Gt;
        InterfaceC2365Wt c0702Gt2;
        if (z) {
            c0702Gt2 = new C0702Gt();
            c0702Gt = c0702Gt2;
        } else {
            c0702Gt = 0;
            c0702Gt2 = interfaceC2365Wt;
        }
        List list = this.b;
        int size = list.size();
        long j = 0;
        int i2 = 0;
        while (true) {
            C1849Ru c1849Ru = this.a;
            byte[] bArr = i;
            byte[] bArr2 = h;
            if (i2 >= size) {
                c0702Gt2.M(bArr);
                c0702Gt2.l(c1849Ru);
                c0702Gt2.M(bArr);
                c0702Gt2.M(bArr2);
                if (!z) {
                    return j;
                }
                long j2 = j + c0702Gt.P;
                c0702Gt.c();
                return j2;
            }
            C9334yj1 c9334yj1 = (C9334yj1) list.get(i2);
            C2558Yp0 c2558Yp0 = c9334yj1.a;
            c0702Gt2.M(bArr);
            c0702Gt2.l(c1849Ru);
            c0702Gt2.M(bArr2);
            if (c2558Yp0 != null) {
                int size2 = c2558Yp0.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    c0702Gt2.j0(c2558Yp0.e(i3)).M(g).j0(c2558Yp0.h(i3)).M(bArr2);
                }
            }
            AbstractC5952m63 abstractC5952m63 = c9334yj1.b;
            C0432Ed1 c0432Ed1F = abstractC5952m63.f();
            if (c0432Ed1F != null) {
                c0702Gt2.j0("Content-Type: ").j0(c0432Ed1F.a).M(bArr2);
            }
            long jE = abstractC5952m63.e();
            if (jE != -1) {
                c0702Gt2.j0("Content-Length: ").l0(jE).M(bArr2);
            } else if (z) {
                c0702Gt.c();
                return -1L;
            }
            c0702Gt2.M(bArr2);
            if (z) {
                j += jE;
            } else {
                abstractC5952m63.k(c0702Gt2);
            }
            c0702Gt2.M(bArr2);
            i2++;
        }
    }
}
