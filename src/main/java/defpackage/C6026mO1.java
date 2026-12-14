package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: mO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6026mO1 implements Closeable {
    public HU1 O;
    public final /* synthetic */ int P;
    public final long Q;
    public final InterfaceC2469Xt R;
    public final Object S;

    public /* synthetic */ C6026mO1(Object obj, long j, InterfaceC2469Xt interfaceC2469Xt, int i) {
        this.P = i;
        this.S = obj;
        this.Q = j;
        this.R = interfaceC2469Xt;
    }

    public final InputStream c() {
        return w().r0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC5471kJ2.d(w());
    }

    public final byte[] d() throws IOException {
        long jG = g();
        if (jG > 2147483647L) {
            throw new IOException(AbstractC6079mb1.d(jG, "Cannot buffer entire body for content length: "));
        }
        InterfaceC2469Xt interfaceC2469XtW = w();
        try {
            byte[] bArrE = interfaceC2469XtW.E();
            AbstractC8254uh3.a(interfaceC2469XtW, null);
            int length = bArrE.length;
            if (jG == -1 || jG == length) {
                return bArrE;
            }
            throw new IOException("Content-Length (" + jG + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(interfaceC2469XtW, th);
                throw th2;
            }
        }
    }

    public final long g() {
        switch (this.P) {
            case 0:
                break;
        }
        return this.Q;
    }

    public final C0432Ed1 m() {
        Object obj = this.S;
        switch (this.P) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = C0432Ed1.d;
                return AbstractC2983b13.d(str);
            default:
                return (C0432Ed1) obj;
        }
    }

    public final InterfaceC2469Xt w() {
        switch (this.P) {
            case 0:
                break;
        }
        return this.R;
    }

    public final String y() {
        Charset charsetA;
        InterfaceC2469Xt interfaceC2469XtW = w();
        try {
            C0432Ed1 c0432Ed1M = m();
            if (c0432Ed1M == null || (charsetA = c0432Ed1M.a(SD.a)) == null) {
                charsetA = SD.a;
            }
            String strQ0 = interfaceC2469XtW.q0(AbstractC5471kJ2.s(interfaceC2469XtW, charsetA));
            AbstractC8254uh3.a(interfaceC2469XtW, null);
            return strQ0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(interfaceC2469XtW, th);
                throw th2;
            }
        }
    }
}
