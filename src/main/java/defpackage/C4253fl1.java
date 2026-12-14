package defpackage;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Handler;
import android.os.Looper;
import androidx.security.crypto.MasterKey;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: fl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4253fl1 {
    public boolean a;
    public volatile boolean b;
    public InterfaceC0139Bi0 c;
    public InterfaceC0035Ai0 d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public Object j;

    public C4253fl1(Context context) {
        this.e = (NsdManager) context.getApplicationContext().getSystemService("servicediscovery");
        this.f = new Handler(Looper.getMainLooper());
        this.g = new Object();
        this.h = new C8791wi();
        this.i = new HashMap();
    }

    public long a(long j, byte[] bArr, long j2, long j3) {
        int i;
        long jC;
        C4521gl1 c4521gl1 = C4521gl1.a;
        synchronized (C4521gl1.f) {
            long jF = j3 - (j2 - j);
            try {
                int i2 = C4521gl1.i;
                i = 0;
                for (int i3 = 0; i3 < i2; i3++) {
                    int i4 = (((C4521gl1.h - 1) - i3) + MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) % MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    long j4 = C4521gl1.f[i4];
                    if (j4 < j) {
                        break;
                    }
                    jF = C4521gl1.g[i4] - AbstractC9316yf3.f(j4 - j, 200L);
                }
                jC = AbstractC9316yf3.c(jF, 0L);
            } catch (Throwable th) {
                throw th;
            }
        }
        short[] sArrE = C4521gl1.d.e(jC, j3);
        if (sArrE.length == 0) {
            this.c.k(bArr);
            return 0L;
        }
        int length = sArrE.length * 2;
        byte[] bArr2 = new byte[length];
        int length2 = sArrE.length;
        for (int i5 = 0; i5 < length2; i5++) {
            short s = sArrE[i5];
            int i6 = i5 * 2;
            bArr2[i6] = (byte) (s & 255);
            bArr2[i6 + 1] = (byte) ((s >> 8) & 255);
        }
        while (i < length) {
            int iMin = Math.min(3200, length - i) + i;
            this.c.k(AbstractC0450Ei.r(bArr2, i, iMin));
            i = iMin;
        }
        return (((long) sArrE.length) * 1000) / ((long) 16000);
    }

    public void b() {
        synchronized (this.g) {
            this.a = false;
        }
        d();
    }

    public void c() {
        synchronized (this.g) {
            if (!this.b) {
                this.d = null;
                return;
            }
            this.b = false;
            this.j = null;
            ((C8791wi) this.h).clear();
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.d;
            this.d = null;
            this.c = null;
            if (interfaceC0035Ai0 != null) {
                ((Handler) this.f).post(new RunnableC6072ma(4, interfaceC0035Ai0));
            }
        }
    }

    public void d() {
        synchronized (this.g) {
            if (this.b && !this.a && !((C8791wi) this.h).isEmpty()) {
                this.a = true;
                try {
                    ((NsdManager) this.e).resolveService((NsdServiceInfo) ((C8791wi) this.h).o(), new C5072ip1(this));
                } catch (Exception e) {
                    e.getMessage();
                    b();
                }
            }
        }
    }

    public void e(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        synchronized (this.g) {
            if (this.b) {
                return;
            }
            this.b = true;
            this.c = interfaceC0139Bi0;
            this.d = interfaceC0035Ai0;
            ((C8791wi) this.h).clear();
            ((HashMap) this.i).clear();
            this.a = false;
            C5339jp1 c5339jp1 = new C5339jp1(this);
            this.j = c5339jp1;
            try {
                ((NsdManager) this.e).discoverServices("_maya._tcp.", 1, c5339jp1);
            } catch (Exception unused) {
                c();
            }
        }
    }

    public void f() {
        C5339jp1 c5339jp1;
        synchronized (this.g) {
            c5339jp1 = (C5339jp1) this.j;
        }
        if (c5339jp1 == null) {
            c();
            return;
        }
        try {
            ((NsdManager) this.e).stopServiceDiscovery(c5339jp1);
            ((Handler) this.f).postDelayed(new Z9(this, 29), 1500L);
        } catch (Exception e) {
            e.getMessage();
            c();
        }
    }

    public C4253fl1(Context context, String str, Z91 z91, C2862aa1 c2862aa1, Z91 z92, List list, Z91 z93) {
        this.e = context;
        this.f = str;
        this.d = z91;
        this.c = c2862aa1;
        this.g = z92;
        this.i = list;
        this.h = z93;
        this.a = !C8806wl1.b.b;
    }
}
