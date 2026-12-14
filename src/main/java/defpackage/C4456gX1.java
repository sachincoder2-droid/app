package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: gX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4456gX1 extends HH0 implements InterfaceC0139Bi0 {
    public static final C4456gX1 Q = new C4456gX1(1, 0);
    public static final C4456gX1 R = new C4456gX1(1, 1);
    public static final C4456gX1 S = new C4456gX1(1, 2);
    public static final C4456gX1 T = new C4456gX1(1, 3);
    public static final C4456gX1 U = new C4456gX1(1, 4);
    public static final C4456gX1 V = new C4456gX1(1, 5);
    public static final C4456gX1 W = new C4456gX1(1, 6);
    public static final C4456gX1 X = new C4456gX1(1, 7);
    public static final C4456gX1 Y = new C4456gX1(1, 8);
    public static final C4456gX1 Z = new C4456gX1(1, 9);
    public static final C4456gX1 a0 = new C4456gX1(1, 10);
    public static final C4456gX1 b0 = new C4456gX1(1, 11);
    public static final C4456gX1 c0 = new C4456gX1(1, 12);
    public static final C4456gX1 d0 = new C4456gX1(1, 13);
    public static final C4456gX1 e0 = new C4456gX1(1, 14);
    public static final C4456gX1 f0 = new C4456gX1(1, 15);
    public static final C4456gX1 g0 = new C4456gX1(1, 16);
    public static final C4456gX1 h0 = new C4456gX1(1, 17);
    public static final C4456gX1 i0 = new C4456gX1(1, 18);
    public static final C4456gX1 j0 = new C4456gX1(1, 19);
    public static final C4456gX1 k0 = new C4456gX1(1, 20);
    public static final C4456gX1 l0 = new C4456gX1(1, 21);
    public static final C4456gX1 m0 = new C4456gX1(1, 22);
    public static final C4456gX1 n0 = new C4456gX1(1, 23);
    public static final C4456gX1 o0 = new C4456gX1(1, 24);
    public static final C4456gX1 p0 = new C4456gX1(1, 25);
    public static final C4456gX1 q0 = new C4456gX1(1, 26);
    public static final C4456gX1 r0 = new C4456gX1(1, 27);
    public static final C4456gX1 s0 = new C4456gX1(1, 28);
    public static final C4456gX1 t0 = new C4456gX1(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4456gX1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i = 0;
        List list = null;
        c7192qj2 = null;
        C7192qj2 c7192qj2 = null;
        c3298cB2 = null;
        C3298cB2 c3298cB2 = null;
        b92 = null;
        B92 b92 = null;
        c8114uA2 = null;
        C8114uA2 c8114uA2 = null;
        ma2 = null;
        MA2 ma2 = null;
        ma2 = null;
        MA2 ma3 = null;
        ln0 = null;
        LN0 ln0 = null;
        mn0 = null;
        MN0 mn0 = null;
        li2 = null;
        LI2 li2 = null;
        c6815pK2 = null;
        C6815pK2 c6815pK2 = null;
        c7192qj2 = null;
        C7192qj2 c7192qj3 = null;
        c7518ry1 = null;
        C7518ry1 c7518ry1 = null;
        list = null;
        switch (this.P) {
            case 0:
                return ((J91) obj).b;
            case 1:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 2:
                return "- " + ((J91) obj).b;
            case 3:
                J91 j91 = (J91) obj;
                return NK.h(new StringBuilder("- "), j91.b, !j91.c ? "  (abhi OFF hai)" : "");
            case 4:
                return new JX1((Map) obj);
            case 5:
                return obj;
            case 6:
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                YJ1 yj1 = AbstractC4192fY1.a;
                Boolean bool = Boolean.FALSE;
                List list3 = (AbstractC2894ag3.b(obj2, bool) || obj2 == null) ? null : (List) ((InterfaceC0139Bi0) yj1.Q).k(obj2);
                Object obj3 = list2.get(2);
                List list4 = (AbstractC2894ag3.b(obj3, bool) || obj3 == null) ? null : (List) ((InterfaceC0139Bi0) yj1.Q).k(obj3);
                Object obj4 = list2.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list2.get(3);
                if (!AbstractC2894ag3.b(obj5, bool) && obj5 != null) {
                    list = (List) ((InterfaceC0139Bi0) yj1.Q).k(obj5);
                }
                return new C0950Jd(str, list3, list4, list);
            case 7:
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i < size) {
                    Object obj6 = list5.get(i);
                    arrayList.add((AbstractC2894ag3.b(obj6, Boolean.FALSE) || obj6 == null) ? null : (C0846Id) ((InterfaceC0139Bi0) AbstractC4192fY1.b.Q).k(obj6));
                    i++;
                }
                return arrayList;
            case 8:
                List list6 = (List) obj;
                Object obj7 = list6.get(0);
                EnumC1261Md enumC1261Md = obj7 != null ? (EnumC1261Md) obj7 : null;
                Object obj8 = list6.get(2);
                int iIntValue = (obj8 != null ? (Integer) obj8 : null).intValue();
                Object obj9 = list6.get(3);
                int iIntValue2 = (obj9 != null ? (Integer) obj9 : null).intValue();
                Object obj10 = list6.get(4);
                String str2 = obj10 != null ? (String) obj10 : null;
                switch (enumC1261Md.ordinal()) {
                    case 0:
                        Object obj11 = list6.get(1);
                        YJ1 yj2 = AbstractC4192fY1.g;
                        if (!AbstractC2894ag3.b(obj11, Boolean.FALSE) && obj11 != null) {
                            c7518ry1 = (C7518ry1) ((InterfaceC0139Bi0) yj2.Q).k(obj11);
                        }
                        return new C0846Id(c7518ry1, iIntValue, iIntValue2, str2);
                    case 1:
                        Object obj12 = list6.get(1);
                        YJ1 yj3 = AbstractC4192fY1.h;
                        if (!AbstractC2894ag3.b(obj12, Boolean.FALSE) && obj12 != null) {
                            c7192qj3 = (C7192qj2) ((InterfaceC0139Bi0) yj3.Q).k(obj12);
                        }
                        return new C0846Id(c7192qj3, iIntValue, iIntValue2, str2);
                    case 2:
                        Object obj13 = list6.get(1);
                        YJ1 yj4 = AbstractC4192fY1.c;
                        if (!AbstractC2894ag3.b(obj13, Boolean.FALSE) && obj13 != null) {
                            c6815pK2 = (C6815pK2) ((InterfaceC0139Bi0) yj4.Q).k(obj13);
                        }
                        return new C0846Id(c6815pK2, iIntValue, iIntValue2, str2);
                    case 3:
                        Object obj14 = list6.get(1);
                        YJ1 yj5 = AbstractC4192fY1.d;
                        if (!AbstractC2894ag3.b(obj14, Boolean.FALSE) && obj14 != null) {
                            li2 = (LI2) ((InterfaceC0139Bi0) yj5.Q).k(obj14);
                        }
                        return new C0846Id(li2, iIntValue, iIntValue2, str2);
                    case 4:
                        Object obj15 = list6.get(1);
                        YJ1 yj6 = AbstractC4192fY1.e;
                        if (!AbstractC2894ag3.b(obj15, Boolean.FALSE) && obj15 != null) {
                            mn0 = (MN0) ((InterfaceC0139Bi0) yj6.Q).k(obj15);
                        }
                        return new C0846Id(mn0, iIntValue, iIntValue2, str2);
                    case 5:
                        Object obj16 = list6.get(1);
                        YJ1 yj7 = AbstractC4192fY1.f;
                        if (!AbstractC2894ag3.b(obj16, Boolean.FALSE) && obj16 != null) {
                            ln0 = (LN0) ((InterfaceC0139Bi0) yj7.Q).k(obj16);
                        }
                        return new C0846Id(ln0, iIntValue, iIntValue2, str2);
                    case 6:
                        Object obj17 = list6.get(1);
                        return new C0846Id(obj17 != null ? (String) obj17 : null, iIntValue, iIntValue2, str2);
                    default:
                        throw new C6288nN();
                }
            case 9:
                return new C5873lp(((Float) obj).floatValue());
            case 10:
                List list7 = (List) obj;
                Object obj18 = list7.get(0);
                String str3 = obj18 != null ? (String) obj18 : null;
                Object obj19 = list7.get(1);
                YJ1 yj8 = AbstractC4192fY1.i;
                if (!AbstractC2894ag3.b(obj19, Boolean.FALSE) && obj19 != null) {
                    ma3 = (MA2) ((InterfaceC0139Bi0) yj8.Q).k(obj19);
                }
                return new LN0(str3, ma3);
            case 11:
                return AbstractC2894ag3.b(obj, Boolean.FALSE) ? new C8427vM(C8427vM.h) : new C8427vM(Qh3.b(((Integer) obj).intValue()));
            case 12:
                return new C1794Rg0(((Integer) obj).intValue());
            case TYPE_UINT32_VALUE:
                List list8 = (List) obj;
                Object obj20 = list8.get(0);
                String str4 = obj20 != null ? (String) obj20 : null;
                Object obj21 = list8.get(1);
                YJ1 yj9 = AbstractC4192fY1.i;
                if (!AbstractC2894ag3.b(obj21, Boolean.FALSE) && obj21 != null) {
                    ma2 = (MA2) ((InterfaceC0139Bi0) yj9.Q).k(obj21);
                }
                return new MN0(str4, ma2);
            case TYPE_ENUM_VALUE:
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i < size2) {
                    Object obj22 = list9.get(i);
                    arrayList2.add((AbstractC2894ag3.b(obj22, Boolean.FALSE) || obj22 == null) ? null : (C9248yQ0) ((InterfaceC0139Bi0) AbstractC4192fY1.t.Q).k(obj22));
                    i++;
                }
                return new C9516zQ0(arrayList2);
            case TYPE_SFIXED32_VALUE:
                AbstractC3581dF1.a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag((String) obj);
                AbstractC2894ag3.b(localeForLanguageTag.toLanguageTag(), "und");
                return new C9248yQ0(localeForLanguageTag);
            case 16:
                if (AbstractC2894ag3.b(obj, Boolean.FALSE)) {
                    return new C1935Sp1(9205357640488583168L);
                }
                List list10 = (List) obj;
                Object obj23 = list10.get(0);
                float fFloatValue = (obj23 != null ? (Float) obj23 : null).floatValue();
                Object obj24 = list10.get(1);
                return new C1935Sp1(R73.a(fFloatValue, (obj24 != null ? (Float) obj24 : null).floatValue()));
            case TYPE_SINT32_VALUE:
                List list11 = (List) obj;
                Object obj25 = list11.get(0);
                C9131xz2 c9131xz2 = obj25 != null ? (C9131xz2) obj25 : null;
                Object obj26 = list11.get(1);
                C0833Hz2 c0833Hz2 = obj26 != null ? (C0833Hz2) obj26 : null;
                Object obj27 = list11.get(2);
                C3566dB2[] c3566dB2Arr = C3298cB2.b;
                C3657dY1 c3657dY1 = AbstractC4192fY1.q;
                Boolean bool2 = Boolean.FALSE;
                C3298cB2 c3298cB3 = ((!AbstractC2894ag3.b(obj27, bool2) || (c3657dY1 instanceof C3657dY1)) && obj27 != null) ? (C3298cB2) c3657dY1.P.k(obj27) : null;
                Object obj28 = list11.get(3);
                C8114uA2 c8114uA3 = C8114uA2.c;
                YJ1 yj10 = AbstractC4192fY1.l;
                if (!AbstractC2894ag3.b(obj28, bool2) && obj28 != null) {
                    c8114uA2 = (C8114uA2) ((InterfaceC0139Bi0) yj10.Q).k(obj28);
                }
                return new C7518ry1(c9131xz2.a, c0833Hz2.a, c3298cB3.a, c8114uA2, null, null, 0, Integer.MIN_VALUE, null);
            case TYPE_SINT64_VALUE:
                List list12 = (List) obj;
                Object obj29 = list12.get(0);
                int i2 = C8427vM.i;
                C3657dY1 c3657dY2 = AbstractC4192fY1.p;
                Boolean bool3 = Boolean.FALSE;
                C8427vM c8427vM = ((!AbstractC2894ag3.b(obj29, bool3) || (c3657dY2 instanceof C3657dY1)) && obj29 != null) ? (C8427vM) c3657dY2.P.k(obj29) : null;
                Object obj30 = list12.get(1);
                C3657dY1 c3657dY3 = AbstractC4192fY1.r;
                C1935Sp1 c1935Sp1 = ((!AbstractC2894ag3.b(obj30, bool3) || (c3657dY3 instanceof C3657dY1)) && obj30 != null) ? (C1935Sp1) c3657dY3.P.k(obj30) : null;
                Object obj31 = list12.get(2);
                return new B92((obj31 != null ? (Float) obj31 : null).floatValue(), c8427vM.a, c1935Sp1.a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                List list13 = (List) obj;
                Object obj32 = list13.get(0);
                int i3 = C8427vM.i;
                C3657dY1 c3657dY4 = AbstractC4192fY1.p;
                Boolean bool4 = Boolean.FALSE;
                C8427vM c8427vM2 = ((!AbstractC2894ag3.b(obj32, bool4) || (c3657dY4 instanceof C3657dY1)) && obj32 != null) ? (C8427vM) c3657dY4.P.k(obj32) : null;
                Object obj33 = list13.get(1);
                C3566dB2[] c3566dB2Arr2 = C3298cB2.b;
                C3657dY1 c3657dY5 = AbstractC4192fY1.q;
                C3298cB2 c3298cB4 = ((!AbstractC2894ag3.b(obj33, bool4) || (c3657dY5 instanceof C3657dY1)) && obj33 != null) ? (C3298cB2) c3657dY5.P.k(obj33) : null;
                Object obj34 = list13.get(2);
                C1794Rg0 c1794Rg0 = C1794Rg0.P;
                C1794Rg0 c1794Rg1 = (AbstractC2894ag3.b(obj34, bool4) || obj34 == null) ? null : (C1794Rg0) ((InterfaceC0139Bi0) AbstractC4192fY1.m.Q).k(obj34);
                Object obj35 = list13.get(3);
                C1378Ng0 c1378Ng0 = obj35 != null ? (C1378Ng0) obj35 : null;
                Object obj36 = list13.get(4);
                C1482Og0 c1482Og0 = obj36 != null ? (C1482Og0) obj36 : null;
                Object obj37 = list13.get(6);
                String str5 = obj37 != null ? (String) obj37 : null;
                Object obj38 = list13.get(7);
                C3298cB2 c3298cB5 = ((!AbstractC2894ag3.b(obj38, bool4) || (c3657dY5 instanceof C3657dY1)) && obj38 != null) ? (C3298cB2) c3657dY5.P.k(obj38) : null;
                Object obj39 = list13.get(8);
                C5873lp c5873lp = (AbstractC2894ag3.b(obj39, bool4) || obj39 == null) ? null : (C5873lp) ((InterfaceC0139Bi0) AbstractC4192fY1.n.Q).k(obj39);
                Object obj40 = list13.get(9);
                C7846tA2 c7846tA2 = (AbstractC2894ag3.b(obj40, bool4) || obj40 == null) ? null : (C7846tA2) ((InterfaceC0139Bi0) AbstractC4192fY1.k.Q).k(obj40);
                Object obj41 = list13.get(10);
                C9516zQ0 c9516zQ0 = C9516zQ0.Q;
                C9516zQ0 c9516zQ1 = (AbstractC2894ag3.b(obj41, bool4) || obj41 == null) ? null : (C9516zQ0) ((InterfaceC0139Bi0) AbstractC4192fY1.s.Q).k(obj41);
                Object obj42 = list13.get(11);
                C8427vM c8427vM3 = ((!AbstractC2894ag3.b(obj42, bool4) || (c3657dY4 instanceof C3657dY1)) && obj42 != null) ? (C8427vM) c3657dY4.P.k(obj42) : null;
                Object obj43 = list13.get(12);
                C0521Ez2 c0521Ez2 = (AbstractC2894ag3.b(obj43, bool4) || obj43 == null) ? null : (C0521Ez2) ((InterfaceC0139Bi0) AbstractC4192fY1.j.Q).k(obj43);
                Object obj44 = list13.get(13);
                B92 b93 = B92.d;
                YJ1 yj11 = AbstractC4192fY1.o;
                if (!AbstractC2894ag3.b(obj44, bool4) && obj44 != null) {
                    b92 = (B92) ((InterfaceC0139Bi0) yj11.Q).k(obj44);
                }
                return new C7192qj2(c8427vM2.a, c3298cB4.a, c1794Rg1, c1378Ng0, c1482Og0, null, str5, c3298cB5.a, c5873lp, c7846tA2, c9516zQ1, c8427vM3.a, c0521Ez2, b92, 49184);
            case 20:
                return new C0521Ez2(((Integer) obj).intValue());
            case 21:
                List list14 = (List) obj;
                return new C7846tA2(((Number) list14.get(0)).floatValue(), ((Number) list14.get(1)).floatValue());
            case 22:
                List list15 = (List) obj;
                Object obj45 = list15.get(0);
                C3566dB2[] c3566dB2Arr3 = C3298cB2.b;
                C3657dY1 c3657dY6 = AbstractC4192fY1.q;
                Boolean bool5 = Boolean.FALSE;
                C3298cB2 c3298cB6 = ((!AbstractC2894ag3.b(obj45, bool5) || (c3657dY6 instanceof C3657dY1)) && obj45 != null) ? (C3298cB2) c3657dY6.P.k(obj45) : null;
                Object obj46 = list15.get(1);
                if ((!AbstractC2894ag3.b(obj46, bool5) || (c3657dY6 instanceof C3657dY1)) && obj46 != null) {
                    c3298cB2 = (C3298cB2) c3657dY6.P.k(obj46);
                }
                return new C8114uA2(c3298cB6.a, c3298cB2.a);
            case 23:
                List list16 = (List) obj;
                Object obj47 = list16.get(0);
                YJ1 yj12 = AbstractC4192fY1.h;
                Boolean bool6 = Boolean.FALSE;
                C7192qj2 c7192qj4 = (AbstractC2894ag3.b(obj47, bool6) || obj47 == null) ? null : (C7192qj2) ((InterfaceC0139Bi0) yj12.Q).k(obj47);
                Object obj48 = list16.get(1);
                C7192qj2 c7192qj5 = (AbstractC2894ag3.b(obj48, bool6) || obj48 == null) ? null : (C7192qj2) ((InterfaceC0139Bi0) yj12.Q).k(obj48);
                Object obj49 = list16.get(2);
                C7192qj2 c7192qj6 = (AbstractC2894ag3.b(obj49, bool6) || obj49 == null) ? null : (C7192qj2) ((InterfaceC0139Bi0) yj12.Q).k(obj49);
                Object obj50 = list16.get(3);
                if (!AbstractC2894ag3.b(obj50, bool6) && obj50 != null) {
                    c7192qj2 = (C7192qj2) ((InterfaceC0139Bi0) yj12.Q).k(obj50);
                }
                return new MA2(c7192qj4, c7192qj5, c7192qj6, c7192qj2);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                List list17 = (List) obj;
                Object obj51 = list17.get(0);
                int iIntValue3 = (obj51 != null ? (Integer) obj51 : null).intValue();
                Object obj52 = list17.get(1);
                return new SA2(Pa3.b(iIntValue3, (obj52 != null ? (Integer) obj52 : null).intValue()));
            case 25:
                if (AbstractC2894ag3.b(obj, Boolean.FALSE)) {
                    return new C3298cB2(C3298cB2.c);
                }
                List list18 = (List) obj;
                Object obj53 = list18.get(0);
                float fFloatValue2 = (obj53 != null ? (Float) obj53 : null).floatValue();
                Object obj54 = list18.get(1);
                return new C3298cB2(Xa3.p(fFloatValue2, (obj54 != null ? (C3566dB2) obj54 : null).a));
            case 26:
                return new LI2(obj != null ? (String) obj : null);
            case 27:
                return new C6815pK2(obj != null ? (String) obj : null);
            case 28:
                GD0 gd0 = MayaForegroundService.T5;
                MayaForegroundService.G6 = true;
                return new C2501Yb(5);
            default:
                return ((C4732hZ1) obj).a;
        }
    }
}
