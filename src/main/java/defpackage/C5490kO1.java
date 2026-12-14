package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: kO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5490kO1 extends AbstractC1322Ms0 {
    public final SW1 b;
    public Socket c;
    public Socket d;
    public C1622Pp0 e;
    public FM1 f;
    public C2466Xs0 g;
    public C3349cO1 h;
    public C3082bO1 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o = 1;
    public final ArrayList p = new ArrayList();
    public long q = Long.MAX_VALUE;

    public C5490kO1(SW1 sw1) {
        this.b = sw1;
    }

    public static void d(C4273fq1 c4273fq1, SW1 sw1, IOException iOException) {
        if (sw1.b.type() != Proxy.Type.DIRECT) {
            X2 x2 = sw1.a;
            x2.h.connectFailed(x2.i.g(), sw1.b.address(), iOException);
        }
        RF0 rf0 = c4273fq1.q0;
        synchronized (rf0) {
            ((LinkedHashSet) rf0.P).add(sw1);
        }
    }

    @Override // defpackage.AbstractC1322Ms0
    public final synchronized void a(E52 e52) {
        this.o = (e52.a & 16) != 0 ? e52.b[4] : Reader.READ_DONE;
    }

    @Override // defpackage.AbstractC1322Ms0
    public final void b(C4016et0 c4016et0) {
        c4016et0.c(8, null);
    }

    public final void c(int i, int i2, int i3, int i4, boolean z, C4420gO1 c4420gO1, C8289uq0 c8289uq0) throws Throwable {
        if (this.f != null) {
            throw new IllegalStateException("already connected".toString());
        }
        X2 x2 = this.b.a;
        List list = x2.k;
        ZQ zq = new ZQ(list);
        if (x2.c == null) {
            if (!list.contains(YQ.f)) {
                throw new VW1(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.i.d;
            ZE1 ze1 = ZE1.a;
            if (!ZE1.a.h(str)) {
                throw new VW1(new UnknownServiceException(AbstractC6079mb1.e("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (x2.j.contains(FM1.H2_PRIOR_KNOWLEDGE)) {
            throw new VW1(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        VW1 vw1 = null;
        while (true) {
            try {
                SW1 sw1 = this.b;
                if (sw1.a.c != null && sw1.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, c8289uq0);
                    if (this.c != null) {
                        break;
                    } else {
                        break;
                    }
                }
                e(i, i2, c8289uq0);
                g(zq, i4, c8289uq0);
                InetSocketAddress inetSocketAddress = this.b.c;
                break;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    AbstractC5471kJ2.e(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    AbstractC5471kJ2.e(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                InetSocketAddress inetSocketAddress2 = this.b.c;
                if (vw1 == null) {
                    vw1 = new VW1(e);
                } else {
                    AbstractC4887i73.a(vw1.O, e);
                    vw1.P = e;
                }
                if (!z) {
                    throw vw1;
                }
                zq.d = true;
                if (!zq.c) {
                    throw vw1;
                }
                if (e instanceof ProtocolException) {
                    throw vw1;
                }
                if (e instanceof InterruptedIOException) {
                    throw vw1;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw vw1;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw vw1;
                }
                if (!(e instanceof SSLException)) {
                    throw vw1;
                }
            }
        }
        SW1 sw2 = this.b;
        if (sw2.a.c != null && sw2.b.type() == Proxy.Type.HTTP && this.c == null) {
            throw new VW1(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.q = System.nanoTime();
    }

    public final void e(int i, int i2, C8289uq0 c8289uq0) throws IOException {
        int i3 = 0;
        int i4 = 1;
        SW1 sw1 = this.b;
        Proxy proxy = sw1.b;
        X2 x2 = sw1.a;
        Proxy.Type type = proxy.type();
        int i5 = type == null ? -1 : AbstractC4688hO1.a[type.ordinal()];
        Socket socketCreateSocket = (i5 == 1 || i5 == 2) ? x2.b.createSocket() : new Socket(proxy);
        this.c = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.b.c;
        c8289uq0.getClass();
        socketCreateSocket.setSoTimeout(i2);
        try {
            ZE1 ze1 = ZE1.a;
            ZE1.a.e(socketCreateSocket, this.b.c, i);
            try {
                Logger logger = AbstractC6951pq1.a;
                C9598zi2 c9598zi2 = new C9598zi2(socketCreateSocket);
                this.h = new C3349cO1(new C2217Vi(i3, c9598zi2, new C2217Vi(i4, socketCreateSocket.getInputStream(), c9598zi2)));
                C9598zi2 c9598zi3 = new C9598zi2(socketCreateSocket);
                this.i = new C3082bO1(new C2113Ui(i3, c9598zi3, new C2113Ui(i4, socketCreateSocket.getOutputStream(), c9598zi3)));
            } catch (NullPointerException e) {
                if (AbstractC2894ag3.b(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, C8289uq0 c8289uq0) throws IOException {
        KT1 kt1 = new KT1();
        SW1 sw1 = this.b;
        kt1.a = sw1.a.i;
        kt1.d("CONNECT", null);
        X2 x2 = sw1.a;
        kt1.c.g("Host", AbstractC5471kJ2.w(x2.i, true));
        kt1.c.g("Proxy-Connection", "Keep-Alive");
        kt1.c.g("User-Agent", "okhttp/4.12.0");
        LT1 lt1A = kt1.a();
        FU1 fu1 = new FU1();
        fu1.a = lt1A;
        fu1.b = FM1.HTTP_1_1;
        fu1.c = 407;
        fu1.d = "Preemptive Authenticate";
        fu1.g = AbstractC5471kJ2.c;
        fu1.k = -1L;
        fu1.l = -1L;
        fu1.f.g("Proxy-Authenticate", "OkHttp-Preemptive");
        fu1.a();
        x2.f.getClass();
        e(i, i2, c8289uq0);
        String str = "CONNECT " + AbstractC5471kJ2.w(lt1A.a, true) + " HTTP/1.1";
        C3349cO1 c3349cO1 = this.h;
        C3082bO1 c3082bO1 = this.i;
        C5561kf c5561kf = new C5561kf(null, this, c3349cO1, c3082bO1);
        PB2 pb2F = c3349cO1.O.f();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        pb2F.g(j, timeUnit);
        c3082bO1.O.f().g(i3, timeUnit);
        c5561kf.q(lt1A.c, str);
        c5561kf.c();
        FU1 fu1G = c5561kf.g(false);
        fu1G.a = lt1A;
        GU1 gu1A = fu1G.a();
        long jK = AbstractC5471kJ2.k(gu1A);
        if (jK != -1) {
            C0907Is0 c0907Is0L = c5561kf.l(jK);
            AbstractC5471kJ2.u(c0907Is0L, Reader.READ_DONE, timeUnit);
            c0907Is0L.close();
        }
        int i4 = gu1A.R;
        if (i4 != 200) {
            if (i4 != 407) {
                throw new IOException(AbstractC6494o8.j("Unexpected response code for CONNECT: ", i4));
            }
            x2.f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!c3349cO1.P.I() || !c3082bO1.P.I()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    public final void g(ZQ zq, int i, C8289uq0 c8289uq0) throws Throwable {
        SSLSocket sSLSocket;
        String strF;
        int i2 = 1;
        int i3 = 0;
        X2 x2 = this.b.a;
        SSLSocketFactory sSLSocketFactory = x2.c;
        FM1 fm1C = FM1.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = x2.j;
            FM1 fm1 = FM1.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(fm1)) {
                this.d = this.c;
                this.f = fm1C;
                return;
            } else {
                this.d = this.c;
                this.f = fm1;
                l(i);
                return;
            }
        }
        c8289uq0.getClass();
        X2 x3 = this.b.a;
        SSLSocketFactory sSLSocketFactory2 = x3.c;
        try {
            Socket socket = this.c;
            C5354jt0 c5354jt0 = x3.i;
            SSLSocket sSLSocket2 = (SSLSocket) sSLSocketFactory2.createSocket(socket, c5354jt0.d, c5354jt0.e, true);
            try {
                YQ yqA = zq.a(sSLSocket2);
                if (yqA.b) {
                    ZE1 ze1 = ZE1.a;
                    ZE1.a.d(sSLSocket2, x3.i.d, x3.j);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                C1622Pp0 c1622Pp0E = AbstractC2874ac3.e(session);
                if (!x3.d.verify(x3.i.d, session)) {
                    List listA = c1622Pp0E.a();
                    if (!(true ^ listA.isEmpty())) {
                        throw new SSLPeerUnverifiedException("Hostname " + x3.i.d + " not verified (no certificates)");
                    }
                    X509Certificate x509Certificate = (X509Certificate) listA.get(0);
                    StringBuilder sb = new StringBuilder("\n              |Hostname ");
                    sb.append(x3.i.d);
                    sb.append(" not verified:\n              |    certificate: ");
                    C4106fD c4106fD = C4106fD.c;
                    sb.append(Lg3.e(x509Certificate));
                    sb.append("\n              |    DN: ");
                    sb.append(x509Certificate.getSubjectDN().getName());
                    sb.append("\n              |    subjectAltNames: ");
                    sb.append(AbstractC6552oM.c0(C3737dq1.a(x509Certificate, 2), C3737dq1.a(x509Certificate, 7)));
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(AbstractC6136mn2.h(sb.toString()));
                }
                C4106fD c4106fD2 = x3.e;
                this.e = new C1622Pp0(c1622Pp0E.a, c1622Pp0E.b, c1622Pp0E.c, new TW0(c4106fD2, c1622Pp0E, x3, 17));
                c4106fD2.a(x3.i.d, new C4956iO1(this, i3));
                if (yqA.b) {
                    ZE1 ze2 = ZE1.a;
                    strF = ZE1.a.f(sSLSocket2);
                } else {
                    strF = null;
                }
                this.d = sSLSocket2;
                Logger logger = AbstractC6951pq1.a;
                C9598zi2 c9598zi2 = new C9598zi2(sSLSocket2);
                this.h = new C3349cO1(new C2217Vi(i3, c9598zi2, new C2217Vi(i2, sSLSocket2.getInputStream(), c9598zi2)));
                C9598zi2 c9598zi3 = new C9598zi2(sSLSocket2);
                this.i = new C3082bO1(new C2113Ui(i3, c9598zi3, new C2113Ui(i2, sSLSocket2.getOutputStream(), c9598zi3)));
                if (strF != null) {
                    fm1C = AbstractC3959ef3.c(strF);
                }
                this.f = fm1C;
                ZE1 ze3 = ZE1.a;
                ZE1.a.a(sSLSocket2);
                if (this.f == FM1.HTTP_2) {
                    l(i);
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    ZE1 ze4 = ZE1.a;
                    ZE1.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    AbstractC5471kJ2.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = null;
        }
    }

    public final boolean h(X2 x2, ArrayList arrayList) throws NoSuchAlgorithmException {
        C1622Pp0 c1622Pp0;
        byte[] bArr = AbstractC5471kJ2.a;
        if (this.p.size() < this.o && !this.j) {
            SW1 sw1 = this.b;
            if (!sw1.a.a(x2)) {
                return false;
            }
            C5354jt0 c5354jt0 = x2.i;
            String str = c5354jt0.d;
            X2 x3 = sw1.a;
            if (AbstractC2894ag3.b(str, x3.i.d)) {
                return true;
            }
            if (this.g != null && arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    SW1 sw2 = (SW1) it.next();
                    Proxy.Type type = sw2.b.type();
                    Proxy.Type type2 = Proxy.Type.DIRECT;
                    if (type == type2 && sw1.b.type() == type2) {
                        if (AbstractC2894ag3.b(sw1.c, sw2.c)) {
                            if (x2.d == C3737dq1.a) {
                                byte[] bArr2 = AbstractC5471kJ2.a;
                                C5354jt0 c5354jt1 = x3.i;
                                if (c5354jt0.e != c5354jt1.e) {
                                    break;
                                }
                                String str2 = c5354jt1.d;
                                String str3 = c5354jt0.d;
                                if (!AbstractC2894ag3.b(str3, str2)) {
                                    if (!this.k && (c1622Pp0 = this.e) != null) {
                                        List listA = c1622Pp0.a();
                                        if (!(!listA.isEmpty()) || !C3737dq1.b(str3, (X509Certificate) listA.get(0))) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    C4106fD c4106fD = x2.e;
                                    c4106fD.a(str3, new C4595h3(c4106fD, this.e.a(), str3, 9));
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = AbstractC5471kJ2.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        Socket socket2 = this.d;
        C3349cO1 c3349cO1 = this.h;
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C2466Xs0 c2466Xs0 = this.g;
        if (c2466Xs0 != null) {
            synchronized (c2466Xs0) {
                if (c2466Xs0.U) {
                    return false;
                }
                return c2466Xs0.d0 >= c2466Xs0.c0 || jNanoTime < c2466Xs0.e0;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !c3349cO1.I();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final InterfaceC2747a80 j(C4273fq1 c4273fq1, C9488zJ0 c9488zJ0) throws SocketException {
        Socket socket = this.d;
        C3349cO1 c3349cO1 = this.h;
        C3082bO1 c3082bO1 = this.i;
        C2466Xs0 c2466Xs0 = this.g;
        if (c2466Xs0 != null) {
            return new C2570Ys0(c4273fq1, this, c9488zJ0, c2466Xs0);
        }
        int i = c9488zJ0.d;
        socket.setSoTimeout(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c3349cO1.O.f().g(i, timeUnit);
        c3082bO1.O.f().g(c9488zJ0.e, timeUnit);
        return new C5561kf(c4273fq1, this, c3349cO1, c3082bO1);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l(int i) throws SocketException {
        int i2;
        Socket socket = this.d;
        C3349cO1 c3349cO1 = this.h;
        C3082bO1 c3082bO1 = this.i;
        socket.setSoTimeout(0);
        C2688Zv2 c2688Zv2 = C2688Zv2.h;
        C4523gm c4523gm = new C4523gm();
        c4523gm.Q = c2688Zv2;
        c4523gm.U = AbstractC1322Ms0.a;
        String str = this.b.a.i.d;
        c4523gm.R = socket;
        c4523gm.O = AbstractC5471kJ2.g + ' ' + str;
        c4523gm.S = c3349cO1;
        c4523gm.T = c3082bO1;
        c4523gm.U = this;
        c4523gm.P = i;
        C2466Xs0 c2466Xs0 = new C2466Xs0(c4523gm);
        this.g = c2466Xs0;
        E52 e52 = C2466Xs0.p0;
        this.o = (e52.a & 16) != 0 ? e52.b[4] : Reader.READ_DONE;
        C4284ft0 c4284ft0 = c2466Xs0.m0;
        synchronized (c4284ft0) {
            try {
                if (c4284ft0.S) {
                    throw new IOException("closed");
                }
                if (c4284ft0.P) {
                    Logger logger = C4284ft0.U;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(AbstractC5471kJ2.i(">> CONNECTION " + AbstractC1115Ks0.a.e(), new Object[0]));
                    }
                    c4284ft0.O.l(AbstractC1115Ks0.a);
                    c4284ft0.O.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C4284ft0 c4284ft1 = c2466Xs0.m0;
        E52 e53 = c2466Xs0.f0;
        synchronized (c4284ft1) {
            try {
                if (c4284ft1.S) {
                    throw new IOException("closed");
                }
                c4284ft1.g(0, Integer.bitCount(e53.a) * 6, 4, 0);
                int i3 = 0;
                while (i3 < 10) {
                    boolean z = true;
                    if (((1 << i3) & e53.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        if (i3 != 4) {
                            i2 = i3 != 7 ? i3 : 4;
                        } else {
                            i2 = 3;
                        }
                        c4284ft1.O.u(i2);
                        c4284ft1.O.x(e53.b[i3]);
                    }
                    i3++;
                }
                c4284ft1.O.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iA = c2466Xs0.f0.a();
        if (iA != 65535) {
            c2466Xs0.m0.C(0, iA - 65535);
        }
        c2688Zv2.f().c(new C2154Us0(c2466Xs0.R, 2, c2466Xs0.n0), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        SW1 sw1 = this.b;
        sb.append(sw1.a.i.d);
        sb.append(':');
        sb.append(sw1.a.i.e);
        sb.append(", proxy=");
        sb.append(sw1.b);
        sb.append(" hostAddress=");
        sb.append(sw1.c);
        sb.append(" cipherSuite=");
        C1622Pp0 c1622Pp0 = this.e;
        if (c1622Pp0 == null || (obj = c1622Pp0.b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
