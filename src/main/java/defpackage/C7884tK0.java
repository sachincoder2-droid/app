package defpackage;

import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: tK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7884tK0 extends HH0 implements InterfaceC0555Fi0 {
    public static final C7884tK0 Q = new C7884tK0(2, 0);
    public static final C7884tK0 R = new C7884tK0(2, 1);
    public static final C7884tK0 S = new C7884tK0(2, 2);
    public static final C7884tK0 T = new C7884tK0(2, 3);
    public static final C7884tK0 U = new C7884tK0(2, 4);
    public static final C7884tK0 V = new C7884tK0(2, 5);
    public static final C7884tK0 W = new C7884tK0(2, 6);
    public static final C7884tK0 X = new C7884tK0(2, 7);
    public static final C7884tK0 Y = new C7884tK0(2, 8);
    public static final C7884tK0 Z = new C7884tK0(2, 9);
    public static final C7884tK0 a0 = new C7884tK0(2, 10);
    public static final C7884tK0 b0 = new C7884tK0(2, 11);
    public static final C7884tK0 c0 = new C7884tK0(2, 12);
    public static final C7884tK0 d0 = new C7884tK0(2, 13);
    public static final C7884tK0 e0 = new C7884tK0(2, 14);
    public static final C7884tK0 f0 = new C7884tK0(2, 15);
    public static final C7884tK0 g0 = new C7884tK0(2, 16);
    public static final C7884tK0 h0 = new C7884tK0(2, 17);
    public static final C7884tK0 i0 = new C7884tK0(2, 18);
    public static final C7884tK0 j0 = new C7884tK0(2, 19);
    public static final C7884tK0 k0 = new C7884tK0(2, 20);
    public static final C7884tK0 l0 = new C7884tK0(2, 21);
    public static final C7884tK0 m0 = new C7884tK0(2, 22);
    public static final C7884tK0 n0 = new C7884tK0(2, 23);
    public static final C7884tK0 o0 = new C7884tK0(2, 24);
    public static final C7884tK0 p0 = new C7884tK0(2, 25);
    public static final C7884tK0 q0 = new C7884tK0(2, 26);
    public static final C7884tK0 r0 = new C7884tK0(2, 27);
    public static final C7884tK0 s0 = new C7884tK0(2, 28);
    public static final C7884tK0 t0 = new C7884tK0(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7884tK0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Bundle bundle;
        EnumC1261Md enumC1261Md;
        UG2 ug2 = UG2.a;
        Object next = null;
        int i = 0;
        switch (this.P) {
            case 0:
                C9224yK0 c9224yK0 = (C9224yK0) obj2;
                return AbstractC6820pM.i(Integer.valueOf(c9224yK0.d.a()), Integer.valueOf(c9224yK0.d.b()));
            case 1:
                Map mapC = ((BK0) obj2).c();
                if (mapC.isEmpty()) {
                    return null;
                }
                return mapC;
            case 2:
                C7639sQ c7639sQ = (C7639sQ) obj;
                ((Number) obj2).intValue();
                c7639sQ.b0(58488196);
                C8024tr c8024tr = C8024tr.a;
                WeakHashMap weakHashMap = C7930tV2.v;
                C8700wN0 c8700wN0 = new C8700wN0(UF0.o(c7639sQ).k, 32);
                c7639sQ.r(false);
                return c8700wN0;
            case 3:
                C3454cm1 c3454cm1 = (C3454cm1) obj2;
                c3454cm1.getClass();
                ArrayList<String> arrayList = new ArrayList<>();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : PU0.l(c3454cm1.v.a).entrySet()) {
                    ((AbstractC8274um1) entry.getValue()).getClass();
                }
                if (!arrayList.isEmpty()) {
                    bundle = new Bundle();
                    bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
                    bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
                } else {
                    bundle = null;
                }
                C8791wi c8791wi = c3454cm1.g;
                if (!c8791wi.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    Parcelable[] parcelableArr = new Parcelable[c8791wi.Q];
                    Iterator<E> it = c8791wi.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        parcelableArr[i2] = new C1399Nl1((C1192Ll1) it.next());
                        i2++;
                    }
                    bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
                }
                LinkedHashMap linkedHashMap = c3454cm1.m;
                if (!linkedHashMap.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    int[] iArr = new int[linkedHashMap.size()];
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    int i3 = 0;
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        int iIntValue = ((Number) entry2.getKey()).intValue();
                        String str = (String) entry2.getValue();
                        iArr[i3] = iIntValue;
                        arrayList2.add(str);
                        i3++;
                    }
                    bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
                }
                LinkedHashMap linkedHashMap2 = c3454cm1.n;
                if (!linkedHashMap2.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    ArrayList<String> arrayList3 = new ArrayList<>();
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        String str2 = (String) entry3.getKey();
                        C8791wi c8791wi2 = (C8791wi) entry3.getValue();
                        arrayList3.add(str2);
                        Parcelable[] parcelableArr2 = new Parcelable[c8791wi2.Q];
                        int i4 = 0;
                        for (Object obj3 : c8791wi2) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            parcelableArr2[i4] = (C1399Nl1) obj3;
                            i4 = i5;
                        }
                        bundle.putParcelableArray(AbstractC1329Mu.h("android-support-nav:controller:backStackStates:", str2), parcelableArr2);
                    }
                    bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
                }
                if (c3454cm1.f) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    bundle.putBoolean("android-support-nav:controller:deepLinkHandled", c3454cm1.f);
                }
                return bundle;
            case 4:
                C7057qE0.m(((C0516Ey1) obj).O.p(), true).O.p();
                return new C1252Ma2();
            case 5:
                ((Number) obj2).intValue();
                return Boolean.TRUE;
            case 6:
                ((Number) obj).longValue();
                ((Number) obj2).longValue();
                return ug2;
            case 7:
                return Integer.valueOf(((InterfaceC2299Wc1) obj).e(((Number) obj2).intValue()));
            case 8:
                return Integer.valueOf(((InterfaceC2299Wc1) obj).Z(((Number) obj2).intValue()));
            case 9:
                return Integer.valueOf(((InterfaceC2299Wc1) obj).a0(((Number) obj2).intValue()));
            case 10:
                return Integer.valueOf(((InterfaceC2299Wc1) obj).X(((Number) obj2).intValue()));
            case 11:
                ((Number) obj2).longValue();
                return new C5911ly1(AbstractC6552oM.q0(((LA1) obj).a.values()), Boolean.FALSE);
            case 12:
                ((Number) obj2).longValue();
                return new C5911ly1(ug2, Boolean.FALSE);
            case TYPE_UINT32_VALUE:
                return new C5911ly1(ug2, Boolean.valueOf(((C9453zA1) obj).c(((Number) obj2).longValue())));
            case TYPE_ENUM_VALUE:
                ((Number) obj2).longValue();
                Collection collectionValues = ((C9453zA1) obj).a.values();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : collectionValues) {
                    C9185yA1 c9185yA1 = (C9185yA1) obj4;
                    if (c9185yA1.c.P && !c9185yA1.m) {
                        arrayList4.add(obj4);
                    }
                }
                Iterator it2 = arrayList4.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        long j = ((C9185yA1) next).f;
                        do {
                            Object next2 = it2.next();
                            long j2 = ((C9185yA1) next2).f;
                            if (j < j2) {
                                next = next2;
                                j = j2;
                            }
                        } while (it2.hasNext());
                    }
                }
                return new C5911ly1((C9185yA1) next, Boolean.FALSE);
            case TYPE_SFIXED32_VALUE:
                ((EZ) obj).K((Matrix) obj2);
                return ug2;
            case 16:
                return Integer.valueOf(((Number) obj).intValue() + 1);
            case TYPE_SINT32_VALUE:
                JX1 jx1 = (JX1) obj2;
                YJ1 yj1 = JX1.d;
                jx1.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(jx1.a);
                for (IX1 ix1 : jx1.b.values()) {
                    if (ix1.b) {
                        Map mapC2 = ix1.c.c();
                        boolean zIsEmpty = mapC2.isEmpty();
                        Object obj5 = ix1.a;
                        if (zIsEmpty) {
                            linkedHashMap3.remove(obj5);
                        } else {
                            linkedHashMap3.put(obj5, mapC2);
                        }
                    }
                }
                if (linkedHashMap3.isEmpty()) {
                    return null;
                }
                return linkedHashMap3;
            case TYPE_SINT64_VALUE:
                return obj2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                GX1 gx1 = (GX1) obj;
                C0950Jd c0950Jd = (C0950Jd) obj2;
                String str3 = c0950Jd.O;
                YJ1 yj2 = AbstractC4192fY1.a;
                List listB = c0950Jd.b();
                YJ1 yj3 = AbstractC4192fY1.a;
                Object objA = AbstractC4192fY1.a(listB, yj3, gx1);
                Object obj6 = c0950Jd.Q;
                if (obj6 == null) {
                    obj6 = Q50.O;
                }
                return AbstractC6820pM.a(str3, objA, AbstractC4192fY1.a(obj6, yj3, gx1), AbstractC4192fY1.a(c0950Jd.R, yj3, gx1));
            case 20:
                GX1 gx2 = (GX1) obj;
                List list = (List) obj2;
                ArrayList arrayList5 = new ArrayList(list.size());
                int size = list.size();
                while (i < size) {
                    arrayList5.add(AbstractC4192fY1.a((C0846Id) list.get(i), AbstractC4192fY1.b, gx2));
                    i++;
                }
                return arrayList5;
            case 21:
                GX1 gx3 = (GX1) obj;
                C0846Id c0846Id = (C0846Id) obj2;
                Object obj7 = c0846Id.a;
                if (obj7 instanceof C7518ry1) {
                    enumC1261Md = EnumC1261Md.O;
                } else if (obj7 instanceof C7192qj2) {
                    enumC1261Md = EnumC1261Md.P;
                } else if (obj7 instanceof C6815pK2) {
                    enumC1261Md = EnumC1261Md.Q;
                } else if (obj7 instanceof LI2) {
                    enumC1261Md = EnumC1261Md.R;
                } else if (obj7 instanceof MN0) {
                    enumC1261Md = EnumC1261Md.S;
                } else {
                    enumC1261Md = obj7 instanceof LN0 ? EnumC1261Md.T : EnumC1261Md.U;
                }
                int iOrdinal = enumC1261Md.ordinal();
                Object objA2 = c0846Id.a;
                switch (iOrdinal) {
                    case 0:
                        objA2 = AbstractC4192fY1.a((C7518ry1) objA2, AbstractC4192fY1.g, gx3);
                        break;
                    case 1:
                        objA2 = AbstractC4192fY1.a((C7192qj2) objA2, AbstractC4192fY1.h, gx3);
                        break;
                    case 2:
                        objA2 = AbstractC4192fY1.a((C6815pK2) objA2, AbstractC4192fY1.c, gx3);
                        break;
                    case 3:
                        objA2 = AbstractC4192fY1.a((LI2) objA2, AbstractC4192fY1.d, gx3);
                        break;
                    case 4:
                        objA2 = AbstractC4192fY1.a((MN0) objA2, AbstractC4192fY1.e, gx3);
                        break;
                    case 5:
                        objA2 = AbstractC4192fY1.a((LN0) objA2, AbstractC4192fY1.f, gx3);
                        break;
                    case 6:
                        YJ1 yj4 = AbstractC4192fY1.a;
                        break;
                    default:
                        throw new C6288nN();
                }
                return AbstractC6820pM.a(enumC1261Md, objA2, Integer.valueOf(c0846Id.b), Integer.valueOf(c0846Id.c), c0846Id.d);
            case 22:
                return Float.valueOf(((C5873lp) obj2).a);
            case 23:
                LN0 ln0 = (LN0) obj2;
                return AbstractC6820pM.a(ln0.a, AbstractC4192fY1.a(ln0.b, AbstractC4192fY1.i, (GX1) obj));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                long j3 = ((C8427vM) obj2).a;
                return j3 == 16 ? Boolean.FALSE : Integer.valueOf(Qh3.n(j3));
            case 25:
                return Integer.valueOf(((C1794Rg0) obj2).O);
            case 26:
                MN0 mn0 = (MN0) obj2;
                return AbstractC6820pM.a(mn0.a, AbstractC4192fY1.a(mn0.b, AbstractC4192fY1.i, (GX1) obj));
            case 27:
                GX1 gx4 = (GX1) obj;
                List list2 = ((C9516zQ0) obj2).O;
                ArrayList arrayList6 = new ArrayList(list2.size());
                int size2 = list2.size();
                while (i < size2) {
                    arrayList6.add(AbstractC4192fY1.a((C9248yQ0) list2.get(i), AbstractC4192fY1.t, gx4));
                    i++;
                }
                return arrayList6;
            case 28:
                return ((C9248yQ0) obj2).a.toLanguageTag();
            default:
                long j4 = ((C1935Sp1) obj2).a;
                if (C1935Sp1.c(j4, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(C1935Sp1.e(j4));
                YJ1 yj5 = AbstractC4192fY1.a;
                return AbstractC6820pM.a(fValueOf, Float.valueOf(C1935Sp1.f(j4)));
        }
    }
}
