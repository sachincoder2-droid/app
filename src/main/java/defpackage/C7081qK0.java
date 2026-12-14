package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: qK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7081qK0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7081qK0(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C9644zu c9644zu) {
        super(1);
        this.P = 4;
        this.Q = c3639dU;
        this.S = interfaceC6123mk1;
        this.R = c9644zu;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String string;
        String str;
        int i = 14;
        int i2 = 10;
        int i3 = 2;
        int i4 = 4;
        int i5 = 0;
        Object obj2 = null;
        int i6 = 3;
        UG2 ug2 = UG2.a;
        Object obj3 = this.R;
        Object obj4 = this.Q;
        Object obj5 = this.S;
        switch (this.P) {
            case 0:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                List list = (List) obj4;
                int size = list.size();
                while (true) {
                    C7616sK0 c7616sK0 = (C7616sK0) obj3;
                    if (i5 >= size) {
                        if (c7616sK0 != null) {
                            c7616sK0.a(abstractC4112fE1);
                        }
                        ((InterfaceC6123mk1) obj5).getValue();
                        return ug2;
                    }
                    C7616sK0 c7616sK1 = (C7616sK0) list.get(i5);
                    if (c7616sK1 != c7616sK0) {
                        c7616sK1.a(abstractC4112fE1);
                    }
                    i5++;
                }
                break;
            case 1:
                AbstractC5030if3.f((WU) obj4, null, 0, new BL0((C2801aL0) obj3, (JK0) obj, (Context) obj5, null), 3);
                return ug2;
            case 2:
                C1625Pq c1625Pq = new C1625Pq(i6, (EnumC3077bN0) obj3, (InterfaceC6123mk1) ((InterfaceC2232Vl2) obj5));
                InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) obj4;
                interfaceC6289nN0.f().a(c1625Pq);
                return new C4317g1(interfaceC6289nN0, c1625Pq, 5);
            case 3:
                double dDoubleValue = ((Number) obj).doubleValue();
                C5771lR2 c5771lR2 = (C5771lR2) obj3;
                String str2 = c5771lR2.a;
                Double dValueOf = Double.valueOf(dDoubleValue);
                C0029Ag2 c0029Ag2 = (C0029Ag2) ((Map) obj5).get(c5771lR2.a);
                ((InterfaceC0763Hi0) obj4).q(str2, c5771lR2.b, dValueOf, c0029Ag2 != null ? Double.valueOf(c0029Ag2.d) : null);
                return ug2;
            case 4:
                ((InterfaceC6123mk1) obj5).setValue(null);
                AbstractC5030if3.f((WU) obj4, null, 0, new NW0((C9644zu) obj3, (C5625ku) obj, null), 3);
                return ug2;
            case 5:
                AbstractC5030if3.f((WU) obj4, null, 0, new C3652dX0((FT) obj3, (XS) obj, (Context) obj5, null), 3);
                return ug2;
            case 6:
                C1625Pq c1625Pq2 = new C1625Pq(i4, (WU) obj3, (C9354yo1) obj5);
                InterfaceC6289nN0 interfaceC6289nN1 = (InterfaceC6289nN0) obj4;
                interfaceC6289nN1.f().a(c1625Pq2);
                return new C4317g1(interfaceC6289nN1, c1625Pq2, 6);
            case 7:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                J91 j91 = (J91) obj3;
                C4724hX1.f((C4724hX1) obj4, j91.a, null, bool, 2);
                C2628Zg2 c2628Zg2 = (C2628Zg2) obj5;
                ListIterator listIterator = c2628Zg2.listIterator();
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    if (!c2042Tq0.hasNext()) {
                        i5 = -1;
                    } else if (((J91) c2042Tq0.next()).a != j91.a) {
                        i5++;
                    }
                }
                if (i5 >= 0) {
                    c2628Zg2.set(i5, J91.a((J91) c2628Zg2.get(i5), 0L, null, zBooleanValue, 11));
                }
                return ug2;
            case 8:
                String str3 = (String) obj;
                J91 j91A = ((C4724hX1) obj4).a(str3);
                C2628Zg2 c2628Zg3 = (C2628Zg2) obj3;
                AbstractC8159uM.w(c2628Zg3, new C1562Pa0(20, str3, j91A), true);
                c2628Zg3.add(j91A);
                ((InterfaceC6123mk1) obj5).setValue(Boolean.FALSE);
                return ug2;
            case 9:
                List list2 = (List) obj4;
                ((C6009mK0) obj).j(list2.size(), new ZW0(i6, list2), new ZW0(i4, list2), new JN(new C4283ft(list2, (Set) obj3, (U7) ((InterfaceC0555Fi0) obj5), i3), true, -632812321));
                return ug2;
            case 10:
                C6343na2 c6343na2 = (C6343na2) obj3;
                AbstractC5030if3.f((WU) obj4, null, 0, new C0552Fh1(c6343na2, ((Number) obj).floatValue(), null), 3).U(new C0448Eh1(c6343na2, (InterfaceC0035Ai0) obj5, 1));
                return ug2;
            case 11:
                N22 n22 = (N22) obj;
                int length = n22.f.a.a.O.length();
                ((C8798wj1) obj4).getClass();
                C8798wj1.n((C2015Tj1) obj3, (R22) obj5, n22, 0, length);
                return ug2;
            case 12:
                C5137j42 c5137j42 = (C5137j42) obj;
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                C8352v42 c8352v42 = C7548s42.d;
                InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[2];
                c8352v42.a(c5137j42, (String) obj4);
                C5398k30 c5398k30 = (C5398k30) obj3;
                if (c5398k30.c()) {
                    c5137j42.f(AbstractC4871i42.t, new I0(null, new C9016xZ0(c5398k30, (C3639dU) ((WU) obj5))));
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                AbstractC4112fE1 abstractC4112fE2 = (AbstractC4112fE1) obj;
                C2351Wp1 c2351Wp1 = (C2351Wp1) obj4;
                AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) obj3;
                InterfaceC3145bd1 interfaceC3145bd1 = (InterfaceC3145bd1) obj5;
                if (c2351Wp1.d0) {
                    AbstractC4112fE1.f(abstractC4112fE2, abstractC4380gE1, interfaceC3145bd1.V(c2351Wp1.b0), interfaceC3145bd1.V(c2351Wp1.c0));
                } else {
                    AbstractC4112fE1.d(abstractC4112fE2, abstractC4380gE1, interfaceC3145bd1.V(c2351Wp1.b0), interfaceC3145bd1.V(c2351Wp1.c0));
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                AbstractC4112fE1 abstractC4112fE3 = (AbstractC4112fE1) obj;
                C2559Yp1 c2559Yp1 = (C2559Yp1) obj4;
                long j = ((WB0) c2559Yp1.b0.k((InterfaceC3145bd1) obj3)).a;
                if (c2559Yp1.c0) {
                    AbstractC4112fE1.g(abstractC4112fE3, (AbstractC4380gE1) obj5, (int) (j >> 32), (int) (j & 4294967295L));
                } else {
                    AbstractC4112fE1.i(abstractC4112fE3, (AbstractC4380gE1) obj5, (int) (j >> 32), (int) (j & 4294967295L), null, 12);
                }
                return ug2;
            case TYPE_SFIXED32_VALUE:
                C6288nN c6288nNJ = AbstractC4088f83.j((InterfaceC0139Bi0) obj4, obj3, null);
                if (c6288nNJ != null) {
                    AbstractC6327nW2.d((PU) obj5, c6288nNJ);
                }
                return ug2;
            case 16:
                Activity activity = (Activity) obj3;
                C9138y1 c9138y1 = new C9138y1(activity, i3);
                InterfaceC6289nN0 interfaceC6289nN2 = (InterfaceC6289nN0) obj4;
                interfaceC6289nN2.f().a(c9138y1);
                return new C6695ot1(interfaceC6289nN2, c9138y1, (boolean[]) obj5, activity, 0);
            case TYPE_SINT32_VALUE:
                List list3 = (List) obj4;
                ((C6009mK0) obj).j(list3.size(), new ZW0(i2, list3), new ZW0(11, list3), new JN(new C4283ft(list3, (EnumC3218bu0) obj3, (InterfaceC0139Bi0) obj5, i6), true, -632812321));
                return ug2;
            case TYPE_SINT64_VALUE:
                List list4 = (List) obj4;
                ((C6009mK0) obj).j(list4.size(), new ZW0(i, list4), new ZW0(15, list4), new JN(new C4283ft(list4, (EnumC1543Ov1) obj3, (G3) ((InterfaceC0139Bi0) obj5), i4), true, -632812321));
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC4112fE1 abstractC4112fE4 = (AbstractC4112fE1) obj;
                C1863Rx1 c1863Rx1 = (C1863Rx1) obj4;
                AbstractC4380gE1 abstractC4380gE2 = (AbstractC4380gE1) obj3;
                InterfaceC3145bd1 interfaceC3145bd2 = (InterfaceC3145bd1) obj5;
                if (c1863Rx1.f0) {
                    AbstractC4112fE1.f(abstractC4112fE4, abstractC4380gE2, interfaceC3145bd2.V(c1863Rx1.b0), interfaceC3145bd2.V(c1863Rx1.c0));
                } else {
                    AbstractC4112fE1.d(abstractC4112fE4, abstractC4380gE2, interfaceC3145bd2.V(c1863Rx1.b0), interfaceC3145bd2.V(c1863Rx1.c0));
                }
                return ug2;
            case 20:
                C2383Wx1 c2383Wx1 = (C2383Wx1) obj5;
                InterfaceC3145bd1 interfaceC3145bd3 = (InterfaceC3145bd1) obj3;
                AbstractC4112fE1.d((AbstractC4112fE1) obj, (AbstractC4380gE1) obj4, interfaceC3145bd3.V(c2383Wx1.b0.a(interfaceC3145bd3.getLayoutDirection())), interfaceC3145bd3.V(c2383Wx1.b0.d()));
                return ug2;
            case 21:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    AbstractC5030if3.f((WU) obj4, null, 0, new TA1((Context) obj3, (C5434kA1) obj5, uri, null), 3);
                }
                return ug2;
            case 22:
                UK2 uk2 = (UK2) obj4;
                uk2.setOnOneShotFinished(new QA0((C5732lI) obj5, 25));
                uk2.setOnFailed((InterfaceC0035Ai0) obj3);
                uk2.setOnFirstClipStarted(C0828Hy1.U);
                return new P2(uk2, i);
            case 23:
                C1625Pq c1625Pq3 = new C1625Pq((UK2) obj3, (InterfaceC6123mk1) obj5);
                InterfaceC6289nN0 interfaceC6289nN3 = (InterfaceC6289nN0) obj4;
                interfaceC6289nN3.f().a(c1625Pq3);
                return new C4317g1(interfaceC6289nN3, c1625Pq3, 8);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int iIntValue = ((Number) obj).intValue();
                List list5 = KH1.a;
                return KH1.v("report", iIntValue, (String) obj4, new C5911ly1("where", (String) obj3), new C5911ly1("room", (String) obj5));
            case 25:
                int iIntValue2 = ((Number) obj).intValue();
                List list6 = KH1.a;
                String str4 = ((XI1) obj4).a;
                String str5 = (String) obj3;
                if (str5.equals("carrom")) {
                    Set set = AbstractC6508oB.a;
                    string = new JSONObject().put("physics", 1).toString();
                } else {
                    string = "{}";
                }
                return KH1.p("invite.send", iIntValue2, new C5911ly1("to", str4), new C5911ly1("game", str5), new C5911ly1("options", KH1.j(string)), new C5911ly1("room", (String) obj5));
            case 26:
                C6869pY0 c6869pY0 = (C6869pY0) obj;
                String string2 = AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0.a()).get(1)).toString();
                String strD = AbstractC7653sT1.d(string2);
                String str6 = (String) ((Map) obj4).get(strD);
                if (str6 == null || str6.length() <= 0) {
                    str6 = null;
                }
                EnumC7118qT1 enumC7118qT1A = AbstractC7653sT1.a(string2);
                if (enumC7118qT1A != null && (str = (String) ((Map) obj5).get(enumC7118qT1A)) != null && (!AbstractC8011tn2.o(str))) {
                    obj2 = str;
                }
                if (str6 != null) {
                    return str6;
                }
                if (obj2 != null) {
                    return obj2;
                }
                ((LinkedHashMap) obj3).putIfAbsent(strD, string2);
                return c6869pY0.a.group();
            case 27:
                JX1 jx1 = (JX1) obj4;
                if (!jx1.b.containsKey(obj3)) {
                    jx1.a.remove(obj3);
                    IX1 ix1 = (IX1) obj5;
                    jx1.b.put(obj3, ix1);
                    return new C9406z1(ix1, jx1, obj3, i6);
                }
                throw new IllegalArgumentException(("Key " + obj3 + " was used multiple times ").toString());
            case 28:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                ((InterfaceC6123mk1) obj5).setValue(bool2);
                ((C7273r30) obj4).b(zBooleanValue2);
                F53.c((Context) obj3);
                return ug2;
            default:
                String str7 = (String) obj;
                C7328rF0 c7328rF0 = (C7328rF0) obj4;
                if (str7.length() - c7328rF0.c().length() >= 10) {
                    C3639dU c3639dU = AbstractC1698Qi0.a;
                    AbstractC1698Qi0.b((Context) obj3, AbstractC6079mb1.e("KEYGUIDE pasted via=field shape=", Dg3.m(str7), " from=wizard"));
                }
                ((InterfaceC6123mk1) obj5).setValue(Boolean.FALSE);
                c7328rF0.a.setValue(str7);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7081qK0(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7081qK0(String str, String str2) {
        super(1);
        this.P = 24;
        this.Q = str;
        this.R = "dm";
        this.S = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7081qK0(ArrayList arrayList, C7616sK0 c7616sK0, boolean z, InterfaceC6123mk1 interfaceC6123mk1) {
        super(1);
        this.P = 0;
        this.Q = arrayList;
        this.R = c7616sK0;
        this.S = interfaceC6123mk1;
    }
}
