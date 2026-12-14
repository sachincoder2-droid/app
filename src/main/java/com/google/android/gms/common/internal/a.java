package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import defpackage.AbstractC6875pZ2;
import defpackage.AbstractC9282yY2;
import defpackage.B43;
import defpackage.C0051Am0;
import defpackage.C0155Bm0;
import defpackage.C1563Pa1;
import defpackage.C2330Wk0;
import defpackage.C2659Zo1;
import defpackage.C3449cl0;
import defpackage.C5803lZ2;
import defpackage.C5828le3;
import defpackage.C6910pg3;
import defpackage.C7958tc0;
import defpackage.C9286yZ2;
import defpackage.EY2;
import defpackage.G53;
import defpackage.H33;
import defpackage.Ha3;
import defpackage.IN;
import defpackage.InterfaceC0259Cm0;
import defpackage.InterfaceC0363Dm0;
import defpackage.InterfaceC2062Tv0;
import defpackage.InterfaceC2509Yd;
import defpackage.InterfaceC5605kp;
import defpackage.Je3;
import defpackage.L03;
import defpackage.L23;
import defpackage.RF0;
import defpackage.RunnableC5804la;
import defpackage.VQ;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements InterfaceC2509Yd {
    public static final C7958tc0[] y = new C7958tc0[0];
    public volatile String a;
    public C3449cl0 b;
    public final Context c;
    public final C6910pg3 d;
    public final L03 e;
    public final Object f;
    public final Object g;
    public C9286yZ2 h;
    public InterfaceC5605kp i;
    public IInterface j;
    public final ArrayList k;
    public H33 l;
    public int m;
    public final C2659Zo1 n;
    public final RF0 o;
    public final int p;
    public final String q;
    public volatile String r;
    public VQ s;
    public boolean t;
    public volatile Ha3 u;
    public final AtomicInteger v;
    public final Set w;
    public final Account x;

    public a(Context context, Looper looper, int i, IN in, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC0363Dm0 interfaceC0363Dm0) {
        synchronized (C6910pg3.h) {
            try {
                if (C6910pg3.i == null) {
                    C6910pg3.i = new C6910pg3(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C6910pg3 c6910pg3 = C6910pg3.i;
        Object obj = C0051Am0.c;
        Je3.h(interfaceC0259Cm0);
        Je3.h(interfaceC0363Dm0);
        C2659Zo1 c2659Zo1 = new C2659Zo1(interfaceC0259Cm0, 13);
        RF0 rf0 = new RF0(interfaceC0363Dm0, 19);
        String str = (String) in.e;
        this.a = null;
        this.f = new Object();
        this.g = new Object();
        this.k = new ArrayList();
        this.m = 1;
        this.s = null;
        this.t = false;
        this.u = null;
        this.v = new AtomicInteger(0);
        Je3.i(context, "Context must not be null");
        this.c = context;
        Je3.i(looper, "Looper must not be null");
        Je3.i(c6910pg3, "Supervisor must not be null");
        this.d = c6910pg3;
        this.e = new L03(this, looper);
        this.p = i;
        this.n = c2659Zo1;
        this.o = rf0;
        this.q = str;
        this.x = (Account) in.a;
        Set set = (Set) in.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.w = set;
    }

    public static /* bridge */ /* synthetic */ boolean u(a aVar, int i, int i2, IInterface iInterface) {
        synchronized (aVar.f) {
            try {
                if (aVar.m != i) {
                    return false;
                }
                aVar.v(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC2509Yd
    public final boolean a() {
        boolean z;
        synchronized (this.f) {
            z = this.m == 4;
        }
        return z;
    }

    @Override // defpackage.InterfaceC2509Yd
    public final void b(C1563Pa1 c1563Pa1) {
        ((EY2) c1563Pa1.P).m.m.post(new RunnableC5804la(c1563Pa1, 17));
    }

    @Override // defpackage.InterfaceC2509Yd
    public final Set c() {
        return l() ? this.w : Collections.emptySet();
    }

    @Override // defpackage.InterfaceC2509Yd
    public final void d(String str) {
        this.a = str;
        k();
    }

    @Override // defpackage.InterfaceC2509Yd
    public final boolean f() {
        boolean z;
        synchronized (this.f) {
            int i = this.m;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.InterfaceC2509Yd
    public final C7958tc0[] g() {
        Ha3 ha3 = this.u;
        if (ha3 == null) {
            return null;
        }
        return ha3.P;
    }

    @Override // defpackage.InterfaceC2509Yd
    public final void h() {
        if (!a() || this.b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // defpackage.InterfaceC2509Yd
    public final void i(InterfaceC5605kp interfaceC5605kp) {
        this.i = interfaceC5605kp;
        v(2, null);
    }

    @Override // defpackage.InterfaceC2509Yd
    public final String j() {
        return this.a;
    }

    @Override // defpackage.InterfaceC2509Yd
    public final void k() {
        this.v.incrementAndGet();
        synchronized (this.k) {
            try {
                int size = this.k.size();
                for (int i = 0; i < size; i++) {
                    AbstractC6875pZ2 abstractC6875pZ2 = (AbstractC6875pZ2) this.k.get(i);
                    synchronized (abstractC6875pZ2) {
                        abstractC6875pZ2.a = null;
                    }
                }
                this.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.g) {
            this.h = null;
        }
        v(1, null);
    }

    @Override // defpackage.InterfaceC2509Yd
    public boolean l() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC2509Yd
    public final void m(InterfaceC2062Tv0 interfaceC2062Tv0, Set set) {
        Bundle bundleP = p();
        String str = this.r;
        int i = C0155Bm0.a;
        Scope[] scopeArr = C2330Wk0.c0;
        Bundle bundle = new Bundle();
        int i2 = this.p;
        C7958tc0[] c7958tc0Arr = C2330Wk0.d0;
        C2330Wk0 c2330Wk0 = new C2330Wk0(6, i2, i, null, null, scopeArr, bundle, null, c7958tc0Arr, c7958tc0Arr, true, 0, false, str);
        c2330Wk0.R = this.c.getPackageName();
        c2330Wk0.U = bundleP;
        if (set != null) {
            c2330Wk0.T = (Scope[]) set.toArray(new Scope[0]);
        }
        if (l()) {
            Account account = this.x;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            c2330Wk0.V = account;
            if (interfaceC2062Tv0 != 0) {
                c2330Wk0.S = ((AbstractC9282yY2) interfaceC2062Tv0).b;
            }
        }
        c2330Wk0.W = y;
        c2330Wk0.X = o();
        if (this instanceof C5803lZ2) {
            c2330Wk0.a0 = true;
        }
        try {
            try {
                synchronized (this.g) {
                    try {
                        C9286yZ2 c9286yZ2 = this.h;
                        if (c9286yZ2 != null) {
                            c9286yZ2.a(new L23(this, this.v.get()), c2330Wk0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (DeadObjectException unused) {
                int i3 = this.v.get();
                L03 l03 = this.e;
                l03.sendMessage(l03.obtainMessage(6, i3, 3));
            } catch (SecurityException e) {
                throw e;
            }
        } catch (RemoteException | RuntimeException unused2) {
            int i4 = this.v.get();
            B43 b43 = new B43(this, 8, null, null);
            L03 l04 = this.e;
            l04.sendMessage(l04.obtainMessage(1, i4, -1, b43));
        }
    }

    public abstract IInterface n(IBinder iBinder);

    public C7958tc0[] o() {
        return y;
    }

    public Bundle p() {
        return new Bundle();
    }

    public final IInterface q() {
        IInterface iInterface;
        synchronized (this.f) {
            try {
                if (this.m == 5) {
                    throw new DeadObjectException();
                }
                if (!a()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.j;
                Je3.i(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String r();

    public abstract String s();

    public boolean t() {
        return e() >= 211700000;
    }

    public final void v(int i, IInterface iInterface) {
        C3449cl0 c3449cl0;
        if ((i == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f) {
            try {
                this.m = i;
                this.j = iInterface;
                if (i == 1) {
                    H33 h33 = this.l;
                    if (h33 != null) {
                        C6910pg3 c6910pg3 = this.d;
                        String str = this.b.a;
                        Je3.h(str);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        c6910pg3.a(str, h33, this.b.b);
                        this.l = null;
                    }
                } else if (i == 2 || i == 3) {
                    H33 h34 = this.l;
                    if (h34 != null && (c3449cl0 = this.b) != null) {
                        String str2 = c3449cl0.a;
                        C6910pg3 c6910pg4 = this.d;
                        Je3.h(str2);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        c6910pg4.a(str2, h34, this.b.b);
                        this.v.incrementAndGet();
                    }
                    H33 h35 = new H33(this, this.v.get());
                    this.l = h35;
                    String strS = s();
                    boolean zT = t();
                    this.b = new C3449cl0(strS, zT);
                    if (zT && e() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.a)));
                    }
                    C6910pg3 c6910pg5 = this.d;
                    String str3 = this.b.a;
                    Je3.h(str3);
                    this.b.getClass();
                    String name = this.q;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    if (!c6910pg5.b(new C5828le3(str3, this.b.b), h35, name)) {
                        String str4 = this.b.a;
                        int i2 = this.v.get();
                        G53 g53 = new G53(this, 16);
                        L03 l03 = this.e;
                        l03.sendMessage(l03.obtainMessage(7, i2, -1, g53));
                    }
                } else if (i == 4) {
                    Je3.h(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
