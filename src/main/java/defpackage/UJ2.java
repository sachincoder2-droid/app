package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class UJ2 extends MJ2 {
    public final C2922an0 b;
    public String c;
    public boolean d;
    public final V20 e;
    public InterfaceC0035Ai0 f;
    public final C9126xy1 g;
    public C0482Eq h;
    public final C9126xy1 i;
    public long j;
    public float k;
    public float l;
    public final TJ2 m;

    public UJ2(C2922an0 c2922an0) {
        this.b = c2922an0;
        c2922an0.i = new TJ2(this, 0);
        this.c = "";
        this.d = true;
        this.e = new V20();
        this.f = C8823wp2.r0;
        H53 h53 = H53.Y;
        this.g = T03.h(null, h53);
        this.i = T03.h(new C2088Ub2(0L), h53);
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = new TJ2(this, 1);
    }

    @Override // defpackage.MJ2
    public final void a(InterfaceC2990b30 interfaceC2990b30) {
        e(interfaceC2990b30, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    public final void e(InterfaceC2990b30 interfaceC2990b30, float f, C0482Eq c0482Eq) {
        C0482Eq c0482Eq2;
        long jA;
        C6613ob c6613obB;
        Q9 q9A;
        long j;
        ColorFilter porterDuffColorFilter;
        C0482Eq c0482Eq3;
        C2922an0 c2922an0 = this.b;
        boolean z = c2922an0.d;
        C9126xy1 c9126xy1 = this.g;
        int i = (z && c2922an0.e != 16 && ZJ2.a((C0482Eq) c9126xy1.getValue()) && ZJ2.a(c0482Eq)) ? 1 : 0;
        boolean z2 = this.d;
        V20 v20 = this.e;
        if (z2 || !C2088Ub2.a(this.j, interfaceC2990b30.d())) {
            if (C8581vw0.a(i, 1)) {
                j = c2922an0.e;
                if (Build.VERSION.SDK_INT >= 29) {
                    porterDuffColorFilter = C0586Fq.a.a(j, 5);
                } else {
                    porterDuffColorFilter = new PorterDuffColorFilter(Qh3.n(j), T93.d(5));
                }
                c0482Eq2 = new C0482Eq(j, 5, porterDuffColorFilter);
            } else {
                c0482Eq2 = null;
            }
            this.h = c0482Eq2;
            float fD = C2088Ub2.d(interfaceC2990b30.d());
            C9126xy1 c9126xy2 = this.i;
            this.k = fD / C2088Ub2.d(((C2088Ub2) c9126xy2.getValue()).a);
            this.l = C2088Ub2.b(interfaceC2990b30.d()) / C2088Ub2.b(((C2088Ub2) c9126xy2.getValue()).a);
            jA = Mf3.a((int) Math.ceil(C2088Ub2.d(interfaceC2990b30.d())), (int) Math.ceil(C2088Ub2.b(interfaceC2990b30.d())));
            EnumC8144uI0 layoutDirection = interfaceC2990b30.getLayoutDirection();
            c6613obB = (C6613ob) v20.c;
            Q9 q9 = (Q9) v20.d;
            if (c6613obB != null || q9 == null) {
                c6613obB = AbstractC2889af3.b((int) (jA >> 32), (int) (jA & 4294967295L), i);
                q9A = AbstractC5838lg3.a(c6613obB);
                v20.c = c6613obB;
                v20.d = q9A;
                v20.a = i;
            } else {
                int i2 = (int) (jA >> 32);
                Bitmap bitmap = c6613obB.a;
                if (i2 > bitmap.getWidth() || ((int) (jA & 4294967295L)) > bitmap.getHeight() || !C8581vw0.a(v20.a, i)) {
                    c6613obB = AbstractC2889af3.b((int) (jA >> 32), (int) (jA & 4294967295L), i);
                    q9A = AbstractC5838lg3.a(c6613obB);
                    v20.c = c6613obB;
                    v20.d = q9A;
                    v20.a = i;
                } else {
                    q9A = q9;
                }
            }
            v20.b = jA;
            long jD = Mf3.d(jA);
            C4898iA c4898iA = (C4898iA) v20.e;
            C4630hA c4630hA = c4898iA.O;
            GY gy = c4630hA.a;
            EnumC8144uI0 enumC8144uI0 = c4630hA.b;
            InterfaceC3024bA interfaceC3024bA = c4630hA.c;
            long j2 = c4630hA.d;
            c4630hA.a = interfaceC2990b30;
            c4630hA.b = layoutDirection;
            c4630hA.c = q9A;
            c4630hA.d = jD;
            q9A.o();
            InterfaceC2990b30.e0(c4898iA, C8427vM.b, 0L, 0L, 0.0f, null, 62);
            this.m.k(c4898iA);
            q9A.k();
            C4630hA c4630hA2 = c4898iA.O;
            c4630hA2.a = gy;
            c4630hA2.b = enumC8144uI0;
            c4630hA2.c = interfaceC3024bA;
            c4630hA2.d = j2;
            c6613obB.a.prepareToDraw();
            this.d = false;
            this.j = interfaceC2990b30.d();
        } else {
            C6613ob c6613ob = (C6613ob) v20.c;
            if (!C8581vw0.a(i, c6613ob != null ? c6613ob.a() : 0)) {
                if (C8581vw0.a(i, 1)) {
                    j = c2922an0.e;
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0586Fq.a.a(j, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(Qh3.n(j), T93.d(5));
                    }
                    c0482Eq2 = new C0482Eq(j, 5, porterDuffColorFilter);
                } else {
                    c0482Eq2 = null;
                }
                this.h = c0482Eq2;
                float fD2 = C2088Ub2.d(interfaceC2990b30.d());
                C9126xy1 c9126xy3 = this.i;
                this.k = fD2 / C2088Ub2.d(((C2088Ub2) c9126xy3.getValue()).a);
                this.l = C2088Ub2.b(interfaceC2990b30.d()) / C2088Ub2.b(((C2088Ub2) c9126xy3.getValue()).a);
                jA = Mf3.a((int) Math.ceil(C2088Ub2.d(interfaceC2990b30.d())), (int) Math.ceil(C2088Ub2.b(interfaceC2990b30.d())));
                EnumC8144uI0 layoutDirection2 = interfaceC2990b30.getLayoutDirection();
                c6613obB = (C6613ob) v20.c;
                Q9 q10 = (Q9) v20.d;
                if (c6613obB != null) {
                    c6613obB = AbstractC2889af3.b((int) (jA >> 32), (int) (jA & 4294967295L), i);
                    q9A = AbstractC5838lg3.a(c6613obB);
                    v20.c = c6613obB;
                    v20.d = q9A;
                    v20.a = i;
                } else {
                    c6613obB = AbstractC2889af3.b((int) (jA >> 32), (int) (jA & 4294967295L), i);
                    q9A = AbstractC5838lg3.a(c6613obB);
                    v20.c = c6613obB;
                    v20.d = q9A;
                    v20.a = i;
                }
                v20.b = jA;
                long jD2 = Mf3.d(jA);
                C4898iA c4898iA2 = (C4898iA) v20.e;
                C4630hA c4630hA3 = c4898iA2.O;
                GY gy2 = c4630hA3.a;
                EnumC8144uI0 enumC8144uI1 = c4630hA3.b;
                InterfaceC3024bA interfaceC3024bA2 = c4630hA3.c;
                long j3 = c4630hA3.d;
                c4630hA3.a = interfaceC2990b30;
                c4630hA3.b = layoutDirection2;
                c4630hA3.c = q9A;
                c4630hA3.d = jD2;
                q9A.o();
                InterfaceC2990b30.e0(c4898iA2, C8427vM.b, 0L, 0L, 0.0f, null, 62);
                this.m.k(c4898iA2);
                q9A.k();
                C4630hA c4630hA4 = c4898iA2.O;
                c4630hA4.a = gy2;
                c4630hA4.b = enumC8144uI1;
                c4630hA4.c = interfaceC3024bA2;
                c4630hA4.d = j3;
                c6613obB.a.prepareToDraw();
                this.d = false;
                this.j = interfaceC2990b30.d();
            }
        }
        if (c0482Eq != null) {
            c0482Eq3 = c0482Eq;
        } else {
            c0482Eq3 = ((C0482Eq) c9126xy1.getValue()) != null ? (C0482Eq) c9126xy1.getValue() : this.h;
        }
        C6613ob c6613ob2 = (C6613ob) v20.c;
        if (c6613ob2 != null) {
            InterfaceC2990b30.j(interfaceC2990b30, c6613ob2, 0L, v20.b, 0L, 0L, f, c0482Eq3, 0, 858);
        } else {
            Cf3.d("drawCachedImage must be invoked first before attempting to draw the result into another destination");
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.c);
        sb.append("\n\tviewportWidth: ");
        C9126xy1 c9126xy1 = this.i;
        sb.append(C2088Ub2.d(((C2088Ub2) c9126xy1.getValue()).a));
        sb.append("\n\tviewportHeight: ");
        sb.append(C2088Ub2.b(((C2088Ub2) c9126xy1.getValue()).a));
        sb.append("\n");
        return sb.toString();
    }
}
