package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2401Xc extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2401Xc(Object obj, Object obj2, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.T = obj;
        this.U = obj2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                C2401Xc c2401Xc = new C2401Xc((C2505Yc) this.T, this.U, interfaceC4174fU, 0);
                UG2 ug2 = UG2.a;
                c2401Xc.u(ug2);
                return ug2;
            case 1:
                return new C2401Xc((MayaAccessibilityService) this.T, (String) this.U, interfaceC4174fU, 1).u(UG2.a);
            case 2:
                return new C2401Xc((C3271c6) this.T, (EnumC4104fC1) this.U, interfaceC4174fU, 2).u(UG2.a);
            default:
                return new C2401Xc((String) this.T, (C0854If) this.U, interfaceC4174fU, 3).u(UG2.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        Set set;
        int i;
        int i2;
        int i3;
        boolean z = false;
        int i4 = 0;
        z = false;
        z = false;
        Object obj2 = this.T;
        Object obj3 = this.U;
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                C2505Yc c2505Yc = (C2505Yc) obj2;
                C2505Yc.b(c2505Yc);
                Object objA = C2505Yc.a(c2505Yc, obj3);
                c2505Yc.c.P.setValue(objA);
                c2505Yc.e.setValue(objA);
                return UG2.a;
            case 1:
                Gg3.i(obj);
                C8208uY0 c8208uY0 = (C8208uY0) AbstractC6552oM.K(((MayaAccessibilityService) obj2).z((String) obj3));
                if (c8208uY0 != null) {
                    return c8208uY0.a;
                }
                return null;
            case 2:
                Gg3.i(obj);
                Map map = VB1.a;
                String strD = C3271c6.d((C3271c6) obj2);
                String str2 = ((EnumC4104fC1) obj3).O;
                String string = strD != null ? AbstractC5868ln2.s0(strD).toString() : null;
                str = string != null ? string : "";
                if (str.length() != 0 && (set = (Set) VB1.a.get(str2.toLowerCase(Locale.ROOT))) != null && C1200Ln1.f(str, null).a == 2) {
                    List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(str)), new char[]{' '}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : listD0) {
                        if (((String) obj4).length() > 0) {
                            arrayList.add(obj4);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        int i6 = i5 + 1;
                        if (set.contains((String) it.next())) {
                            int iMax = Math.max(i4, i5 - 3);
                            int iMin = Math.min(AbstractC6820pM.f(arrayList), i5 + 3);
                            if (iMax <= iMin) {
                                i = i4;
                                i2 = i;
                                while (true) {
                                    if (iMax != i5) {
                                        if (VB1.a(arrayList, iMax)) {
                                            ZB0 zb0E = AbstractC6820pM.e(arrayList);
                                            if ((zb0E instanceof Collection) && ((Collection) zb0E).isEmpty()) {
                                                i = 1;
                                            } else {
                                                YB0 it2 = zb0E.iterator();
                                                while (true) {
                                                    if (it2.Q) {
                                                        int iA = it2.a();
                                                        Set set2 = (Set) VB1.b.get(str2.toLowerCase(Locale.ROOT));
                                                        if (set2 == null) {
                                                            set2 = V50.O;
                                                        }
                                                        if (set2.contains(arrayList.get(iA))) {
                                                            int i7 = iMax - iA;
                                                            if (i7 < 0) {
                                                                i7 = -i7;
                                                            }
                                                            int i8 = iMax - i5;
                                                            if (i8 < 0) {
                                                                i8 = -i8;
                                                            }
                                                            if (i7 < i8) {
                                                            }
                                                        }
                                                    } else {
                                                        i = 1;
                                                    }
                                                }
                                            }
                                        }
                                        if (VB1.i.contains(arrayList.get(iMax)) || ((AbstractC2894ag3.b(arrayList.get(iMax), "don") && AbstractC2894ag3.b(AbstractC6552oM.L(iMax + 1, arrayList), "t")) || (AbstractC2894ag3.b(arrayList.get(iMax), "t") && AbstractC2894ag3.b(AbstractC6552oM.L(iMax - 1, arrayList), "don")))) {
                                            i2 = 1;
                                        }
                                        if (AbstractC2894ag3.b(arrayList.get(iMax), "na") && (i3 = iMax + 1) < arrayList.size() && VB1.a(arrayList, i3)) {
                                            i2 = 1;
                                        }
                                    }
                                    if (iMax != iMin) {
                                        iMax++;
                                    }
                                }
                            } else {
                                i = 0;
                                i2 = 0;
                            }
                            if (i != 0 && i2 == 0) {
                                z = true;
                            }
                        }
                        i5 = i6;
                        i4 = 0;
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                Gg3.i(obj);
                List list = SG2.a;
                String strD2 = UH0.d(UH0.a, 0L, 3);
                List listI = AbstractC6820pM.i((String) obj2, ((C0854If) obj3).b);
                ArrayList arrayListB = UH0.b(3, 0L);
                String string2 = strD2 != null ? AbstractC5868ln2.s0(strD2).toString() : null;
                str = string2 != null ? string2 : "";
                int length = str.length();
                RG2 rg2 = RG2.Q;
                if (length == 0) {
                    return rg2;
                }
                ArrayList arrayListB2 = SG2.b(str);
                if (arrayListB2.isEmpty()) {
                    return rg2;
                }
                boolean zA = SG2.a(arrayListB2, listI);
                RG2 rg3 = RG2.O;
                if (zA) {
                    return rg3;
                }
                if (!FB0.d(str) && !arrayListB.isEmpty()) {
                    Iterator it3 = arrayListB.iterator();
                    while (it3.hasNext()) {
                        if (SG2.a(SG2.b((String) it3.next()), listI)) {
                            return rg3;
                        }
                    }
                }
                return RG2.P;
        }
    }
}
