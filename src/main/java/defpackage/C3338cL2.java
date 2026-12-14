package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: cL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3338cL2 extends NI2 {
    public static final boolean A;
    public static final boolean B;
    public static final C3071bL2 z = new C3071bL2();
    public SX m;
    public C8555vp2 n;
    public C8272um o;
    public C5946m52 p;
    public C4031ex q;
    public C1105Kp2 r;
    public int s;
    public C2231Vl1 t;
    public InterfaceC4677hL2 u;
    public Rect v;
    public int w;
    public boolean x;
    public final YK2 y;

    static {
        boolean z2;
        KA ka = BZ.a;
        boolean z3 = ka.d(PK1.class) != null;
        boolean z4 = ka.d(JK1.class) != null;
        boolean z5 = ka.d(C0403Dw0.class) != null;
        Iterator it = ka.e(InterfaceC6551oL2.class).iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            } else if (((InterfaceC6551oL2) it.next()).b()) {
                z2 = true;
                break;
            }
        }
        boolean z6 = BZ.a.d(W80.class) != null;
        B = z3 || z4 || z5;
        A = z4 || z5 || z2 || z6;
    }

    public C3338cL2(C3606dL2 c3606dL2) {
        super(c3606dL2);
        this.o = C8272um.d;
        this.p = new C5946m52();
        this.q = null;
        this.s = 3;
        this.x = false;
        this.y = new YK2(this);
    }

    public static void C(HashSet hashSet, int i, int i2, Size size, InterfaceC4677hL2 interfaceC4677hL2) {
        if (i > size.getWidth() || i2 > size.getHeight()) {
            return;
        }
        try {
            hashSet.add(new Size(i, ((Integer) interfaceC4677hL2.g(i).clamp(Integer.valueOf(i2))).intValue()));
        } catch (IllegalArgumentException unused) {
        }
        try {
            hashSet.add(new Size(((Integer) interfaceC4677hL2.d(i2).clamp(Integer.valueOf(i))).intValue(), i2));
        } catch (IllegalArgumentException unused2) {
        }
    }

    public static int D(boolean z2, int i, int i2, Range range) {
        int i3 = i % i2;
        if (i3 != 0) {
            i = z2 ? i - i3 : i + (i2 - i3);
        }
        return ((Integer) range.clamp(Integer.valueOf(i))).intValue();
    }

    public static C3338cL2 K(VO1 vo1) {
        C7575sA c7575sA = new C7575sA(vo1);
        SI2 si2 = SI2.R;
        C0358Dl c0358Dl = QI2.M;
        C2911ak1 c2911ak1 = c7575sA.b;
        c2911ak1.p(c0358Dl, si2);
        return new C3338cL2(new C3606dL2(C7239qv1.e(c2911ak1)));
    }

    public final void E(C5946m52 c5946m52, C8272um c8272um, C8540vm c8540vm) {
        boolean z2 = c8272um.a == -1;
        boolean z3 = c8272um.b == 1;
        if (z2 && z3) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        c5946m52.a.clear();
        c5946m52.b.a.clear();
        W30 w30 = c8540vm.b;
        if (!z2) {
            if (z3) {
                c5946m52.c(this.m, w30);
            } else {
                C8890x5 c8890x5A = C7468rm.a(this.m);
                if (w30 == null) {
                    throw new NullPointerException("Null dynamicRange");
                }
                c8890x5A.f = w30;
                c5946m52.a.add(c8890x5A.n());
            }
        }
        C4031ex c4031ex = this.q;
        if (c4031ex != null) {
            c4031ex.cancel(false);
        }
        C4031ex c4031exI = Kf3.i(new C1445Nx(16, this, c5946m52));
        this.q = c4031exI;
        Z03.a(c4031exI, new C7416rb(this, c4031exI, z3), AbstractC3162bg3.g());
    }

    public final void F() {
        AbstractC3672db3.d();
        SX sx = this.m;
        if (sx != null) {
            sx.a();
            this.m = null;
        }
        C2231Vl1 c2231Vl1 = this.t;
        if (c2231Vl1 != null) {
            c2231Vl1.w();
            this.t = null;
        }
        C8555vp2 c8555vp2 = this.n;
        if (c8555vp2 != null) {
            AbstractC3672db3.d();
            c8555vp2.d();
            c8555vp2.o = true;
            this.n = null;
        }
        this.u = null;
        this.v = null;
        this.r = null;
        this.o = C8272um.d;
        this.w = 0;
        this.x = false;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0324  */
    /* JADX WARN: Code duplicated, block: B:120:0x033a  */
    /* JADX WARN: Code duplicated, block: B:122:0x033e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0348  */
    /* JADX WARN: Code duplicated, block: B:125:0x034a  */
    /* JADX WARN: Code duplicated, block: B:131:0x036d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0387  */
    /* JADX WARN: Code duplicated, block: B:135:0x041f  */
    /* JADX WARN: Code duplicated, block: B:138:0x046b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0472  */
    /* JADX WARN: Code duplicated, block: B:143:0x0476  */
    /* JADX WARN: Code duplicated, block: B:145:0x047e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0261  */
    /* JADX WARN: Code duplicated, block: B:81:0x0288  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:90:0x02c8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C5946m52 G(String str, C3606dL2 c3606dL2, C8540vm c8540vm) {
        Object obj;
        W30 w30;
        InterfaceC8015to2 c4141fL2;
        InterfaceC1075Ki0 interfaceC1075Ki0;
        Size size;
        InterfaceC4677hL2 c5211jL2;
        Range range;
        String str2;
        int i;
        C0258Cm c0258Cm;
        boolean z2;
        Rect rect;
        Size size2;
        C2231Vl1 c2231Vl1;
        int iD;
        C5410k52 c5410k52A;
        boolean z3;
        boolean z4;
        C6236nA c6236nA;
        LQ lq;
        AbstractC3672db3.d();
        InterfaceC1657Py interfaceC1657PyC = c();
        interfaceC1657PyC.getClass();
        Size size3 = c8540vm.a;
        RunnableC1963Sw1 runnableC1963Sw1 = new RunnableC1963Sw1(this, 20);
        Range range2 = C8540vm.e;
        Range range3 = c8540vm.c;
        Range range4 = Objects.equals(range3, range2) ? C3071bL2.b : range3;
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0A = H().e().a();
        if (interfaceFutureC7364rO0A.isDone()) {
            try {
                obj = interfaceFutureC7364rO0A.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } else {
            obj = null;
        }
        C2645Zl c2645Zl = (C2645Zl) obj;
        Objects.requireNonNull(c2645Zl);
        WK2 wk2D = H().d(interfaceC1657PyC.h());
        InterfaceC1075Ki0 interfaceC1075Ki1 = (InterfaceC1075Ki0) c3606dL2.h(C3606dL2.Q);
        Objects.requireNonNull(interfaceC1075Ki1);
        InterfaceC4677hL2 interfaceC4677hL2 = this.u;
        W30 w31 = c8540vm.b;
        if (interfaceC4677hL2 != null) {
            c5211jL2 = interfaceC4677hL2;
            w30 = w31;
        } else {
            C1297Mm c1297MmB = wk2D.b(size3, w31);
            C1090Km c1090KmB = AbstractC3873eL2.b(c2645Zl, w31, c1297MmB);
            C1194Lm c1194Lm = c2645Zl.a;
            C0878Il c0878Il = c1090KmB.c;
            if (c0878Il != null) {
                w30 = w31;
                interfaceC1075Ki0 = interfaceC1075Ki1;
                c4141fL2 = new C4523gm(c1090KmB.a, 1, c1194Lm, size3, c0878Il, w30, range4);
            } else {
                w30 = w31;
                interfaceC1075Ki0 = interfaceC1075Ki1;
                c4141fL2 = new C4141fL2(c1090KmB.a, 1, c1194Lm, size3, w30, range4);
            }
            InterfaceC4677hL2 interfaceC4677hL3 = (InterfaceC4677hL2) interfaceC1075Ki0.apply((C0882Im) c4141fL2.get());
            if (interfaceC4677hL3 == null) {
                c5211jL2 = null;
            } else {
                if (c1297MmB != null) {
                    C0878Il c0878Il2 = c1297MmB.f;
                    size = new Size(c0878Il2.e, c0878Il2.f);
                } else {
                    size = null;
                }
                if (interfaceC4677hL3 instanceof C5211jL2) {
                    c5211jL2 = interfaceC4677hL3;
                } else {
                    if (BZ.a.d(C5285jd1.class) == null) {
                        if (size == null || interfaceC4677hL3.l(size.getWidth(), size.getHeight())) {
                            c5211jL2 = interfaceC4677hL3;
                        } else {
                            Range rangeI = interfaceC4677hL3.i();
                            Range rangeO = interfaceC4677hL3.o();
                            size.toString();
                            Objects.toString(rangeI);
                            Objects.toString(rangeO);
                        }
                    }
                    c5211jL2 = new C5211jL2(interfaceC4677hL3, size);
                }
                this.u = c5211jL2;
            }
        }
        int iH = h(interfaceC1657PyC, l(interfaceC1657PyC));
        C0258Cm c0258Cm2 = this.o.c;
        if (c0258Cm2 != null) {
            int i2 = iH - c0258Cm2.b;
            RectF rectF = CE2.a;
            iH = ((i2 % 360) + 360) % 360;
        }
        this.w = iH;
        Rect rect2 = this.i;
        if (rect2 == null) {
            rect2 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
        }
        if (c5211jL2 != null && !c5211jL2.l(rect2.width(), rect2.height())) {
            String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", CE2.e(rect2), Integer.valueOf(c5211jL2.a()), Integer.valueOf(c5211jL2.h()), c5211jL2.i(), c5211jL2.o());
            int iA = c5211jL2.a();
            int iH2 = c5211jL2.h();
            Range rangeI2 = c5211jL2.i();
            Range rangeO2 = c5211jL2.o();
            int iD2 = D(true, rect2.width(), iA, rangeI2);
            range = range3;
            int iD3 = D(false, rect2.width(), iA, rangeI2);
            int iD4 = D(true, rect2.height(), iH2, rangeO2);
            int iD5 = D(false, rect2.height(), iH2, rangeO2);
            HashSet hashSet = new HashSet();
            C(hashSet, iD2, iD4, size3, c5211jL2);
            C(hashSet, iD2, iD5, size3, c5211jL2);
            C(hashSet, iD3, iD4, size3, c5211jL2);
            C(hashSet, iD3, iD5, size3, c5211jL2);
            if (!hashSet.isEmpty()) {
                ArrayList arrayList = new ArrayList(hashSet);
                arrayList.toString();
                Collections.sort(arrayList, new C3878eN(rect2, 3));
                arrayList.toString();
                Size size4 = (Size) arrayList.get(0);
                int width = size4.getWidth();
                int height = size4.getHeight();
                if (width != rect2.width() || height != rect2.height()) {
                    str2 = null;
                    Re3.f(null, width % 2 == 0 && height % 2 == 0 && width <= size3.getWidth() && height <= size3.getHeight());
                    Rect rect3 = new Rect(rect2);
                    if (width != rect2.width()) {
                        int iMax = Math.max(0, rect2.centerX() - (width / 2));
                        rect3.left = iMax;
                        int i3 = iMax + width;
                        rect3.right = i3;
                        if (i3 > size3.getWidth()) {
                            int width2 = size3.getWidth();
                            rect3.right = width2;
                            rect3.left = width2 - width;
                        }
                    }
                    if (height != rect2.height()) {
                        int iMax2 = Math.max(0, rect2.centerY() - (height / 2));
                        rect3.top = iMax2;
                        int i4 = iMax2 + height;
                        rect3.bottom = i4;
                        if (i4 > size3.getHeight()) {
                            int height2 = size3.getHeight();
                            rect3.bottom = height2;
                            rect3.top = height2 - height;
                        }
                    }
                    CE2.e(rect2);
                    CE2.e(rect3);
                    rect2 = rect3;
                }
            }
            i = this.w;
            c0258Cm = this.o.c;
            if (c0258Cm != null) {
                c0258Cm.getClass();
                RectF rectF2 = CE2.a;
                Rect rect4 = c0258Cm.a;
                Size sizeF = CE2.f(new Size(rect4.width(), rect4.height()), i);
                z2 = false;
                rect = new Rect(0, 0, sizeF.getWidth(), sizeF.getHeight());
            } else {
                z2 = false;
                rect = rect2;
            }
            this.v = rect;
            if (this.o.c != null || rect.equals(rect2)) {
                size2 = size3;
            } else {
                float fHeight = rect.height() / rect2.height();
                size2 = new Size((int) Math.ceil(size3.getWidth() * fHeight), (int) Math.ceil(size3.getHeight() * fHeight));
            }
            if (this.o.c != null) {
                this.x = true;
            }
            Rect rect5 = this.v;
            if ((!interfaceC1657PyC.g() && A) || size3.getWidth() != rect5.width() || size3.getHeight() != rect5.height() || ((interfaceC1657PyC.g() && l(interfaceC1657PyC)) || this.o.c != null)) {
                InterfaceC1657Py interfaceC1657PyC2 = c();
                Objects.requireNonNull(interfaceC1657PyC2);
                c2231Vl1 = new C2231Vl1(interfaceC1657PyC2, new KX(w30));
            }
            this.t = c2231Vl1;
            iD = (c2231Vl1 == 0 || !interfaceC1657PyC.g()) ? interfaceC1657PyC.h().d() : 1;
            interfaceC1657PyC.h().d();
            c5410k52A = c8540vm.a();
            if (size2 != null) {
                throw new NullPointerException("Null resolution");
            }
            c5410k52A.O = size2;
            if (range4 != null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            c5410k52A.Q = range4;
            C8540vm c8540vmE = c5410k52A.e();
            if (this.n == null) {
                z3 = true;
            } else {
                z3 = z2;
            }
            Re3.f(str2, z3);
            Matrix matrix = this.j;
            boolean zG = interfaceC1657PyC.g();
            Rect rect6 = this.v;
            int i5 = this.w;
            int iB = b();
            if (interfaceC1657PyC.g() || !l(interfaceC1657PyC)) {
                z4 = z2;
            } else {
                z4 = true;
            }
            C8555vp2 c8555vp2 = new C8555vp2(2, 34, c8540vmE, matrix, zG, rect6, i5, iB, z4);
            this.n = c8555vp2;
            c8555vp2.a(runnableC1963Sw1);
            if (this.t != null) {
                C8555vp2 c8555vp3 = this.n;
                int i6 = c8555vp3.f;
                int i7 = c8555vp3.i;
                RectF rectF3 = CE2.a;
                Rect rect7 = c8555vp3.d;
                C0050Am c0050Am = new C0050Am(UUID.randomUUID(), i6, c8555vp3.a, rect7, CE2.f(new Size(rect7.width(), rect7.height()), i7), c8555vp3.i, c8555vp3.e);
                C8555vp2 c8555vp4 = (C8555vp2) this.t.A(new C9612zm(this.n, Collections.singletonList(c0050Am))).get(c0050Am);
                Objects.requireNonNull(c8555vp4);
                c8555vp4.a(new XK2(this, c8555vp4, interfaceC1657PyC, c3606dL2, iD));
                this.r = c8555vp4.c(interfaceC1657PyC);
                C8555vp2 c8555vp5 = this.n;
                c8555vp5.getClass();
                AbstractC3672db3.d();
                c8555vp5.b();
                Re3.f("Consumer can only be linked once.", !c8555vp5.k);
                c8555vp5.k = true;
                C8287up2 c8287up2 = c8555vp5.m;
                this.m = c8287up2;
                Z03.h(c8287up2.e).a(new PO1(11, this, c8287up2), AbstractC3162bg3.g());
            } else {
                C1105Kp2 c1105Kp2C = this.n.c(interfaceC1657PyC);
                this.r = c1105Kp2C;
                this.m = c1105Kp2C.k;
            }
            ((InterfaceC6283nL2) c3606dL2.h(C3606dL2.P)).c(this.r, iD);
            J();
            this.m.j = MediaCodec.class;
            C5946m52 c5946m52E = C5946m52.e(c3606dL2, c8540vm.a);
            c6236nA = c5946m52E.b;
            c6236nA.getClass();
            c6236nA.b.p(C6504oA.k, range);
            c5946m52E.a(new C4832hw0(this, str, c3606dL2, c8540vm, 4));
            if (B) {
                c6236nA.c = 1;
            }
            lq = c8540vm.d;
            if (lq != null) {
                c6236nA.c(lq);
            }
            return c5946m52E;
        }
        range = range3;
        str2 = null;
        i = this.w;
        c0258Cm = this.o.c;
        if (c0258Cm != null) {
            c0258Cm.getClass();
            RectF rectF4 = CE2.a;
            Rect rect8 = c0258Cm.a;
            Size sizeF2 = CE2.f(new Size(rect8.width(), rect8.height()), i);
            z2 = false;
            rect = new Rect(0, 0, sizeF2.getWidth(), sizeF2.getHeight());
        } else {
            z2 = false;
            rect = rect2;
        }
        this.v = rect;
        if (this.o.c != null) {
            size2 = size3;
        } else {
            size2 = size3;
        }
        if (this.o.c != null) {
            this.x = true;
        }
        Rect rect9 = this.v;
        c2231Vl1 = !interfaceC1657PyC.g() ? str2 : str2;
        this.t = c2231Vl1;
        iD = (c2231Vl1 == 0 || !interfaceC1657PyC.g()) ? interfaceC1657PyC.h().d() : 1;
        interfaceC1657PyC.h().d();
        c5410k52A = c8540vm.a();
        if (size2 != null) {
            throw new NullPointerException("Null resolution");
        }
        c5410k52A.O = size2;
        if (range4 != null) {
            throw new NullPointerException("Null expectedFrameRateRange");
        }
        c5410k52A.Q = range4;
        C8540vm c8540vmE2 = c5410k52A.e();
        if (this.n == null) {
            z3 = true;
        } else {
            z3 = z2;
        }
        Re3.f(str2, z3);
        Matrix matrix2 = this.j;
        boolean zG2 = interfaceC1657PyC.g();
        Rect rect10 = this.v;
        int i8 = this.w;
        int iB2 = b();
        if (interfaceC1657PyC.g()) {
            z4 = z2;
        } else {
            z4 = z2;
        }
        C8555vp2 c8555vp6 = new C8555vp2(2, 34, c8540vmE2, matrix2, zG2, rect10, i8, iB2, z4);
        this.n = c8555vp6;
        c8555vp6.a(runnableC1963Sw1);
        if (this.t != null) {
            C8555vp2 c8555vp7 = this.n;
            int i9 = c8555vp7.f;
            int i10 = c8555vp7.i;
            RectF rectF5 = CE2.a;
            Rect rect11 = c8555vp7.d;
            C0050Am c0050Am2 = new C0050Am(UUID.randomUUID(), i9, c8555vp7.a, rect11, CE2.f(new Size(rect11.width(), rect11.height()), i10), c8555vp7.i, c8555vp7.e);
            C8555vp2 c8555vp8 = (C8555vp2) this.t.A(new C9612zm(this.n, Collections.singletonList(c0050Am2))).get(c0050Am2);
            Objects.requireNonNull(c8555vp8);
            c8555vp8.a(new XK2(this, c8555vp8, interfaceC1657PyC, c3606dL2, iD));
            this.r = c8555vp8.c(interfaceC1657PyC);
            C8555vp2 c8555vp9 = this.n;
            c8555vp9.getClass();
            AbstractC3672db3.d();
            c8555vp9.b();
            Re3.f("Consumer can only be linked once.", !c8555vp9.k);
            c8555vp9.k = true;
            C8287up2 c8287up3 = c8555vp9.m;
            this.m = c8287up3;
            Z03.h(c8287up3.e).a(new PO1(11, this, c8287up3), AbstractC3162bg3.g());
        } else {
            C1105Kp2 c1105Kp2C2 = this.n.c(interfaceC1657PyC);
            this.r = c1105Kp2C2;
            this.m = c1105Kp2C2.k;
        }
        ((InterfaceC6283nL2) c3606dL2.h(C3606dL2.P)).c(this.r, iD);
        J();
        this.m.j = MediaCodec.class;
        C5946m52 c5946m52E2 = C5946m52.e(c3606dL2, c8540vm.a);
        c6236nA = c5946m52E2.b;
        c6236nA.getClass();
        c6236nA.b.p(C6504oA.k, range);
        c5946m52E2.a(new C4832hw0(this, str, c3606dL2, c8540vm, 4));
        if (B) {
            c6236nA.c = 1;
        }
        lq = c8540vm.d;
        if (lq != null) {
            c6236nA.c(lq);
        }
        return c5946m52E2;
    }

    public final InterfaceC6283nL2 H() {
        return (InterfaceC6283nL2) ((C3606dL2) this.f).h(C3606dL2.P);
    }

    public final void I(String str, C3606dL2 c3606dL2, C8540vm c8540vm) {
        F();
        if (k(str)) {
            C5946m52 c5946m52G = G(str, c3606dL2, c8540vm);
            this.p = c5946m52G;
            E(c5946m52G, this.o, c8540vm);
            B(this.p.d());
            o();
        }
    }

    public final void J() {
        InterfaceC1657Py interfaceC1657PyC = c();
        C8555vp2 c8555vp2 = this.n;
        if (interfaceC1657PyC == null || c8555vp2 == null) {
            return;
        }
        int iH = h(interfaceC1657PyC, l(interfaceC1657PyC));
        C0258Cm c0258Cm = this.o.c;
        if (c0258Cm != null) {
            int i = iH - c0258Cm.b;
            RectF rectF = CE2.a;
            iH = ((i % 360) + 360) % 360;
        }
        this.w = iH;
        c8555vp2.g(iH, b());
    }

    @Override // defpackage.NI2
    public final QI2 f(boolean z2, TI2 ti2) {
        z.getClass();
        C3606dL2 c3606dL2 = C3071bL2.a;
        LQ lqA = ti2.a(c3606dL2.m(), 1);
        if (z2) {
            lqA = LQ.x(lqA, c3606dL2);
        }
        if (lqA == null) {
            return null;
        }
        return new C3606dL2(C7239qv1.e(((C7575sA) j(lqA)).b));
    }

    @Override // defpackage.NI2
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }

    @Override // defpackage.NI2
    public final PI2 j(LQ lq) {
        return new C7575sA(C2911ak1.i(lq), 2);
    }

    @Override // defpackage.NI2
    public final QI2 s(InterfaceC1449Ny interfaceC1449Ny, PI2 pi2) {
        Object obj;
        W30 w30;
        ArrayList arrayList;
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0A = H().e().a();
        if (interfaceFutureC7364rO0A.isDone()) {
            try {
                obj = interfaceFutureC7364rO0A.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        } else {
            obj = null;
        }
        C2645Zl c2645Zl = (C2645Zl) obj;
        Re3.b("Unable to update target resolution by null MediaSpec.", c2645Zl != null);
        QI2 qi2 = this.f;
        C0358Dl c0358Dl = InterfaceC9657zx0.l;
        if (qi2.a(c0358Dl)) {
            w30 = (W30) this.f.d(c0358Dl, W30.c);
            w30.getClass();
        } else {
            w30 = C3071bL2.c;
        }
        WK2 wk2D = H().d(interfaceC1449Ny);
        ArrayList arrayListC = wk2D.c(w30);
        if (!arrayListC.isEmpty()) {
            C1194Lm c1194Lm = c2645Zl.a;
            AW2 aw2 = c1194Lm.a;
            aw2.getClass();
            if (arrayListC.isEmpty()) {
                arrayList = new ArrayList();
            } else {
                arrayListC.toString();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (C6129mm c6129mm : (List) aw2.P) {
                    if (c6129mm == C6129mm.h) {
                        linkedHashSet.addAll(arrayListC);
                        break;
                    }
                    if (c6129mm == C6129mm.g) {
                        ArrayList arrayList2 = new ArrayList(arrayListC);
                        Collections.reverse(arrayList2);
                        linkedHashSet.addAll(arrayList2);
                        break;
                    }
                    if (arrayListC.contains(c6129mm)) {
                        linkedHashSet.add(c6129mm);
                    } else {
                        Objects.toString(c6129mm);
                    }
                }
                if (!arrayListC.isEmpty() && !linkedHashSet.containsAll(arrayListC)) {
                    C1293Ml c1293Ml = (C1293Ml) aw2.Q;
                    Objects.toString(c1293Ml);
                    if (c1293Ml != C1293Ml.c) {
                        Re3.f("Currently only support type RuleStrategy", c1293Ml instanceof C1293Ml);
                        ArrayList arrayList3 = new ArrayList(C6129mm.k);
                        C6129mm c6129mm2 = c1293Ml.a;
                        if (c6129mm2 == C6129mm.h) {
                            c6129mm2 = (C6129mm) arrayList3.get(0);
                        } else if (c6129mm2 == C6129mm.g) {
                            c6129mm2 = (C6129mm) AbstractC1329Mu.d(arrayList3, 1);
                        }
                        int iIndexOf = arrayList3.indexOf(c6129mm2);
                        Re3.f(null, iIndexOf != -1);
                        ArrayList arrayList4 = new ArrayList();
                        for (int i = iIndexOf - 1; i >= 0; i--) {
                            C6129mm c6129mm3 = (C6129mm) arrayList3.get(i);
                            if (arrayListC.contains(c6129mm3)) {
                                arrayList4.add(c6129mm3);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (int i2 = iIndexOf + 1; i2 < arrayList3.size(); i2++) {
                            C6129mm c6129mm4 = (C6129mm) arrayList3.get(i2);
                            if (arrayListC.contains(c6129mm4)) {
                                arrayList5.add(c6129mm4);
                            }
                        }
                        arrayList3.toString();
                        Objects.toString(c6129mm2);
                        arrayList4.toString();
                        arrayList5.toString();
                        int i3 = c1293Ml.b;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                throw new AssertionError("Unhandled fallback strategy: " + c1293Ml);
                            }
                            linkedHashSet.addAll(arrayList4);
                            linkedHashSet.addAll(arrayList5);
                        }
                    }
                }
                arrayList = new ArrayList(linkedHashSet);
            }
            arrayList.toString();
            aw2.toString();
            if (arrayList.isEmpty()) {
                throw new IllegalArgumentException("Unable to find supported quality by QualitySelector");
            }
            HashMap map = new HashMap();
            for (C6129mm c6129mm5 : wk2D.c(w30)) {
                C1297Mm c1297MmA = wk2D.a(c6129mm5, w30);
                Objects.requireNonNull(c1297MmA);
                C0878Il c0878Il = c1297MmA.f;
                map.put(c6129mm5, new Size(c0878Il.e, c0878Il.f));
            }
            C3613dN1 c3613dN1 = new C3613dN1(interfaceC1449Ny.m(this.f.o()), map);
            ArrayList arrayList6 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List list = (List) c3613dN1.a.get(new C5861lm((C6129mm) it.next(), c1194Lm.d));
                arrayList6.addAll(list != null ? new ArrayList(list) : new ArrayList(0));
            }
            arrayList6.toString();
            ((C2911ak1) pi2.a()).p(InterfaceC0199Bx0.v, arrayList6);
        }
        return pi2.b();
    }

    @Override // defpackage.NI2
    public final void t() {
        Re3.e(this.g, "The suggested stream specification should be already updated and shouldn't be null.");
        Re3.f("The surface request should be null when VideoCapture is attached.", this.r == null);
        C8540vm c8540vm = this.g;
        c8540vm.getClass();
        InterfaceC0168Bp1 interfaceC0168Bp1B = H().b();
        Object obj = C8272um.d;
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0A = interfaceC0168Bp1B.a();
        if (interfaceFutureC7364rO0A.isDone()) {
            try {
                obj = interfaceFutureC7364rO0A.get();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        }
        this.o = (C8272um) obj;
        C5946m52 c5946m52G = G(e(), (C3606dL2) this.f, c8540vm);
        this.p = c5946m52G;
        E(c5946m52G, this.o, c8540vm);
        B(this.p.d());
        n();
        H().b().b(AbstractC3162bg3.g(), this.y);
        if (2 != this.s) {
            this.s = 2;
            H().f(2);
        }
    }

    public final String toString() {
        return "VideoCapture:".concat(g());
    }

    @Override // defpackage.NI2
    public final void u() {
        Re3.f("VideoCapture can only be detached on the main thread.", AbstractC3672db3.g());
        if (3 != this.s) {
            this.s = 3;
            H().f(3);
        }
        H().b().g(this.y);
        C4031ex c4031ex = this.q;
        if (c4031ex != null) {
            c4031ex.cancel(false);
        }
        F();
    }

    @Override // defpackage.NI2
    public final C8540vm v(LQ lq) {
        this.p.b(lq);
        B(this.p.d());
        C5410k52 c5410k52A = this.g.a();
        c5410k52A.R = lq;
        return c5410k52A.e();
    }

    @Override // defpackage.NI2
    public final C8540vm w(C8540vm c8540vm) {
        Objects.toString(c8540vm);
        List list = (List) ((C3606dL2) this.f).d(InterfaceC0199Bx0.v, null);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        if (arrayList != null && !arrayList.contains(c8540vm.a)) {
            Objects.toString(c8540vm.a);
            arrayList.toString();
        }
        return c8540vm;
    }

    @Override // defpackage.NI2
    public final void z(Rect rect) {
        this.i = rect;
        J();
    }
}
