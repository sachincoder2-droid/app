package defpackage;

import android.text.Spanned;
import androidx.compose.foundation.layout.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: m13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5927m13 {
    public static final UF0 a = new UF0(0);

    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void a(float f, int i, int i2, long j, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1) {
        int i3;
        long jD;
        InterfaceC3170bi1 interfaceC3170bi2;
        float f2;
        boolean z;
        boolean z2;
        Object objQ;
        float f3;
        InterfaceC3170bi1 interfaceC3170bi3;
        long j2;
        BO1 bo1V;
        int i4;
        c7639sQ.d0(75144485);
        boolean z3 = true;
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                i3 |= c7639sQ.d(f) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                jD = j;
                if ((i2 & 4) == 0 || !c7639sQ.f(jD)) {
                    i4 = 128;
                } else {
                    i4 = 256;
                }
                i3 |= i4;
            } else {
                jD = j;
            }
            if ((i3 & 147) == 146 || !c7639sQ.F()) {
                c7639sQ.X();
                if ((i & 1) != 0 || c7639sQ.D()) {
                    if (i5 != 0) {
                        interfaceC3170bi2 = C2527Yh1.b;
                    } else {
                        interfaceC3170bi2 = interfaceC3170bi1;
                    }
                    if (i6 != 0) {
                        f2 = A00.a;
                    } else {
                        f2 = f;
                    }
                    if ((i2 & 4) != 0) {
                        float f4 = A00.a;
                        float f5 = D00.a;
                        i3 &= -897;
                        jD = BM.d(25, c7639sQ);
                    }
                } else {
                    c7639sQ.V();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    interfaceC3170bi2 = interfaceC3170bi1;
                    f2 = f;
                }
                c7639sQ.s();
                InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.d(interfaceC3170bi2, 1.0f), f2);
                if ((i3 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                if ((((i3 & 896) ^ 384) > 256 || !c7639sQ.f(jD)) && (i3 & 384) != 256) {
                }
                z2 = z3 | z;
                objQ = c7639sQ.Q();
                if (z2 || objQ == C6300nQ.a) {
                    objQ = new B00(f2, jD);
                    c7639sQ.l0(objQ);
                }
                AbstractC6106mg3.a(interfaceC3170bi1F, (InterfaceC0139Bi0) objQ, c7639sQ, 0);
                f3 = f2;
                interfaceC3170bi3 = interfaceC3170bi2;
            } else {
                c7639sQ.V();
                interfaceC3170bi3 = interfaceC3170bi1;
                f3 = f;
            }
            j2 = jD;
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C00(interfaceC3170bi3, f3, j2, i, i2);
            }
        }
        i3 |= 48;
        if ((i & 384) == 0) {
            jD = j;
            if ((i2 & 4) == 0) {
                i4 = 128;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        } else {
            jD = j;
        }
        if ((i3 & 147) == 146) {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    interfaceC3170bi2 = C2527Yh1.b;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i6 != 0) {
                    f2 = A00.a;
                } else {
                    f2 = f;
                }
                if ((i2 & 4) != 0) {
                    float f6 = A00.a;
                    float f7 = D00.a;
                    i3 &= -897;
                    jD = BM.d(25, c7639sQ);
                }
            } else {
                if (i5 != 0) {
                    interfaceC3170bi2 = C2527Yh1.b;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i6 != 0) {
                    f2 = A00.a;
                } else {
                    f2 = f;
                }
                if ((i2 & 4) != 0) {
                    float f8 = A00.a;
                    float f9 = D00.a;
                    i3 &= -897;
                    jD = BM.d(25, c7639sQ);
                }
            }
            c7639sQ.s();
            InterfaceC3170bi1 interfaceC3170bi1F2 = d.f(d.d(interfaceC3170bi2, 1.0f), f2);
            if ((i3 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            z3 = ((i3 & 896) ^ 384) > 256 ? false : false;
            z2 = z3 | z;
            objQ = c7639sQ.Q();
            if (z2) {
                objQ = new B00(f2, jD);
                c7639sQ.l0(objQ);
            } else {
                objQ = new B00(f2, jD);
                c7639sQ.l0(objQ);
            }
            AbstractC6106mg3.a(interfaceC3170bi1F2, (InterfaceC0139Bi0) objQ, c7639sQ, 0);
            f3 = f2;
            interfaceC3170bi3 = interfaceC3170bi2;
        } else {
            c7639sQ.X();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    interfaceC3170bi2 = C2527Yh1.b;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i6 != 0) {
                    f2 = A00.a;
                } else {
                    f2 = f;
                }
                if ((i2 & 4) != 0) {
                    float f10 = A00.a;
                    float f11 = D00.a;
                    i3 &= -897;
                    jD = BM.d(25, c7639sQ);
                }
            } else {
                if (i5 != 0) {
                    interfaceC3170bi2 = C2527Yh1.b;
                } else {
                    interfaceC3170bi2 = interfaceC3170bi1;
                }
                if (i6 != 0) {
                    f2 = A00.a;
                } else {
                    f2 = f;
                }
                if ((i2 & 4) != 0) {
                    float f12 = A00.a;
                    float f13 = D00.a;
                    i3 &= -897;
                    jD = BM.d(25, c7639sQ);
                }
            }
            c7639sQ.s();
            InterfaceC3170bi1 interfaceC3170bi1F3 = d.f(d.d(interfaceC3170bi2, 1.0f), f2);
            if ((i3 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            if (((i3 & 896) ^ 384) > 256) {
            }
            z2 = z3 | z;
            objQ = c7639sQ.Q();
            if (z2) {
                objQ = new B00(f2, jD);
                c7639sQ.l0(objQ);
            } else {
                objQ = new B00(f2, jD);
                c7639sQ.l0(objQ);
            }
            AbstractC6106mg3.a(interfaceC3170bi1F3, (InterfaceC0139Bi0) objQ, c7639sQ, 0);
            f3 = f2;
            interfaceC3170bi3 = interfaceC3170bi2;
        }
        j2 = jD;
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C00(interfaceC3170bi3, f3, j2, i, i2);
        }
    }

    public static final boolean b(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static double c(C3952ee1 c3952ee1, long j) {
        double d = 86400000L;
        double dMax = Math.max(0.0d, (j - c3952ee1.j) / d);
        double dMax2 = Math.max(0.0d, (j - c3952ee1.d) / d);
        return (((((double) c3952ee1.g) * 2.0d) + Math.min(((double) c3952ee1.k) * 0.5d, 5.0d)) - (dMax * 0.05d)) + Math.max(0.0d, (1.0d - (dMax2 / 14.0d)) * 3.0d);
    }

    public static List d(ArrayList arrayList, int i, long j) {
        Q50 q50 = Q50.O;
        if (i <= 0 || arrayList.isEmpty()) {
            return q50;
        }
        C0002Aa c0002Aa = new C0002Aa(new EL0(2, j), 16);
        if (arrayList.size() <= i) {
            return AbstractC6552oM.k0(arrayList, c0002Aa);
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList, new C6793pF0(20)), Math.min(8, i / 4));
        HashSet hashSet = new HashSet();
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((C3952ee1) it.next()).a));
        }
        List listO = Z42.o(Z42.l(new C0554Fi(listL0, 1), Z42.m(new C1187Lk0(1, new C9035xd0(new C0554Fi(arrayList, 1), false, new C2650Zm0(hashSet, 24)), c0002Aa), i - listL0.size())));
        AbstractC7891tM.t(listO, c0002Aa);
        Iterator it2 = ((ArrayList) listO).iterator();
        if (!it2.hasNext()) {
            return q50;
        }
        Object next = it2.next();
        if (!it2.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(next);
        while (it2.hasNext()) {
            arrayList2.add(it2.next());
        }
        return arrayList2;
    }
}
