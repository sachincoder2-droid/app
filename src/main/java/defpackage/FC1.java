package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FC1 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FC1(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new FC1(0, interfaceC4174fU, this.T).u(UG2.a);
            default:
                return new FC1(1, interfaceC4174fU, this.T).u(UG2.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[LOOP:3: B:43:0x00be->B:109:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0126 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[LOOP:5: B:73:0x012a->B:118:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[LOOP:6: B:84:0x014e->B:121:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[LOOP:7: B:54:0x00e4->B:124:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0119  */
    /* JADX WARN: Code duplicated, block: B:69:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0130  */
    /* JADX WARN: Code duplicated, block: B:78:0x013d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x014a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0154  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List list;
        Iterator it;
        List list2;
        Iterator it2;
        EnumC5856lk2 enumC5856lk2;
        Iterator it3;
        String str;
        List list3;
        Iterator it4;
        Iterator it5;
        String str2 = this.T;
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                String strD = UH0.d(UH0.a, 0L, 3);
                List list4 = FB0.a;
                return new C5911ly1(FB0.f(strD, str2, UH0.b(3, 0L)), strD);
            default:
                Gg3.i(obj);
                String strD2 = UH0.d(UH0.a, 0L, 3);
                Map map = AbstractC6392nk2.a;
                String string = strD2 != null ? AbstractC5868ln2.s0(strD2).toString() : null;
                if (string == null) {
                    string = "";
                }
                if (string.length() == 0) {
                    enumC5856lk2 = EnumC5856lk2.S;
                } else {
                    String strM = AbstractC6392nk2.m(AbstractC6392nk2.i(string));
                    List listD0 = AbstractC5868ln2.d0(strM, new char[]{' '}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listD0) {
                        if (((String) obj2).length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                    if (AbstractC6392nk2.h(str2, arrayList)) {
                        enumC5856lk2 = EnumC5856lk2.O;
                    } else {
                        String strE = AbstractC6079mb1.e(" ", strM, " ");
                        boolean zIsEmpty = arrayList.isEmpty();
                        EnumC5856lk2 enumC5856lk3 = EnumC5856lk2.P;
                        if (!zIsEmpty) {
                            Iterator it6 = arrayList.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    String str3 = (String) it6.next();
                                    List list5 = AbstractC6392nk2.Y;
                                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                        Iterator it7 = list5.iterator();
                                        while (true) {
                                            if (!it7.hasNext()) {
                                                continue;
                                            } else if (AbstractC8011tn2.u(str3, (String) it7.next(), false)) {
                                            }
                                        }
                                    }
                                } else if (arrayList.isEmpty()) {
                                    list = AbstractC6392nk2.a0;
                                    if (list instanceof Collection) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                    enumC5856lk2 = EnumC5856lk2.Q;
                                                }
                                            }
                                        }
                                    } else {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                    enumC5856lk2 = EnumC5856lk2.Q;
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        list2 = AbstractC6392nk2.d0;
                                        if (list2 instanceof Collection) {
                                            it2 = list2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it2 = list2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                        enumC5856lk2 = EnumC5856lk2.R;
                                    } else {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                str = (String) it3.next();
                                                if (!AbstractC6392nk2.b0.contains(str)) {
                                                    list3 = AbstractC6392nk2.c0;
                                                    if (list3 instanceof Collection) {
                                                    }
                                                    it4 = list3.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            continue;
                                                        } else if (AbstractC8011tn2.u(str, (String) it4.next(), false)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                list2 = AbstractC6392nk2.d0;
                                                if (list2 instanceof Collection) {
                                                    it2 = list2.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it2 = list2.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                            }
                                                        }
                                                    }
                                                }
                                                enumC5856lk2 = EnumC5856lk2.R;
                                            }
                                        }
                                    }
                                } else {
                                    it5 = arrayList.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            list = AbstractC6392nk2.a0;
                                            if (list instanceof Collection) {
                                                it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (arrayList.isEmpty()) {
                                                list2 = AbstractC6392nk2.d0;
                                                if (list2 instanceof Collection) {
                                                    it2 = list2.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it2 = list2.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                            }
                                                        }
                                                    }
                                                }
                                                enumC5856lk2 = EnumC5856lk2.R;
                                            } else {
                                                it3 = arrayList.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        str = (String) it3.next();
                                                        if (!AbstractC6392nk2.b0.contains(str)) {
                                                            list3 = AbstractC6392nk2.c0;
                                                            if (list3 instanceof Collection) {
                                                            }
                                                            it4 = list3.iterator();
                                                            while (true) {
                                                                if (it4.hasNext()) {
                                                                    continue;
                                                                } else if (AbstractC8011tn2.u(str, (String) it4.next(), false)) {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        list2 = AbstractC6392nk2.d0;
                                                        if (list2 instanceof Collection) {
                                                            it2 = list2.iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it2 = list2.iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        enumC5856lk2 = EnumC5856lk2.R;
                                                    }
                                                }
                                            }
                                        } else if (AbstractC6392nk2.Z.contains((String) it5.next())) {
                                        }
                                        enumC5856lk2 = EnumC5856lk2.Q;
                                    }
                                }
                                enumC5856lk2 = enumC5856lk3;
                            }
                        } else if (arrayList.isEmpty()) {
                            list = AbstractC6392nk2.a0;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                            enumC5856lk2 = EnumC5856lk2.Q;
                                        }
                                    }
                                }
                            }
                            if (arrayList.isEmpty()) {
                                list2 = AbstractC6392nk2.d0;
                                if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                    it2 = list2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                enumC5856lk2 = enumC5856lk3;
                                            }
                                        }
                                    }
                                }
                                enumC5856lk2 = EnumC5856lk2.R;
                            } else {
                                it3 = arrayList.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        str = (String) it3.next();
                                        if (!AbstractC6392nk2.b0.contains(str)) {
                                            list3 = AbstractC6392nk2.c0;
                                            if ((list3 instanceof Collection) || !list3.isEmpty()) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        continue;
                                                    } else if (AbstractC8011tn2.u(str, (String) it4.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        list2 = AbstractC6392nk2.d0;
                                        if (list2 instanceof Collection) {
                                            it2 = list2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it2 = list2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                        enumC5856lk2 = EnumC5856lk2.R;
                                    }
                                    enumC5856lk2 = enumC5856lk3;
                                }
                            }
                        } else {
                            it5 = arrayList.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    list = AbstractC6392nk2.a0;
                                    if (list instanceof Collection) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                }
                                            }
                                        }
                                    } else {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        list2 = AbstractC6392nk2.d0;
                                        if (list2 instanceof Collection) {
                                            it2 = list2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                        enumC5856lk2 = enumC5856lk3;
                                                    }
                                                }
                                            }
                                        } else {
                                            it2 = list2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                        enumC5856lk2 = enumC5856lk3;
                                                    }
                                                }
                                            }
                                        }
                                        enumC5856lk2 = EnumC5856lk2.R;
                                    } else {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                str = (String) it3.next();
                                                if (!AbstractC6392nk2.b0.contains(str)) {
                                                    list3 = AbstractC6392nk2.c0;
                                                    if (list3 instanceof Collection) {
                                                    }
                                                    it4 = list3.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            continue;
                                                        } else if (AbstractC8011tn2.u(str, (String) it4.next(), false)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                list2 = AbstractC6392nk2.d0;
                                                if (list2 instanceof Collection) {
                                                    it2 = list2.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it2 = list2.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                            }
                                                        }
                                                    }
                                                }
                                                enumC5856lk2 = EnumC5856lk2.R;
                                            }
                                            enumC5856lk2 = enumC5856lk3;
                                        }
                                    }
                                } else if (AbstractC6392nk2.Z.contains((String) it5.next())) {
                                }
                                enumC5856lk2 = EnumC5856lk2.Q;
                            }
                        }
                    }
                }
                return new C5911ly1(enumC5856lk2, strD2);
        }
    }
}
