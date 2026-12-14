package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ImageReader;
import android.os.Looper;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.security.crypto.MasterKey;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: zw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9653zw0 extends NI2 {
    public static final C9117xw0 v = new C9117xw0();
    public final int m;
    public final AtomicReference n;
    public final int o;
    public final int p;
    public Rational q;
    public C5946m52 r;
    public C4561gv1 s;
    public C2944as2 t;
    public final LS1 u;

    public C9653zw0(C0091Aw0 c0091Aw0) {
        super(c0091Aw0);
        this.n = new AtomicReference(null);
        this.p = -1;
        this.q = null;
        this.u = new LS1(this);
        C0091Aw0 c0091Aw1 = (C0091Aw0) this.f;
        C0358Dl c0358Dl = C0091Aw0.P;
        if (c0091Aw1.a(c0358Dl)) {
            this.m = ((Integer) c0091Aw1.h(c0358Dl)).intValue();
        } else {
            this.m = 1;
        }
        this.o = ((Integer) c0091Aw1.d(C0091Aw0.V, 0)).intValue();
    }

    public static boolean F(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void C(boolean z) {
        C2944as2 c2944as2;
        AbstractC3672db3.d();
        C4561gv1 c4561gv1 = this.s;
        if (c4561gv1 != null) {
            c4561gv1.g();
            this.s = null;
        }
        if (z || (c2944as2 = this.t) == null) {
            return;
        }
        c2944as2.a();
        this.t = null;
    }

    public final C5946m52 D(String str, C0091Aw0 c0091Aw0, C8540vm c8540vm) {
        boolean z;
        Object c0206Bz;
        InterfaceC1654Px0 interfaceC1654Px0;
        AbstractC3672db3.d();
        Objects.toString(c8540vm);
        Size size = c8540vm.a;
        InterfaceC1657Py interfaceC1657PyC = c();
        Objects.requireNonNull(interfaceC1657PyC);
        if (interfaceC1657PyC.g()) {
            G();
            z = false;
        } else {
            z = true;
        }
        if (this.s != null) {
            Re3.f(null, z);
            this.s.g();
        }
        C4561gv1 c4561gv1 = new C4561gv1();
        AbstractC3672db3.d();
        c4561gv1.a = c0091Aw0;
        C0926Ix c0926Ix = (C0926Ix) c0091Aw0.d(QI2.G, null);
        if (c0926Ix == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) c0091Aw0.d(InterfaceC1960Sv2.A, c0091Aw0.toString())));
        }
        C6236nA c6236nA = new C6236nA();
        c0926Ix.a(c0091Aw0, c6236nA);
        c4561gv1.b = c6236nA.d();
        final C8890x5 c8890x5 = new C8890x5(6);
        c4561gv1.c = c8890x5;
        final AW2 aw2 = new AW2(16);
        c4561gv1.d = aw2;
        Executor executor = (Executor) c0091Aw0.d(JD0.w, AbstractC3162bg3.e());
        Objects.requireNonNull(executor);
        C7889tL1 c7889tL1 = new C7889tL1(executor);
        c4561gv1.e = c7889tL1;
        int iO = c0091Aw0.o();
        Integer num = (Integer) c0091Aw0.d(C0091Aw0.S, null);
        int iIntValue = num != null ? num.intValue() : MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        AbstractC9355yo2.m(c0091Aw0.d(C0091Aw0.T, null));
        C8082u40 c8082u40 = new C8082u40();
        C8082u40 c8082u41 = new C8082u40();
        C0046Al c0046Al = new C0046Al(size, iO, iIntValue, z, c8082u40, c8082u41);
        c4561gv1.f = c0046Al;
        Re3.f("CaptureNode does not support recreation yet.", ((C0046Al) c8890x5.f) == null && ((C7937tX1) c8890x5.d) == null);
        c8890x5.f = c0046Al;
        if (!z) {
            C2415Xf1 c2415Xf1 = new C2415Xf1(size.getWidth(), size.getHeight(), iO, 4);
            c0046Al.a = c2415Xf1.P;
            final int i = 0;
            c0206Bz = new InterfaceC7379rS() { // from class: qA
                @Override // defpackage.InterfaceC7379rS
                public final void a(Object obj) {
                    switch (i) {
                        case 0:
                            c8890x5.C((C8157uL1) obj);
                            break;
                        default:
                            c8890x5.G((C0195Bw0) obj);
                            break;
                    }
                }
            };
            interfaceC1654Px0 = c2415Xf1;
        } else {
            NY ny = new NY(new C7416rb(ImageReader.newInstance(size.getWidth(), size.getHeight(), iO, 4)));
            c0206Bz = new C0206Bz(1, c8890x5, ny);
            interfaceC1654Px0 = ny;
        }
        Surface surfaceC = interfaceC1654Px0.c();
        Objects.requireNonNull(surfaceC);
        Re3.f("The surface is already set.", c0046Al.b == null);
        c0046Al.b = new C0935Iz0(surfaceC, size, iO);
        c8890x5.d = new C7937tX1(interfaceC1654Px0);
        interfaceC1654Px0.n(new O2(c8890x5, 9), AbstractC3162bg3.g());
        c8082u40.b = c0206Bz;
        final int i2 = 1;
        c8082u41.b = new InterfaceC7379rS() { // from class: qA
            @Override // defpackage.InterfaceC7379rS
            public final void a(Object obj) {
                switch (i2) {
                    case 0:
                        c8890x5.C((C8157uL1) obj);
                        break;
                    default:
                        c8890x5.G((C0195Bw0) obj);
                        break;
                }
            }
        };
        C8082u40 c8082u42 = new C8082u40();
        C8082u40 c8082u43 = new C8082u40();
        c8890x5.e = new C0150Bl(c8082u42, c8082u43, iO, iIntValue);
        final int i3 = 0;
        c8082u42.b = new InterfaceC7379rS() { // from class: Ia2
            @Override // defpackage.InterfaceC7379rS
            public final void a(Object obj) {
                switch (i3) {
                    case 0:
                        InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) obj;
                        AW2 aw3 = aw2;
                        aw3.getClass();
                        AbstractC3672db3.d();
                        Re3.f(null, ((C8157uL1) aw3.P) != null);
                        Object obj2 = interfaceC1446Nx0.p().c().a.get(((C8157uL1) aw3.P).g);
                        Objects.requireNonNull(obj2);
                        Re3.f(null, ((Integer) obj2).intValue() == ((Integer) ((C8157uL1) aw3.P).h.get(0)).intValue());
                        ((C5058im) aw3.Q).a.a(new C5325jm((C8157uL1) aw3.P, interfaceC1446Nx0));
                        aw3.P = null;
                        break;
                    default:
                        C8157uL1 c8157uL1 = (C8157uL1) obj;
                        AW2 aw4 = aw2;
                        aw4.getClass();
                        AbstractC3672db3.d();
                        Re3.f("Cannot handle multi-image capture.", c8157uL1.h.size() == 1);
                        Re3.f("Already has an existing request.", ((C8157uL1) aw4.P) == null);
                        aw4.P = c8157uL1;
                        Z03.a(c8157uL1.i, new C7131qW2(aw4, c8157uL1, false, 14), AbstractC3162bg3.b());
                        break;
                }
            }
        };
        final int i4 = 1;
        c8082u43.b = new InterfaceC7379rS() { // from class: Ia2
            @Override // defpackage.InterfaceC7379rS
            public final void a(Object obj) {
                switch (i4) {
                    case 0:
                        InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) obj;
                        AW2 aw3 = aw2;
                        aw3.getClass();
                        AbstractC3672db3.d();
                        Re3.f(null, ((C8157uL1) aw3.P) != null);
                        Object obj2 = interfaceC1446Nx0.p().c().a.get(((C8157uL1) aw3.P).g);
                        Objects.requireNonNull(obj2);
                        Re3.f(null, ((Integer) obj2).intValue() == ((Integer) ((C8157uL1) aw3.P).h.get(0)).intValue());
                        ((C5058im) aw3.Q).a.a(new C5325jm((C8157uL1) aw3.P, interfaceC1446Nx0));
                        aw3.P = null;
                        break;
                    default:
                        C8157uL1 c8157uL1 = (C8157uL1) obj;
                        AW2 aw4 = aw2;
                        aw4.getClass();
                        AbstractC3672db3.d();
                        Re3.f("Cannot handle multi-image capture.", c8157uL1.h.size() == 1);
                        Re3.f("Already has an existing request.", ((C8157uL1) aw4.P) == null);
                        aw4.P = c8157uL1;
                        Z03.a(c8157uL1.i, new C7131qW2(aw4, c8157uL1, false, 14), AbstractC3162bg3.b());
                        break;
                }
            }
        };
        C8082u40 c8082u44 = new C8082u40();
        C5058im c5058im = new C5058im(c8082u44, iO, iIntValue);
        aw2.Q = c5058im;
        c7889tL1.b = c5058im;
        c8082u44.b = new C2281Vy(c7889tL1, 1);
        c7889tL1.c = new GD0(8);
        c7889tL1.d = new C6666om0(c7889tL1.j, 23);
        c7889tL1.g = new C7057qE0(0);
        c7889tL1.e = new Rg3(20);
        c7889tL1.f = new C7324rE0();
        c7889tL1.h = new C8128uE0();
        if (iO == 35 || c7889tL1.k) {
            c7889tL1.i = new C7592sE0();
        }
        this.s = c4561gv1;
        if (this.t == null) {
            this.t = new C2944as2(this.u);
        }
        C2944as2 c2944as2 = this.t;
        C4561gv1 c4561gv2 = this.s;
        c2944as2.getClass();
        AbstractC3672db3.d();
        c2944as2.Q = c4561gv2;
        c4561gv2.getClass();
        AbstractC3672db3.d();
        C8890x5 c8890x6 = (C8890x5) c4561gv2.c;
        c8890x6.getClass();
        AbstractC3672db3.d();
        Re3.f("The ImageReader is not initialized.", ((C7937tX1) c8890x6.d) != null);
        C7937tX1 c7937tX1 = (C7937tX1) c8890x6.d;
        synchronized (c7937tX1.O) {
            c7937tX1.T = c2944as2;
        }
        C4561gv1 c4561gv3 = this.s;
        C5946m52 c5946m52E = C5946m52.e((C0091Aw0) c4561gv3.a, c8540vm.a);
        C0935Iz0 c0935Iz0 = ((C0046Al) c4561gv3.f).b;
        Objects.requireNonNull(c0935Iz0);
        W30 w30 = W30.d;
        C8890x5 c8890x5A = C7468rm.a(c0935Iz0);
        c8890x5A.f = w30;
        c5946m52E.a.add(c8890x5A.n());
        if (this.m == 2) {
            d().n(c5946m52E);
        }
        LQ lq = c8540vm.d;
        if (lq != null) {
            c5946m52E.b.c(lq);
        }
        c5946m52E.a(new C4832hw0(this, str, c0091Aw0, c8540vm, 1));
        return c5946m52E;
    }

    public final int E() {
        int iIntValue;
        synchronized (this.n) {
            iIntValue = this.p;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((C0091Aw0) this.f).d(C0091Aw0.Q, 2)).intValue();
            }
        }
        return iIntValue;
    }

    public final void G() {
        if (c() == null) {
            return;
        }
        AbstractC9355yo2.m(c().m().d(InterfaceC9392yy.c, null));
    }

    public final void H(C6956pr2 c6956pr2, Executor executor, InterfaceC9385yw0 interfaceC9385yw0) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            AbstractC3162bg3.g().execute(new RunnableC8852wx(this, c6956pr2, executor, interfaceC9385yw0, 6));
        } else {
            J(executor, null, interfaceC9385yw0, c6956pr2);
        }
    }

    public final void I(Executor executor, AbstractC3424cf3 abstractC3424cf3) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            AbstractC3162bg3.g().execute(new RunnableC3524d3(this, executor, abstractC3424cf3, 15));
        } else {
            J(executor, abstractC3424cf3, null, null);
        }
    }

    public final void J(Executor executor, AbstractC3424cf3 abstractC3424cf3, InterfaceC9385yw0 interfaceC9385yw0, C6956pr2 c6956pr2) {
        Rect rect;
        int iRound;
        int i;
        int i2;
        int i3;
        int iIntValue;
        AbstractC3672db3.d();
        InterfaceC1657Py interfaceC1657PyC = c();
        Rect rect2 = null;
        if (interfaceC1657PyC == null) {
            C0195Bw0 c0195Bw0 = new C0195Bw0(4, "Not bound to a valid Camera [" + this + "]", null);
            if (abstractC3424cf3 != null) {
                abstractC3424cf3.h(c0195Bw0);
                return;
            } else {
                if (interfaceC9385yw0 == null) {
                    throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
                }
                interfaceC9385yw0.g(c0195Bw0);
                return;
            }
        }
        C2944as2 c2944as2 = this.t;
        Objects.requireNonNull(c2944as2);
        Rect rect3 = this.i;
        C8540vm c8540vm = this.g;
        Size size = c8540vm != null ? c8540vm.a : null;
        Objects.requireNonNull(size);
        if (rect3 != null) {
            rect = rect3;
        } else {
            Rational rational = this.q;
            if (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) {
                rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
            } else {
                InterfaceC1657Py interfaceC1657PyC2 = c();
                Objects.requireNonNull(interfaceC1657PyC2);
                int iH = h(interfaceC1657PyC2, false);
                Rational rational2 = new Rational(this.q.getDenominator(), this.q.getNumerator());
                if (!CE2.c(iH)) {
                    rational2 = this.q;
                }
                if (rational2 != null && rational2.floatValue() > 0.0f && !rational2.isNaN()) {
                    int width = size.getWidth();
                    int height = size.getHeight();
                    float f = width;
                    float f2 = height;
                    float f3 = f / f2;
                    int numerator = rational2.getNumerator();
                    int denominator = rational2.getDenominator();
                    if (rational2.floatValue() > f3) {
                        int iRound2 = Math.round((f / numerator) * denominator);
                        i3 = (height - iRound2) / 2;
                        i2 = iRound2;
                        iRound = width;
                        i = 0;
                    } else {
                        iRound = Math.round((f2 / denominator) * numerator);
                        i = (width - iRound) / 2;
                        i2 = height;
                        i3 = 0;
                    }
                    rect2 = new Rect(i, i3, iRound + i, i2 + i3);
                }
                Objects.requireNonNull(rect2);
            }
            rect = rect2;
        }
        Matrix matrix = this.j;
        int iH2 = h(interfaceC1657PyC, false);
        C0091Aw0 c0091Aw0 = (C0091Aw0) this.f;
        C0358Dl c0358Dl = C0091Aw0.W;
        if (c0091Aw0.a(c0358Dl)) {
            iIntValue = ((Integer) c0091Aw0.h(c0358Dl)).intValue();
        } else {
            int i4 = this.m;
            if (i4 == 0) {
                iIntValue = 100;
            } else {
                if (i4 != 1 && i4 != 2) {
                    throw new IllegalStateException(AbstractC1329Mu.g("CaptureMode ", i4, " is invalid"));
                }
                iIntValue = 95;
            }
        }
        int i5 = iIntValue;
        List listUnmodifiableList = Collections.unmodifiableList(this.r.f);
        Re3.b("onDiskCallback and outputFileOptions should be both null or both non-null.", (interfaceC9385yw0 == null) == (c6956pr2 == null));
        Re3.b("One and only one on-disk or in-memory callback should be present.", (interfaceC9385yw0 == null) ^ (abstractC3424cf3 == null));
        C0466Em c0466Em = new C0466Em(executor, abstractC3424cf3, interfaceC9385yw0, c6956pr2, rect, matrix, iH2, i5, this.m, listUnmodifiableList);
        AbstractC3672db3.d();
        c2944as2.O.offer(c0466Em);
        c2944as2.b();
    }

    public final void K() {
        synchronized (this.n) {
            try {
                if (this.n.get() != null) {
                    return;
                }
                d().k(E());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.NI2
    public final QI2 f(boolean z, TI2 ti2) {
        v.getClass();
        C0091Aw0 c0091Aw0 = C9117xw0.a;
        LQ lqA = ti2.a(c0091Aw0.m(), this.m);
        if (z) {
            lqA = LQ.x(lqA, c0091Aw0);
        }
        if (lqA == null) {
            return null;
        }
        return new C0091Aw0(C7239qv1.e(((C8849ww0) j(lqA)).b));
    }

    @Override // defpackage.NI2
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // defpackage.NI2
    public final PI2 j(LQ lq) {
        return new C8849ww0(C2911ak1.i(lq), 0);
    }

    @Override // defpackage.NI2
    public final void q() {
        Re3.e(c(), "Attached camera cannot be null");
    }

    @Override // defpackage.NI2
    public final void r() {
        K();
    }

    @Override // defpackage.NI2
    public final QI2 s(InterfaceC1449Ny interfaceC1449Ny, PI2 pi2) {
        Object objH;
        Object objH2;
        if (interfaceC1449Ny.l().c(InterfaceC0037Ai2.class)) {
            Boolean bool = Boolean.FALSE;
            LQ lqA = pi2.a();
            C0358Dl c0358Dl = C0091Aw0.U;
            Object objH3 = Boolean.TRUE;
            C7239qv1 c7239qv1 = (C7239qv1) lqA;
            c7239qv1.getClass();
            try {
                objH3 = c7239qv1.h(c0358Dl);
            } catch (IllegalArgumentException unused) {
            }
            if (!bool.equals(objH3)) {
                ((C2911ak1) pi2.a()).p(C0091Aw0.U, Boolean.TRUE);
            }
        }
        LQ lqA2 = pi2.a();
        Boolean bool2 = Boolean.TRUE;
        C0358Dl c0358Dl2 = C0091Aw0.U;
        Object objH4 = Boolean.FALSE;
        C7239qv1 c7239qv2 = (C7239qv1) lqA2;
        c7239qv2.getClass();
        try {
            objH4 = c7239qv2.h(c0358Dl2);
        } catch (IllegalArgumentException unused2) {
        }
        Object objH5 = null;
        boolean z = false;
        if (bool2.equals(objH4)) {
            G();
            try {
                objH2 = c7239qv2.h(C0091Aw0.S);
            } catch (IllegalArgumentException unused3) {
                objH2 = null;
            }
            Integer num = (Integer) objH2;
            z = num == null || num.intValue() == 256;
            if (!z) {
                ((C2911ak1) lqA2).p(C0091Aw0.U, Boolean.FALSE);
            }
        }
        LQ lqA3 = pi2.a();
        C0358Dl c0358Dl3 = C0091Aw0.S;
        C7239qv1 c7239qv3 = (C7239qv1) lqA3;
        c7239qv3.getClass();
        try {
            objH = c7239qv3.h(c0358Dl3);
        } catch (IllegalArgumentException unused4) {
            objH = null;
        }
        Integer num2 = (Integer) objH;
        if (num2 != null) {
            G();
            ((C2911ak1) pi2.a()).p(InterfaceC9657zx0.k, Integer.valueOf(z ? 35 : num2.intValue()));
        } else if (z) {
            ((C2911ak1) pi2.a()).p(InterfaceC9657zx0.k, 35);
        } else {
            LQ lqA4 = pi2.a();
            C0358Dl c0358Dl4 = InterfaceC0199Bx0.t;
            C7239qv1 c7239qv4 = (C7239qv1) lqA4;
            c7239qv4.getClass();
            try {
                objH5 = c7239qv4.h(c0358Dl4);
            } catch (IllegalArgumentException unused5) {
            }
            List list = (List) objH5;
            if (list == null) {
                ((C2911ak1) pi2.a()).p(InterfaceC9657zx0.k, Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
            } else if (F(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, list)) {
                ((C2911ak1) pi2.a()).p(InterfaceC9657zx0.k, Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
            } else if (F(35, list)) {
                ((C2911ak1) pi2.a()).p(InterfaceC9657zx0.k, 35);
            }
        }
        return pi2.b();
    }

    public final String toString() {
        return "ImageCapture:".concat(g());
    }

    @Override // defpackage.NI2
    public final void u() {
        C2944as2 c2944as2 = this.t;
        if (c2944as2 != null) {
            c2944as2.a();
        }
    }

    @Override // defpackage.NI2
    public final C8540vm v(LQ lq) {
        this.r.b(lq);
        B(this.r.d());
        C5410k52 c5410k52A = this.g.a();
        c5410k52A.R = lq;
        return c5410k52A.e();
    }

    @Override // defpackage.NI2
    public final C8540vm w(C8540vm c8540vm) {
        C5946m52 c5946m52D = D(e(), (C0091Aw0) this.f, c8540vm);
        this.r = c5946m52D;
        B(c5946m52D.d());
        n();
        return c8540vm;
    }

    @Override // defpackage.NI2
    public final void x() {
        C2944as2 c2944as2 = this.t;
        if (c2944as2 != null) {
            c2944as2.a();
        }
        C(false);
    }
}
