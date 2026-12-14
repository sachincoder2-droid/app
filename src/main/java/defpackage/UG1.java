package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class UG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ SF1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UG1(int i, C5730lH1 c5730lH1, SF1 sf1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = i;
        this.T = c5730lH1;
        this.U = sf1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((UG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new UG1(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        UG2 ug2;
        C0675Gm0 c0675Gm0;
        Object nu1;
        F00 f00;
        Object objPrevious;
        FW1 fw1;
        Map mapSingletonMap;
        UG2 ug3;
        Iterator it;
        String strU;
        String strU2;
        XI1 xi1M;
        C2375Wv1 c2375Wv1;
        C5042ii0 c5042ii0;
        Gg3.i(obj);
        int i = this.S;
        C5730lH1 c5730lH1 = this.T;
        int i2 = c5730lH1.G;
        UG2 ug4 = UG2.a;
        if (i != i2) {
            return ug4;
        }
        SF1 sf1 = this.U;
        if (sf1 instanceof QF1) {
            JSONObject jSONObject = ((QF1) sf1).a;
            List list = KH1.a;
            List listB = KH1.b("friends", jSONObject);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listB.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                List list2 = KH1.a;
                if (!zHasNext) {
                    break;
                }
                Object next = it2.next();
                C3971ei0 c3971ei0G = KH1.g(next instanceof JSONObject ? (JSONObject) next : null);
                if (c3971ei0G != null) {
                    arrayList.add(c3971ei0G);
                }
            }
            List listB2 = KH1.b("requests", jSONObject);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listB2) {
                JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                if (jSONObject2 != null) {
                    XI1 xi1M2 = KH1.m(jSONObject2.opt("from"));
                    if (xi1M2 != null) {
                        c5042ii0 = new C5042ii0(xi1M2.a, xi1M2.b, false);
                    } else {
                        XI1 xi1M3 = KH1.m(jSONObject2.opt("to"));
                        if (xi1M3 != null) {
                            c5042ii0 = new C5042ii0(xi1M3.a, xi1M3.b, true);
                        } else {
                            String strU3 = KH1.u("id", jSONObject2);
                            if (strU3 == null) {
                                c5042ii0 = null;
                            } else {
                                c5042ii0 = new C5042ii0(strU3, jSONObject2.optString("name"), AbstractC2894ag3.b(jSONObject2.optString("dir"), "out") || jSONObject2.optBoolean("outgoing", false));
                            }
                        }
                    }
                } else {
                    c5042ii0 = null;
                }
                if (c5042ii0 != null) {
                    arrayList2.add(c5042ii0);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList<C2375Wv1> arrayList4 = new ArrayList();
            for (Object obj3 : KH1.b("invites", jSONObject)) {
                JSONObject jSONObject3 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                if (jSONObject3 != null) {
                    if (!jSONObject3.has("to") || jSONObject3.has("from")) {
                        C1662Pz0 c1662Pz0H = KH1.h(jSONObject3);
                        if (c1662Pz0H != null) {
                            arrayList3.add(c1662Pz0H);
                        }
                    } else {
                        String strU4 = KH1.u("invite", jSONObject3);
                        if (strU4 == null || (xi1M = KH1.m(jSONObject3.opt("to"))) == null) {
                            c2375Wv1 = null;
                        } else {
                            String strOptString = jSONObject3.optString("game");
                            String strT = KH1.t(jSONObject3);
                            if (strT == null) {
                                GD0 gd0 = HD0.Q;
                                strT = "not_reached";
                            }
                            c2375Wv1 = new C2375Wv1(strU4, xi1M, strOptString, strT, KH1.r(jSONObject3), AbstractC9316yf3.i(jSONObject3.optInt("expires_in", 120), 0, 120));
                        }
                        if (c2375Wv1 != null) {
                            arrayList4.add(c2375Wv1);
                        }
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            HashMap map = new HashMap();
            Iterator it3 = KH1.b("dm_unread", jSONObject).iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                JSONObject jSONObject4 = next2 instanceof JSONObject ? (JSONObject) next2 : null;
                if (jSONObject4 != null) {
                    JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray("messages");
                    if (jSONArrayOptJSONArray != null) {
                        XI1 xi1M4 = KH1.m(jSONObject4.opt("from"));
                        if ((xi1M4 != null && (strU2 = xi1M4.a) != null) || (strU2 = KH1.u("from", jSONObject4)) != null) {
                            it = it3;
                            int length = jSONArrayOptJSONArray.length();
                            ug3 = ug4;
                            int i3 = 0;
                            while (i3 < length) {
                                int i4 = length;
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                                if (jSONObjectOptJSONObject != null) {
                                    if (!jSONObjectOptJSONObject.has("from")) {
                                        jSONObjectOptJSONObject.put("from", strU2);
                                    }
                                    E00 e00C = KH1.c(jSONObjectOptJSONObject);
                                    if (e00C != null) {
                                        arrayList5.add(e00C);
                                    }
                                }
                                i3++;
                                length = i4;
                            }
                            if (jSONObject4.has("count")) {
                                int iOptInt = jSONObject4.optInt("count", 0);
                                if (iOptInt < 0) {
                                    iOptInt = 0;
                                }
                                map.put(strU2, Integer.valueOf(iOptInt));
                            }
                        }
                    } else {
                        ug3 = ug4;
                        it = it3;
                        if (jSONObject4.has("text")) {
                            E00 e00C2 = KH1.c(jSONObject4);
                            if (e00C2 != null) {
                                arrayList5.add(e00C2);
                            }
                        } else {
                            XI1 xi1M5 = KH1.m(jSONObject4.opt("from"));
                            if ((xi1M5 != null && (strU = xi1M5.a) != null) || (strU = KH1.u("from", jSONObject4)) != null) {
                                int iOptInt2 = jSONObject4.optInt("count", 0);
                                if (iOptInt2 < 0) {
                                    iOptInt2 = 0;
                                }
                                map.put(strU, Integer.valueOf(iOptInt2));
                            }
                        }
                    }
                    it3 = it;
                    ug4 = ug3;
                }
            }
            ug2 = ug4;
            XI1 xi1M6 = KH1.m(jSONObject.opt("me"));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("room");
            FW1 fw1Q = jSONObjectOptJSONObject2 != null ? KH1.q(jSONObjectOptJSONObject2) : null;
            c5730lH1.F = true;
            c5730lH1.H = 0;
            C2544Yl2 c2544Yl2 = c5730lH1.b;
            HF1 hf1 = new HF1(6, 6, 0L, null);
            c2544Yl2.getClass();
            c2544Yl2.j(null, hf1);
            int size = arrayList.size();
            int size2 = arrayList2.size();
            int size3 = arrayList4.size() + arrayList3.size();
            boolean z = fw1Q != null;
            StringBuilder sbK = AbstractC1329Mu.k(size, size2, "online friends=", " requests=", " invites=");
            sbK.append(size3);
            sbK.append(" room=");
            sbK.append(z);
            C5730lH1.S(sbK.toString());
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C5998mH1 c5998mH1 = (C5998mH1) c5730lH1.d.getValue();
            XI1 xi1 = xi1M6 == null ? c5998mH1.a : xi1M6;
            ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C3971ei0 c3971ei0 = (C3971ei0) it4.next();
                C3971ei0 c3971ei0B = c5998mH1.b(c3971ei0.a);
                Iterator it5 = it4;
                if (c3971ei0.c == EnumC8689wK1.UNKNOWN && c3971ei0B != null) {
                    c3971ei0 = new C3971ei0(c3971ei0.a, c3971ei0.b, c3971ei0B.c, Math.max(c3971ei0.d, c3971ei0B.d));
                }
                arrayList6.add(c3971ei0);
                c5730lH1 = c5730lH1;
                arrayList3 = arrayList3;
                it4 = it5;
                jElapsedRealtime = jElapsedRealtime;
            }
            C5730lH1 c5730lH2 = c5730lH1;
            ArrayList arrayList7 = arrayList3;
            long j = jElapsedRealtime;
            HashSet hashSet = new HashSet();
            ArrayList arrayList8 = new ArrayList();
            for (Object obj4 : arrayList6) {
                if (hashSet.add(((C3971ei0) obj4).a)) {
                    arrayList8.add(obj4);
                }
            }
            List listL0 = AbstractC6552oM.l0(arrayList8, 250);
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList9 = new ArrayList();
            for (Object obj5 : arrayList2) {
                C5042ii0 c5042ii1 = (C5042ii0) obj5;
                if (hashSet2.add(new C5911ly1(c5042ii1.a, Boolean.valueOf(c5042ii1.c)))) {
                    arrayList9.add(obj5);
                }
            }
            C5998mH1 c5998mH1A = C5998mH1.a(c5998mH1, xi1, listL0, arrayList9, null, null, 24);
            Iterator it6 = AbstractC6552oM.k0(arrayList5, B52.b(C3836eC1.l0, C3836eC1.m0)).iterator();
            while (it6.hasNext()) {
                c5998mH1A = AbstractC3409cc3.f(c5998mH1A, (E00) it6.next());
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                Map map2 = c5998mH1A.e;
                F00 f01 = (F00) map2.get(str);
                if (f01 == null) {
                    f01 = new F00(str);
                }
                F00 f00A = F00.a(f01, null, Math.max(f01.c, iIntValue), 0L, 11);
                if (map2.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap(str, f00A);
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                    linkedHashMap.put(str, f00A);
                    mapSingletonMap = linkedHashMap;
                }
                c5998mH1A = C5998mH1.a(c5998mH1A, null, null, null, null, mapSingletonMap, 15);
            }
            c5730lH2.M(c5998mH1A, false);
            Iterator it7 = arrayList7.iterator();
            while (true) {
                boolean zHasNext2 = it7.hasNext();
                c0675Gm0 = C0675Gm0.a0;
                if (!zHasNext2) {
                    break;
                }
                C1662Pz0 c1662Pz0 = (C1662Pz0) it7.next();
                if (!((C5998mH1) c5730lH2.d.getValue()).c(c1662Pz0.b.a)) {
                    ED0 ed0C = c5730lH2.y.c(c1662Pz0.a);
                    long j2 = j;
                    c5730lH2.y.d(c1662Pz0, j2);
                    if (ed0C == null) {
                        c0675Gm0.U(c5730lH2.a, c1662Pz0);
                    }
                    j = j2;
                }
            }
            long j3 = j;
            for (C2375Wv1 c2375Wv2 : arrayList4) {
                ED0 ed0C2 = c5730lH2.y.c(c2375Wv2.a);
                C0440Ef1 c0440Ef1 = c5730lH2.y;
                LinkedHashMap linkedHashMap2 = c0440Ef1.a;
                ED0 ed0 = (ED0) linkedHashMap2.get(c2375Wv2.a);
                if (ed0 != null) {
                    ED0 ed0E = c0440Ef1.e(c2375Wv2.a, j3, c2375Wv2.d, c2375Wv2.e);
                    if (ed0E != null) {
                        ed0 = ed0E;
                    }
                } else {
                    GD0 gd1 = HD0.Q;
                    String str2 = c2375Wv2.d;
                    gd1.getClass();
                    HD0 hd0S = GD0.s(str2);
                    if (hd0S == null) {
                        hd0S = HD0.T;
                    }
                    long j4 = (((long) c2375Wv2.f) * 1000) + j3;
                    String str3 = c2375Wv2.a;
                    ed0 = new ED0(str3, str3, true, c2375Wv2.b, c2375Wv2.c, hd0S, c2375Wv2.e, j3, j4, 512);
                    linkedHashMap2.put(str3, ed0);
                }
                if (ed0C2 != null && !ed0C2.f.P) {
                    c5730lH2.V(ed0);
                }
            }
            c5730lH2.C();
            if (fw1Q != null) {
                c5730lH2.f(new EH1(fw1Q));
            }
            if (fw1Q == null && (fw1 = (FW1) c5730lH2.h.getValue()) != null) {
                XI1 xi2 = ((C5998mH1) c5730lH2.d.getValue()).a;
                String str4 = xi2 != null ? xi2.a : null;
                if (str4 == null) {
                    str4 = "";
                }
                if (fw1.e(str4)) {
                    c5730lH2.h.i(null);
                    C2544Yl2 c2544Yl3 = c5730lH2.j;
                    Q50 q50 = Q50.O;
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, q50);
                } else {
                    GW1 gw1 = fw1.h;
                    if (gw1 == GW1.PLAYING || gw1 == GW1.LOBBY) {
                        C2544Yl2 c2544Yl4 = c5730lH2.h;
                        FW1 fw1A = FW1.a(fw1, null, 0, null, GW1.ABORTED, "gone", false, null, null, 0, null, null, null, null, 33553791);
                        c2544Yl4.getClass();
                        c2544Yl4.j(null, fw1A);
                    }
                }
            }
            C5998mH1 c5998mH2 = (C5998mH1) c5730lH2.d.getValue();
            ArrayList arrayList10 = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
            Iterator it8 = arrayList5.iterator();
            while (it8.hasNext()) {
                arrayList10.add(((E00) it8.next()).a);
            }
            for (String str5 : B52.g(AbstractC6552oM.t0(arrayList10), map.keySet())) {
                if (!AbstractC2894ag3.b(str5, c5730lH2.t) && (f00 = (F00) c5998mH2.e.get(str5)) != null && f00.c > 0) {
                    List list3 = f00.b;
                    ListIterator listIterator = list3.listIterator(list3.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                    } while (!(!((E00) objPrevious).b));
                    E00 e00 = (E00) objPrevious;
                    if (e00 != null) {
                        C3971ei0 c3971ei0B2 = c5998mH2.b(str5);
                        c0675Gm0.V(c5730lH2.a, c3971ei0B2 != null ? new XI1(c3971ei0B2.a, c3971ei0B2.b) : new XI1(str5, ""), e00.c, f00.c);
                    }
                }
            }
            Context context = c5730lH2.a;
            try {
                nu1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("name_offered", false));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj6 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj6;
            }
            if (!((Boolean) nu1).booleanValue()) {
                String str6 = xi1M6 != null ? xi1M6.b : null;
                if (str6 == null || AbstractC8011tn2.o(str6)) {
                    AbstractC5030if3.f(c5730lH2.w, null, 0, new EG1(c5730lH2, null), 3);
                } else {
                    try {
                        context.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("name_offered", true).apply();
                    } catch (Throwable unused) {
                    }
                }
            }
            AbstractC6065mY0 abstractC6065mY0 = (AbstractC6065mY0) c5730lH2.n.getValue();
            C5529kY0 c5529kY0 = abstractC6065mY0 instanceof C5529kY0 ? (C5529kY0) abstractC6065mY0 : null;
            String str7 = c5529kY0 != null ? c5529kY0.a : null;
            if (str7 != null) {
                AbstractC6065mY0 abstractC6065mY1 = (AbstractC6065mY0) c5730lH2.n.getValue();
                int i5 = abstractC6065mY1 instanceof C4995iY0 ? ((C4995iY0) abstractC6065mY1).c : abstractC6065mY1 instanceof C5529kY0 ? ((C5529kY0) abstractC6065mY1).f : 2;
                C5730lH1.S("queue rejoin " + str7 + " size=" + i5);
                AbstractC5030if3.f(c5730lH2.w, null, 0, new LG1(c5730lH2, str7, i5, null), 3);
            }
        } else {
            ug2 = ug4;
            if (sf1 instanceof OF1) {
                C5730lH1.S("hello refused " + ((OF1) sf1).a);
                if (AbstractC2894ag3.b(((OF1) this.U).a, "licence_required")) {
                    this.T.n("hello refused");
                    C2544Yl2 c2544Yl5 = this.T.b;
                    HF1 hf2 = new HF1(9, 2, 0L, ((OF1) this.U).a);
                    c2544Yl5.getClass();
                    c2544Yl5.j(null, hf2);
                } else {
                    C5730lH1 c5730lH3 = this.T;
                    c5730lH3.Q = null;
                    c5730lH3.n("hello err");
                    this.T.G();
                }
            } else {
                C5730lH1.S("hello unanswered");
                this.T.n("hello timeout");
                this.T.G();
            }
        }
        return ug2;
    }
}
