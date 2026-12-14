package defpackage;

import android.accessibilityservice.GestureDescription;
import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class QT2 {
    public final Context a;
    public final ET2 b;

    public QT2(Context context, ET2 et2) {
        this.a = context;
        this.b = et2;
    }

    public static int a(MayaAccessibilityService mayaAccessibilityService, String str, String str2) {
        String string;
        List<AccessibilityNodeInfo> listN = mayaAccessibilityService.n(str + ":id/message_text");
        if (listN.isEmpty()) {
            listN = f(mayaAccessibilityService, str);
        }
        int i = 0;
        if (!listN.isEmpty()) {
            for (AccessibilityNodeInfo accessibilityNodeInfo : listN) {
                if (mayaAccessibilityService.y(accessibilityNodeInfo)) {
                    CharSequence text = accessibilityNodeInfo.getText();
                    if (AbstractC2894ag3.b((text == null || (string = text.toString()) == null) ? null : AbstractC5868ln2.s0(string).toString(), str2) && (i = i + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
        }
        return i;
    }

    public static AccessibilityNodeInfo b(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object next;
        AccessibilityNodeInfo accessibilityNodeInfoQ = mayaAccessibilityService.q(str + ":id/menuitem_delete");
        if (accessibilityNodeInfoQ != null) {
            return accessibilityNodeInfoQ;
        }
        Iterator it = mayaAccessibilityService.i(C5779lT2.S).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) next)) {
                return (AccessibilityNodeInfo) next;
            }
        }
        next = null;
        return (AccessibilityNodeInfo) next;
    }

    public static Object c(MayaAccessibilityService mayaAccessibilityService, List list, OT2 ot2) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Set set = CY.a;
        } while (!CY.a((String) ((C5911ly1) next).O));
        C5911ly1 c5911ly1 = (C5911ly1) next;
        if (c5911ly1 != null) {
            mayaAccessibilityService.h((AccessibilityNodeInfo) c5911ly1.P);
        } else {
            mayaAccessibilityService.performGlobalAction(1);
        }
        Object objB = R03.b(260L, ot2);
        return objB == XU.O ? objB : UG2.a;
    }

    public static Object e(MayaAccessibilityService mayaAccessibilityService, OT2 ot2) {
        mayaAccessibilityService.performGlobalAction(1);
        Object objB = R03.b(260L, ot2);
        return objB == XU.O ? objB : UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    public static ArrayList f(MayaAccessibilityService mayaAccessibilityService, String str) {
        int iIntValue;
        int iF = mayaAccessibilityService.K().f();
        AccessibilityNodeInfo accessibilityNodeInfoQ = mayaAccessibilityService.q(str + ":id/entry");
        if (accessibilityNodeInfoQ == null) {
            iIntValue = (int) (iF * 0.88f);
        } else {
            Rect rectD = MayaAccessibilityService.d(accessibilityNodeInfoQ);
            Integer numValueOf = rectD != null ? Integer.valueOf(rectD.top) : null;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = (int) (iF * 0.88f);
            }
        }
        int i = (int) (iF * 0.1f);
        ArrayList arrayListI = mayaAccessibilityService.i(C5779lT2.U);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListI) {
            Rect rectD2 = MayaAccessibilityService.d((AccessibilityNodeInfo) obj);
            if (rectD2 != null && rectD2.top > i && rectD2.bottom < iIntValue) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void g(int i, AccessibilityNodeInfo accessibilityNodeInfo, StringBuilder sb) {
        CharSequence contentDescription;
        String string;
        if (accessibilityNodeInfo != null && i <= 4) {
            CharSequence text = accessibilityNodeInfo.getText();
            if ((text == null || AbstractC8011tn2.o(text)) && (contentDescription = accessibilityNodeInfo.getContentDescription()) != null && (string = contentDescription.toString()) != null) {
                if (!(!AbstractC8011tn2.o(string))) {
                    string = null;
                }
                if (string != null) {
                    sb.append(string);
                    sb.append(' ');
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                g(i + 1, accessibilityNodeInfo.getChild(i2), sb);
            }
        }
    }

    public static AccessibilityNodeInfo i(MayaAccessibilityService mayaAccessibilityService, String str, C9547zY c9547zY) {
        Object string;
        String string2;
        List listN = mayaAccessibilityService.n(str + ":id/message_text");
        if (listN.isEmpty()) {
            listN = f(mayaAccessibilityService, str);
        }
        Iterator it = listN.iterator();
        while (true) {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
            if (mayaAccessibilityService.y(accessibilityNodeInfo)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (text != null && (string2 = text.toString()) != null) {
                    string = AbstractC5868ln2.s0(string2).toString();
                }
                if (string == null) {
                    string = "";
                }
                Rect rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
                if (rectD != null) {
                    Set set = CY.a;
                    int i = rectD.left;
                    int i2 = rectD.top;
                    if (string.equals(c9547zY.a) && Math.abs(i2 - c9547zY.d) <= 12 && Math.abs(i - c9547zY.b) <= 12) {
                        string = next;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return (AccessibilityNodeInfo) string;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final Object d(String str, boolean z, int i, String str2, boolean z2, List list, InterfaceC4174fU interfaceC4174fU) {
        MT2 mt2;
        List list2;
        boolean z3;
        QT2 qt2;
        if (interfaceC4174fU instanceof MT2) {
            mt2 = (MT2) interfaceC4174fU;
            int i2 = mt2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mt2.W = i2 - Integer.MIN_VALUE;
            } else {
                mt2 = new MT2(this, interfaceC4174fU);
            }
        } else {
            mt2 = new MT2(this, interfaceC4174fU);
        }
        MT2 mt3 = mt2;
        Object objH = mt3.U;
        XU xu = XU.O;
        int i3 = mt3.W;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z4 = mt3.T;
                List list3 = mt3.S;
                qt2 = mt3.R;
                Gg3.i(objH);
                z3 = z4;
                list2 = list3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        mt3.R = this;
        list2 = list;
        mt3.S = list2;
        z3 = z2;
        mt3.T = z3;
        mt3.W = 1;
        objH = h(str, z, i, str2, z2, mt3);
        if (objH == xu) {
            return xu;
        }
        qt2 = this;
        HT2 ht2 = (HT2) objH;
        if (ht2 instanceof FT2) {
            return ((FT2) ht2).a;
        }
        if (!(ht2 instanceof GT2)) {
            throw new C6288nN();
        }
        GT2 gt2 = (GT2) ht2;
        List list4 = gt2.b;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(((C9547zY) it.next()).a);
        }
        if (!arrayList.equals(list2)) {
            return new JT2(arrayList, z3);
        }
        mt3.R = null;
        mt3.S = null;
        mt3.W = 2;
        objH = qt2.j(gt2.a, gt2.b, z3, mt3);
        return objH == xu ? xu : objH;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x030e  */
    /* JADX WARN: Code duplicated, block: B:215:0x0325 A[EDGE_INSN: B:215:0x0325->B:137:0x0325 BREAK  A[LOOP:3: B:132:0x0306->B:217:0x0306], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0321 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x041a -> B:203:0x0424). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:134:0x030e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.lang.String r30, boolean r31, int r32, java.lang.String r33, boolean r34, defpackage.InterfaceC4174fU r35) {
        /*
            Method dump skipped, instruction units count: 1069
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.QT2.h(java.lang.String, boolean, int, java.lang.String, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027b  */
    /* JADX WARN: Code duplicated, block: B:101:0x027f  */
    /* JADX WARN: Code duplicated, block: B:102:0x028a  */
    /* JADX WARN: Code duplicated, block: B:104:0x028f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0299  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:112:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:119:0x0308  */
    /* JADX WARN: Code duplicated, block: B:127:0x0346 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x0347  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:150:0x03db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:153:0x03e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:157:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:162:0x0408  */
    /* JADX WARN: Code duplicated, block: B:165:0x0412  */
    /* JADX WARN: Code duplicated, block: B:171:0x042b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0443 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x0444  */
    /* JADX WARN: Code duplicated, block: B:177:0x045a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:180:0x045f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0462  */
    /* JADX WARN: Code duplicated, block: B:184:0x0468  */
    /* JADX WARN: Code duplicated, block: B:186:0x0472  */
    /* JADX WARN: Code duplicated, block: B:188:0x0489 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:189:0x048a  */
    /* JADX WARN: Code duplicated, block: B:192:0x049e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:195:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:197:0x04d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:203:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:204:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:208:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0426 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x032d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0227  */
    /* JADX WARN: Code duplicated, block: B:93:0x022d  */
    /* JADX WARN: Code duplicated, block: B:96:0x023c  */
    /* JADX WARN: Code duplicated, block: B:98:0x026f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.graphics.Rect, com.getmaya.android.automation.MayaAccessibilityService, java.lang.Object, java.util.Iterator] */
    public final Object j(MayaAccessibilityService mayaAccessibilityService, List list, boolean z, InterfaceC4174fU interfaceC4174fU) {
        OT2 ot2;
        ArrayList arrayList;
        boolean zRefresh;
        C9632zr c9632zrE;
        Object obj;
        boolean zDispatchGesture;
        C9632zr c9632zrA;
        float fD;
        float fE;
        C5624kt2 c5624kt2;
        C9632zr c9632zr;
        int i;
        boolean z2;
        ArrayList arrayList2;
        boolean z3;
        Object obj2;
        List list2;
        List list3;
        String str;
        Map map;
        QT2 qt2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Rect rectD;
        String str2;
        MayaAccessibilityService mayaAccessibilityService2;
        QT2 qt3;
        boolean z4;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        Map map2;
        Iterator it;
        List list4;
        C9547zY c9547zY;
        ?? r0;
        Map map3;
        String str3;
        QT2 qt4;
        C9547zY c9547zY2;
        AccessibilityNodeInfo accessibilityNodeInfoI;
        MayaAccessibilityService mayaAccessibilityService3;
        List list5;
        Iterator it2;
        Object next;
        C5911ly1 c5911ly1;
        List list6;
        QT2 qt5;
        MayaAccessibilityService mayaAccessibilityService4;
        QT2 qt6;
        MayaAccessibilityService mayaAccessibilityService5;
        Iterator it3;
        Object next2;
        MayaAccessibilityService mayaAccessibilityService6;
        int i2;
        MayaAccessibilityService mayaAccessibilityService7;
        MayaAccessibilityService mayaAccessibilityService8 = mayaAccessibilityService;
        int i3 = 1;
        if (interfaceC4174fU instanceof OT2) {
            ot2 = (OT2) interfaceC4174fU;
            int i4 = ot2.c0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ot2.c0 = i4 - Integer.MIN_VALUE;
            } else {
                ot2 = new OT2(this, interfaceC4174fU);
            }
        } else {
            ot2 = new OT2(this, interfaceC4174fU);
        }
        OT2 ot3 = ot2;
        Object objB0 = ot3.a0;
        XU xu = XU.O;
        int i5 = 5;
        switch (ot3.c0) {
            case 0:
                Gg3.i(objB0);
                String strK = this.b.k();
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(list, 10));
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((C9547zY) it4.next()).a);
                }
                int iF = PU0.f(AbstractC7088qM.r(arrayList3, 10));
                if (iF < 16) {
                    iF = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
                for (Object obj3 : arrayList3) {
                    linkedHashMap.put(obj3, new Integer(a(mayaAccessibilityService8, strK, (String) obj3)));
                }
                AccessibilityNodeInfo accessibilityNodeInfoI2 = i(mayaAccessibilityService8, strK, (C9547zY) AbstractC6552oM.I(list));
                if (accessibilityNodeInfoI2 == null) {
                    return new KT2(10, "message gone");
                }
                if (!accessibilityNodeInfoI2.isLongClickable() || !accessibilityNodeInfoI2.isEnabled() || !accessibilityNodeInfoI2.performAction(32)) {
                    C9632zr c9632zrE2 = MayaAccessibilityService.e(accessibilityNodeInfoI2);
                    C9632zr c9632zrK = mayaAccessibilityService.K();
                    int i6 = 0;
                    AccessibilityNodeInfo parent = accessibilityNodeInfoI2.getParent();
                    while (true) {
                        if (parent == null || i6 >= i5) {
                            arrayList = arrayList3;
                            try {
                                zRefresh = accessibilityNodeInfoI2.refresh();
                            } catch (Exception unused) {
                                zRefresh = false;
                            }
                            if (zRefresh) {
                                c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfoI2);
                                if (c9632zrE != null) {
                                    c9632zrA = c9632zrE.a(mayaAccessibilityService.K());
                                    if (c9632zrA.i()) {
                                        fD = c9632zrA.d();
                                        fE = c9632zrA.e();
                                        Path path = new Path();
                                        path.moveTo(fD, fE);
                                        obj = null;
                                        zDispatchGesture = mayaAccessibilityService8.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 650L)).build(), null, null);
                                        if (zDispatchGesture) {
                                            c5624kt2 = (C5624kt2) mayaAccessibilityService8.P.getValue();
                                            if (C8711wQ.l) {
                                                c5624kt2.b.post(new RunnableC4822ht2(c5624kt2, fD, fE));
                                            } else {
                                                c5624kt2.getClass();
                                            }
                                        }
                                    }
                                } else {
                                    obj = null;
                                    zDispatchGesture = false;
                                }
                                if (!zDispatchGesture) {
                                    return new KT2(10, "long press");
                                }
                                C0761Hh2 c0761Hh2 = new C0761Hh2(this, mayaAccessibilityService8, strK);
                                ot3.R = this;
                                ot3.S = mayaAccessibilityService8;
                                ot3.T = list;
                                ot3.U = strK;
                                arrayList2 = arrayList;
                                ot3.V = arrayList2;
                                ot3.W = linkedHashMap;
                                z3 = z;
                                ot3.Z = z3;
                                ot3.c0 = 1;
                                obj2 = obj;
                                objB0 = mayaAccessibilityService.b0(3000L, 250L, c0761Hh2, ot3);
                                if (objB0 == xu) {
                                    return xu;
                                }
                                list2 = list;
                                list3 = arrayList2;
                                str = strK;
                                map = linkedHashMap;
                                qt2 = this;
                                accessibilityNodeInfo = (AccessibilityNodeInfo) objB0;
                                if (accessibilityNodeInfo == null) {
                                    return new KT2(10, "selection mode");
                                }
                                mayaAccessibilityService8.getClass();
                                rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
                                str2 = str;
                                mayaAccessibilityService2 = mayaAccessibilityService8;
                                qt3 = qt2;
                                z4 = z3;
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                map2 = map;
                                it = AbstractC6552oM.D(list2, 1).iterator();
                                list4 = list3;
                                r0 = obj2;
                                while (it.hasNext()) {
                                    c9547zY2 = (C9547zY) it.next();
                                    qt3.getClass();
                                    accessibilityNodeInfoI = i(mayaAccessibilityService2, str2, c9547zY2);
                                    if (accessibilityNodeInfoI != null || !mayaAccessibilityService2.h(accessibilityNodeInfoI)) {
                                        ot3.R = c9547zY2;
                                        ot3.S = r0;
                                        ot3.T = r0;
                                        ot3.U = r0;
                                        ot3.V = r0;
                                        ot3.W = r0;
                                        ot3.X = r0;
                                        ot3.Y = r0;
                                        ot3.c0 = 2;
                                        if (e(mayaAccessibilityService2, ot3) == xu) {
                                            return xu;
                                        }
                                        c9547zY = c9547zY2;
                                        return new KT2(10, AbstractC5868ln2.p0(40, c9547zY.a));
                                    }
                                    ot3.R = qt3;
                                    ot3.S = mayaAccessibilityService2;
                                    ot3.T = str2;
                                    ot3.U = list4;
                                    ot3.V = map2;
                                    ot3.W = accessibilityNodeInfo2;
                                    ot3.X = rectD;
                                    ot3.Y = it;
                                    ot3.Z = z4;
                                    ot3.c0 = 3;
                                    if (R03.b(260L, ot3) != xu) {
                                        return xu;
                                    }
                                }
                                qt3.getClass();
                                AccessibilityNodeInfo accessibilityNodeInfoB = b(mayaAccessibilityService2, str2);
                                if (accessibilityNodeInfoB != null) {
                                    accessibilityNodeInfo2 = accessibilityNodeInfoB;
                                }
                                if (!mayaAccessibilityService2.h(accessibilityNodeInfo2)) {
                                    ot3.R = r0;
                                    ot3.S = r0;
                                    ot3.T = r0;
                                    ot3.U = r0;
                                    ot3.V = r0;
                                    ot3.W = r0;
                                    ot3.X = r0;
                                    ot3.Y = r0;
                                    ot3.c0 = 4;
                                    if (e(mayaAccessibilityService2, ot3) == xu) {
                                        return xu;
                                    }
                                    return new KT2(11, "delete control");
                                }
                                C0761Hh2 c0761Hh3 = new C0761Hh2(qt3, mayaAccessibilityService2, rectD, 20, false);
                                ot3.R = qt3;
                                ot3.S = mayaAccessibilityService2;
                                ot3.T = str2;
                                ot3.U = list4;
                                ot3.V = map2;
                                ot3.W = r0;
                                ot3.X = r0;
                                ot3.Y = r0;
                                ot3.Z = z4;
                                ot3.c0 = 5;
                                Object objB1 = mayaAccessibilityService2.b0(4000L, 250L, c0761Hh3, ot3);
                                if (objB1 == xu) {
                                    return xu;
                                }
                                map3 = map2;
                                objB0 = objB1;
                                str3 = str2;
                                qt4 = qt3;
                                mayaAccessibilityService3 = r0;
                                list5 = (List) objB0;
                                if (list5 == null) {
                                    ot3.R = mayaAccessibilityService3;
                                    ot3.S = mayaAccessibilityService3;
                                    ot3.T = mayaAccessibilityService3;
                                    ot3.U = mayaAccessibilityService3;
                                    ot3.V = mayaAccessibilityService3;
                                    ot3.c0 = 6;
                                    qt4.getClass();
                                    if (e(mayaAccessibilityService2, ot3) == xu) {
                                        return xu;
                                    }
                                    return new KT2(11);
                                }
                                if (z4) {
                                    it3 = list5.iterator();
                                    do {
                                        if (it3.hasNext()) {
                                            next2 = it3.next();
                                            Set set = CY.a;
                                        } else {
                                            next2 = mayaAccessibilityService3;
                                        }
                                        c5911ly1 = (C5911ly1) next2;
                                    } while (!CY.b((String) ((C5911ly1) next2).O));
                                    c5911ly1 = (C5911ly1) next2;
                                } else {
                                    it2 = list5.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            Set set2 = CY.a;
                                        } else {
                                            next = mayaAccessibilityService3;
                                        }
                                        c5911ly1 = (C5911ly1) next;
                                    } while (!CY.c((String) ((C5911ly1) next).O));
                                    c5911ly1 = (C5911ly1) next;
                                }
                                if (c5911ly1 == null) {
                                    ot3.R = qt4;
                                    ot3.S = mayaAccessibilityService2;
                                    ot3.T = mayaAccessibilityService3;
                                    ot3.U = mayaAccessibilityService3;
                                    ot3.V = mayaAccessibilityService3;
                                    ot3.Z = z4;
                                    ot3.c0 = 7;
                                    qt4.getClass();
                                    if (c(mayaAccessibilityService2, list5, ot3) == xu) {
                                        return xu;
                                    }
                                    qt6 = qt4;
                                    mayaAccessibilityService5 = mayaAccessibilityService2;
                                    ot3 = ot3;
                                    mayaAccessibilityService6 = mayaAccessibilityService3;
                                    ot3.R = mayaAccessibilityService6;
                                    ot3.S = mayaAccessibilityService6;
                                    ot3.Z = z4;
                                    ot3.c0 = 8;
                                    qt6.getClass();
                                    if (e(mayaAccessibilityService5, ot3) == xu) {
                                        return xu;
                                    }
                                    if (z4) {
                                        i2 = 12;
                                    } else {
                                        i2 = 11;
                                    }
                                    return new KT2(i2);
                                }
                                if (!mayaAccessibilityService2.h((AccessibilityNodeInfo) c5911ly1.P)) {
                                    C2397Xb c2397Xb = new C2397Xb(list4, qt4, mayaAccessibilityService2, str3, map3, 25);
                                    ot3.R = list4;
                                    ot3.S = mayaAccessibilityService3;
                                    ot3.T = mayaAccessibilityService3;
                                    ot3.U = mayaAccessibilityService3;
                                    ot3.V = mayaAccessibilityService3;
                                    ot3.Z = z4;
                                    ot3.c0 = 11;
                                    objB0 = mayaAccessibilityService2.b0(5000L, 250L, c2397Xb, ot3);
                                    if (objB0 == xu) {
                                        return xu;
                                    }
                                    list6 = list4;
                                    Boolean bool = (Boolean) objB0;
                                    return bool != null ? bool.booleanValue() : false ? new IT2(list6, z4) : new KT2(13);
                                }
                                ot3.R = qt4;
                                ot3.S = mayaAccessibilityService2;
                                ot3.T = mayaAccessibilityService3;
                                ot3.U = mayaAccessibilityService3;
                                ot3.V = mayaAccessibilityService3;
                                ot3.c0 = 9;
                                qt4.getClass();
                                if (c(mayaAccessibilityService2, list5, ot3) == xu) {
                                    return xu;
                                }
                                qt5 = qt4;
                                mayaAccessibilityService4 = mayaAccessibilityService2;
                                ot3 = ot3;
                                mayaAccessibilityService7 = mayaAccessibilityService3;
                                ot3.R = mayaAccessibilityService7;
                                ot3.S = mayaAccessibilityService7;
                                ot3.c0 = 10;
                                qt5.getClass();
                                if (e(mayaAccessibilityService4, ot3) == xu) {
                                    return xu;
                                }
                                return new KT2(11, "choice tap");
                            }
                            zDispatchGesture = false;
                        } else {
                            int i7 = i6 + i3;
                            if (parent.isLongClickable() && parent.isEnabled()) {
                                C9632zr c9632zrE3 = MayaAccessibilityService.e(parent);
                                if (c9632zrE2 == null || c9632zrE3 == null) {
                                    c9632zr = c9632zrE2;
                                    arrayList = arrayList3;
                                    i = i7;
                                    z2 = true;
                                } else {
                                    if (!c9632zrE3.i() && c9632zrE3.b(c9632zrE2.d(), c9632zrE2.e())) {
                                        if (c9632zrK.c() <= 0) {
                                            c9632zr = c9632zrE2;
                                            arrayList = arrayList3;
                                            i = i7;
                                        } else {
                                            c9632zr = c9632zrE2;
                                            arrayList = arrayList3;
                                            i = i7;
                                            if (c9632zrE3.c() <= c9632zrK.c() * 0.5d && (c9632zrK.f() <= 0 || c9632zrE3.f() <= ((double) c9632zrK.f()) * 0.6d)) {
                                            }
                                        }
                                        z2 = true;
                                    } else {
                                        c9632zr = c9632zrE2;
                                        arrayList = arrayList3;
                                        i = i7;
                                    }
                                    z2 = false;
                                }
                                if (z2 && parent.performAction(32)) {
                                    zDispatchGesture = true;
                                } else {
                                    if (z2) {
                                    }
                                    zRefresh = accessibilityNodeInfoI2.refresh();
                                    if (zRefresh) {
                                        c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfoI2);
                                        if (c9632zrE != null) {
                                            c9632zrA = c9632zrE.a(mayaAccessibilityService.K());
                                            if (c9632zrA.i()) {
                                                fD = c9632zrA.d();
                                                fE = c9632zrA.e();
                                                Path path2 = new Path();
                                                path2.moveTo(fD, fE);
                                                obj = null;
                                                zDispatchGesture = mayaAccessibilityService8.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path2, 0L, 650L)).build(), null, null);
                                                if (zDispatchGesture) {
                                                    c5624kt2 = (C5624kt2) mayaAccessibilityService8.P.getValue();
                                                    if (C8711wQ.l) {
                                                        c5624kt2.getClass();
                                                    } else {
                                                        c5624kt2.b.post(new RunnableC4822ht2(c5624kt2, fD, fE));
                                                    }
                                                }
                                            }
                                        } else {
                                            obj = null;
                                            zDispatchGesture = false;
                                        }
                                        if (!zDispatchGesture) {
                                            return new KT2(10, "long press");
                                        }
                                        C0761Hh2 c0761Hh4 = new C0761Hh2(this, mayaAccessibilityService8, strK);
                                        ot3.R = this;
                                        ot3.S = mayaAccessibilityService8;
                                        ot3.T = list;
                                        ot3.U = strK;
                                        arrayList2 = arrayList;
                                        ot3.V = arrayList2;
                                        ot3.W = linkedHashMap;
                                        z3 = z;
                                        ot3.Z = z3;
                                        ot3.c0 = 1;
                                        obj2 = obj;
                                        objB0 = mayaAccessibilityService.b0(3000L, 250L, c0761Hh4, ot3);
                                        if (objB0 == xu) {
                                            return xu;
                                        }
                                        list2 = list;
                                        list3 = arrayList2;
                                        str = strK;
                                        map = linkedHashMap;
                                        qt2 = this;
                                        accessibilityNodeInfo = (AccessibilityNodeInfo) objB0;
                                        if (accessibilityNodeInfo == null) {
                                            return new KT2(10, "selection mode");
                                        }
                                        mayaAccessibilityService8.getClass();
                                        rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
                                        str2 = str;
                                        mayaAccessibilityService2 = mayaAccessibilityService8;
                                        qt3 = qt2;
                                        z4 = z3;
                                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                                        map2 = map;
                                        it = AbstractC6552oM.D(list2, 1).iterator();
                                        list4 = list3;
                                        r0 = obj2;
                                        do {
                                            c9547zY2 = (C9547zY) it.next();
                                            qt3.getClass();
                                            accessibilityNodeInfoI = i(mayaAccessibilityService2, str2, c9547zY2);
                                            if (accessibilityNodeInfoI != null) {
                                            }
                                            ot3.R = c9547zY2;
                                            ot3.S = r0;
                                            ot3.T = r0;
                                            ot3.U = r0;
                                            ot3.V = r0;
                                            ot3.W = r0;
                                            ot3.X = r0;
                                            ot3.Y = r0;
                                            ot3.c0 = 2;
                                            if (e(mayaAccessibilityService2, ot3) == xu) {
                                                return xu;
                                            }
                                            c9547zY = c9547zY2;
                                            return new KT2(10, AbstractC5868ln2.p0(40, c9547zY.a));
                                        } while (R03.b(260L, ot3) != xu);
                                        return xu;
                                    }
                                    zDispatchGesture = false;
                                }
                            } else {
                                c9632zr = c9632zrE2;
                                arrayList = arrayList3;
                                i = i7;
                            }
                            parent = parent.getParent();
                            c9632zrE2 = c9632zr;
                            arrayList3 = arrayList;
                            i6 = i;
                            i3 = 1;
                            i5 = 5;
                        }
                        break;
                    }
                } else {
                    arrayList = arrayList3;
                    zDispatchGesture = true;
                }
                obj = null;
                if (!zDispatchGesture) {
                    return new KT2(10, "long press");
                }
                C0761Hh2 c0761Hh5 = new C0761Hh2(this, mayaAccessibilityService8, strK);
                ot3.R = this;
                ot3.S = mayaAccessibilityService8;
                ot3.T = list;
                ot3.U = strK;
                arrayList2 = arrayList;
                ot3.V = arrayList2;
                ot3.W = linkedHashMap;
                z3 = z;
                ot3.Z = z3;
                ot3.c0 = 1;
                obj2 = obj;
                objB0 = mayaAccessibilityService.b0(3000L, 250L, c0761Hh5, ot3);
                if (objB0 == xu) {
                    return xu;
                }
                list2 = list;
                list3 = arrayList2;
                str = strK;
                map = linkedHashMap;
                qt2 = this;
                accessibilityNodeInfo = (AccessibilityNodeInfo) objB0;
                if (accessibilityNodeInfo == null) {
                    return new KT2(10, "selection mode");
                }
                mayaAccessibilityService8.getClass();
                rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
                str2 = str;
                mayaAccessibilityService2 = mayaAccessibilityService8;
                qt3 = qt2;
                z4 = z3;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                map2 = map;
                it = AbstractC6552oM.D(list2, 1).iterator();
                list4 = list3;
                r0 = obj2;
                do {
                    c9547zY2 = (C9547zY) it.next();
                    qt3.getClass();
                    accessibilityNodeInfoI = i(mayaAccessibilityService2, str2, c9547zY2);
                    if (accessibilityNodeInfoI != null) {
                    }
                    ot3.R = c9547zY2;
                    ot3.S = r0;
                    ot3.T = r0;
                    ot3.U = r0;
                    ot3.V = r0;
                    ot3.W = r0;
                    ot3.X = r0;
                    ot3.Y = r0;
                    ot3.c0 = 2;
                    if (e(mayaAccessibilityService2, ot3) == xu) {
                        return xu;
                    }
                    c9547zY = c9547zY2;
                    return new KT2(10, AbstractC5868ln2.p0(40, c9547zY.a));
                } while (R03.b(260L, ot3) != xu);
                return xu;
            case 1:
                boolean z5 = ot3.Z;
                map = (Map) ot3.W;
                list3 = (List) ot3.V;
                str = (String) ot3.U;
                list2 = (List) ot3.T;
                mayaAccessibilityService8 = ot3.S;
                qt2 = (QT2) ot3.R;
                Gg3.i(objB0);
                z3 = z5;
                obj2 = null;
                accessibilityNodeInfo = (AccessibilityNodeInfo) objB0;
                if (accessibilityNodeInfo == null) {
                    return new KT2(10, "selection mode");
                }
                mayaAccessibilityService8.getClass();
                rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
                str2 = str;
                mayaAccessibilityService2 = mayaAccessibilityService8;
                qt3 = qt2;
                z4 = z3;
                accessibilityNodeInfo2 = accessibilityNodeInfo;
                map2 = map;
                it = AbstractC6552oM.D(list2, 1).iterator();
                list4 = list3;
                r0 = obj2;
                do {
                    c9547zY2 = (C9547zY) it.next();
                    qt3.getClass();
                    accessibilityNodeInfoI = i(mayaAccessibilityService2, str2, c9547zY2);
                    if (accessibilityNodeInfoI != null) {
                    }
                    ot3.R = c9547zY2;
                    ot3.S = r0;
                    ot3.T = r0;
                    ot3.U = r0;
                    ot3.V = r0;
                    ot3.W = r0;
                    ot3.X = r0;
                    ot3.Y = r0;
                    ot3.c0 = 2;
                    if (e(mayaAccessibilityService2, ot3) == xu) {
                        return xu;
                    }
                    c9547zY = c9547zY2;
                    return new KT2(10, AbstractC5868ln2.p0(40, c9547zY.a));
                } while (R03.b(260L, ot3) != xu);
                return xu;
            case 2:
                c9547zY = (C9547zY) ot3.R;
                Gg3.i(objB0);
                return new KT2(10, AbstractC5868ln2.p0(40, c9547zY.a));
            case 3:
                z4 = ot3.Z;
                it = ot3.Y;
                Rect rect = ot3.X;
                accessibilityNodeInfo2 = (AccessibilityNodeInfo) ot3.W;
                Map map4 = (Map) ot3.V;
                List list7 = (List) ot3.U;
                String str4 = (String) ot3.T;
                MayaAccessibilityService mayaAccessibilityService9 = ot3.S;
                QT2 qt7 = (QT2) ot3.R;
                Gg3.i(objB0);
                rectD = rect;
                map2 = map4;
                qt3 = qt7;
                r0 = 0;
                list4 = list7;
                mayaAccessibilityService2 = mayaAccessibilityService9;
                str2 = str4;
                do {
                    c9547zY2 = (C9547zY) it.next();
                    qt3.getClass();
                    accessibilityNodeInfoI = i(mayaAccessibilityService2, str2, c9547zY2);
                    if (accessibilityNodeInfoI != null) {
                    }
                    ot3.R = c9547zY2;
                    ot3.S = r0;
                    ot3.T = r0;
                    ot3.U = r0;
                    ot3.V = r0;
                    ot3.W = r0;
                    ot3.X = r0;
                    ot3.Y = r0;
                    ot3.c0 = 2;
                    if (e(mayaAccessibilityService2, ot3) == xu) {
                        return xu;
                    }
                    c9547zY = c9547zY2;
                    return new KT2(10, AbstractC5868ln2.p0(40, c9547zY.a));
                } while (R03.b(260L, ot3) != xu);
                return xu;
            case 4:
                Gg3.i(objB0);
                return new KT2(11, "delete control");
            case 5:
                z4 = ot3.Z;
                Map map5 = (Map) ot3.V;
                List list8 = (List) ot3.U;
                String str5 = (String) ot3.T;
                MayaAccessibilityService mayaAccessibilityService10 = ot3.S;
                QT2 qt8 = (QT2) ot3.R;
                Gg3.i(objB0);
                str3 = str5;
                mayaAccessibilityService2 = mayaAccessibilityService10;
                qt4 = qt8;
                ot3 = ot3;
                mayaAccessibilityService3 = 0;
                map3 = map5;
                list4 = list8;
                list5 = (List) objB0;
                if (list5 == null) {
                    ot3.R = mayaAccessibilityService3;
                    ot3.S = mayaAccessibilityService3;
                    ot3.T = mayaAccessibilityService3;
                    ot3.U = mayaAccessibilityService3;
                    ot3.V = mayaAccessibilityService3;
                    ot3.c0 = 6;
                    qt4.getClass();
                    if (e(mayaAccessibilityService2, ot3) == xu) {
                        return xu;
                    }
                    return new KT2(11);
                }
                if (z4) {
                    it3 = list5.iterator();
                    do {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            Set set3 = CY.a;
                        } else {
                            next2 = mayaAccessibilityService3;
                        }
                        c5911ly1 = (C5911ly1) next2;
                    } while (!CY.b((String) ((C5911ly1) next2).O));
                    c5911ly1 = (C5911ly1) next2;
                } else {
                    it2 = list5.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                            Set set4 = CY.a;
                        } else {
                            next = mayaAccessibilityService3;
                        }
                        c5911ly1 = (C5911ly1) next;
                    } while (!CY.c((String) ((C5911ly1) next).O));
                    c5911ly1 = (C5911ly1) next;
                }
                if (c5911ly1 == null) {
                    ot3.R = qt4;
                    ot3.S = mayaAccessibilityService2;
                    ot3.T = mayaAccessibilityService3;
                    ot3.U = mayaAccessibilityService3;
                    ot3.V = mayaAccessibilityService3;
                    ot3.Z = z4;
                    ot3.c0 = 7;
                    qt4.getClass();
                    if (c(mayaAccessibilityService2, list5, ot3) == xu) {
                        return xu;
                    }
                    qt6 = qt4;
                    mayaAccessibilityService5 = mayaAccessibilityService2;
                    ot3 = ot3;
                    mayaAccessibilityService6 = mayaAccessibilityService3;
                    ot3.R = mayaAccessibilityService6;
                    ot3.S = mayaAccessibilityService6;
                    ot3.Z = z4;
                    ot3.c0 = 8;
                    qt6.getClass();
                    if (e(mayaAccessibilityService5, ot3) == xu) {
                        return xu;
                    }
                    if (z4) {
                        i2 = 12;
                    } else {
                        i2 = 11;
                    }
                    return new KT2(i2);
                }
                if (!mayaAccessibilityService2.h((AccessibilityNodeInfo) c5911ly1.P)) {
                    C2397Xb c2397Xb2 = new C2397Xb(list4, qt4, mayaAccessibilityService2, str3, map3, 25);
                    ot3.R = list4;
                    ot3.S = mayaAccessibilityService3;
                    ot3.T = mayaAccessibilityService3;
                    ot3.U = mayaAccessibilityService3;
                    ot3.V = mayaAccessibilityService3;
                    ot3.Z = z4;
                    ot3.c0 = 11;
                    objB0 = mayaAccessibilityService2.b0(5000L, 250L, c2397Xb2, ot3);
                    if (objB0 == xu) {
                        return xu;
                    }
                    list6 = list4;
                    Boolean bool2 = (Boolean) objB0;
                    if (bool2 != null ? bool2.booleanValue() : false) {
                    }
                }
                ot3.R = qt4;
                ot3.S = mayaAccessibilityService2;
                ot3.T = mayaAccessibilityService3;
                ot3.U = mayaAccessibilityService3;
                ot3.V = mayaAccessibilityService3;
                ot3.c0 = 9;
                qt4.getClass();
                if (c(mayaAccessibilityService2, list5, ot3) == xu) {
                    return xu;
                }
                qt5 = qt4;
                mayaAccessibilityService4 = mayaAccessibilityService2;
                ot3 = ot3;
                mayaAccessibilityService7 = mayaAccessibilityService3;
                ot3.R = mayaAccessibilityService7;
                ot3.S = mayaAccessibilityService7;
                ot3.c0 = 10;
                qt5.getClass();
                if (e(mayaAccessibilityService4, ot3) == xu) {
                    return xu;
                }
                return new KT2(11, "choice tap");
            case 6:
                Gg3.i(objB0);
                return new KT2(11);
            case 7:
                z4 = ot3.Z;
                mayaAccessibilityService5 = ot3.S;
                qt6 = (QT2) ot3.R;
                Gg3.i(objB0);
                mayaAccessibilityService6 = null;
                ot3.R = mayaAccessibilityService6;
                ot3.S = mayaAccessibilityService6;
                ot3.Z = z4;
                ot3.c0 = 8;
                qt6.getClass();
                if (e(mayaAccessibilityService5, ot3) == xu) {
                    return xu;
                }
                if (z4) {
                    i2 = 12;
                } else {
                    i2 = 11;
                }
                return new KT2(i2);
            case 8:
                z4 = ot3.Z;
                Gg3.i(objB0);
                if (z4) {
                    i2 = 12;
                } else {
                    i2 = 11;
                }
                return new KT2(i2);
            case 9:
                mayaAccessibilityService4 = ot3.S;
                qt5 = (QT2) ot3.R;
                Gg3.i(objB0);
                mayaAccessibilityService7 = null;
                ot3.R = mayaAccessibilityService7;
                ot3.S = mayaAccessibilityService7;
                ot3.c0 = 10;
                qt5.getClass();
                if (e(mayaAccessibilityService4, ot3) == xu) {
                    return xu;
                }
                return new KT2(11, "choice tap");
            case 10:
                Gg3.i(objB0);
                return new KT2(11, "choice tap");
            case 11:
                z4 = ot3.Z;
                list6 = (List) ot3.R;
                Gg3.i(objB0);
                Boolean bool3 = (Boolean) objB0;
                if (bool3 != null ? bool3.booleanValue() : false) {
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(String str, boolean z, int i, String str2, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        PT2 pt2;
        if (interfaceC4174fU instanceof PT2) {
            pt2 = (PT2) interfaceC4174fU;
            int i2 = pt2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pt2.U = i2 - Integer.MIN_VALUE;
            } else {
                pt2 = new PT2(this, interfaceC4174fU);
            }
        } else {
            pt2 = new PT2(this, interfaceC4174fU);
        }
        PT2 pt3 = pt2;
        Object objH = pt3.S;
        Object obj = XU.O;
        int i3 = pt3.U;
        if (i3 == 0) {
            Gg3.i(objH);
            pt3.R = z2;
            pt3.U = 1;
            objH = h(str, z, i, str2, z2, pt3);
            if (objH == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = pt3.R;
            Gg3.i(objH);
        }
        HT2 ht2 = (HT2) objH;
        if (ht2 instanceof FT2) {
            return ((FT2) ht2).a;
        }
        if (!(ht2 instanceof GT2)) {
            throw new C6288nN();
        }
        List list = ((GT2) ht2).b;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C9547zY) it.next()).a);
        }
        return new JT2(arrayList, z2);
    }
}
