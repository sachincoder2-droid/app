package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: iG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4923iG0 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4923iG0(Object obj, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.T = obj;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C4923iG0((C5725lG0) this.T, interfaceC4174fU, 0).u(UG2.a);
            case 1:
                return new C4923iG0((WM0) this.T, interfaceC4174fU, 1).u(UG2.a);
            case 2:
                return new C4923iG0((Context) this.T, interfaceC4174fU, 2).u(UG2.a);
            case 3:
                return new C4923iG0((NR1) this.T, interfaceC4174fU, 3).u(UG2.a);
            case 4:
                List list = (List) this.T;
                new C4923iG0(list, interfaceC4174fU, 4);
                Gg3.i(UG2.a);
                return list;
            default:
                return new C4923iG0((C5911ly1) this.T, interfaceC4174fU, 5).u(UG2.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x019f  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[LOOP:4: B:97:0x0189->B:139:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:93:0x017e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0185  */
    /* JADX WARN: Code duplicated, block: B:99:0x018f  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        EnumC6124mk2 enumC6124mk2O;
        boolean zP;
        EnumC6124mk2 enumC6124mk2O2;
        boolean z2 = false;
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                return new VF0("esc (back)", null, ((C5725lG0) this.T).a.performGlobalAction(1));
            case 1:
                Gg3.i(obj);
                return ((WM0) this.T).G();
            case 2:
                Gg3.i(obj);
                AtomicLong atomicLong = LL0.c;
                int[] iArr = C4103fC0.a;
                return Boolean.valueOf(LL0.a(C4103fC0.a((Context) this.T), System.currentTimeMillis()));
            case 3:
                Gg3.i(obj);
                return WM0.w.v(((NR1) this.T).a).G();
            case 4:
                Gg3.i(obj);
                return (List) this.T;
            default:
                Gg3.i(obj);
                long j = C0675Gm0.W;
                List list = Y60.a;
                String strD = UH0.d(UH0.a, 0L, 3);
                ArrayList<String> arrayListB = UH0.b(3, 0L);
                String strS = C0675Gm0.S(3, 0L);
                boolean z3 = j > 0 && UH0.c >= j;
                C5911ly1 c5911ly1 = (C5911ly1) this.T;
                if (c5911ly1 != null) {
                    C4133fJ2 c4133fJ2 = C4133fJ2.a;
                    if (C4133fJ2.b(((Number) c5911ly1.O).longValue())) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - ((Number) ((C5911ly1) this.T).P).longValue();
                        if (0 > jCurrentTimeMillis || jCurrentTimeMillis >= 90001) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                EnumC6124mk2 enumC6124mk2O3 = AbstractC6392nk2.o(strD);
                if (enumC6124mk2O3 != EnumC6124mk2.R) {
                    return enumC6124mk2O3;
                }
                String string = strD != null ? AbstractC5868ln2.s0(strD).toString() : null;
                if (string == null) {
                    string = "";
                }
                if (string.length() != 0) {
                    String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(string)), " ");
                    List list2 = Y60.b;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                return enumC6124mk2O3;
                            }
                        }
                    }
                    List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(strE).toString(), new char[]{' '}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listD0) {
                        if (((String) obj2).length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.size() <= 4 && !arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (Y60.c.contains((String) it2.next())) {
                                return enumC6124mk2O3;
                            }
                        }
                    }
                }
                EnumC6124mk2 enumC6124mk2 = EnumC6124mk2.P;
                EnumC6124mk2 enumC6124mk3 = EnumC6124mk2.O;
                if (z3) {
                    String string2 = strS != null ? AbstractC5868ln2.s0(strS).toString() : null;
                    String str = string2 != null ? string2 : "";
                    if (str.length() == 0 || !AbstractC6392nk2.p(str) || ((enumC6124mk2O2 = AbstractC6392nk2.o(str)) != enumC6124mk3 && enumC6124mk2O2 != enumC6124mk2)) {
                        if (!arrayListB.isEmpty()) {
                            for (String str2 : arrayListB) {
                                enumC6124mk2O = AbstractC6392nk2.o(str2);
                                if (enumC6124mk2O != enumC6124mk3) {
                                    zP = AbstractC6392nk2.p(str2);
                                } else {
                                    zP = AbstractC6392nk2.p(str2);
                                }
                                if (zP) {
                                    z2 = true;
                                }
                            }
                        }
                        if (!z2) {
                            return enumC6124mk2O3;
                        }
                    } else if (!AbstractC5868ln2.y(str, '?')) {
                        String strE2 = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str)), " ");
                        List list3 = Y60.a;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it3 = list3.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (AbstractC5868ln2.x(strE2, (String) it3.next(), false)) {
                                        if (!BX2.a(strD)) {
                                        }
                                    }
                                }
                            }
                        }
                        if (!arrayListB.isEmpty()) {
                            while (r15.hasNext()) {
                                enumC6124mk2O = AbstractC6392nk2.o(str2);
                                if (enumC6124mk2O != enumC6124mk3) {
                                    zP = AbstractC6392nk2.p(str2);
                                } else {
                                    zP = AbstractC6392nk2.p(str2);
                                }
                                if (zP) {
                                    z2 = true;
                                }
                            }
                        }
                        if (!z2) {
                            return enumC6124mk2O3;
                        }
                    } else if (!BX2.a(strD)) {
                        if (!arrayListB.isEmpty()) {
                            while (r15.hasNext()) {
                                enumC6124mk2O = AbstractC6392nk2.o(str2);
                                if (enumC6124mk2O != enumC6124mk3) {
                                    zP = AbstractC6392nk2.p(str2);
                                } else {
                                    zP = AbstractC6392nk2.p(str2);
                                }
                                if (zP) {
                                    z2 = true;
                                }
                            }
                        }
                        if (!z2) {
                            return enumC6124mk2O3;
                        }
                    }
                } else {
                    if (!arrayListB.isEmpty()) {
                        while (r15.hasNext()) {
                            enumC6124mk2O = AbstractC6392nk2.o(str2);
                            if (enumC6124mk2O != enumC6124mk3 || enumC6124mk2O == enumC6124mk2) {
                                zP = AbstractC6392nk2.p(str2);
                            } else {
                                zP = false;
                            }
                            if (zP) {
                                z2 = true;
                            }
                        }
                    }
                    if (!z2 && !z) {
                        return enumC6124mk2O3;
                    }
                }
                return enumC6124mk3;
        }
    }
}
