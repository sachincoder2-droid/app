package defpackage;

import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: fq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4273fq1 implements Cloneable {
    public static final List r0 = AbstractC5471kJ2.l(FM1.HTTP_2, FM1.HTTP_1_1);
    public static final List s0 = AbstractC5471kJ2.l(YQ.e, YQ.f);
    public final C0734Hb O;
    public final LW1 P;
    public final List Q;
    public final List R;
    public final C8019tp2 S;
    public final boolean T;
    public final C6536oI U;
    public final boolean V;
    public final boolean W;
    public final C6536oI X;
    public final C1799Rh1 Y;
    public final Proxy Z;
    public final ProxySelector a0;
    public final C6536oI b0;
    public final SocketFactory c0;
    public final SSLSocketFactory d0;
    public final X509TrustManager e0;
    public final List f0;
    public final List g0;
    public final HostnameVerifier h0;
    public final C4106fD i0;
    public final Kg3 j0;
    public final int k0;
    public final int l0;
    public final int m0;
    public final int n0;
    public final int o0;
    public final long p0;
    public final RF0 q0;

    public C4273fq1(C4005eq1 c4005eq1) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        this.O = c4005eq1.a;
        this.P = c4005eq1.b;
        this.Q = AbstractC5471kJ2.x(c4005eq1.c);
        this.R = AbstractC5471kJ2.x(c4005eq1.d);
        this.S = c4005eq1.e;
        this.T = c4005eq1.f;
        this.U = c4005eq1.g;
        this.V = c4005eq1.h;
        this.W = c4005eq1.i;
        this.X = c4005eq1.j;
        this.Y = c4005eq1.k;
        Proxy proxy = c4005eq1.l;
        this.Z = proxy;
        if (proxy != null) {
            proxySelector = C5607kp1.a;
        } else {
            proxySelector = c4005eq1.m;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = C5607kp1.a;
            }
        }
        this.a0 = proxySelector;
        this.b0 = c4005eq1.n;
        this.c0 = c4005eq1.o;
        List list = c4005eq1.r;
        this.f0 = list;
        this.g0 = c4005eq1.s;
        this.h0 = c4005eq1.t;
        this.k0 = c4005eq1.w;
        this.l0 = c4005eq1.x;
        this.m0 = c4005eq1.y;
        this.n0 = c4005eq1.z;
        this.o0 = c4005eq1.A;
        this.p0 = c4005eq1.B;
        RF0 rf0 = c4005eq1.C;
        this.q0 = rf0 == null ? new RF0(9) : rf0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.d0 = null;
                    this.j0 = null;
                    this.e0 = null;
                    this.i0 = C4106fD.c;
                    break;
                }
                if (((YQ) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = c4005eq1.p;
                    if (sSLSocketFactory == null) {
                        ZE1 ze1 = ZE1.a;
                        X509TrustManager x509TrustManagerM = ZE1.a.m();
                        this.e0 = x509TrustManagerM;
                        this.d0 = ZE1.a.l(x509TrustManagerM);
                        Kg3 kg3B = ZE1.a.b(x509TrustManagerM);
                        this.j0 = kg3B;
                        C4106fD c4106fD = c4005eq1.u;
                        this.i0 = AbstractC2894ag3.b(c4106fD.b, kg3B) ? c4106fD : new C4106fD(c4106fD.a, kg3B);
                        break;
                    }
                    this.d0 = sSLSocketFactory;
                    Kg3 kg3 = c4005eq1.v;
                    this.j0 = kg3;
                    this.e0 = c4005eq1.q;
                    C4106fD c4106fD2 = c4005eq1.u;
                    this.i0 = AbstractC2894ag3.b(c4106fD2.b, kg3) ? c4106fD2 : new C4106fD(c4106fD2.a, kg3);
                    break;
                }
            }
        } else {
            this.d0 = null;
            this.j0 = null;
            this.e0 = null;
            this.i0 = C4106fD.c;
            break;
        }
        List list2 = this.Q;
        if (!(!list2.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + list2).toString());
        }
        List list3 = this.R;
        if (!(!list3.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + list3).toString());
        }
        List list4 = this.f0;
        boolean z = list4 instanceof Collection;
        X509TrustManager x509TrustManager = this.e0;
        Kg3 kg4 = this.j0;
        SSLSocketFactory sSLSocketFactory2 = this.d0;
        if (!z || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((YQ) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null".toString());
                    }
                    if (kg4 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null".toString());
                    }
                    if (x509TrustManager == null) {
                        throw new IllegalStateException("x509TrustManager == null".toString());
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (kg4 != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (x509TrustManager != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!AbstractC2894ag3.b(this.i0, C4106fD.c)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final C4005eq1 a() {
        C4005eq1 c4005eq1 = new C4005eq1();
        c4005eq1.a = this.O;
        c4005eq1.b = this.P;
        AbstractC8159uM.u(this.Q, c4005eq1.c);
        AbstractC8159uM.u(this.R, c4005eq1.d);
        c4005eq1.e = this.S;
        c4005eq1.f = this.T;
        c4005eq1.g = this.U;
        c4005eq1.h = this.V;
        c4005eq1.i = this.W;
        c4005eq1.j = this.X;
        c4005eq1.k = this.Y;
        c4005eq1.l = this.Z;
        c4005eq1.m = this.a0;
        c4005eq1.n = this.b0;
        c4005eq1.o = this.c0;
        c4005eq1.p = this.d0;
        c4005eq1.q = this.e0;
        c4005eq1.r = this.f0;
        c4005eq1.s = this.g0;
        c4005eq1.t = this.h0;
        c4005eq1.u = this.i0;
        c4005eq1.v = this.j0;
        c4005eq1.w = this.k0;
        c4005eq1.x = this.l0;
        c4005eq1.y = this.m0;
        c4005eq1.z = this.n0;
        c4005eq1.A = this.o0;
        c4005eq1.B = this.p0;
        c4005eq1.C = this.q0;
        return c4005eq1;
    }

    public final C4420gO1 b(LT1 lt1) {
        return new C4420gO1(this, lt1, false);
    }

    public final C7098qO1 c(LT1 lt1, AbstractC6106mg3 abstractC6106mg3) {
        C7098qO1 c7098qO1 = new C7098qO1(C2688Zv2.h, lt1, abstractC6106mg3, new Random(), this.o0, this.p0);
        if (lt1.c.d("Sec-WebSocket-Extensions") != null) {
            c7098qO1.d(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
        } else {
            C4005eq1 c4005eq1A = a();
            byte[] bArr = AbstractC5471kJ2.a;
            c4005eq1A.e = new C8019tp2();
            c4005eq1A.d(C7098qO1.x);
            C4273fq1 c4273fq1 = new C4273fq1(c4005eq1A);
            KT1 kt1A = lt1.a();
            kt1A.c.g("Upgrade", "websocket");
            kt1A.c.g("Connection", "Upgrade");
            kt1A.c.g("Sec-WebSocket-Key", c7098qO1.f);
            kt1A.c.g("Sec-WebSocket-Version", "13");
            kt1A.c.g("Sec-WebSocket-Extensions", "permessage-deflate");
            LT1 lt1A = kt1A.a();
            C4420gO1 c4420gO1 = new C4420gO1(c4273fq1, lt1A, true);
            c7098qO1.g = c4420gO1;
            c4420gO1.e(new NY(15, c7098qO1, lt1A));
        }
        return c7098qO1;
    }

    public final Object clone() {
        return super.clone();
    }
}
