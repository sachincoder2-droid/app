package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class K52 extends HH0 implements InterfaceC0035Ai0 {
    public static final K52 Q = new K52(0, 0);
    public static final K52 R = new K52(0, 1);
    public static final K52 S = new K52(0, 2);
    public static final K52 T = new K52(0, 3);
    public static final K52 U = new K52(0, 4);
    public static final K52 V = new K52(0, 5);
    public static final K52 W = new K52(0, 6);
    public static final K52 X = new K52(0, 7);
    public static final K52 Y = new K52(0, 8);
    public static final K52 Z = new K52(0, 9);
    public static final K52 a0 = new K52(0, 10);
    public static final K52 b0 = new K52(0, 11);
    public static final K52 c0 = new K52(0, 12);
    public static final K52 d0 = new K52(0, 13);
    public static final K52 e0 = new K52(0, 14);
    public static final K52 f0 = new K52(0, 15);
    public static final K52 g0 = new K52(0, 16);
    public static final K52 h0 = new K52(0, 17);
    public static final K52 i0 = new K52(0, 18);
    public static final K52 j0 = new K52(0, 19);
    public static final K52 k0 = new K52(0, 20);
    public static final K52 l0 = new K52(0, 21);
    public static final K52 m0 = new K52(0, 22);
    public static final K52 n0 = new K52(0, 23);
    public static final K52 o0 = new K52(0, 24);
    public static final K52 p0 = new K52(0, 25);
    public static final K52 q0 = new K52(0, 26);
    public static final K52 r0 = new K52(0, 27);
    public static final K52 s0 = new K52(0, 28);
    public static final K52 t0 = new K52(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K52(int i, int i2) {
        super(i);
        this.P = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [fU] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        double d;
        double d2;
        double d3;
        C0464El1 c0464El1;
        int i = 7;
        ?? r5 = 0;
        r5 = 0;
        int i2 = 1;
        switch (this.P) {
            case 0:
                C2231Vl1 c2231Vl1 = new C2231Vl1(7);
                O52.c(c2231Vl1);
                return (ArrayList) c2231Vl1.P;
            case 1:
                List list = (List) O52.a.getValue();
                int iF = PU0.f(AbstractC7088qM.r(list, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iF >= 16 ? iF : 16);
                for (Object obj : list) {
                    linkedHashMap.put(((H52) obj).a, obj);
                }
                return linkedHashMap;
            case 2:
                return T03.h("", H53.Y);
            case 3:
                R82[] r82ArrValues = R82.values();
                int iF2 = PU0.f(r82ArrValues.length);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iF2 >= 16 ? iF2 : 16);
                for (R82 r82 : r82ArrValues) {
                    List list2 = r82.P;
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(T82.c((String) it.next()));
                    }
                    linkedHashMap2.put(r82, arrayList);
                }
                return linkedHashMap2;
            case 4:
                return T03.h(Boolean.FALSE, H53.Y);
            case 5:
                return T03.h(Boolean.FALSE, H53.Y);
            case 6:
                return T03.h(null, H53.Y);
            case 7:
                return T03.h(Boolean.FALSE, H53.Y);
            case 8:
                return T03.h(Boolean.FALSE, H53.Y);
            case 9:
                return T03.h(Boolean.FALSE, H53.Y);
            case 10:
                return T03.h(Boolean.FALSE, H53.Y);
            case 11:
                return T03.h(Boolean.FALSE, H53.Y);
            case 12:
                return R03.d(0);
            case TYPE_UINT32_VALUE:
                return new H92(F92.a, F92.b, F92.c, F92.d, F92.e);
            case TYPE_ENUM_VALUE:
                C2544Yl2 c2544Yl2 = C0217Cb2.b;
                if (c2544Yl2.getValue() instanceof C8223ub2) {
                    c2544Yl2.j(null, C8491vb2.a);
                }
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                AbstractC5030if3.f(C1169Lf2.b, null, 0, new C0233Cf2(2, null), 3);
                return UG2.a;
            case 16:
                C8511vf2 c8511vf2 = C8511vf2.a;
                C8511vf2.e(new C6528oG(i2, 6, r5));
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C8511vf2 c8511vf3 = C8511vf2.a;
                C8511vf2.e(new C6528oG(i2, i, r5));
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C8511vf2 c8511vf4 = C8511vf2.a;
                C8511vf2.e(new C6528oG(i2, 8, r5));
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return R03.d(2);
            case 20:
                double[] dArr = new double[400];
                for (int i3 = 0; i3 < 400; i3++) {
                    dArr[i3] = 0.5d - (Math.cos((((double) i3) * 6.283185307179586d) / ((double) 399)) * 0.5d);
                }
                return dArr;
            case 21:
                C0457Ej2 c0457Ej2 = C0561Fj2.g;
                double dLog10 = Math.log10(1.0285714285714285d) * 2595.0d;
                double dLog11 = Math.log10(11.857142857142858d) * 2595.0d;
                double[] dArr2 = new double[82];
                int i4 = 0;
                for (int i5 = 82; i4 < i5; i5 = 82) {
                    C0457Ej2 c0457Ej3 = C0561Fj2.g;
                    dArr2[i4] = (Math.pow(10.0d, ((((dLog11 - dLog10) * ((double) i4)) / ((double) 81)) + dLog10) / 2595.0d) - 1.0d) * 700.0d;
                    i4++;
                }
                double[] dArr3 = new double[257];
                for (int i6 = 0; i6 < 257; i6++) {
                    dArr3[i6] = (((double) i6) * ((double) 16000)) / ((double) 512);
                }
                double[][] dArr4 = new double[80][];
                for (int i7 = 0; i7 < 80; i7++) {
                    dArr4[i7] = new double[257];
                }
                int i8 = 1;
                while (i8 < 81) {
                    int i9 = i8 - 1;
                    double d4 = dArr2[i9];
                    double d5 = dArr2[i8];
                    i8++;
                    double d6 = dArr2[i8];
                    for (int i10 = 0; i10 < 257; i10++) {
                        double d7 = dArr3[i10];
                        if (d4 > d7 || d7 > d5 || d5 <= d4) {
                            if (d5 > d7 || d7 > d6 || d6 <= d5) {
                                d = 0.0d;
                            } else {
                                d2 = d6 - d7;
                                d3 = d6 - d5;
                            }
                            dArr4[i9][i10] = d;
                        } else {
                            d2 = d7 - d4;
                            d3 = d5 - d4;
                        }
                        d = d2 / d3;
                        dArr4[i9][i10] = d;
                    }
                }
                return dArr4;
            case 22:
                return AbstractC6552oM.c0(AbstractC6392nk2.w, AbstractC6392nk2.r);
            case 23:
                return AbstractC6552oM.c0(AbstractC6392nk2.U, AbstractC6392nk2.v);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return UG2.a;
            case 25:
                return UG2.a;
            case 26:
                synchronized (C7345rJ1.e) {
                    RA0 ra0 = C7345rJ1.f;
                    if (ra0 != null && (c0464El1 = (C0464El1) ra0.P) != null) {
                        r5 = c0464El1.b;
                    }
                    break;
                }
                return Boolean.valueOf(r5 != 0);
            case 27:
                C0673Gl2 c0673Gl2 = C0673Gl2.a;
                return Boolean.valueOf(!C0673Gl2.i());
            case 28:
                List list3 = C0985Jl2.Y;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list3) {
                    if (((C0881Il2) obj2).d) {
                        arrayList2.add(obj2);
                    }
                }
                int iF3 = PU0.f(AbstractC7088qM.r(arrayList2, 10));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iF3 >= 16 ? iF3 : 16);
                for (Object obj3 : arrayList2) {
                    linkedHashMap3.put(((C0881Il2) obj3).b, obj3);
                }
                return linkedHashMap3;
            default:
                EnumC0577Fn2.P.getClass();
                return EnumC0577Fn2.Q;
        }
    }
}
