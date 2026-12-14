package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: As, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0074As implements InterfaceC5977mC0 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C0074As(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public static int d(GU1 gu1, int i) {
        String strD = gu1.T.d("Retry-After");
        if (strD == null) {
            strD = null;
        }
        if (strD == null) {
            return i;
        }
        return Pattern.compile("\\d+").matcher(strD).matches() ? Integer.valueOf(strD).intValue() : Reader.READ_DONE;
    }

    @Override // defpackage.InterfaceC5977mC0
    public final GU1 a(C9488zJ0 c9488zJ0) throws Throwable {
        C6026mO1 c6026mO1;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        C4106fD c4106fD;
        switch (this.a) {
            case 0:
                LT1 lt1 = (LT1) c9488zJ0.i;
                KT1 kt1A = lt1.a();
                long j = -1;
                AbstractC5952m63 abstractC5952m63 = lt1.d;
                if (abstractC5952m63 != null) {
                    C0432Ed1 c0432Ed1F = abstractC5952m63.f();
                    if (c0432Ed1F != null) {
                        kt1A.c.g("Content-Type", c0432Ed1F.a);
                    }
                    long jE = abstractC5952m63.e();
                    if (jE != -1) {
                        kt1A.c.g("Content-Length", String.valueOf(jE));
                        kt1A.e("Transfer-Encoding");
                    } else {
                        kt1A.c.g("Transfer-Encoding", "chunked");
                        kt1A.e("Content-Length");
                    }
                }
                C2558Yp0 c2558Yp0 = lt1.c;
                String strD = c2558Yp0.d("Host");
                boolean z = false;
                C5354jt0 c5354jt0 = lt1.a;
                if (strD == null) {
                    kt1A.c.g("Host", AbstractC5471kJ2.w(c5354jt0, false));
                }
                if (c2558Yp0.d("Connection") == null) {
                    kt1A.c.g("Connection", "Keep-Alive");
                }
                if (c2558Yp0.d("Accept-Encoding") == null && c2558Yp0.d("Range") == null) {
                    kt1A.c.g("Accept-Encoding", "gzip");
                    z = true;
                }
                C6536oI c6536oI = (C6536oI) this.b;
                c6536oI.getClass();
                if (c2558Yp0.d("User-Agent") == null) {
                    kt1A.c.g("User-Agent", "okhttp/4.12.0");
                }
                GU1 gu1F = c9488zJ0.f(kt1A.a());
                C2558Yp0 c2558Yp1 = gu1F.T;
                AbstractC4552gt0.b(c6536oI, c5354jt0, c2558Yp1);
                FU1 fu1D = gu1F.d();
                fu1D.a = lt1;
                if (z) {
                    String strD2 = c2558Yp1.d("Content-Encoding");
                    if (strD2 == null) {
                        strD2 = null;
                    }
                    if ("gzip".equalsIgnoreCase(strD2) && AbstractC4552gt0.a(gu1F) && (c6026mO1 = gu1F.U) != null) {
                        C5071ip0 c5071ip0 = new C5071ip0(c6026mO1.w());
                        KA kaF = c2558Yp1.f();
                        kaF.f("Content-Encoding");
                        kaF.f("Content-Length");
                        fu1D.f = kaF.b().f();
                        String strD3 = c2558Yp1.d("Content-Type");
                        fu1D.g = new C6026mO1(strD3 == null ? null : strD3, j, new C3349cO1(c5071ip0), 0);
                    }
                }
                return fu1D.a();
            default:
                LT1 lt2 = (LT1) c9488zJ0.i;
                C4420gO1 c4420gO1 = (C4420gO1) c9488zJ0.g;
                boolean z2 = true;
                List listD0 = Q50.O;
                GU1 gu1 = null;
                int i = 0;
                LT1 lt1B = lt2;
                boolean z3 = true;
                while (c4420gO1.Z == null) {
                    synchronized (c4420gO1) {
                        try {
                            if (!(c4420gO1.b0 ^ z2)) {
                                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                            }
                            if (!(c4420gO1.a0 ^ z2)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z3) {
                        V20 v20 = c4420gO1.R;
                        C5354jt0 c5354jt1 = lt1B.a;
                        boolean z4 = c5354jt1.j;
                        C4273fq1 c4273fq1 = c4420gO1.O;
                        if (z4) {
                            SSLSocketFactory sSLSocketFactory2 = c4273fq1.d0;
                            if (sSLSocketFactory2 == null) {
                                throw new IllegalStateException("CLEARTEXT-only client");
                            }
                            HostnameVerifier hostnameVerifier2 = c4273fq1.h0;
                            c4106fD = c4273fq1.i0;
                            sSLSocketFactory = sSLSocketFactory2;
                            hostnameVerifier = hostnameVerifier2;
                        } else {
                            sSLSocketFactory = null;
                            hostnameVerifier = null;
                            c4106fD = null;
                        }
                        c4420gO1.W = new C3015b80(v20, new X2(c5354jt1.d, c5354jt1.e, c4273fq1.Y, c4273fq1.c0, sSLSocketFactory, hostnameVerifier, c4106fD, c4273fq1.b0, c4273fq1.Z, c4273fq1.g0, c4273fq1.f0, c4273fq1.a0), c4420gO1);
                    }
                    try {
                        if (c4420gO1.d0) {
                            throw new IOException("Canceled");
                        }
                        try {
                            try {
                                GU1 gu1F2 = c9488zJ0.f(lt1B);
                                if (gu1 != null) {
                                    FU1 fu1D2 = gu1F2.d();
                                    FU1 fu1D3 = gu1.d();
                                    fu1D3.g = null;
                                    GU1 gu1A = fu1D3.a();
                                    if (gu1A.U != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null".toString());
                                    }
                                    fu1D2.j = gu1A;
                                    gu1F2 = fu1D2.a();
                                }
                                gu1 = gu1F2;
                                Z70 z70 = c4420gO1.Z;
                                try {
                                    lt1B = b(gu1, z70);
                                    if (lt1B == null) {
                                        if (z70 != null && z70.b) {
                                            if (!(!c4420gO1.Y)) {
                                                throw new IllegalStateException("Check failed.".toString());
                                            }
                                            c4420gO1.Y = true;
                                            c4420gO1.T.j();
                                        }
                                        c4420gO1.g(false);
                                        return gu1;
                                    }
                                    C6026mO1 c6026mO2 = gu1.U;
                                    if (c6026mO2 != null) {
                                        AbstractC5471kJ2.d(c6026mO2);
                                    }
                                    i++;
                                    if (i > 20) {
                                        throw new ProtocolException("Too many follow-up requests: " + i);
                                    }
                                    c4420gO1.g(true);
                                    listD0 = listD0;
                                    z3 = true;
                                    z2 = true;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (VW1 e) {
                                List list = listD0;
                                if (!c(e.P, c4420gO1, lt1B, false)) {
                                    IOException iOException = e.O;
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        AbstractC4887i73.a(iOException, (Exception) it.next());
                                    }
                                    throw iOException;
                                }
                                listD0 = AbstractC6552oM.d0(e.O, list);
                                c4420gO1.g(true);
                                z2 = true;
                                z3 = false;
                                i = i;
                            } catch (IOException e2) {
                                if (!c(e2, c4420gO1, lt1B, !(e2 instanceof WQ))) {
                                    Iterator it2 = listD0.iterator();
                                    while (it2.hasNext()) {
                                        AbstractC4887i73.a(e2, (Exception) it2.next());
                                    }
                                    throw e2;
                                }
                                listD0 = AbstractC6552oM.d0(e2, listD0);
                                c4420gO1.g(true);
                                z2 = true;
                                i = i;
                                z3 = false;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    c4420gO1.g(true);
                    throw th;
                }
                throw new IllegalStateException("Check failed.".toString());
        }
    }

    public LT1 b(GU1 gu1, Z70 z70) throws ProtocolException {
        C5086it0 c5086it0;
        C5490kO1 c5490kO1;
        SW1 sw1 = (z70 == null || (c5490kO1 = (C5490kO1) z70.h) == null) ? null : c5490kO1.b;
        int i = gu1.R;
        String str = gu1.O.b;
        if (i != 307 && i != 308) {
            if (i == 401) {
                ((C4273fq1) this.b).U.getClass();
                return null;
            }
            if (i == 421) {
                if (z70 == null || !(!AbstractC2894ag3.b(((C3015b80) z70.f).b.i.d, ((C5490kO1) z70.h).b.a.i.d))) {
                    return null;
                }
                C5490kO1 c5490kO2 = (C5490kO1) z70.h;
                synchronized (c5490kO2) {
                    c5490kO2.k = true;
                }
                return gu1.O;
            }
            if (i == 503) {
                GU1 gu2 = gu1.X;
                if ((gu2 == null || gu2.R != 503) && d(gu1, Reader.READ_DONE) == 0) {
                    return gu1.O;
                }
                return null;
            }
            if (i == 407) {
                if (sw1.b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((C4273fq1) this.b).b0.getClass();
                return null;
            }
            if (i == 408) {
                if (!((C4273fq1) this.b).T) {
                    return null;
                }
                GU1 gu3 = gu1.X;
                if ((gu3 == null || gu3.R != 408) && d(gu1, 0) <= 0) {
                    return gu1.O;
                }
                return null;
            }
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        C4273fq1 c4273fq1 = (C4273fq1) this.b;
        if (!c4273fq1.V) {
            return null;
        }
        String strD = gu1.T.d("Location");
        if (strD == null) {
            strD = null;
        }
        if (strD == null) {
            return null;
        }
        LT1 lt1 = gu1.O;
        C5354jt0 c5354jt0 = lt1.a;
        c5354jt0.getClass();
        try {
            c5086it0 = new C5086it0();
            c5086it0.c(c5354jt0, strD);
        } catch (IllegalArgumentException unused) {
            c5086it0 = null;
        }
        C5354jt0 c5354jt0A = c5086it0 != null ? c5086it0.a() : null;
        if (c5354jt0A == null) {
            return null;
        }
        if (!AbstractC2894ag3.b(c5354jt0A.a, lt1.a.a) && !c4273fq1.W) {
            return null;
        }
        KT1 kt1A = lt1.a();
        if (Je3.k(str)) {
            boolean zEquals = str.equals("PROPFIND");
            int i2 = gu1.R;
            boolean z = zEquals || i2 == 308 || i2 == 307;
            if (!(true ^ str.equals("PROPFIND")) || i2 == 308 || i2 == 307) {
                kt1A.d(str, z ? lt1.d : null);
            } else {
                kt1A.d("GET", null);
            }
            if (!z) {
                kt1A.e("Transfer-Encoding");
                kt1A.e("Content-Length");
                kt1A.e("Content-Type");
            }
        }
        if (!AbstractC5471kJ2.a(lt1.a, c5354jt0A)) {
            kt1A.e("Authorization");
        }
        kt1A.a = c5354jt0A;
        return kt1A.a();
    }

    public boolean c(IOException iOException, C4420gO1 c4420gO1, LT1 lt1, boolean z) {
        C4523gm c4523gm;
        boolean zB;
        C5490kO1 c5490kO1;
        if (!((C4273fq1) this.b).T) {
            return false;
        }
        if ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        C3015b80 c3015b80 = c4420gO1.W;
        int i = c3015b80.g;
        if (i == 0 && c3015b80.h == 0 && c3015b80.i == 0) {
            zB = false;
        } else if (c3015b80.j != null) {
            zB = true;
        } else {
            SW1 sw1 = null;
            if (i <= 1 && c3015b80.h <= 1 && c3015b80.i <= 0 && (c5490kO1 = c3015b80.c.X) != null) {
                synchronized (c5490kO1) {
                    if (c5490kO1.l == 0 && AbstractC5471kJ2.a(c5490kO1.b.a.i, c3015b80.b.i)) {
                        sw1 = c5490kO1.b;
                    }
                }
            }
            if (sw1 != null) {
                c3015b80.j = sw1;
            } else {
                C9220yJ0 c9220yJ0 = c3015b80.e;
                if ((c9220yJ0 == null || !c9220yJ0.a()) && (c4523gm = c3015b80.f) != null) {
                    zB = c4523gm.b();
                }
            }
            zB = true;
        }
        return zB;
    }
}
