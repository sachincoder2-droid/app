package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: eq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4005eq1 {
    public int A;
    public long B;
    public RF0 C;
    public C0734Hb a = new C0734Hb();
    public LW1 b = new LW1(17);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public C8019tp2 e = new C8019tp2();
    public boolean f = true;
    public C6536oI g;
    public boolean h;
    public boolean i;
    public C6536oI j;
    public C1799Rh1 k;
    public Proxy l;
    public ProxySelector m;
    public C6536oI n;
    public SocketFactory o;
    public SSLSocketFactory p;
    public X509TrustManager q;
    public List r;
    public List s;
    public HostnameVerifier t;
    public C4106fD u;
    public Kg3 v;
    public int w;
    public int x;
    public int y;
    public int z;

    public C4005eq1() {
        C6536oI c6536oI = C6536oI.T;
        this.g = c6536oI;
        this.h = true;
        this.i = true;
        this.j = C6536oI.V;
        this.k = C1799Rh1.R;
        this.n = c6536oI;
        this.o = SocketFactory.getDefault();
        this.r = C4273fq1.s0;
        this.s = C4273fq1.r0;
        this.t = C3737dq1.a;
        this.u = C4106fD.c;
        this.x = ModuleDescriptor.MODULE_VERSION;
        this.y = ModuleDescriptor.MODULE_VERSION;
        this.z = ModuleDescriptor.MODULE_VERSION;
        this.B = 1024L;
    }

    public final void a(long j, TimeUnit timeUnit) {
        this.w = AbstractC5471kJ2.b("timeout", j, timeUnit);
    }

    public final void b(long j, TimeUnit timeUnit) {
        this.x = AbstractC5471kJ2.b("timeout", j, timeUnit);
    }

    public final void c(long j, TimeUnit timeUnit) {
        this.A = AbstractC5471kJ2.b("interval", j, timeUnit);
    }

    public final void d(List list) {
        ArrayList arrayList = new ArrayList(list);
        FM1 fm1 = FM1.H2_PRIOR_KNOWLEDGE;
        if (!arrayList.contains(fm1) && !arrayList.contains(FM1.HTTP_1_1)) {
            throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList).toString());
        }
        if (arrayList.contains(fm1) && arrayList.size() > 1) {
            throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList).toString());
        }
        if (!(!arrayList.contains(FM1.HTTP_1_0))) {
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayList).toString());
        }
        if (!(true ^ arrayList.contains(null))) {
            throw new IllegalArgumentException("protocols must not contain null".toString());
        }
        arrayList.remove(FM1.SPDY_3);
        if (!arrayList.equals(this.s)) {
            this.C = null;
        }
        this.s = Collections.unmodifiableList(arrayList);
    }

    public final void e(long j, TimeUnit timeUnit) {
        this.y = AbstractC5471kJ2.b("timeout", j, timeUnit);
    }

    public final void f(long j, TimeUnit timeUnit) {
        this.z = AbstractC5471kJ2.b("timeout", j, timeUnit);
    }
}
