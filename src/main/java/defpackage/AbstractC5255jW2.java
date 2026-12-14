package defpackage;

import android.opengl.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: jW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5255jW2 {
    public static final C1431Nt1 a = new C1431Nt1("provider");
    public static final C1431Nt1 b = new C1431Nt1("provider");
    public static final C1431Nt1 c = new C1431Nt1("compositionLocalMap");
    public static final C1431Nt1 d = new C1431Nt1("providers");
    public static final C1431Nt1 e = new C1431Nt1("reference");
    public static final C6876pa f = new C6876pa(1);
    public static C6986pz0 g;

    public static final void a(List list, int i, int i2) {
        int iF = f(i, list);
        if (iF < 0) {
            iF = -(iF + 1);
        }
        while (iF < list.size() && ((BD0) list.get(iF)).b < i2) {
            list.remove(iF);
        }
    }

    public static final void b(C2404Xc2 c2404Xc2, ArrayList arrayList, int i) {
        int[] iArr = c2404Xc2.b;
        if (AbstractC9264yU0.v(i, iArr)) {
            arrayList.add(c2404Xc2.i(i));
            return;
        }
        int iS = AbstractC9264yU0.s(i, iArr) + i;
        for (int i2 = i + 1; i2 < iS; i2 += iArr[(i2 * 5) + 3]) {
            b(c2404Xc2, arrayList, i2);
        }
    }

    public static final void c(String str) {
        throw new C3088bQ(AbstractC6079mb1.e("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void d(String str) {
        throw new C3088bQ(AbstractC6079mb1.e("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void e(C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        int i;
        int iC;
        int iO;
        int i2 = c2878ad2.t;
        int i3 = c2878ad2.u;
        while (i2 < i3) {
            Object objY = c2878ad2.y(i2);
            if (objY instanceof InterfaceC2820aQ) {
                InterfaceC2820aQ interfaceC2820aQ = (InterfaceC2820aQ) objY;
                c8711wQ.j(interfaceC2820aQ, c2878ad2.o() - c2878ad2.H(c2878ad2.p(i2), c2878ad2.b), -1, -1);
            }
            int iH = c2878ad2.H(c2878ad2.p(i2), c2878ad2.b);
            int i4 = i2 + 1;
            int iF = c2878ad2.f(c2878ad2.p(i4), c2878ad2.b);
            int i5 = iH;
            while (i5 < iF) {
                int i6 = i5 - iH;
                Object obj = c2878ad2.c[c2878ad2.g(i5)];
                boolean z = obj instanceof C8185uS1;
                C6536oI c6536oI = C6300nQ.a;
                if (z) {
                    C8185uS1 c8185uS1 = (C8185uS1) obj;
                    InterfaceC7917tS1 interfaceC7917tS1 = c8185uS1.a;
                    if (interfaceC7917tS1 instanceof C6836pQ) {
                        i = i3;
                    } else {
                        int iG = c2878ad2.g(c2878ad2.I(i2, i6));
                        Object[] objArr = c2878ad2.c;
                        i = i3;
                        Object obj2 = objArr[iG];
                        objArr[iG] = c6536oI;
                        if (obj != obj2) {
                            c("Slot table is out of sync");
                            throw null;
                        }
                        int iO2 = c2878ad2.o() - i6;
                        C5695l9 c5695l9 = c8185uS1.b;
                        if (c5695l9 == null || !c5695l9.a()) {
                            iC = -1;
                            iO = -1;
                        } else {
                            iC = c2878ad2.c(c5695l9);
                            iO = c2878ad2.o() - c2878ad2.f(c2878ad2.p(c2878ad2.q(iC) + iC), c2878ad2.b);
                        }
                        c8711wQ.j(interfaceC7917tS1, iO2, iC, iO);
                    }
                } else {
                    i = i3;
                    if (obj instanceof BO1) {
                        int iG2 = c2878ad2.g(c2878ad2.I(i2, i6));
                        Object[] objArr2 = c2878ad2.c;
                        Object obj3 = objArr2[iG2];
                        objArr2[iG2] = c6536oI;
                        if (obj != obj3) {
                            c("Slot table is out of sync");
                            throw null;
                        }
                        ((BO1) obj).c();
                    } else {
                        continue;
                    }
                }
                i5++;
                i3 = i;
            }
            i2 = i4;
        }
    }

    public static final int f(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iC = AbstractC2894ag3.c(((BD0) list.get(i3)).b, i);
            if (iC < 0) {
                i2 = i3 + 1;
            } else {
                if (iC <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final Object g(Object obj, Long l, Integer num) {
        C6789pE0 c6789pE0 = obj instanceof C6789pE0 ? (C6789pE0) obj : null;
        if (c6789pE0 == null) {
            return null;
        }
        Object obj2 = c6789pE0.a;
        boolean zB = AbstractC2894ag3.b(obj2, l);
        Object obj3 = c6789pE0.b;
        if ((!zB || !AbstractC2894ag3.b(obj3, num)) && (obj = g(obj2, l, num)) == null) {
            obj = g(obj3, l, num);
        }
        return obj;
    }

    public static final void h(PU pu, Throwable th) {
        Throwable runtimeException;
        Iterator it = SU.a.iterator();
        while (it.hasNext()) {
            try {
                ((RU) it.next()).Q(pu, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC4887i73.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            AbstractC4887i73.a(th, new GZ(pu));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static void i(float[] fArr, float f2) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, f2, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static void j(float[] fArr) {
        Matrix.translateM(fArr, 0, 0.0f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.5f, 0.0f);
    }

    public static final void k(C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        int iO;
        int[] iArr = c2878ad2.b;
        int i = c2878ad2.t;
        int iF = c2878ad2.f(c2878ad2.p(c2878ad2.q(i) + i), iArr);
        for (int iF2 = c2878ad2.f(c2878ad2.p(c2878ad2.t), c2878ad2.b); iF2 < iF; iF2++) {
            Object obj = c2878ad2.c[c2878ad2.g(iF2)];
            int iC = -1;
            if (obj instanceof InterfaceC2820aQ) {
                int iO2 = c2878ad2.o() - iF2;
                InterfaceC2820aQ interfaceC2820aQ = (InterfaceC2820aQ) obj;
                C5319jk1 c5319jk1 = (C5319jk1) c8711wQ.g;
                if (c5319jk1 == null) {
                    int i2 = DY1.a;
                    c5319jk1 = new C5319jk1();
                    c8711wQ.g = c5319jk1;
                }
                c5319jk1.b[c5319jk1.d(interfaceC2820aQ)] = interfaceC2820aQ;
                c8711wQ.j(interfaceC2820aQ, iO2, -1, -1);
            }
            if (obj instanceof C8185uS1) {
                int iO3 = c2878ad2.o() - iF2;
                C8185uS1 c8185uS1 = (C8185uS1) obj;
                C5695l9 c5695l9 = c8185uS1.b;
                if (c5695l9 == null || !c5695l9.a()) {
                    iO = -1;
                } else {
                    iC = c2878ad2.c(c5695l9);
                    iO = c2878ad2.o() - c2878ad2.f(c2878ad2.p(c2878ad2.q(iC) + iC), c2878ad2.b);
                }
                c8711wQ.j(c8185uS1.a, iO3, iC, iO);
            }
            if (obj instanceof BO1) {
                ((BO1) obj).c();
            }
        }
        c2878ad2.C();
    }

    public static final void l(boolean z) {
        if (z) {
            return;
        }
        c("Check failed");
        throw null;
    }
}
