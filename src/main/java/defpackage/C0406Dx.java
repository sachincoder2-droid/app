package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Dx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0406Dx implements InterfaceC1657Py {
    public final C5050ik O;
    public final C5913lz P;
    public final ExecutorC3804e52 Q;
    public final RA0 R;
    public final NY S;
    public final C8316ux T;
    public final C0302Cx U;
    public final C0614Fx V;
    public CameraDevice W;
    public int X;
    public C9183yA Y;
    public final LinkedHashMap Z;
    public final C9656zx a0;
    public final C0734Hb b0;
    public final C8324uz c0;
    public final HashSet d0;
    public C8890x5 e0;
    public final C4561gv1 f0;
    public final C3907eU0 g0;
    public final HashSet h0;
    public InterfaceC9392yy i0;
    public final Object j0;
    public boolean k0;
    public final C6723p00 l0;
    public final LS1 m0;
    public volatile int n0 = 1;

    public C0406Dx(C5913lz c5913lz, String str, C0614Fx c0614Fx, C0734Hb c0734Hb, C8324uz c8324uz, Executor executor, Handler handler, C6723p00 c6723p00) throws C0102Az {
        Object obj;
        C0536Fd1 c0536Fd1;
        RA0 ra0 = new RA0(11);
        this.R = ra0;
        this.X = 0;
        new AtomicInteger(0);
        this.Z = new LinkedHashMap();
        this.d0 = new HashSet();
        this.h0 = new HashSet();
        this.i0 = AbstractC9660zy.a;
        this.j0 = new Object();
        this.k0 = false;
        this.P = c5913lz;
        this.b0 = c0734Hb;
        this.c0 = c8324uz;
        ScheduledExecutorServiceC8017tp0 scheduledExecutorServiceC8017tp0 = new ScheduledExecutorServiceC8017tp0(handler);
        ExecutorC3804e52 executorC3804e52 = new ExecutorC3804e52(executor);
        this.Q = executorC3804e52;
        this.U = new C0302Cx(this, executorC3804e52, scheduledExecutorServiceC8017tp0);
        this.O = new C5050ik(str);
        ((C1807Rj1) ra0.P).i(new MO0(EnumC1553Oy.CLOSED));
        NY ny = new NY(c8324uz);
        this.S = ny;
        C4561gv1 c4561gv1 = new C4561gv1();
        c4561gv1.b = new Object();
        c4561gv1.c = new LinkedHashSet();
        c4561gv1.d = new LinkedHashSet();
        c4561gv1.e = new LinkedHashSet();
        c4561gv1.f = new C0930Iy(c4561gv1);
        c4561gv1.a = executorC3804e52;
        this.f0 = c4561gv1;
        this.l0 = c6723p00;
        try {
            C9124xy c9124xyB = c5913lz.b(str);
            C8316ux c8316ux = new C8316ux(c9124xyB, executorC3804e52, new LS1(this), c0614Fx.h);
            this.T = c8316ux;
            this.V = c0614Fx;
            c0614Fx.o(c8316ux);
            C1807Rj1 c1807Rj1 = (C1807Rj1) ny.Q;
            C0510Ex c0510Ex = c0614Fx.f;
            KO0 ko0 = c0510Ex.m;
            DX1 dx1 = c0510Ex.l;
            if (ko0 != null && (c0536Fd1 = (C0536Fd1) dx1.e(ko0)) != null) {
                c0536Fd1.O.g(c0536Fd1);
            }
            c0510Ex.m = c1807Rj1;
            O2 o2 = new O2(c0510Ex, 4);
            if (c1807Rj1 == null) {
                throw new NullPointerException("source cannot be null");
            }
            C0536Fd1 c0536Fd2 = new C0536Fd1(c1807Rj1, o2);
            AX1 ax1D = dx1.d(c1807Rj1);
            if (ax1D != null) {
                obj = ax1D.P;
            } else {
                AX1 ax1 = new AX1(c1807Rj1, c0536Fd2);
                dx1.R++;
                AX1 ax2 = dx1.P;
                if (ax2 == null) {
                    dx1.O = ax1;
                    dx1.P = ax1;
                } else {
                    ax2.Q = ax1;
                    ax1.R = ax2;
                    dx1.P = ax1;
                }
                obj = null;
            }
            C0536Fd1 c0536Fd3 = (C0536Fd1) obj;
            if (c0536Fd3 != null && c0536Fd3.P != o2) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            }
            if (c0536Fd3 == null && c0510Ex.c > 0) {
                c1807Rj1.d(c0536Fd2);
            }
            this.m0 = LS1.h(c9124xyB);
            this.Y = w();
            this.g0 = new C3907eU0(executorC3804e52, scheduledExecutorServiceC8017tp0, handler, c4561gv1, c0614Fx.h, DZ.a);
            C9656zx c9656zx = new C9656zx(this, str);
            this.a0 = c9656zx;
            C6666om0 c6666om0 = new C6666om0(this, 9);
            synchronized (c8324uz.b) {
                Re3.f("Camera is already registered: " + this, !c8324uz.e.containsKey(this));
                c8324uz.e.put(this, new C7788sz(executorC3804e52, c6666om0, c9656zx));
            }
            c5913lz.a.t(executorC3804e52, c9656zx);
        } catch (C4571gy e) {
            throw new C0102Az(e);
        }
    }

    public static ArrayList E(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NI2 ni2 = (NI2) it.next();
            String strU = u(ni2);
            Class<?> cls = ni2.getClass();
            C6750p52 c6750p52 = ni2.l;
            QI2 qi2 = ni2.f;
            C8540vm c8540vm = ni2.g;
            arrayList2.add(new C8804wl(strU, cls, c6750p52, qi2, c8540vm != null ? c8540vm.a : null));
        }
        return arrayList2;
    }

    public static String s(int i) {
        if (i == 0) {
            return "ERROR_NONE";
        }
        if (i == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i != 4) {
            return i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    public static String t(C8890x5 c8890x5) {
        StringBuilder sb = new StringBuilder("MeteringRepeating");
        c8890x5.getClass();
        sb.append(c8890x5.hashCode());
        return sb.toString();
    }

    public static String u(NI2 ni2) {
        return ni2.g() + ni2.hashCode();
    }

    public final void A() {
        if (this.e0 != null) {
            StringBuilder sb = new StringBuilder("MeteringRepeating");
            this.e0.getClass();
            sb.append(this.e0.hashCode());
            String string = sb.toString();
            C5050ik c5050ik = this.O;
            LinkedHashMap linkedHashMap = c5050ik.a;
            if (linkedHashMap.containsKey(string)) {
                OI2 oi2 = (OI2) linkedHashMap.get(string);
                oi2.c = false;
                if (!oi2.d) {
                    linkedHashMap.remove(string);
                }
            }
            StringBuilder sb2 = new StringBuilder("MeteringRepeating");
            this.e0.getClass();
            sb2.append(this.e0.hashCode());
            String string2 = sb2.toString();
            LinkedHashMap linkedHashMap2 = c5050ik.a;
            if (linkedHashMap2.containsKey(string2)) {
                OI2 oi3 = (OI2) linkedHashMap2.get(string2);
                oi3.d = false;
                if (!oi3.c) {
                    linkedHashMap2.remove(string2);
                }
            }
            C8890x5 c8890x5 = this.e0;
            C0935Iz0 c0935Iz0 = (C0935Iz0) c8890x5.b;
            if (c0935Iz0 != null) {
                c0935Iz0.a();
            }
            c8890x5.b = null;
            this.e0 = null;
        }
    }

    public final void B() {
        C6750p52 c6750p52;
        List listUnmodifiableList;
        Re3.f(null, this.Y != null);
        toString();
        C9183yA c9183yA = this.Y;
        synchronized (c9183yA.a) {
            c6750p52 = c9183yA.g;
        }
        synchronized (c9183yA.a) {
            listUnmodifiableList = Collections.unmodifiableList(c9183yA.b);
        }
        C9183yA c9183yAW = w();
        this.Y = c9183yAW;
        c9183yAW.j(c6750p52);
        this.Y.f(listUnmodifiableList);
        z(c9183yA);
    }

    public final void C(int i) {
        D(i, null, true);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    public final void D(int i, C9340yl c9340yl, boolean z) {
        EnumC1553Oy enumC1553Oy;
        EnumC1553Oy enumC1553Oy2;
        C7788sz c7788szA;
        HashMap map;
        C9072xl c9072xl;
        toString();
        this.n0 = i;
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                enumC1553Oy = EnumC1553Oy.CLOSED;
                break;
            case 1:
                enumC1553Oy = EnumC1553Oy.PENDING_OPEN;
                break;
            case 2:
            case 6:
                enumC1553Oy = EnumC1553Oy.OPENING;
                break;
            case 3:
                enumC1553Oy = EnumC1553Oy.OPEN;
                break;
            case 4:
                enumC1553Oy = EnumC1553Oy.CONFIGURED;
                break;
            case 5:
                enumC1553Oy = EnumC1553Oy.CLOSING;
                break;
            case 7:
                enumC1553Oy = EnumC1553Oy.RELEASING;
                break;
            case 8:
                enumC1553Oy = EnumC1553Oy.RELEASED;
                break;
            default:
                throw new IllegalStateException("Unknown state: ".concat(AbstractC1329Mu.p(i)));
        }
        C8324uz c8324uz = this.c0;
        synchronized (c8324uz.b) {
            try {
                int i2 = c8324uz.f;
                if (enumC1553Oy == EnumC1553Oy.RELEASED) {
                    C7788sz c7788sz = (C7788sz) c8324uz.e.remove(this);
                    if (c7788sz != null) {
                        c8324uz.b();
                        enumC1553Oy2 = c7788sz.a;
                    } else {
                        enumC1553Oy2 = null;
                    }
                } else {
                    C7788sz c7788sz2 = (C7788sz) c8324uz.e.get(this);
                    Re3.e(c7788sz2, "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()");
                    EnumC1553Oy enumC1553Oy3 = c7788sz2.a;
                    c7788sz2.a = enumC1553Oy;
                    EnumC1553Oy enumC1553Oy4 = EnumC1553Oy.OPENING;
                    if (enumC1553Oy == enumC1553Oy4) {
                        Re3.f("Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()", enumC1553Oy.O || enumC1553Oy3 == enumC1553Oy4);
                    }
                    if (enumC1553Oy3 != enumC1553Oy) {
                        c8324uz.b();
                    }
                    enumC1553Oy2 = enumC1553Oy3;
                }
                if (enumC1553Oy2 != enumC1553Oy) {
                    if (c8324uz.d.a == 2 && enumC1553Oy == EnumC1553Oy.CONFIGURED) {
                        String strC = c8324uz.d.c(((C0614Fx) h()).a);
                        if (strC != null) {
                            c7788szA = c8324uz.a(strC);
                        } else {
                            c7788szA = null;
                        }
                    } else {
                        c7788szA = null;
                    }
                    if (i2 < 1 && c8324uz.f > 0) {
                        map = new HashMap();
                        for (Map.Entry entry : c8324uz.e.entrySet()) {
                            if (((C7788sz) entry.getValue()).a == EnumC1553Oy.PENDING_OPEN) {
                                map.put((InterfaceC4303fy) entry.getKey(), (C7788sz) entry.getValue());
                            }
                        }
                    } else if (enumC1553Oy != EnumC1553Oy.PENDING_OPEN || c8324uz.f <= 0) {
                        map = null;
                    } else {
                        map = new HashMap();
                        map.put(this, (C7788sz) c8324uz.e.get(this));
                    }
                    if (map != null && !z) {
                        map.remove(this);
                    }
                    if (map != null) {
                        for (C7788sz c7788sz3 : map.values()) {
                            c7788sz3.getClass();
                            try {
                                Executor executor = c7788sz3.b;
                                InterfaceC8056tz interfaceC8056tz = c7788sz3.d;
                                Objects.requireNonNull(interfaceC8056tz);
                                executor.execute(new Z9((C9656zx) interfaceC8056tz, 10));
                            } catch (RejectedExecutionException unused) {
                            }
                        }
                    }
                    if (c7788szA != null) {
                        try {
                            Executor executor2 = c7788szA.b;
                            C6666om0 c6666om0 = c7788szA.c;
                            Objects.requireNonNull(c6666om0);
                            executor2.execute(new Z9(c6666om0, 11));
                        } catch (RejectedExecutionException unused2) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((C1807Rj1) this.R.P).i(new MO0(enumC1553Oy));
        NY ny = this.S;
        ny.getClass();
        switch (enumC1553Oy.ordinal()) {
            case 0:
                C8324uz c8324uz2 = (C8324uz) ny.P;
                synchronized (c8324uz2.b) {
                    Iterator it = c8324uz2.e.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c9072xl = new C9072xl(1, null);
                        } else if (((C7788sz) ((Map.Entry) it.next()).getValue()).a == EnumC1553Oy.CLOSING) {
                            c9072xl = new C9072xl(2, null);
                        }
                    }
                }
                break;
            case 1:
                c9072xl = new C9072xl(2, c9340yl);
                break;
            case 2:
            case 3:
                c9072xl = new C9072xl(3, c9340yl);
                break;
            case 4:
            case 6:
                c9072xl = new C9072xl(4, c9340yl);
                break;
            case 5:
            case 7:
                c9072xl = new C9072xl(5, c9340yl);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + enumC1553Oy);
        }
        c9072xl.toString();
        enumC1553Oy.toString();
        Objects.toString(c9340yl);
        if (Objects.equals((C9072xl) ((C1807Rj1) ny.Q).c(), c9072xl)) {
            return;
        }
        c9072xl.toString();
        ((C1807Rj1) ny.Q).i(c9072xl);
    }

    public final void F(ArrayList arrayList) {
        Size size;
        boolean zIsEmpty = this.O.c().isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        Rational rational = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C8804wl c8804wl = (C8804wl) it.next();
            if (!this.O.e(c8804wl.a)) {
                C5050ik c5050ik = this.O;
                String str = c8804wl.a;
                C6750p52 c6750p52 = c8804wl.c;
                QI2 qi2 = c8804wl.d;
                LinkedHashMap linkedHashMap = c5050ik.a;
                OI2 oi2 = (OI2) linkedHashMap.get(str);
                if (oi2 == null) {
                    oi2 = new OI2(c6750p52, qi2);
                    linkedHashMap.put(str, oi2);
                }
                oi2.c = true;
                arrayList2.add(c8804wl.a);
                if (c8804wl.b == HK1.class && (size = c8804wl.e) != null) {
                    rational = new Rational(size.getWidth(), size.getHeight());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        TextUtils.join(", ", arrayList2);
        toString();
        if (zIsEmpty) {
            this.T.o(true);
            C8316ux c8316ux = this.T;
            synchronized (c8316ux.Q) {
                c8316ux.b0++;
            }
        }
        o();
        J();
        I();
        B();
        if (this.n0 == 4) {
            y();
        } else {
            int iC = AbstractC0094Ax.C(this.n0);
            if (iC == 0 || iC == 1) {
                G(false);
            } else if (iC != 5) {
                toString();
            } else {
                C(7);
                if (!v() && this.X == 0) {
                    Re3.f("Camera Device should be open if session close is not complete", this.W != null);
                    C(4);
                    y();
                }
            }
        }
        if (rational != null) {
            this.T.U.getClass();
        }
    }

    public final void G(boolean z) {
        toString();
        if (this.c0.c(this)) {
            x(z);
        } else {
            toString();
            C(2);
        }
    }

    public final void H(boolean z) {
        toString();
        if (this.a0.b && this.c0.c(this)) {
            x(z);
        } else {
            toString();
            C(2);
        }
    }

    public final void I() {
        C5050ik c5050ik = this.O;
        c5050ik.getClass();
        C6482o52 c6482o52 = new C6482o52();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : c5050ik.a.entrySet()) {
            OI2 oi2 = (OI2) entry.getValue();
            if (oi2.d && oi2.c) {
                String str = (String) entry.getKey();
                c6482o52.a(oi2.a);
                arrayList.add(str);
            }
        }
        arrayList.toString();
        boolean z = c6482o52.j && c6482o52.i;
        C8316ux c8316ux = this.T;
        if (!z) {
            c8316ux.i0 = 1;
            c8316ux.U.c = 1;
            c8316ux.a0.g = 1;
            this.Y.j(c8316ux.g());
            return;
        }
        int i = c6482o52.b().f.c;
        c8316ux.i0 = i;
        c8316ux.U.c = i;
        c8316ux.a0.g = i;
        c6482o52.a(c8316ux.g());
        this.Y.j(c6482o52.b());
    }

    public final void J() {
        Iterator it = this.O.d().iterator();
        boolean zBooleanValue = false;
        while (it.hasNext()) {
            zBooleanValue |= ((Boolean) ((QI2) it.next()).d(QI2.K, Boolean.FALSE)).booleanValue();
        }
        this.T.Y.c = zBooleanValue;
    }

    @Override // defpackage.InterfaceC1657Py
    public final void b(boolean z) {
        this.Q.execute(new RunnableC9600zj(this, z, 3));
    }

    @Override // defpackage.InterfaceC1657Py
    public final void c(InterfaceC9392yy interfaceC9392yy) {
        if (interfaceC9392yy == null) {
            interfaceC9392yy = AbstractC9660zy.a;
        }
        AbstractC9355yo2.m(interfaceC9392yy.d(InterfaceC9392yy.c, null));
        this.i0 = interfaceC9392yy;
        synchronized (this.j0) {
        }
    }

    @Override // defpackage.InterfaceC1657Py
    public final void d(NI2 ni2) {
        ni2.getClass();
        this.Q.execute(new RunnableC9388yx(this, u(ni2), ni2.l, ni2.f, 0));
    }

    @Override // defpackage.InterfaceC1657Py
    public final void e(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        C8316ux c8316ux = this.T;
        synchronized (c8316ux.Q) {
            c8316ux.b0++;
        }
        for (NI2 ni2 : new ArrayList(arrayList)) {
            String strU = u(ni2);
            HashSet hashSet = this.h0;
            if (!hashSet.contains(strU)) {
                hashSet.add(strU);
                ni2.t();
                ni2.r();
            }
        }
        try {
            this.Q.execute(new RunnableC9120xx(this, new ArrayList(E(arrayList)), 0));
        } catch (RejectedExecutionException unused) {
            toString();
            c8316ux.c();
        }
    }

    @Override // defpackage.InterfaceC1657Py
    public final void f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(E(arrayList2));
        for (NI2 ni2 : new ArrayList(arrayList2)) {
            String strU = u(ni2);
            HashSet hashSet = this.h0;
            if (hashSet.contains(strU)) {
                ni2.u();
                hashSet.remove(strU);
            }
        }
        this.Q.execute(new RunnableC9120xx(this, arrayList3, 1));
    }

    @Override // defpackage.InterfaceC1657Py
    public final InterfaceC1449Ny h() {
        return this.V;
    }

    @Override // defpackage.InterfaceC1657Py
    public final void i(NI2 ni2) {
        ni2.getClass();
        this.Q.execute(new RunnableC9388yx(this, u(ni2), ni2.l, ni2.f, 2));
    }

    @Override // defpackage.InterfaceC1657Py
    public final InterfaceC0168Bp1 j() {
        return this.R;
    }

    @Override // defpackage.InterfaceC1657Py
    public final InterfaceC0202By k() {
        return this.T;
    }

    @Override // defpackage.InterfaceC1657Py
    public final void l(NI2 ni2) {
        ni2.getClass();
        this.Q.execute(new M7(16, this, u(ni2)));
    }

    @Override // defpackage.InterfaceC1657Py
    public final InterfaceC9392yy m() {
        return this.i0;
    }

    @Override // defpackage.InterfaceC1657Py
    public final void n(NI2 ni2) {
        ni2.getClass();
        this.Q.execute(new RunnableC9388yx(this, u(ni2), ni2.l, ni2.f, 1));
    }

    public final void o() {
        C5050ik c5050ik = this.O;
        C6750p52 c6750p52B = c5050ik.b().b();
        C6504oA c6504oA = c6750p52B.f;
        int size = Collections.unmodifiableList(c6504oA.a).size();
        int size2 = c6750p52B.b().size();
        if (c6750p52B.b().isEmpty()) {
            return;
        }
        if (!Collections.unmodifiableList(c6504oA.a).isEmpty()) {
            if (size2 == 1 && size == 1) {
                A();
                return;
            } else {
                if (size >= 2) {
                    A();
                    return;
                }
                return;
            }
        }
        if (this.e0 == null) {
            this.e0 = new C8890x5(this.V.b, this.l0, new C8584vx(this));
        }
        C8890x5 c8890x5 = this.e0;
        if (c8890x5 != null) {
            String strT = t(c8890x5);
            C8890x5 c8890x6 = this.e0;
            C6750p52 c6750p52 = (C6750p52) c8890x6.c;
            LinkedHashMap linkedHashMap = c5050ik.a;
            OI2 oi2 = (OI2) linkedHashMap.get(strT);
            if (oi2 == null) {
                oi2 = new OI2(c6750p52, (C3695dg1) c8890x6.d);
                linkedHashMap.put(strT, oi2);
            }
            oi2.c = true;
            C8890x5 c8890x7 = this.e0;
            C6750p52 c6750p53 = (C6750p52) c8890x7.c;
            OI2 oi3 = (OI2) linkedHashMap.get(strT);
            if (oi3 == null) {
                oi3 = new OI2(c6750p53, (C3695dg1) c8890x7.d);
                linkedHashMap.put(strT, oi3);
            }
            oi3.d = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0183  */
    public final void p() {
        ArrayList arrayList;
        Re3.f("closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + AbstractC1329Mu.p(this.n0) + " (error: " + s(this.X) + ")", this.n0 == 6 || this.n0 == 8 || (this.n0 == 7 && this.X != 0));
        if (Build.VERSION.SDK_INT < 29) {
            Integer num = (Integer) this.V.b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            num.getClass();
            if (num.intValue() == 2 && this.X == 0) {
                C9183yA c9183yA = new C9183yA(this.m0);
                this.d0.add(c9183yA);
                B();
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                surfaceTexture.setDefaultBufferSize(640, 480);
                Surface surface = new Surface(surfaceTexture);
                M7 m7 = new M7(15, surface, surfaceTexture);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                HashSet hashSet = new HashSet();
                C2911ak1 c2911ak1G = C2911ak1.g();
                Range range = C8540vm.e;
                ArrayList arrayList2 = new ArrayList();
                C6927pk1 c6927pk1A = C6927pk1.a();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                C0935Iz0 c0935Iz0 = new C0935Iz0(surface);
                W30 w30 = W30.d;
                C8890x5 c8890x5A = C7468rm.a(c0935Iz0);
                c8890x5A.f = w30;
                linkedHashSet.add(c8890x5A.n());
                toString();
                ArrayList arrayList7 = new ArrayList(linkedHashSet);
                ArrayList arrayList8 = new ArrayList(arrayList3);
                ArrayList arrayList9 = new ArrayList(arrayList4);
                ArrayList arrayList10 = new ArrayList(arrayList6);
                ArrayList arrayList11 = new ArrayList(arrayList5);
                ArrayList arrayList12 = new ArrayList(hashSet);
                C7239qv1 c7239qv1E = C7239qv1.e(c2911ak1G);
                ArrayList arrayList13 = new ArrayList(arrayList2);
                C2464Xr2 c2464Xr2 = C2464Xr2.b;
                ArrayMap arrayMap = new ArrayMap();
                Iterator it = c6927pk1A.a.keySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = it;
                    String str = (String) it.next();
                    arrayMap.put(str, c6927pk1A.a.get(str));
                    arrayList10 = arrayList10;
                    it = it2;
                }
                C6750p52 c6750p52 = new C6750p52(arrayList7, arrayList8, arrayList9, arrayList10, arrayList11, new C6504oA(arrayList12, c7239qv1E, 1, range, arrayList13, false, new C2464Xr2(arrayMap), null), null);
                CameraDevice cameraDevice = this.W;
                cameraDevice.getClass();
                c9183yA.i(c6750p52, cameraDevice, this.g0.b()).a(new RunnableC8852wx(this, c9183yA, c0935Iz0, m7, 0), this.Q);
            } else {
                B();
            }
        } else {
            B();
        }
        C9183yA c9183yA2 = this.Y;
        synchronized (c9183yA2.a) {
            try {
                if (c9183yA2.b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(c9183yA2.b);
                    c9183yA2.b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Iterator it4 = ((C6504oA) it3.next()).e.iterator();
                while (it4.hasNext()) {
                    ((AbstractC4839hy) it4.next()).a();
                }
            }
        }
    }

    public final CameraDevice.StateCallback q() {
        ArrayList arrayList = new ArrayList(this.O.b().b().b);
        arrayList.add((C0930Iy) this.f0.f);
        arrayList.add(this.U);
        if (arrayList.isEmpty()) {
            return new C1034Jy();
        }
        return arrayList.size() == 1 ? (CameraDevice.StateCallback) arrayList.get(0) : new C0930Iy(arrayList);
    }

    public final void r() {
        Re3.f(null, this.n0 == 8 || this.n0 == 6);
        Re3.f(null, this.Z.isEmpty());
        this.W = null;
        if (this.n0 == 6) {
            C(1);
            return;
        }
        this.P.a.x(this.a0);
        C(9);
    }

    public final String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.V.a);
    }

    public final boolean v() {
        return this.Z.isEmpty() && this.d0.isEmpty();
    }

    public final C9183yA w() {
        C9183yA c9183yA;
        synchronized (this.j0) {
            c9183yA = new C9183yA(this.m0);
        }
        return c9183yA;
    }

    public final void x(boolean z) {
        C0302Cx c0302Cx = this.U;
        if (!z) {
            c0302Cx.e.O = -1L;
        }
        c0302Cx.a();
        toString();
        C(3);
        try {
            C5913lz c5913lz = this.P;
            c5913lz.a.s(this.V.a, this.Q, q());
        } catch (C4571gy e) {
            e.getMessage();
            toString();
            if (e.O != 10001) {
                return;
            }
            D(1, new C9340yl(7, e), true);
        } catch (SecurityException e2) {
            e2.getMessage();
            toString();
            C(7);
            c0302Cx.b();
        }
    }

    public final void y() {
        Re3.f(null, this.n0 == 4);
        C6482o52 c6482o52B = this.O.b();
        if (!c6482o52B.j || !c6482o52B.i) {
            toString();
            return;
        }
        if (!this.c0.d(this.W.getId(), this.b0.c(this.W.getId()))) {
            int i = this.b0.a;
            toString();
            return;
        }
        HashMap map = new HashMap();
        Collection<C6750p52> collectionC = this.O.c();
        Collection collectionD = this.O.d();
        C0358Dl c0358Dl = AbstractC5065in2.a;
        ArrayList arrayList = new ArrayList(collectionD);
        for (C6750p52 c6750p52 : collectionC) {
            LQ lq = c6750p52.f.b;
            C0358Dl c0358Dl2 = AbstractC5065in2.a;
            if (lq.a(c0358Dl2) && c6750p52.b().size() != 1) {
                String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Integer.valueOf(c6750p52.b().size()));
                break;
            }
            if (c6750p52.f.b.a(c0358Dl2)) {
                int i2 = 0;
                for (C6750p52 c6750p53 : collectionC) {
                    if (((QI2) arrayList.get(i2)).m() == SI2.T) {
                        map.put((SX) c6750p53.b().get(0), 1L);
                    } else if (c6750p53.f.b.a(c0358Dl2)) {
                        map.put((SX) c6750p53.b().get(0), (Long) c6750p53.f.b.h(c0358Dl2));
                    }
                    i2++;
                }
                break;
            }
        }
        C9183yA c9183yA = this.Y;
        synchronized (c9183yA.a) {
            c9183yA.o = map;
        }
        C9183yA c9183yA2 = this.Y;
        C6750p52 c6750p52B = c6482o52B.b();
        CameraDevice cameraDevice = this.W;
        cameraDevice.getClass();
        Z03.a(c9183yA2.i(c6750p52B, cameraDevice, this.g0.b()), new LW1(this, 9), this.Q);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef A[Catch: all -> 0x00cd, LOOP:0: B:46:0x00e9->B:48:0x00ef, LOOP_END, TryCatch #1 {all -> 0x00cd, blocks: (B:37:0x00ba, B:38:0x00c0, B:64:0x0159, B:40:0x00c5, B:42:0x00c9, B:45:0x00d0, B:46:0x00e9, B:48:0x00ef, B:49:0x00fa, B:51:0x0104, B:53:0x0120, B:60:0x0137, B:61:0x013e, B:54:0x0124, B:56:0x0128, B:57:0x0133, B:58:0x0135, B:62:0x013f, B:63:0x0157, B:68:0x0177, B:69:0x0186), top: B:79:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0104 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:37:0x00ba, B:38:0x00c0, B:64:0x0159, B:40:0x00c5, B:42:0x00c9, B:45:0x00d0, B:46:0x00e9, B:48:0x00ef, B:49:0x00fa, B:51:0x0104, B:53:0x0120, B:60:0x0137, B:61:0x013e, B:54:0x0124, B:56:0x0128, B:57:0x0133, B:58:0x0135, B:62:0x013f, B:63:0x0157, B:68:0x0177, B:69:0x0186), top: B:79:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0120 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:37:0x00ba, B:38:0x00c0, B:64:0x0159, B:40:0x00c5, B:42:0x00c9, B:45:0x00d0, B:46:0x00e9, B:48:0x00ef, B:49:0x00fa, B:51:0x0104, B:53:0x0120, B:60:0x0137, B:61:0x013e, B:54:0x0124, B:56:0x0128, B:57:0x0133, B:58:0x0135, B:62:0x013f, B:63:0x0157, B:68:0x0177, B:69:0x0186), top: B:79:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:37:0x00ba, B:38:0x00c0, B:64:0x0159, B:40:0x00c5, B:42:0x00c9, B:45:0x00d0, B:46:0x00e9, B:48:0x00ef, B:49:0x00fa, B:51:0x0104, B:53:0x0120, B:60:0x0137, B:61:0x013e, B:54:0x0124, B:56:0x0128, B:57:0x0133, B:58:0x0135, B:62:0x013f, B:63:0x0157, B:68:0x0177, B:69:0x0186), top: B:79:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0128 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:37:0x00ba, B:38:0x00c0, B:64:0x0159, B:40:0x00c5, B:42:0x00c9, B:45:0x00d0, B:46:0x00e9, B:48:0x00ef, B:49:0x00fa, B:51:0x0104, B:53:0x0120, B:60:0x0137, B:61:0x013e, B:54:0x0124, B:56:0x0128, B:57:0x0133, B:58:0x0135, B:62:0x013f, B:63:0x0157, B:68:0x0177, B:69:0x0186), top: B:79:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0137 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:37:0x00ba, B:38:0x00c0, B:64:0x0159, B:40:0x00c5, B:42:0x00c9, B:45:0x00d0, B:46:0x00e9, B:48:0x00ef, B:49:0x00fa, B:51:0x0104, B:53:0x0120, B:60:0x0137, B:61:0x013e, B:54:0x0124, B:56:0x0128, B:57:0x0133, B:58:0x0135, B:62:0x013f, B:63:0x0157, B:68:0x0177, B:69:0x0186), top: B:79:0x00ba }] */
    public final InterfaceFutureC7364rO0 z(C9183yA c9183yA) {
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        synchronized (c9183yA.a) {
            int iC = AbstractC0094Ax.C(c9183yA.l);
            if (iC == 0) {
                throw new IllegalStateException("close() should not be possible in state: ".concat(AbstractC1329Mu.s(c9183yA.l)));
            }
            if (iC == 1) {
                c9183yA.l = 8;
            } else if (iC == 2) {
                Re3.e(c9183yA.e, "The Opener shouldn't null in state:".concat(AbstractC1329Mu.s(c9183yA.l)));
                ((C2668Zq2) c9183yA.e.P).p();
                c9183yA.l = 8;
            } else if (iC == 3) {
                Re3.e(c9183yA.e, "The Opener shouldn't null in state:".concat(AbstractC1329Mu.s(c9183yA.l)));
                ((C2668Zq2) c9183yA.e.P).p();
                c9183yA.l = 6;
                c9183yA.g = null;
            } else if (iC == 4) {
                if (c9183yA.g != null) {
                    C1138Ky c1138Ky = c9183yA.i;
                    c1138Ky.getClass();
                    List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c1138Ky.a));
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = listUnmodifiableList.iterator();
                    while (it3.hasNext()) {
                        AbstractC9355yo2.m(it3.next());
                        arrayList2.add(null);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it4 = arrayList2.iterator();
                    if (it4.hasNext()) {
                        AbstractC9355yo2.m(it4.next());
                        throw null;
                    }
                    if (!arrayList3.isEmpty()) {
                        try {
                            c9183yA.f(c9183yA.k(arrayList3));
                        } catch (IllegalStateException unused) {
                        }
                    }
                }
                Re3.e(c9183yA.e, "The Opener shouldn't null in state:".concat(AbstractC1329Mu.s(c9183yA.l)));
                ((C2668Zq2) c9183yA.e.P).p();
                c9183yA.l = 6;
                c9183yA.g = null;
            }
        }
        synchronized (c9183yA.a) {
            try {
                switch (AbstractC0094Ax.C(c9183yA.l)) {
                    case 0:
                        throw new IllegalStateException("release() should not be possible in state: ".concat(AbstractC1329Mu.s(c9183yA.l)));
                    case 1:
                        c9183yA.l = 8;
                        interfaceFutureC7364rO0 = C0831Hz0.Q;
                        break;
                    case 2:
                        Re3.e(c9183yA.e, "The Opener shouldn't null in state:".concat(AbstractC1329Mu.s(c9183yA.l)));
                        ((C2668Zq2) c9183yA.e.P).p();
                        c9183yA.l = 8;
                        interfaceFutureC7364rO0 = C0831Hz0.Q;
                        break;
                    case 3:
                        C1138Ky c1138Ky2 = c9183yA.i;
                        c1138Ky2.getClass();
                        List listUnmodifiableList2 = Collections.unmodifiableList(new ArrayList(c1138Ky2.a));
                        arrayList = new ArrayList();
                        it = listUnmodifiableList2.iterator();
                        while (it.hasNext()) {
                            AbstractC9355yo2.m(it.next());
                            arrayList.add(null);
                        }
                        it2 = arrayList.iterator();
                        if (!it2.hasNext()) {
                            AbstractC9355yo2.m(it2.next());
                            throw null;
                        }
                        c9183yA.l = 7;
                        Re3.e(c9183yA.e, "The Opener shouldn't null in state:".concat(AbstractC1329Mu.s(7)));
                        if (((C2668Zq2) c9183yA.e.P).p()) {
                            if (c9183yA.m == null) {
                                c9183yA.m = Kf3.i(new C8111uA(c9183yA));
                            }
                            interfaceFutureC7364rO0 = c9183yA.m;
                        } else {
                            c9183yA.b();
                            interfaceFutureC7364rO0 = C0831Hz0.Q;
                        }
                        break;
                    case 4:
                    case 5:
                        C2668Zq2 c2668Zq2 = c9183yA.f;
                        if (c2668Zq2 != null) {
                            c2668Zq2.i();
                        }
                        C1138Ky c1138Ky3 = c9183yA.i;
                        c1138Ky3.getClass();
                        List listUnmodifiableList3 = Collections.unmodifiableList(new ArrayList(c1138Ky3.a));
                        arrayList = new ArrayList();
                        it = listUnmodifiableList3.iterator();
                        while (it.hasNext()) {
                            AbstractC9355yo2.m(it.next());
                            arrayList.add(null);
                        }
                        it2 = arrayList.iterator();
                        if (!it2.hasNext()) {
                            AbstractC9355yo2.m(it2.next());
                            throw null;
                        }
                        c9183yA.l = 7;
                        Re3.e(c9183yA.e, "The Opener shouldn't null in state:".concat(AbstractC1329Mu.s(7)));
                        if (((C2668Zq2) c9183yA.e.P).p()) {
                            if (c9183yA.m == null) {
                                c9183yA.m = Kf3.i(new C8111uA(c9183yA));
                            }
                            interfaceFutureC7364rO0 = c9183yA.m;
                        } else {
                            c9183yA.b();
                            interfaceFutureC7364rO0 = C0831Hz0.Q;
                        }
                        break;
                        break;
                    case 6:
                        if (c9183yA.m == null) {
                            c9183yA.m = Kf3.i(new C8111uA(c9183yA));
                        }
                        interfaceFutureC7364rO0 = c9183yA.m;
                        break;
                    default:
                        interfaceFutureC7364rO0 = C0831Hz0.Q;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC1329Mu.m(this.n0);
        toString();
        this.Z.put(c9183yA, interfaceFutureC7364rO0);
        Z03.a(interfaceFutureC7364rO0, new AW2(3, this, c9183yA), AbstractC3162bg3.b());
        return interfaceFutureC7364rO0;
    }
}
