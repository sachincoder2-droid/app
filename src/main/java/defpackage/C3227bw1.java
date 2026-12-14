package defpackage;

import android.graphics.Outline;
import android.os.Build;

/* JADX INFO: renamed from: bw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3227bw1 {
    public boolean a = true;
    public final Outline b;
    public AbstractC2959aw1 c;
    public C1461Ob d;
    public InterfaceC0620Fy1 e;
    public boolean f;
    public boolean g;
    public InterfaceC0620Fy1 h;
    public PW1 i;
    public float j;
    public long k;
    public long l;
    public boolean m;

    public C3227bw1() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.b = outline;
        this.k = 0L;
        this.l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    public final void a(InterfaceC3024bA interfaceC3024bA) {
        d();
        InterfaceC0620Fy1 interfaceC0620Fy1 = this.e;
        if (interfaceC0620Fy1 != null) {
            interfaceC3024bA.d(interfaceC0620Fy1, 1);
            return;
        }
        float f = this.j;
        if (f <= 0.0f) {
            interfaceC3024bA.e(C1935Sp1.e(this.k), C1935Sp1.f(this.k), C2088Ub2.d(this.l) + C1935Sp1.e(this.k), C2088Ub2.b(this.l) + C1935Sp1.f(this.k), 1);
            return;
        }
        InterfaceC0620Fy1 interfaceC0620Fy1A = this.h;
        PW1 pw1 = this.i;
        if (interfaceC0620Fy1A != null) {
            long j = this.k;
            long j2 = this.l;
            if (pw1 == null || !Ug3.e(pw1)) {
                float fE = C1935Sp1.e(this.k);
                float f2 = C1935Sp1.f(this.k);
                float fD = C2088Ub2.d(this.l) + C1935Sp1.e(this.k);
                float fB = C2088Ub2.b(this.l) + C1935Sp1.f(this.k);
                float f3 = this.j;
                PW1 pw1A = Ug3.a(fE, f2, fD, fB, AbstractC6923pj1.a(f3, f3));
                if (interfaceC0620Fy1A == null) {
                    interfaceC0620Fy1A = AbstractC7148qa3.a();
                } else {
                    ((C1461Ob) interfaceC0620Fy1A).k();
                }
                InterfaceC0620Fy1.c(interfaceC0620Fy1A, pw1A);
                this.i = pw1A;
                this.h = interfaceC0620Fy1A;
            } else {
                if (pw1.a == C1935Sp1.e(j)) {
                    if (pw1.b == C1935Sp1.f(j)) {
                        if (pw1.c == C2088Ub2.d(j2) + C1935Sp1.e(j)) {
                            if (pw1.d != C2088Ub2.b(j2) + C1935Sp1.f(j) || LU.b(pw1.e) != f) {
                                float fE2 = C1935Sp1.e(this.k);
                                float f4 = C1935Sp1.f(this.k);
                                float fD2 = C2088Ub2.d(this.l) + C1935Sp1.e(this.k);
                                float fB2 = C2088Ub2.b(this.l) + C1935Sp1.f(this.k);
                                float f5 = this.j;
                                PW1 pw1A2 = Ug3.a(fE2, f4, fD2, fB2, AbstractC6923pj1.a(f5, f5));
                                if (interfaceC0620Fy1A == null) {
                                    interfaceC0620Fy1A = AbstractC7148qa3.a();
                                } else {
                                    ((C1461Ob) interfaceC0620Fy1A).k();
                                }
                                InterfaceC0620Fy1.c(interfaceC0620Fy1A, pw1A2);
                                this.i = pw1A2;
                                this.h = interfaceC0620Fy1A;
                            }
                        } else {
                            float fE3 = C1935Sp1.e(this.k);
                            float f6 = C1935Sp1.f(this.k);
                            float fD3 = C2088Ub2.d(this.l) + C1935Sp1.e(this.k);
                            float fB3 = C2088Ub2.b(this.l) + C1935Sp1.f(this.k);
                            float f7 = this.j;
                            PW1 pw1A3 = Ug3.a(fE3, f6, fD3, fB3, AbstractC6923pj1.a(f7, f7));
                            if (interfaceC0620Fy1A == null) {
                                interfaceC0620Fy1A = AbstractC7148qa3.a();
                            } else {
                                ((C1461Ob) interfaceC0620Fy1A).k();
                            }
                            InterfaceC0620Fy1.c(interfaceC0620Fy1A, pw1A3);
                            this.i = pw1A3;
                            this.h = interfaceC0620Fy1A;
                        }
                    } else {
                        float fE4 = C1935Sp1.e(this.k);
                        float f8 = C1935Sp1.f(this.k);
                        float fD4 = C2088Ub2.d(this.l) + C1935Sp1.e(this.k);
                        float fB4 = C2088Ub2.b(this.l) + C1935Sp1.f(this.k);
                        float f9 = this.j;
                        PW1 pw1A4 = Ug3.a(fE4, f8, fD4, fB4, AbstractC6923pj1.a(f9, f9));
                        if (interfaceC0620Fy1A == null) {
                            interfaceC0620Fy1A = AbstractC7148qa3.a();
                        } else {
                            ((C1461Ob) interfaceC0620Fy1A).k();
                        }
                        InterfaceC0620Fy1.c(interfaceC0620Fy1A, pw1A4);
                        this.i = pw1A4;
                        this.h = interfaceC0620Fy1A;
                    }
                } else {
                    float fE5 = C1935Sp1.e(this.k);
                    float f10 = C1935Sp1.f(this.k);
                    float fD5 = C2088Ub2.d(this.l) + C1935Sp1.e(this.k);
                    float fB5 = C2088Ub2.b(this.l) + C1935Sp1.f(this.k);
                    float f11 = this.j;
                    PW1 pw1A5 = Ug3.a(fE5, f10, fD5, fB5, AbstractC6923pj1.a(f11, f11));
                    if (interfaceC0620Fy1A == null) {
                        interfaceC0620Fy1A = AbstractC7148qa3.a();
                    } else {
                        ((C1461Ob) interfaceC0620Fy1A).k();
                    }
                    InterfaceC0620Fy1.c(interfaceC0620Fy1A, pw1A5);
                    this.i = pw1A5;
                    this.h = interfaceC0620Fy1A;
                }
            }
        } else {
            float fE6 = C1935Sp1.e(this.k);
            float f12 = C1935Sp1.f(this.k);
            float fD6 = C2088Ub2.d(this.l) + C1935Sp1.e(this.k);
            float fB6 = C2088Ub2.b(this.l) + C1935Sp1.f(this.k);
            float f13 = this.j;
            PW1 pw1A6 = Ug3.a(fE6, f12, fD6, fB6, AbstractC6923pj1.a(f13, f13));
            if (interfaceC0620Fy1A == null) {
                interfaceC0620Fy1A = AbstractC7148qa3.a();
            } else {
                ((C1461Ob) interfaceC0620Fy1A).k();
            }
            InterfaceC0620Fy1.c(interfaceC0620Fy1A, pw1A6);
            this.i = pw1A6;
            this.h = interfaceC0620Fy1A;
        }
        interfaceC3024bA.d(interfaceC0620Fy1A, 1);
    }

    public final Outline b() {
        d();
        if (this.m && this.a) {
            return this.b;
        }
        return null;
    }

    public final boolean c(AbstractC2959aw1 abstractC2959aw1, float f, boolean z, float f2, long j) {
        this.b.setAlpha(f);
        boolean z2 = !AbstractC2894ag3.b(this.c, abstractC2959aw1);
        if (z2) {
            this.c = abstractC2959aw1;
            this.f = true;
        }
        this.l = j;
        boolean z3 = abstractC2959aw1 != null && (z || f2 > 0.0f);
        if (this.m != z3) {
            this.m = z3;
            this.f = true;
        }
        return z2;
    }

    public final void d() {
        if (this.f) {
            this.k = 0L;
            this.j = 0.0f;
            this.e = null;
            this.f = false;
            this.g = false;
            AbstractC2959aw1 abstractC2959aw1 = this.c;
            Outline outline = this.b;
            if (abstractC2959aw1 == null || !this.m || C2088Ub2.d(this.l) <= 0.0f || C2088Ub2.b(this.l) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.a = true;
            if (abstractC2959aw1 instanceof C2583Yv1) {
                C6298nP1 c6298nP1 = ((C2583Yv1) abstractC2959aw1).a;
                float f = c6298nP1.a;
                float f2 = c6298nP1.b;
                this.k = R73.a(f, f2);
                this.l = AbstractC4986iW.a(c6298nP1.g(), c6298nP1.d());
                outline.setRect(Math.round(c6298nP1.a), Math.round(f2), Math.round(c6298nP1.c), Math.round(c6298nP1.d));
                return;
            }
            if (!(abstractC2959aw1 instanceof C2687Zv1)) {
                if (abstractC2959aw1 instanceof C2479Xv1) {
                    e(((C2479Xv1) abstractC2959aw1).a);
                    return;
                }
                return;
            }
            PW1 pw1 = ((C2687Zv1) abstractC2959aw1).a;
            float fB = LU.b(pw1.e);
            float f3 = pw1.a;
            float f4 = pw1.b;
            this.k = R73.a(f3, f4);
            this.l = AbstractC4986iW.a(pw1.b(), pw1.a());
            if (Ug3.e(pw1)) {
                this.b.setRoundRect(Math.round(f3), Math.round(f4), Math.round(pw1.c), Math.round(pw1.d), fB);
                this.j = fB;
                return;
            }
            C1461Ob c1461ObA = this.d;
            if (c1461ObA == null) {
                c1461ObA = AbstractC7148qa3.a();
                this.d = c1461ObA;
            }
            c1461ObA.k();
            InterfaceC0620Fy1.c(c1461ObA, pw1);
            e(c1461ObA);
        }
    }

    public final void e(InterfaceC0620Fy1 interfaceC0620Fy1) {
        int i = Build.VERSION.SDK_INT;
        Outline outline = this.b;
        if (i <= 28 && !((C1461Ob) interfaceC0620Fy1).a.isConvex()) {
            this.a = false;
            outline.setEmpty();
            this.g = true;
        } else {
            if (!(interfaceC0620Fy1 instanceof C1461Ob)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((C1461Ob) interfaceC0620Fy1).a);
            this.g = !outline.canClip();
        }
        this.e = interfaceC0620Fy1;
    }
}
