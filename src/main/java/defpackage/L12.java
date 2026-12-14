package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class L12 {
    public static final L12 a = new L12();
    public static final C2544Yl2 b;
    public static final C2544Yl2 c;
    public static final C0772Hk1 d;
    public static final C3208br2 e;

    static {
        C2544Yl2 c2544Yl2A = U63.a(E12.b);
        b = c2544Yl2A;
        c = c2544Yl2A;
        d = AbstractC9162y53.a();
        e = new C3208br2(C0828Hy1.r0);
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01da  */
    public static List b(Z52 z52, String str, int i) {
        boolean z;
        TR tr;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        Z52 z53 = z52;
        int i6 = 1;
        Set set = T12.a;
        ArrayList arrayListI = T12.i(str, z53.g);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListI) {
            if (hashSet.add((String) ((C5911ly1) obj).O)) {
                arrayList.add(obj);
            }
        }
        int i7 = 0;
        float[] fArrB = null;
        if (arrayList.isEmpty()) {
            tr = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (!Z52.h.contains(((C5911ly1) obj2).O)) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
            List listL0 = AbstractC6552oM.l0(arrayList, 8);
            String strQ = listL0.size() >= 2 ? AbstractC6552oM.Q(listL0, "", null, null, C5395k22.b0, 30) : null;
            String strQ2 = listL0.size() >= 2 ? AbstractC6552oM.Q(listL0, "", null, null, C5395k22.c0, 30) : null;
            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listL0, 10));
            Iterator it = listL0.iterator();
            while (it.hasNext()) {
                arrayList3.add((String) ((C5911ly1) it.next()).O);
            }
            ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(listL0, 10));
            Iterator it2 = listL0.iterator();
            while (it2.hasNext()) {
                arrayList4.add((String) ((C5911ly1) it2.next()).P);
            }
            Set set2 = T12.a;
            int i8 = 0;
            while (true) {
                if (i8 >= str.length()) {
                    z = false;
                    break;
                }
                if (T12.d(str.charAt(i8))) {
                    z = true;
                    break;
                }
                i8++;
            }
            tr = new TR();
            tr.e = arrayList3;
            tr.b = arrayList4;
            tr.c = strQ;
            tr.d = strQ2;
            tr.a = z;
        }
        if (tr == null) {
            return Q50.O;
        }
        List list = (List) tr.e;
        int size = list.size();
        float[][] fArr = new float[size][];
        int i9 = 0;
        while (true) {
            z2 = tr.a;
            if (i9 >= size) {
                break;
            }
            fArr[i9] = z53.b((String) list.get(i9), (String) ((List) tr.b).get(i9), z2);
            i9++;
        }
        String str2 = (String) tr.c;
        if (str2 != null) {
            String str3 = (String) tr.d;
            if (str3 == null) {
                str3 = "";
            }
            fArrB = z53.b(str2, str3, z2);
        }
        ArrayList arrayList5 = new ArrayList();
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        String[] strArr = z53.a;
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            H52 h52D = O52.d(strArr[i10]);
            if (h52D == null) {
                i2 = i7;
            } else {
                int iC = AbstractC0094Ax.C(h52D.l);
                if (iC != 0) {
                    if (iC != i6) {
                        throw new C6288nN();
                    }
                    i2 = i7;
                } else {
                    i2 = i6;
                }
            }
            if (i2 != 0) {
                float f = 0.0f;
                Arrays.fill(fArr2, i7, size, 0.0f);
                Arrays.fill(fArr3, i7, size, 0.0f);
                int[] iArr = z53.f[i10];
                int length2 = iArr.length;
                int i11 = i7;
                float f2 = 0.0f;
                while (i11 < length2) {
                    X52 x52 = z53.e[iArr[i11]];
                    int i12 = i6;
                    int i13 = 0;
                    boolean z3 = false;
                    float f3 = 0.0f;
                    while (i13 < size) {
                        float fA = Z52.a(fArr[i13], x52);
                        if (fA >= 0.5f) {
                            f3 += fA;
                            if (fA > fArr2[i13]) {
                                fArr2[i13] = fA;
                            }
                            i4 = length;
                            float f4 = fA * x52.c;
                            if (f4 > fArr3[i13]) {
                                fArr3[i13] = f4;
                            }
                            if (i13 == 0) {
                                int[] iArr2 = x52.a;
                                if (!(iArr2.length == 0)) {
                                    if (fArr[0][iArr2[0]] >= 0.5f) {
                                        i5 = 1;
                                        z3 = true;
                                    }
                                }
                            }
                            i13 += i5;
                            length = i4;
                        } else {
                            i4 = length;
                            i12 = 0;
                        }
                        i5 = 1;
                        i13 += i5;
                        length = i4;
                    }
                    int i14 = length;
                    if (i12 != 0) {
                        float f5 = x52.c;
                        float f6 = (f3 / size) * f5;
                        if (x52.a.length == size) {
                            f6 = (0.05f * f5) + f6;
                        }
                        if (z3) {
                            f6 = (f5 * 0.03f) + f6;
                        }
                        if (f6 > f) {
                            f = f6;
                        }
                    }
                    if (fArrB != null) {
                        float fA2 = Z52.a(fArrB, x52);
                        if (fA2 >= 0.5f) {
                            float f7 = fA2 * x52.c;
                            if (f7 > f2) {
                                f2 = f7;
                            }
                        }
                    }
                    i11++;
                    i6 = 1;
                    i7 = 0;
                    length = i14;
                    z53 = z52;
                }
                int i15 = i6;
                i3 = length;
                int i16 = i7;
                int i17 = i16;
                float f8 = 0.0f;
                while (i16 < size) {
                    if (fArr2[i16] >= 0.5f) {
                        i17 += i15;
                        f8 += fArr3[i16];
                    }
                    i16 += i15;
                }
                float fPow = 0.0f;
                if (i17 != 0 || f2 != 0.0f) {
                    float f9 = i17;
                    float f10 = f9 / size;
                    if (i17 != 0) {
                        fPow = ((float) Math.pow(f10, 1.0f)) * (f8 / f9);
                    }
                    float fMax = Math.max(Math.max(fPow, f), 0.98f * f2);
                    if (fMax >= 0.4f) {
                        arrayList5.add(new W52(strArr[i10], fMax));
                    }
                }
                i10++;
                i6 = 1;
                length = i3;
                i7 = 0;
                z53 = z52;
            } else {
                i3 = length;
            }
            i10 = i10;
            i10++;
            i6 = 1;
            length = i3;
            i7 = 0;
            z53 = z52;
        }
        List listL1 = AbstractC6552oM.l0(AbstractC6552oM.k0(AbstractC6552oM.v0(arrayList5), new C4861i22(new C9086xo1(28), i6)), i);
        ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(listL1, 10));
        Iterator it3 = listL1.iterator();
        while (it3.hasNext()) {
            arrayList6.add((W52) ((C2390Wz0) it3.next()).b);
        }
        return arrayList6;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final Object a(Context context, InterfaceC4174fU interfaceC4174fU) {
        I12 i12;
        ?? r2;
        C0772Hk1 c0772Hk1;
        Z52 z52;
        ?? r8;
        if (interfaceC4174fU instanceof I12) {
            i12 = (I12) interfaceC4174fU;
            int i = i12.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                i12.V = i - Integer.MIN_VALUE;
            } else {
                i12 = new I12(this, interfaceC4174fU);
            }
        } else {
            i12 = new I12(this, interfaceC4174fU);
        }
        Object objH = i12.T;
        XU xu = XU.O;
        int i2 = i12.V;
        C2544Yl2 c2544Yl2 = b;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        C0772Hk1 c0772Hk2 = i12.S;
                        Context context2 = (Context) i12.R;
                        Gg3.i(objH);
                        r2 = context2;
                        c0772Hk1 = c0772Hk2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InterfaceC0460Ek1 interfaceC0460Ek1 = (InterfaceC0460Ek1) i12.R;
                        Gg3.i(objH);
                        context = interfaceC0460Ek1;
                    }
                    z52 = (Z52) objH;
                    G12 g12 = new G12(z52);
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, g12);
                    r8 = context;
                    ((C0772Hk1) r8).f(null);
                    return z52;
                }
                Gg3.i(objH);
                i12.R = context;
                C0772Hk1 c0772Hk3 = d;
                i12.S = c0772Hk3;
                i12.V = 1;
                if (c0772Hk3.d(i12, null) == xu) {
                    return xu;
                }
                r2 = context;
                c0772Hk1 = c0772Hk3;
                Object value = c2544Yl2.getValue();
                G12 g13 = value instanceof G12 ? (G12) value : null;
                if (g13 != null) {
                    z52 = g13.a;
                    r8 = c0772Hk1;
                } else {
                    E12 e12 = E12.a;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, e12);
                    AX ax = AbstractC5651l00.a;
                    J12 j12 = new J12(r2, null);
                    i12.R = c0772Hk1;
                    i12.S = null;
                    i12.V = 2;
                    objH = AbstractC5030if3.h(ax, j12, i12);
                    context = c0772Hk1;
                    if (objH == xu) {
                        return xu;
                    }
                    z52 = (Z52) objH;
                    G12 g14 = new G12(z52);
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, g14);
                    r8 = context;
                }
                ((C0772Hk1) r8).f(null);
                return z52;
            } catch (Throwable th) {
                if (th instanceof CancellationException) {
                    E12 e13 = E12.b;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, e13);
                    throw th;
                }
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                F12 f12 = new F12(simpleName + ": " + message);
                c2544Yl2.getClass();
                c2544Yl2.j(null, f12);
                throw th;
            }
        } catch (Throwable th2) {
            ((C0772Hk1) context).f(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, InterfaceC4174fU interfaceC4174fU) {
        K12 k12;
        if (interfaceC4174fU instanceof K12) {
            k12 = (K12) interfaceC4174fU;
            int i = k12.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                k12.T = i - Integer.MIN_VALUE;
            } else {
                k12 = new K12(this, interfaceC4174fU);
            }
        } else {
            k12 = new K12(this, interfaceC4174fU);
        }
        Object objA = k12.R;
        Object obj = XU.O;
        int i2 = k12.T;
        try {
            if (i2 == 0) {
                Gg3.i(objA);
                k12.T = 1;
                objA = a(context, k12);
                if (objA == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
