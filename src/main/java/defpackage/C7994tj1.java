package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: tj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7994tj1 {
    public final C8890x5 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public C7994tj1(C8890x5 c8890x5, long j, int i, boolean z) {
        boolean z2;
        int iH;
        this.a = c8890x5;
        this.b = i;
        if (C5772lS.k(j) != 0 || C5772lS.j(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) c8890x5.f;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        while (true) {
            if (i2 >= size) {
                z2 = false;
                break;
            }
            C6715oy1 c6715oy1 = (C6715oy1) arrayList2.get(i2);
            InterfaceC6983py1 interfaceC6983py1 = c6715oy1.a;
            int i4 = C5772lS.i(j);
            if (C5772lS.d(j)) {
                iH = C5772lS.h(j) - ((int) Math.ceil(f));
                if (iH < 0) {
                    iH = 0;
                }
            } else {
                iH = C5772lS.h(j);
            }
            C0942Jb c0942Jb = new C0942Jb((C1357Nb) interfaceC6983py1, this.b - i3, z, AbstractC5848li3.b(i4, iH, 5));
            float fB = c0942Jb.b() + f;
            EA2 ea2 = c0942Jb.d;
            int i5 = i3 + ea2.g;
            arrayList.add(new C6447ny1(c0942Jb, c6715oy1.b, c6715oy1.c, i3, i5, f, fB));
            if (ea2.d) {
                i3 = i5;
            } else {
                i3 = i5;
                if (i3 != this.b || i2 == AbstractC6820pM.f((ArrayList) this.a.f)) {
                    i2++;
                    f = fB;
                }
            }
            z2 = true;
            f = fB;
            break;
        }
        this.e = f;
        this.f = i3;
        this.c = z2;
        this.h = arrayList;
        this.d = C5772lS.i(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i6);
            List list = c6447ny1.a.f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i7 = 0; i7 < size3; i7++) {
                C6298nP1 c6298nP1 = (C6298nP1) list.get(i7);
                arrayList4.add(c6298nP1 != null ? c6298nP1.l(R73.a(0.0f, c6447ny1.f)) : null);
            }
            AbstractC8159uM.u(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.a.c).size()) {
            int size4 = ((List) this.a.c).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i8 = 0; i8 < size4; i8++) {
                arrayList5.add(null);
            }
            arrayList3 = AbstractC6552oM.c0(arrayList5, arrayList3);
        }
        this.g = arrayList3;
    }

    public static void h(C7994tj1 c7994tj1, InterfaceC3024bA interfaceC3024bA, long j, B92 b92, C0521Ez2 c0521Ez2, AbstractC3525d30 abstractC3525d30, int i, int i2) {
        c7994tj1.g(interfaceC3024bA, (i2 & 2) != 0 ? C8427vM.h : j, (i2 & 4) != 0 ? null : b92, (i2 & 8) != 0 ? null : c0521Ez2, (i2 & 16) != 0 ? null : abstractC3525d30, (i2 & 32) != 0 ? 3 : i);
    }

    public final void a(long j, float[] fArr) {
        j(SA2.e(j));
        k(SA2.d(j));
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        c5230jQ1.O = 0;
        AbstractC5416k63.d(this.h, j, new C5881lr(j, fArr, c5230jQ1, new C4964iQ1()));
    }

    public final float b(int i) {
        l(i);
        ArrayList arrayList = this.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.b(i, arrayList));
        C0942Jb c0942Jb = c6447ny1.a;
        return c0942Jb.d.e(i - c6447ny1.d) + c6447ny1.f;
    }

    public final int c(float f) {
        ArrayList arrayList = this.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.c(f, arrayList));
        int i = c6447ny1.c - c6447ny1.b;
        int i2 = c6447ny1.d;
        if (i == 0) {
            return i2;
        }
        float f2 = f - c6447ny1.f;
        EA2 ea2 = c6447ny1.a.d;
        return i2 + ea2.f.getLineForVertical(((int) f2) - ea2.h);
    }

    public final float d(int i) {
        l(i);
        ArrayList arrayList = this.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.b(i, arrayList));
        C0942Jb c0942Jb = c6447ny1.a;
        return c0942Jb.d.g(i - c6447ny1.d) + c6447ny1.f;
    }

    public final int e(long j) {
        ArrayList arrayList = this.h;
        C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(AbstractC5416k63.c(C1935Sp1.f(j), arrayList));
        int i = c6447ny1.c;
        int i2 = c6447ny1.b;
        if (i - i2 == 0) {
            return i2;
        }
        long jA = R73.a(C1935Sp1.e(j), C1935Sp1.f(j) - c6447ny1.f);
        C0942Jb c0942Jb = c6447ny1.a;
        c0942Jb.getClass();
        int iF = (int) C1935Sp1.f(jA);
        EA2 ea2 = c0942Jb.d;
        int i3 = iF - ea2.h;
        Layout layout = ea2.f;
        int lineForVertical = layout.getLineForVertical(i3);
        return i2 + layout.getOffsetForHorizontal(lineForVertical, (ea2.b(lineForVertical) * (-1)) + C1935Sp1.e(jA));
    }

    public final long f(C6298nP1 c6298nP1, int i, C5407k5 c5407k5) {
        long jA;
        long j;
        ArrayList arrayList = this.h;
        int iC = AbstractC5416k63.c(c6298nP1.b, arrayList);
        float f = ((C6447ny1) arrayList.get(iC)).g;
        float f2 = c6298nP1.d;
        if (f >= f2 || iC == AbstractC6820pM.f(arrayList)) {
            C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(iC);
            return c6447ny1.a(c6447ny1.a.c(c6298nP1.l(R73.a(0.0f, -c6447ny1.f)), i, c5407k5), true);
        }
        int iC2 = AbstractC5416k63.c(f2, arrayList);
        long jA2 = SA2.b;
        while (true) {
            jA = SA2.b;
            if (!SA2.a(jA2, jA) || iC > iC2) {
                break;
            }
            C6447ny1 c6447ny2 = (C6447ny1) arrayList.get(iC);
            jA2 = c6447ny2.a(c6447ny2.a.c(c6298nP1.l(R73.a(0.0f, -c6447ny2.f)), i, c5407k5), true);
            iC++;
        }
        if (SA2.a(jA2, jA)) {
            return jA;
        }
        while (true) {
            j = SA2.b;
            if (!SA2.a(jA, j) || iC > iC2) {
                break;
            }
            C6447ny1 c6447ny3 = (C6447ny1) arrayList.get(iC2);
            jA = c6447ny3.a(c6447ny3.a.c(c6298nP1.l(R73.a(0.0f, -c6447ny3.f)), i, c5407k5), true);
            iC2--;
        }
        return SA2.a(jA, j) ? jA2 : Pa3.b((int) (jA2 >> 32), (int) (4294967295L & jA));
    }

    public final void g(InterfaceC3024bA interfaceC3024bA, long j, B92 b92, C0521Ez2 c0521Ez2, AbstractC3525d30 abstractC3525d30, int i) {
        interfaceC3024bA.o();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i2);
            c6447ny1.a.f(interfaceC3024bA, j, b92, c0521Ez2, abstractC3525d30, i);
            interfaceC3024bA.f(0.0f, c6447ny1.a.b());
        }
        interfaceC3024bA.k();
    }

    public final void i(InterfaceC3024bA interfaceC3024bA, AbstractC8032tt abstractC8032tt, float f, B92 b92, C0521Ez2 c0521Ez2, AbstractC3525d30 abstractC3525d30, int i) {
        interfaceC3024bA.o();
        ArrayList arrayList = this.h;
        if (arrayList.size() <= 1 || (abstractC8032tt instanceof C0453Ei2)) {
            AbstractC5272ja3.c(this, interfaceC3024bA, abstractC8032tt, f, b92, c0521Ez2, abstractC3525d30, i);
        } else if (abstractC8032tt instanceof AbstractC9449z92) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i2);
                fB += c6447ny1.a.b();
                fMax = Math.max(fMax, c6447ny1.a.d());
            }
            Shader shaderB = ((AbstractC9449z92) abstractC8032tt).b(AbstractC4986iW.a(fMax, fB));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C6447ny1 c6447ny2 = (C6447ny1) arrayList.get(i3);
                c6447ny2.a.g(interfaceC3024bA, new C8300ut(shaderB), f, b92, c0521Ez2, abstractC3525d30, i);
                C0942Jb c0942Jb = c6447ny2.a;
                interfaceC3024bA.f(0.0f, c0942Jb.b());
                matrix.setTranslate(0.0f, -c0942Jb.b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        interfaceC3024bA.k();
    }

    public final void j(int i) {
        C8890x5 c8890x5 = this.a;
        if (i < 0 || i >= ((C0950Jd) c8890x5.b).O.length()) {
            StringBuilder sbH = AbstractC6079mb1.h("offset(", i, ") is out of bounds [0, ");
            sbH.append(((C0950Jd) c8890x5.b).O.length());
            sbH.append(')');
            throw new IllegalArgumentException(sbH.toString().toString());
        }
    }

    public final void k(int i) {
        C8890x5 c8890x5 = this.a;
        if (i < 0 || i > ((C0950Jd) c8890x5.b).O.length()) {
            StringBuilder sbH = AbstractC6079mb1.h("offset(", i, ") is out of bounds [0, ");
            sbH.append(((C0950Jd) c8890x5.b).O.length());
            sbH.append(']');
            throw new IllegalArgumentException(sbH.toString().toString());
        }
    }

    public final void l(int i) {
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            throw new IllegalArgumentException(("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')').toString());
        }
    }
}
