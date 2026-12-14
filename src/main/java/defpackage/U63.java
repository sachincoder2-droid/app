package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class U63 {
    public static final C2659Zo1 a;
    public static final C2659Zo1 b;

    static {
        int i = 7;
        a = new C2659Zo1("NONE", i);
        b = new C2659Zo1("PENDING", i);
    }

    public static final C2544Yl2 a(Object obj) {
        if (obj == null) {
            obj = B53.a;
        }
        return new C2544Yl2(obj);
    }

    public static final void b(C3454cm1 c3454cm1, InterfaceC3170bi1 interfaceC3170bi1, X8 x8, String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0139Bi0 interfaceC0139Bi2, InterfaceC0139Bi0 interfaceC0139Bi3, C2708a01 c2708a01, C7639sQ c7639sQ, int i) {
        Object obj;
        c7639sQ.d0(410432995);
        C1413Np c1413Np = C8289uq0.S;
        C0880Il1 c0880Il1 = C0880Il1.X;
        C0880Il1 c0880Il2 = C0880Il1.Y;
        int i2 = (-264241153) & i;
        c7639sQ.c0(1618982084);
        boolean zG = c7639sQ.g(null) | c7639sQ.g("home") | c7639sQ.g(c2708a01);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            C2919am1 c2919am1 = new C2919am1(c3454cm1.v, null);
            c2708a01.k(c2919am1);
            C2647Zl1 c2647Zl1 = (C2647Zl1) c2919am1.a();
            for (AbstractC2439Xl1 abstractC2439Xl1 : c2919am1.i) {
                if (abstractC2439Xl1 != null) {
                    int i3 = abstractC2439Xl1.U;
                    String str2 = abstractC2439Xl1.V;
                    if (i3 == 0 && str2 == null) {
                        throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
                    }
                    String str3 = c2647Zl1.V;
                    if (str3 != null && !(!AbstractC2894ag3.b(str2, str3))) {
                        throw new IllegalArgumentException(("Destination " + abstractC2439Xl1 + " cannot have the same route as graph " + c2647Zl1).toString());
                    }
                    if (i3 == c2647Zl1.U) {
                        throw new IllegalArgumentException(("Destination " + abstractC2439Xl1 + " cannot have the same id as graph " + c2647Zl1).toString());
                    }
                    C8263uj2 c8263uj2 = c2647Zl1.X;
                    AbstractC2439Xl1 abstractC2439Xl2 = (AbstractC2439Xl1) c8263uj2.d(i3);
                    if (abstractC2439Xl2 == abstractC2439Xl1) {
                        continue;
                    } else {
                        if (abstractC2439Xl1.P != null) {
                            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
                        }
                        if (abstractC2439Xl2 != null) {
                            abstractC2439Xl2.P = null;
                        }
                        abstractC2439Xl1.P = c2647Zl1;
                        c8263uj2.f(abstractC2439Xl1.U, abstractC2439Xl1);
                    }
                }
            }
            String str4 = c2919am1.h;
            if (str4 == null) {
                if (c2919am1.c == null) {
                    throw new IllegalStateException("You must set a start destination id");
                }
                throw new IllegalStateException("You must set a start destination route");
            }
            if (!(!str4.equals(c2647Zl1.V))) {
                throw new IllegalArgumentException(("Start destination " + str4 + " cannot use the same route as the graph " + c2647Zl1).toString());
            }
            if (!(!AbstractC8011tn2.o(str4))) {
                throw new IllegalArgumentException("Cannot have an empty start destination route".toString());
            }
            c2647Zl1.Y = "android-app://androidx.navigation/".concat(str4).hashCode();
            c2647Zl1.a0 = str4;
            c7639sQ.l0(c2647Zl1);
            obj = c2647Zl1;
        } else {
            obj = objQ;
        }
        c7639sQ.r(false);
        int i4 = i2 >> 3;
        c(c3454cm1, (C2647Zl1) obj, interfaceC3170bi1, c1413Np, c0880Il1, c0880Il2, c0880Il1, c0880Il2, c7639sQ, (i & 896) | 72 | (i & 7168) | (57344 & i4) | (i4 & 458752));
        BO1 bo1V = c7639sQ.v();
        if (bo1V == null) {
            return;
        }
        bo1V.d = new C0351Dj0(c3454cm1, interfaceC3170bi1, c1413Np, (String) null, c0880Il1, c0880Il2, c0880Il1, c0880Il2, c2708a01, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(C3454cm1 c3454cm1, C2647Zl1 c2647Zl1, InterfaceC3170bi1 interfaceC3170bi1, X8 x8, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0139Bi0 interfaceC0139Bi2, InterfaceC0139Bi0 interfaceC0139Bi3, C7639sQ c7639sQ, int i) {
        InterfaceC6289nN0 interfaceC6289nN0;
        ZP zp;
        ZP zp2;
        C8542vm1 c8542vm1;
        C7639sQ c7639sQ2;
        boolean z;
        boolean z2;
        Object obj;
        Activity activity;
        Intent intent;
        int[] intArray;
        int[] iArrP0;
        ArrayList arrayList;
        String strD;
        Bundle bundle;
        boolean z3;
        AbstractC2439Xl1 abstractC2439Xl1J;
        Bundle bundle2;
        ArrayList<String> stringArrayList;
        int i2 = 0;
        c7639sQ.d0(-1818191915);
        InterfaceC6289nN0 interfaceC6289nN1 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        InterfaceC4413gM2 interfaceC4413gM2A = AbstractC8980xQ0.a(c7639sQ);
        if (interfaceC4413gM2A == null) {
            throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner".toString());
        }
        C4145fM2 c4145fM2E = interfaceC4413gM2A.e();
        C1711Ql1 c1711Ql1 = c3454cm1.p;
        C1607Pl1 c1607Pl1 = C1711Ql1.c;
        boolean zB = AbstractC2894ag3.b(c1711Ql1, (C1711Ql1) new C1563Pa1(c4145fM2E, c1607Pl1, i2).j(DQ1.a(C1711Ql1.class)));
        C8791wi<C1192Ll1> c8791wi = c3454cm1.g;
        if (!zB) {
            if (!c8791wi.isEmpty()) {
                throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
            }
            c3454cm1.p = (C1711Ql1) new C1563Pa1(c4145fM2E, c1607Pl1, i2).j(DQ1.a(C1711Ql1.class));
        }
        boolean zB2 = AbstractC2894ag3.b(c3454cm1.c, c2647Zl1);
        C8542vm1 c8542vm2 = c3454cm1.v;
        boolean z4 = true;
        if (zB2) {
            interfaceC6289nN0 = interfaceC6289nN1;
            zp = null;
            C8263uj2 c8263uj2 = c2647Zl1.X;
            int iG = c8263uj2.g();
            for (int i3 = 0; i3 < iG; i3++) {
                AbstractC2439Xl1 abstractC2439Xl1 = (AbstractC2439Xl1) c8263uj2.h(i3);
                int iE = c3454cm1.c.X.e(i3);
                C8263uj2 c8263uj3 = c3454cm1.c.X;
                if (c8263uj3.O) {
                    O63.a(c8263uj3);
                }
                int iO = AbstractC6190n03.o(c8263uj3.R, iE, c8263uj3.P);
                if (iO >= 0) {
                    Object[] objArr = c8263uj3.Q;
                    Object obj2 = objArr[iO];
                    objArr[iO] = abstractC2439Xl1;
                }
            }
            for (C1192Ll1 c1192Ll1 : c8791wi) {
                int i4 = AbstractC2439Xl1.W;
                C6333nY0 c6333nY0 = new C6333nY0(Z42.n(Z42.h(c1192Ll1.P, C0880Il1.U)));
                AbstractC2439Xl1 abstractC2439Xl1J2 = c3454cm1.c;
                Iterator it = c6333nY0.iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((XU1) it).P;
                    if (listIterator.hasPrevious()) {
                        AbstractC2439Xl1 abstractC2439Xl2 = (AbstractC2439Xl1) listIterator.previous();
                        if ((!AbstractC2894ag3.b(abstractC2439Xl2, c3454cm1.c) || !AbstractC2894ag3.b(abstractC2439Xl1J2, c2647Zl1)) && (abstractC2439Xl1J2 instanceof C2647Zl1)) {
                            abstractC2439Xl1J2 = ((C2647Zl1) abstractC2439Xl1J2).j(abstractC2439Xl2.U, true);
                        }
                    }
                }
                c1192Ll1.P = abstractC2439Xl1J2;
            }
        } else {
            C2647Zl1 c2647Zl2 = c3454cm1.c;
            LinkedHashMap linkedHashMap = c3454cm1.w;
            if (c2647Zl2 != null) {
                Iterator it2 = new ArrayList(c3454cm1.m.keySet()).iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Integer) it2.next()).intValue();
                    Iterator it3 = linkedHashMap.values().iterator();
                    while (it3.hasNext()) {
                        ((C1503Ol1) it3.next()).d = z4;
                        it2 = it2;
                    }
                    Iterator it4 = it2;
                    boolean zQ = c3454cm1.q(iIntValue, null, new C4793hm1(false, z4, -1, false, false, -1, -1, -1, -1));
                    for (Iterator it5 = linkedHashMap.values().iterator(); it5.hasNext(); it5 = it5) {
                        ((C1503Ol1) it5.next()).d = false;
                    }
                    if (zQ) {
                        c3454cm1.l(iIntValue, true, false);
                    }
                    it2 = it4;
                    z4 = true;
                }
                c3454cm1.l(c2647Zl2.U, true, false);
            }
            c3454cm1.c = c2647Zl1;
            Bundle bundle3 = c3454cm1.d;
            if (bundle3 != null && (stringArrayList = bundle3.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
                for (String str : stringArrayList) {
                    c8542vm2.b(str);
                    bundle3.getBundle(str);
                }
            }
            Parcelable[] parcelableArr = c3454cm1.e;
            Context context = c3454cm1.a;
            if (parcelableArr != null) {
                int length = parcelableArr.length;
                int i5 = 0;
                while (i5 < length) {
                    Parcelable[] parcelableArr2 = parcelableArr;
                    C1399Nl1 c1399Nl1 = (C1399Nl1) parcelableArr[i5];
                    int i6 = length;
                    int i7 = c1399Nl1.P;
                    AbstractC2439Xl1 abstractC2439Xl1D = c3454cm1.d(i7);
                    if (abstractC2439Xl1D == null) {
                        int i8 = AbstractC2439Xl1.W;
                        StringBuilder sbB = AbstractC2868ab2.b("Restoring the Navigation back stack failed: destination ", I63.d(context, i7), " cannot be found from the current destination ");
                        sbB.append(c3454cm1.f());
                        throw new IllegalStateException(sbB.toString());
                    }
                    EnumC3344cN0 enumC3344cN0G = c3454cm1.g();
                    C1711Ql1 c1711Ql2 = c3454cm1.p;
                    Bundle bundle4 = c1399Nl1.Q;
                    if (bundle4 != null) {
                        bundle4.setClassLoader(context.getClassLoader());
                        bundle2 = bundle4;
                    } else {
                        bundle2 = null;
                    }
                    C1192Ll1 c1192Ll2 = new C1192Ll1(context, abstractC2439Xl1D, bundle2, enumC3344cN0G, c1711Ql2, c1399Nl1.O, c1399Nl1.R);
                    AbstractC8274um1 abstractC8274um1B = c8542vm2.b(abstractC2439Xl1D.O);
                    Object obj3 = linkedHashMap.get(abstractC8274um1B);
                    Object obj4 = obj3;
                    if (obj3 == null) {
                        C1503Ol1 c1503Ol1 = new C1503Ol1(c3454cm1, abstractC8274um1B);
                        linkedHashMap.put(abstractC8274um1B, c1503Ol1);
                        obj4 = c1503Ol1;
                    }
                    c8791wi.h(c1192Ll2);
                    ((C1503Ol1) obj4).a(c1192Ll2);
                    C2647Zl1 c2647Zl3 = c1192Ll2.P.P;
                    if (c2647Zl3 != null) {
                        c3454cm1.h(c1192Ll2, c3454cm1.e(c2647Zl3.U));
                    }
                    i5++;
                    parcelableArr = parcelableArr2;
                    length = i6;
                }
                c3454cm1.t();
                c3454cm1.e = null;
            }
            Collection collectionValues = PU0.l(c8542vm2.a).values();
            ArrayList<AbstractC8274um1> arrayList2 = new ArrayList();
            for (Object obj5 : collectionValues) {
                if (!((AbstractC8274um1) obj5).b) {
                    arrayList2.add(obj5);
                }
            }
            for (AbstractC8274um1 abstractC8274um1 : arrayList2) {
                Object c1503Ol2 = linkedHashMap.get(abstractC8274um1);
                if (c1503Ol2 == null) {
                    c1503Ol2 = new C1503Ol1(c3454cm1, abstractC8274um1);
                    linkedHashMap.put(abstractC8274um1, c1503Ol2);
                }
                abstractC8274um1.a = (C1503Ol1) c1503Ol2;
                abstractC8274um1.b = true;
            }
            if (c3454cm1.c == null || !c8791wi.isEmpty()) {
                interfaceC6289nN0 = interfaceC6289nN1;
                zp = null;
                c3454cm1.b();
            } else {
                if (c3454cm1.f || (activity = c3454cm1.b) == null || (intent = activity.getIntent()) == null) {
                    interfaceC6289nN0 = interfaceC6289nN1;
                } else {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        try {
                            intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                        } catch (Exception unused) {
                            intent.toString();
                            intArray = null;
                        }
                    } else {
                        intArray = null;
                    }
                    ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
                    Bundle bundle5 = new Bundle();
                    Bundle bundle6 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
                    if (bundle6 != null) {
                        bundle5.putAll(bundle6);
                    }
                    if (intArray == null || intArray.length == 0) {
                        interfaceC6289nN0 = interfaceC6289nN1;
                        C2335Wl1 c2335Wl1F = c3454cm1.c.f(new C2231Vl1(intent.getData(), intent.getAction(), intent.getType(), 0));
                        if (c2335Wl1F != null) {
                            AbstractC2439Xl1 abstractC2439Xl3 = c2335Wl1F.O;
                            abstractC2439Xl3.getClass();
                            C8791wi c8791wi2 = new C8791wi();
                            AbstractC2439Xl1 abstractC2439Xl4 = abstractC2439Xl3;
                            while (true) {
                                C2647Zl1 c2647Zl4 = abstractC2439Xl4.P;
                                if (c2647Zl4 == null || c2647Zl4.Y != abstractC2439Xl4.U) {
                                    c8791wi2.f(abstractC2439Xl4);
                                }
                                if (AbstractC2894ag3.b(c2647Zl4, null) || c2647Zl4 == null) {
                                    break;
                                } else {
                                    abstractC2439Xl4 = c2647Zl4;
                                }
                            }
                            List listQ0 = AbstractC6552oM.q0(c8791wi2);
                            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listQ0, 10));
                            Iterator it6 = listQ0.iterator();
                            while (it6.hasNext()) {
                                arrayList3.add(Integer.valueOf(((AbstractC2439Xl1) it6.next()).U));
                            }
                            iArrP0 = AbstractC6552oM.p0(arrayList3);
                            Bundle bundleE = abstractC2439Xl3.e(c2335Wl1F.P);
                            if (bundleE != null) {
                                bundle5.putAll(bundleE);
                            }
                            arrayList = null;
                        }
                        if (iArrP0 == null && iArrP0.length != 0) {
                            C2647Zl1 c2647Zl5 = c3454cm1.c;
                            int length2 = iArrP0.length;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= length2) {
                                    strD = null;
                                    break;
                                }
                                int i10 = iArrP0[i9];
                                if (i9 == 0) {
                                    abstractC2439Xl1J = c3454cm1.c;
                                    if (abstractC2439Xl1J.U != i10) {
                                        abstractC2439Xl1J = null;
                                    }
                                    z3 = true;
                                } else {
                                    z3 = true;
                                    abstractC2439Xl1J = c2647Zl5.j(i10, true);
                                }
                                if (abstractC2439Xl1J == null) {
                                    int i11 = AbstractC2439Xl1.W;
                                    strD = I63.d(context, i10);
                                    break;
                                }
                                if (i9 != iArrP0.length - (z3 ? 1 : 0) && (abstractC2439Xl1J instanceof C2647Zl1)) {
                                    C2647Zl1 c2647Zl6 = (C2647Zl1) abstractC2439Xl1J;
                                    while (c2647Zl6.j(c2647Zl6.Y, z3) instanceof C2647Zl1) {
                                        c2647Zl6 = (C2647Zl1) c2647Zl6.j(c2647Zl6.Y, z3);
                                        z3 = true;
                                    }
                                    c2647Zl5 = c2647Zl6;
                                }
                                i9++;
                                length2 = length2;
                            }
                            if (strD != null) {
                                intent.toString();
                            } else {
                                bundle5.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                                int length3 = iArrP0.length;
                                Bundle[] bundleArr = new Bundle[length3];
                                for (int i12 = 0; i12 < length3; i12++) {
                                    Bundle bundle7 = new Bundle();
                                    bundle7.putAll(bundle5);
                                    if (arrayList != null && (bundle = (Bundle) arrayList.get(i12)) != null) {
                                        bundle7.putAll(bundle);
                                    }
                                    bundleArr[i12] = bundle7;
                                }
                                int flags = intent.getFlags();
                                int i13 = 268435456 & flags;
                                if (i13 == 0 || (flags & 32768) != 0) {
                                    int i14 = 0;
                                    if (i13 != 0) {
                                        if (!c8791wi.isEmpty()) {
                                            c3454cm1.l(c3454cm1.c.U, true, false);
                                        }
                                        while (i14 < iArrP0.length) {
                                            int i15 = iArrP0[i14];
                                            int i16 = i14 + 1;
                                            Bundle bundle8 = bundleArr[i14];
                                            AbstractC2439Xl1 abstractC2439Xl1D2 = c3454cm1.d(i15);
                                            if (abstractC2439Xl1D2 == null) {
                                                int i17 = AbstractC2439Xl1.W;
                                                StringBuilder sbB2 = AbstractC2868ab2.b("Deep Linking failed: destination ", I63.d(context, i15), " cannot be found from the current destination ");
                                                sbB2.append(c3454cm1.f());
                                                throw new IllegalStateException(sbB2.toString());
                                            }
                                            c3454cm1.j(abstractC2439Xl1D2, bundle8, AbstractC3013b73.h(new C1562Pa0(25, abstractC2439Xl1D2, c3454cm1)));
                                            i14 = i16;
                                        }
                                        c3454cm1.f = true;
                                    } else {
                                        boolean z5 = true;
                                        C2647Zl1 c2647Zl7 = c3454cm1.c;
                                        int length4 = iArrP0.length;
                                        int i18 = 0;
                                        while (i18 < length4) {
                                            int i19 = iArrP0[i18];
                                            Bundle bundle9 = bundleArr[i18];
                                            AbstractC2439Xl1 abstractC2439Xl1J3 = i18 == 0 ? c3454cm1.c : c2647Zl7.j(i19, z5);
                                            if (abstractC2439Xl1J3 == null) {
                                                int i20 = AbstractC2439Xl1.W;
                                                throw new IllegalStateException("Deep Linking failed: destination " + I63.d(context, i19) + " cannot be found in graph " + c2647Zl7);
                                            }
                                            if (i18 == iArrP0.length - (z5 ? 1 : 0)) {
                                                c3454cm1.j(abstractC2439Xl1J3, bundle9, new C4793hm1(false, false, c3454cm1.c.U, true, false, 0, 0, -1, -1));
                                            } else if (abstractC2439Xl1J3 instanceof C2647Zl1) {
                                                C2647Zl1 c2647Zl8 = (C2647Zl1) abstractC2439Xl1J3;
                                                while (c2647Zl8.j(c2647Zl8.Y, z5) instanceof C2647Zl1) {
                                                    c2647Zl8 = (C2647Zl1) c2647Zl8.j(c2647Zl8.Y, z5);
                                                    z5 = true;
                                                }
                                                c2647Zl7 = c2647Zl8;
                                            }
                                            i18++;
                                            z5 = true;
                                        }
                                        c3454cm1.f = z5 ? 1 : 0;
                                    }
                                } else {
                                    intent.addFlags(32768);
                                    ArrayList arrayList4 = new ArrayList();
                                    ComponentName component = intent.getComponent();
                                    if (component == null) {
                                        component = intent.resolveActivity(context.getPackageManager());
                                    }
                                    if (component != null) {
                                        int size = arrayList4.size();
                                        try {
                                            for (Intent intentC = AbstractC3548d73.c(context, component); intentC != null; intentC = AbstractC3548d73.c(context, intentC.getComponent())) {
                                                arrayList4.add(size, intentC);
                                            }
                                        } catch (PackageManager.NameNotFoundException e) {
                                            throw new IllegalArgumentException(e);
                                        }
                                    }
                                    arrayList4.add(intent);
                                    if (arrayList4.isEmpty()) {
                                        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
                                    }
                                    Intent[] intentArr = (Intent[]) arrayList4.toArray(new Intent[0]);
                                    intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                                    context.startActivities(intentArr, null);
                                    activity.finish();
                                    activity.overridePendingTransition(0, 0);
                                }
                                zp = null;
                            }
                        }
                    } else {
                        interfaceC6289nN0 = interfaceC6289nN1;
                    }
                    iArrP0 = intArray;
                    arrayList = parcelableArrayList;
                    if (iArrP0 == null) {
                    }
                }
                zp = null;
                c3454cm1.j(c3454cm1.c, null, null);
            }
        }
        AbstractC8274um1 abstractC8274um1B2 = c8542vm2.b("composable");
        ZP zp3 = abstractC8274um1B2 instanceof ZP ? (ZP) abstractC8274um1B2 : zp;
        if (zp3 == null) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V == null) {
                return;
            }
            bo1V.d = new C3989em1(c3454cm1, c2647Zl1, interfaceC3170bi1, x8, interfaceC0139Bi0, interfaceC0139Bi1, interfaceC0139Bi2, interfaceC0139Bi3, i, 1);
            return;
        }
        AbstractC7693sc3.a(((List) T03.b(zp3.b().e, c7639sQ).getValue()).size() > 1, new KZ0(c3454cm1, 6), c7639sQ, 0, 0);
        InterfaceC6289nN0 interfaceC6289nN2 = interfaceC6289nN0;
        A03.a(interfaceC6289nN2, new C1562Pa0(26, c3454cm1, interfaceC6289nN2), c7639sQ);
        JX1 jx1B = AbstractC4237fh3.b(c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1B = T03.b(c3454cm1.j, c7639sQ);
        c7639sQ.c0(-492369756);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        Object obj6 = objQ;
        if (objQ == c6536oI) {
            RY ryD = T03.d(new C3480ct(interfaceC6123mk1B, 5));
            c7639sQ.l0(ryD);
            obj6 = ryD;
        }
        c7639sQ.r(false);
        InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) obj6;
        C1192Ll1 c1192Ll3 = (C1192Ll1) AbstractC6552oM.S((List) interfaceC2232Vl2.getValue());
        c7639sQ.c0(-492369756);
        Object objQ2 = c7639sQ.Q();
        Object obj7 = objQ2;
        if (objQ2 == c6536oI) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            c7639sQ.l0(linkedHashMap2);
            obj7 = linkedHashMap2;
        }
        c7639sQ.r(false);
        Map map = (Map) obj7;
        c7639sQ.c0(1822177954);
        if (c1192Ll3 != null) {
            c7639sQ.c0(1618982084);
            boolean zG = c7639sQ.g(zp3) | c7639sQ.g(interfaceC0139Bi2) | c7639sQ.g(interfaceC0139Bi0);
            Object objQ3 = c7639sQ.Q();
            if (zG || objQ3 == c6536oI) {
                z2 = false;
                C4257fm1 c4257fm1 = new C4257fm1(zp3, interfaceC0139Bi2, interfaceC0139Bi0, false ? 1 : 0);
                c7639sQ.l0(c4257fm1);
                obj = c4257fm1;
            } else {
                z2 = false;
                obj = objQ3;
            }
            c7639sQ.r(z2);
            InterfaceC0139Bi0 interfaceC0139Bi4 = (InterfaceC0139Bi0) obj;
            c7639sQ.c0(1618982084);
            boolean zG2 = c7639sQ.g(zp3) | c7639sQ.g(interfaceC0139Bi3) | c7639sQ.g(interfaceC0139Bi1);
            Object objQ4 = c7639sQ.Q();
            Object obj8 = objQ4;
            if (zG2 || objQ4 == c6536oI) {
                C4257fm1 c4257fm2 = new C4257fm1(zp3, interfaceC0139Bi3, interfaceC0139Bi1, 1);
                c7639sQ.l0(c4257fm2);
                obj8 = c4257fm2;
            }
            c7639sQ.r(false);
            OE2 oe2C = RE2.c(c1192Ll3, "entry", c7639sQ, 56, 0);
            zp2 = null;
            c7639sQ2 = c7639sQ;
            Ca3.a(oe2C, interfaceC3170bi1, new Q2(map, zp3, interfaceC0139Bi4, (InterfaceC0139Bi0) obj8, interfaceC2232Vl2, 11), x8, C0880Il1.W, ZF2.f(-1440061047, c7639sQ, new C8135uG(2, jx1B, interfaceC2232Vl2)), c7639sQ, ((i >> 3) & 112) | 221184 | (i & 7168));
            Object objC = oe2C.c();
            Object value = oe2C.d.getValue();
            c8542vm1 = c8542vm2;
            A03.f(objC, value, new C3722dm1(oe2C, map, interfaceC2232Vl2, zp3, null), c7639sQ2);
            Boolean bool = Boolean.TRUE;
            c7639sQ2.c0(511388516);
            boolean zG3 = c7639sQ2.g(interfaceC2232Vl2) | c7639sQ2.g(zp3);
            Object objQ5 = c7639sQ.Q();
            if (zG3 || objQ5 == c6536oI) {
                objQ5 = new C1562Pa0(27, interfaceC2232Vl2, zp3);
                c7639sQ2.l0(objQ5);
            }
            z = false;
            c7639sQ2.r(false);
            A03.a(bool, (InterfaceC0139Bi0) objQ5, c7639sQ2);
        } else {
            zp2 = zp;
            c8542vm1 = c8542vm2;
            c7639sQ2 = c7639sQ;
            z = false;
        }
        c7639sQ2.r(z);
        AbstractC8274um1 abstractC8274um1B3 = c8542vm1.b("dialog");
        VZ vz = abstractC8274um1B3 instanceof VZ ? (VZ) abstractC8274um1B3 : zp2;
        if (vz == 0) {
            BO1 bo1V2 = c7639sQ.v();
            if (bo1V2 == null) {
                return;
            }
            bo1V2.d = new C3989em1(c3454cm1, c2647Zl1, interfaceC3170bi1, x8, interfaceC0139Bi0, interfaceC0139Bi1, interfaceC0139Bi2, interfaceC0139Bi3, i, 2);
            return;
        }
        AbstractC4321g13.a(vz, c7639sQ2, 0);
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 == null) {
            return;
        }
        bo1V3.d = new C3989em1(c3454cm1, c2647Zl1, interfaceC3170bi1, x8, interfaceC0139Bi0, interfaceC0139Bi1, interfaceC0139Bi2, interfaceC0139Bi3, i, 0);
    }

    public static List d(C8479vZ c8479vZ) {
        String string = AbstractC5868ln2.s0(c8479vZ.b).toString();
        if (AbstractC5868ln2.x(string, "maya", true)) {
            string = "";
        }
        switch (c8479vZ.a.ordinal()) {
            case 0:
                return AbstractC6820pM.i("Charger lag gaya.", "Charging shuru.", "Power aa gaya.");
            case 1:
                return AbstractC6820pM.i("Charger nikal gaya.", "Charging band.", "Charger hat gaya.");
            case 2:
                return AbstractC6820pM.i("Battery full ho gayi, charger nikaal do.", "Sau percent ho gaya, ab charger hata do.");
            case 3:
                return AbstractC6820pM.i("Battery kam hai, charge laga lo.", "Battery kam ho gayi hai, charger laga lo.");
            case 4:
                return AbstractC6820pM.i("Battery bilkul khatam hone wali hai, abhi charge lagao.", "Battery khatam hone wali hai, phone band ho jayega.");
            case 5:
                return Collections.singletonList("Battery saver on ho gaya.");
            case 6:
                return Collections.singletonList("Battery saver band ho gaya.");
            case 7:
                return AbstractC6820pM.i("Headphone lag gaya.", "Headphone connect ho gaya.");
            case 8:
                return AbstractC6820pM.i("Headphone nikal gaya.", "Headphone hat gaya.");
            case 9:
                return Collections.singletonList(string.length() == 0 ? "Bluetooth device connect ho gaya." : string.concat(" connect ho gaya."));
            case 10:
                return Collections.singletonList(string.length() == 0 ? "Bluetooth device disconnect ho gaya." : string.concat(" disconnect ho gaya."));
            case 11:
                return Collections.singletonList("Wi-Fi connect ho gaya.");
            case 12:
                return Collections.singletonList("Wi-Fi chala gaya, ab mobile data pe ho.");
            case TYPE_UINT32_VALUE:
                return Collections.singletonList("Airplane mode on ho gaya, ab network nahi milega.");
            case TYPE_ENUM_VALUE:
                return Collections.singletonList("Airplane mode band ho gaya.");
            case TYPE_SFIXED32_VALUE:
                return Collections.singletonList("Phone silent pe chala gaya.");
            case 16:
                return Collections.singletonList("Ringer wapas on ho gaya.");
            case TYPE_SINT32_VALUE:
                return Collections.singletonList(string.length() == 0 ? "Nayi app install ho gayi." : string.concat(" install ho gaya."));
            case TYPE_SINT64_VALUE:
                return Collections.singletonList(string.length() == 0 ? "Ek app uninstall ho gayi." : string.concat(" uninstall ho gaya."));
            default:
                throw new C6288nN();
        }
    }

    public static ArrayList e(C8479vZ c8479vZ, int i) {
        int iOrdinal;
        List listD = d(c8479vZ);
        String str = (String) listD.get(Math.floorMod(i, listD.size()));
        int i2 = c8479vZ.c;
        String strE = null;
        if (i2 >= 0 && i2 < 101 && ((iOrdinal = c8479vZ.a.ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 3 || iOrdinal == 4)) {
            strE = AbstractC0094Ax.e(i2, " percent.");
        }
        return AbstractC0450Ei.A(new String[]{str, strE});
    }
}
