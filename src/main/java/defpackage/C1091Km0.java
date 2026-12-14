package defpackage;

import android.graphics.Outline;
import android.os.Build;

/* JADX INFO: renamed from: Km0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1091Km0 {
    public final InterfaceC1195Lm0 a;
    public Outline e;
    public float i;
    public AbstractC2959aw1 j;
    public InterfaceC0620Fy1 k;
    public C1461Ob l;
    public boolean m;
    public C0734Hb n;
    public int o;
    public boolean q;
    public long r;
    public long s;
    public long t;
    public GY b = AbstractC9137y03.a;
    public EnumC8144uI0 c = EnumC8144uI0.O;
    public InterfaceC0139Bi0 d = C3169bi0.j0;
    public boolean f = true;
    public long g = 0;
    public long h = 9205357640488583168L;
    public final TR p = new TR();

    public C1091Km0(InterfaceC1195Lm0 interfaceC1195Lm0) {
        this.a = interfaceC1195Lm0;
        interfaceC1195Lm0.A(false);
        this.r = 0L;
        this.s = 0L;
        this.t = 9205357640488583168L;
    }

    public final void a() {
        if (this.f) {
            InterfaceC1195Lm0 interfaceC1195Lm0 = this.a;
            Outline outline = null;
            if (interfaceC1195Lm0.a() || interfaceC1195Lm0.H() > 0.0f) {
                InterfaceC0620Fy1 interfaceC0620Fy1 = this.k;
                if (interfaceC0620Fy1 != null) {
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || ((C1461Ob) interfaceC0620Fy1).a.isConvex()) {
                        outline = this.e;
                        if (outline == null) {
                            outline = new Outline();
                            this.e = outline;
                        }
                        if (i >= 30) {
                            C3494cw1.a.a(outline, interfaceC0620Fy1);
                        } else {
                            if (!(interfaceC0620Fy1 instanceof C1461Ob)) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setConvexPath(((C1461Ob) interfaceC0620Fy1).a);
                        }
                        this.m = !outline.canClip();
                    } else {
                        Outline outline2 = this.e;
                        if (outline2 != null) {
                            outline2.setEmpty();
                        }
                        this.m = true;
                    }
                    this.k = interfaceC0620Fy1;
                    f(interfaceC1195Lm0.c());
                    interfaceC1195Lm0.o(outline);
                } else {
                    Outline outline3 = this.e;
                    if (outline3 == null) {
                        outline3 = new Outline();
                        this.e = outline3;
                    }
                    long jD = Mf3.d(this.s);
                    long j = this.g;
                    long j2 = this.h;
                    if (j2 != 9205357640488583168L) {
                        jD = j2;
                    }
                    outline3.setRoundRect(Math.round(C1935Sp1.e(j)), Math.round(C1935Sp1.f(j)), Math.round(C2088Ub2.d(jD) + C1935Sp1.e(j)), Math.round(C2088Ub2.b(jD) + C1935Sp1.f(j)), this.i);
                    outline3.setAlpha(interfaceC1195Lm0.c());
                    interfaceC1195Lm0.o(outline3);
                }
            } else {
                interfaceC1195Lm0.o(null);
            }
        }
        this.f = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:14:0x0027->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:14:0x0027->B:24:0x005e], SYNTHETIC] */
    public final void b() {
        if (this.q && this.o == 0) {
            TR tr = this.p;
            C1091Km0 c1091Km0 = (C1091Km0) tr.b;
            if (c1091Km0 != null) {
                c1091Km0.d();
                tr.b = null;
            }
            C5319jk1 c5319jk1 = (C5319jk1) tr.d;
            if (c5319jk1 != null) {
                Object[] objArr = c5319jk1.b;
                long[] jArr = c5319jk1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ((C1091Km0) objArr[(i << 3) + i3]).d();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                c5319jk1.b();
            }
            this.a.j();
        }
    }

    public final AbstractC2959aw1 c() {
        AbstractC2959aw1 abstractC2959aw1 = this.j;
        InterfaceC0620Fy1 interfaceC0620Fy1 = this.k;
        if (abstractC2959aw1 != null) {
            return abstractC2959aw1;
        }
        if (interfaceC0620Fy1 != null) {
            C2479Xv1 c2479Xv1 = new C2479Xv1(interfaceC0620Fy1);
            this.j = c2479Xv1;
            return c2479Xv1;
        }
        long jD = Mf3.d(this.s);
        long j = this.g;
        long j2 = this.h;
        if (j2 != 9205357640488583168L) {
            jD = j2;
        }
        float fE = C1935Sp1.e(j);
        float f = C1935Sp1.f(j);
        float fD = C2088Ub2.d(jD) + fE;
        float fB = C2088Ub2.b(jD) + f;
        float f2 = this.i;
        AbstractC2959aw1 c2687Zv1 = f2 > 0.0f ? new C2687Zv1(Ug3.a(fE, f, fD, fB, AbstractC6923pj1.a(f2, f2))) : new C2583Yv1(new C6298nP1(fE, f, fD, fB));
        this.j = c2687Zv1;
        return c2687Zv1;
    }

    public final void d() {
        this.o--;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[LOOP:0: B:20:0x005b->B:30:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[EDGE_INSN: B:34:0x0093->B:31:0x0093 BREAK  A[LOOP:0: B:20:0x005b->B:30:0x0091], SYNTHETIC] */
    public final void e() {
        TR tr = this.p;
        tr.c = (C1091Km0) tr.b;
        C5319jk1 c5319jk1 = (C5319jk1) tr.d;
        if (c5319jk1 != null && c5319jk1.h()) {
            C5319jk1 c5319jk2 = (C5319jk1) tr.e;
            if (c5319jk2 == null) {
                int i = DY1.a;
                c5319jk2 = new C5319jk1();
                tr.e = c5319jk2;
            }
            c5319jk2.i(c5319jk1);
            c5319jk1.b();
        }
        tr.a = true;
        this.a.y(this.b, this.c, this, this.d);
        tr.a = false;
        C1091Km0 c1091Km0 = (C1091Km0) tr.c;
        if (c1091Km0 != null) {
            c1091Km0.d();
        }
        C5319jk1 c5319jk3 = (C5319jk1) tr.e;
        if (c5319jk3 == null || !c5319jk3.h()) {
            return;
        }
        Object[] objArr = c5319jk3.b;
        long[] jArr = c5319jk3.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            ((C1091Km0) objArr[(i2 << 3) + i4]).d();
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        c5319jk3.b();
    }

    public final void f(float f) {
        InterfaceC1195Lm0 interfaceC1195Lm0 = this.a;
        if (interfaceC1195Lm0.c() == f) {
            return;
        }
        interfaceC1195Lm0.e(f);
    }

    public final void g(float f, long j, long j2) {
        if (C1935Sp1.c(this.g, j) && C2088Ub2.a(this.h, j2) && this.i == f && this.k == null) {
            return;
        }
        this.j = null;
        this.k = null;
        this.f = true;
        this.m = false;
        this.g = j;
        this.h = j2;
        this.i = f;
        a();
    }
}
