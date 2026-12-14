package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Fw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0613Fw2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0717Gw2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0613Fw2(C0717Gw2 c0717Gw2, int i) {
        super(0);
        this.P = i;
        this.Q = c0717Gw2;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0254  */
    /* JADX WARN: Code duplicated, block: B:141:0x0263  */
    /* JADX WARN: Code duplicated, block: B:144:0x0274 A[LOOP:9: B:139:0x025d->B:144:0x0274, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x0280  */
    /* JADX WARN: Code duplicated, block: B:151:0x028b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0296  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:164:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:166:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:180:0x0311 A[LOOP:11: B:165:0x02c2->B:180:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:260:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Integer numValueOf;
        C7416rb c7416rb;
        String strX0;
        String strSubstring;
        int i;
        int size;
        int i2;
        String str;
        String strX;
        C3449cl0 c3449cl0;
        ArrayList arrayList;
        boolean z;
        Iterator it;
        Object next;
        String str2;
        String str3;
        int i3;
        int i4;
        C0717Gw2 c0717Gw2 = this.Q;
        int i5 = 0;
        int i6 = 1;
        switch (this.P) {
            case 0:
                List listD0 = AbstractC5868ln2.d0(AbstractC6552oM.Q(AbstractC5868ln2.d0(AbstractC5868ln2.u0((String) ((C5911ly1) c0717Gw2.z.getValue()).O).toString(), new char[]{'\n'}, 0, 6), "\n", null, null, new C8006tm1(new C5597kn(), 23), 30), new char[]{'\n'}, 0, 6);
                if (listD0.size() <= 12) {
                    return listD0;
                }
                return AbstractC6552oM.d0("… (+" + (listD0.size() - 11) + ")", AbstractC6552oM.l0(listD0, 11));
            default:
                C1003Jq0 c1003Jq0 = c0717Gw2.y;
                String str4 = c0717Gw2.d;
                if (c1003Jq0 != null) {
                    return new C5911ly1(str4, Collections.singletonList(new PO0(c1003Jq0.a, AbstractC6552oM.Q(AbstractC5868ln2.d0(c1003Jq0.b, new char[]{'\n'}, 0, 6), "\n", null, null, new C8006tm1(new C5597kn(), 23), 30))));
                }
                Q50 q50 = Q50.O;
                int i7 = c0717Gw2.B;
                if (i7 != 1 && i7 != 2 && i7 != 3) {
                    return new C5911ly1(str4, q50);
                }
                Set set = AbstractC1107Kq0.a;
                List listD1 = AbstractC5868ln2.d0(str4, new char[]{'\n'}, 0, 6);
                ArrayList arrayList2 = new ArrayList();
                ArrayList<C1003Jq0> arrayList3 = new ArrayList();
                int i8 = 0;
                while (i8 < listD1.size()) {
                    String str5 = (String) listD1.get(i8);
                    int i9 = i5;
                    Character chValueOf = null;
                    while (true) {
                        if (i9 < str5.length() - 1) {
                            char cCharAt = str5.charAt(i9);
                            if (chValueOf != null) {
                                if (cCharAt == chValueOf.charValue()) {
                                    chValueOf = null;
                                }
                            } else if (cCharAt == '\'' || cCharAt == '\"') {
                                chValueOf = Character.valueOf(cCharAt);
                            } else if (cCharAt == '<' && str5.charAt(i9 + 1) == '<' && (((i4 = i9 + 2) >= str5.length() || str5.charAt(i4) != '<') && (i9 == 0 || str5.charAt(i9 - 1) != '<'))) {
                                numValueOf = Integer.valueOf(i9);
                            }
                            i9 += i6;
                        } else {
                            numValueOf = null;
                        }
                    }
                    if (numValueOf == null) {
                        q50 = q50;
                        c7416rb = null;
                    } else {
                        int iIntValue = numValueOf.intValue();
                        int i10 = iIntValue + 2;
                        boolean z2 = (i10 >= str5.length() || str5.charAt(i10) != '-') ? 0 : i6;
                        if (z2 != 0) {
                            i10 = iIntValue + 3;
                        }
                        while (i10 < str5.length() && str5.charAt(i10) == ' ') {
                            i10 += i6;
                        }
                        if (i10 < str5.length()) {
                            char cCharAt2 = str5.charAt(i10);
                            if (cCharAt2 == '\'' || cCharAt2 == '\"') {
                                int i11 = i10 + i6;
                                int iK = AbstractC5868ln2.K(str5, cCharAt2, i11, false, 4);
                                if (iK < 0) {
                                    q50 = q50;
                                    c7416rb = null;
                                } else {
                                    strSubstring = str5.substring(i11, iK);
                                    i = iK + i6;
                                }
                            } else {
                                i = i10;
                                while (i < str5.length() && (Character.isLetterOrDigit(str5.charAt(i)) || str5.charAt(i) == '_')) {
                                    i += i6;
                                }
                                strSubstring = str5.substring(i10, i);
                            }
                            if (strSubstring.length() == 0) {
                                q50 = q50;
                                c7416rb = null;
                            } else {
                                int i12 = 0;
                                while (true) {
                                    if (i12 < strSubstring.length()) {
                                        char cCharAt3 = strSubstring.charAt(i12);
                                        if (Character.isLetterOrDigit(cCharAt3) || cCharAt3 == '_') {
                                            i12 += i6;
                                        } else {
                                            q50 = q50;
                                            c7416rb = null;
                                        }
                                    } else {
                                        String strG = NK.g(str5.substring(0, iIntValue), " ", str5.substring(i));
                                        ArrayList arrayList4 = new ArrayList();
                                        StringBuilder sb = new StringBuilder();
                                        int length = strG.length();
                                        int i13 = 0;
                                        Character chValueOf2 = null;
                                        while (i13 < length) {
                                            char cCharAt4 = strG.charAt(i13);
                                            if (chValueOf2 != null) {
                                                sb.append(cCharAt4);
                                                str3 = strG;
                                                if (cCharAt4 == chValueOf2.charValue()) {
                                                    i3 = 1;
                                                    chValueOf2 = null;
                                                }
                                                i13 += i3;
                                                strG = str3;
                                            } else {
                                                str3 = strG;
                                                if (cCharAt4 == '\'' || cCharAt4 == '\"') {
                                                    chValueOf2 = Character.valueOf(cCharAt4);
                                                    sb.append(cCharAt4);
                                                } else if (cCharAt4 != ' ' && cCharAt4 != '\t') {
                                                    sb.append(cCharAt4);
                                                } else if (sb.length() > 0) {
                                                    AbstractC3708dj.q(sb, arrayList4, 0);
                                                }
                                            }
                                            i3 = 1;
                                            i13 += i3;
                                            strG = str3;
                                        }
                                        if (sb.length() > 0) {
                                            arrayList4.add(sb.toString());
                                        }
                                        Iterator it2 = arrayList4.iterator();
                                        int i14 = 0;
                                        while (true) {
                                            if (it2.hasNext()) {
                                                String str6 = (String) it2.next();
                                                if (!AbstractC2894ag3.b(str6, "cat") && !AbstractC2894ag3.b(str6, "tee")) {
                                                    i14++;
                                                }
                                            } else {
                                                i14 = -1;
                                            }
                                        }
                                        if (i14 < 0) {
                                            q50 = q50;
                                            i6 = 1;
                                            c3449cl0 = null;
                                        } else {
                                            String str7 = (String) arrayList4.get(i14);
                                            ArrayList arrayList5 = new ArrayList();
                                            Iterator it3 = AbstractC6552oM.D(arrayList4, i14 + 1).iterator();
                                            while (it3.hasNext()) {
                                                String str8 = (String) it3.next();
                                                if (!AbstractC1107Kq0.a.contains(str8)) {
                                                    Iterator it4 = it3;
                                                    if (AbstractC8011tn2.l(str8, ";", false)) {
                                                        arrayList5.add(AbstractC5868ln2.Z(str8, ";"));
                                                    } else {
                                                        arrayList5.add(str8);
                                                        it3 = it4;
                                                    }
                                                }
                                                if (AbstractC2894ag3.b(str7, "tee")) {
                                                    arrayList = new ArrayList();
                                                    for (Object obj : arrayList5) {
                                                        if (!AbstractC8011tn2.u((String) obj, ">", false)) {
                                                            arrayList.add(obj);
                                                        } else {
                                                            if (!arrayList.contains("-a") || arrayList.contains("--append")) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            it = arrayList.iterator();
                                                            do {
                                                                if (it.hasNext()) {
                                                                    next = it.next();
                                                                } else {
                                                                    next = null;
                                                                }
                                                                str2 = (String) next;
                                                                if (str2 != null) {
                                                                    c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(str2), z);
                                                                    q50 = q50;
                                                                    i6 = 1;
                                                                }
                                                                q50 = q50;
                                                                i6 = 1;
                                                                c3449cl0 = null;
                                                            } while (!(!AbstractC8011tn2.u((String) next, "-", false)));
                                                            str2 = (String) next;
                                                            if (str2 != null) {
                                                                c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(str2), z);
                                                                q50 = q50;
                                                                i6 = 1;
                                                            }
                                                            q50 = q50;
                                                            i6 = 1;
                                                            c3449cl0 = null;
                                                        }
                                                    }
                                                    if (arrayList.contains("-a")) {
                                                        z = true;
                                                    } else {
                                                        z = true;
                                                    }
                                                    it = arrayList.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                            next = it.next();
                                                        } else {
                                                            next = null;
                                                        }
                                                        str2 = (String) next;
                                                        if (str2 != null) {
                                                            c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(str2), z);
                                                            q50 = q50;
                                                            i6 = 1;
                                                        }
                                                        q50 = q50;
                                                        i6 = 1;
                                                        c3449cl0 = null;
                                                    } while (!(!AbstractC8011tn2.u((String) next, "-", false)));
                                                    str2 = (String) next;
                                                    if (str2 != null) {
                                                        c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(str2), z);
                                                        q50 = q50;
                                                        i6 = 1;
                                                    }
                                                    q50 = q50;
                                                    i6 = 1;
                                                    c3449cl0 = null;
                                                } else {
                                                    size = arrayList5.size();
                                                    i2 = 0;
                                                    while (true) {
                                                        if (i2 < size) {
                                                            str = (String) arrayList5.get(i2);
                                                            if (AbstractC8011tn2.u(str, ">", false)) {
                                                                q50 = q50;
                                                                boolean zU = AbstractC8011tn2.u(str, ">>", false);
                                                                strX = AbstractC5868ln2.X(">", AbstractC5868ln2.X(">>", str));
                                                                if ((strX.length() <= 0 || (strX = (String) AbstractC6552oM.L(i2 + 1, arrayList5)) != null) && !AbstractC8011tn2.u(strX, "&", false) && !strX.equals("/dev/null")) {
                                                                    c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(strX), zU);
                                                                    i6 = 1;
                                                                }
                                                            } else {
                                                                i2++;
                                                            }
                                                        } else {
                                                            q50 = q50;
                                                        }
                                                        i6 = 1;
                                                        c3449cl0 = null;
                                                    }
                                                }
                                            }
                                            if (AbstractC2894ag3.b(str7, "tee")) {
                                                arrayList = new ArrayList();
                                                while (r3.hasNext()) {
                                                    if (!AbstractC8011tn2.u((String) obj, ">", false)) {
                                                        if (arrayList.contains("-a")) {
                                                            z = true;
                                                        } else {
                                                            z = true;
                                                        }
                                                        it = arrayList.iterator();
                                                        do {
                                                            if (it.hasNext()) {
                                                                next = it.next();
                                                            } else {
                                                                next = null;
                                                            }
                                                            str2 = (String) next;
                                                            if (str2 != null) {
                                                                c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(str2), z);
                                                                q50 = q50;
                                                                i6 = 1;
                                                            }
                                                            q50 = q50;
                                                            i6 = 1;
                                                            c3449cl0 = null;
                                                        } while (!(!AbstractC8011tn2.u((String) next, "-", false)));
                                                        str2 = (String) next;
                                                        if (str2 != null) {
                                                            c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(str2), z);
                                                            q50 = q50;
                                                            i6 = 1;
                                                        }
                                                        q50 = q50;
                                                        i6 = 1;
                                                        c3449cl0 = null;
                                                    } else {
                                                        arrayList.add(obj);
                                                    }
                                                }
                                                if (arrayList.contains("-a")) {
                                                    z = true;
                                                } else {
                                                    z = true;
                                                }
                                                it = arrayList.iterator();
                                                do {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                    } else {
                                                        next = null;
                                                    }
                                                    str2 = (String) next;
                                                    if (str2 != null) {
                                                        c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(str2), z);
                                                        q50 = q50;
                                                        i6 = 1;
                                                    }
                                                    q50 = q50;
                                                    i6 = 1;
                                                    c3449cl0 = null;
                                                } while (!(!AbstractC8011tn2.u((String) next, "-", false)));
                                                str2 = (String) next;
                                                if (str2 != null) {
                                                    c3449cl0 = new C3449cl0(AbstractC1107Kq0.a(str2), z);
                                                    q50 = q50;
                                                    i6 = 1;
                                                }
                                                q50 = q50;
                                                i6 = 1;
                                                c3449cl0 = null;
                                            } else {
                                                size = arrayList5.size();
                                                i2 = 0;
                                                while (true) {
                                                    if (i2 < size) {
                                                        str = (String) arrayList5.get(i2);
                                                        if (AbstractC8011tn2.u(str, ">", false)) {
                                                            q50 = q50;
                                                            boolean zU2 = AbstractC8011tn2.u(str, ">>", false);
                                                            strX = AbstractC5868ln2.X(">", AbstractC5868ln2.X(">>", str));
                                                            if (strX.length() <= 0) {
                                                            }
                                                        } else {
                                                            i2++;
                                                        }
                                                    } else {
                                                        q50 = q50;
                                                    }
                                                    i6 = 1;
                                                    c3449cl0 = null;
                                                }
                                            }
                                        }
                                        c7416rb = new C7416rb(strSubstring, z2, c3449cl0);
                                    }
                                }
                            }
                        } else {
                            q50 = q50;
                            c7416rb = null;
                        }
                    }
                    if (c7416rb == null) {
                        arrayList2.add(str5);
                        i8 += i6;
                    } else {
                        i8 += i6;
                        ArrayList arrayList6 = new ArrayList();
                        int i15 = i8;
                        while (true) {
                            if (i15 < listD1.size()) {
                                String strX1 = (String) listD1.get(i15);
                                boolean z3 = c7416rb.P;
                                if (z3) {
                                    char[] cArr = new char[i6];
                                    cArr[0] = '\t';
                                    strX0 = AbstractC5868ln2.x0(strX1, cArr);
                                } else {
                                    strX0 = strX1;
                                }
                                if (AbstractC2894ag3.b(strX0, (String) c7416rb.Q)) {
                                    C3449cl0 c3449cl1 = (C3449cl0) c7416rb.R;
                                    if (c3449cl1 != null) {
                                        arrayList2.add(str5);
                                        arrayList2.add(listD1.get(i15));
                                        arrayList3.add(new C1003Jq0(c3449cl1.a, AbstractC6552oM.Q(arrayList6, "\n", null, null, null, 62), c3449cl1.b));
                                        i8 = i15 + 1;
                                        i6 = 1;
                                    }
                                } else {
                                    if (z3) {
                                        strX1 = AbstractC5868ln2.x0(strX1, '\t');
                                    }
                                    arrayList6.add(strX1);
                                    i15++;
                                    i6 = 1;
                                }
                            }
                            arrayList2.add(str5);
                            i5 = 0;
                            i6 = 1;
                        }
                    }
                    i5 = 0;
                }
                Q50 q51 = q50;
                if (arrayList3.isEmpty()) {
                    return new C5911ly1(str4, q51);
                }
                String strQ = AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62);
                ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
                for (C1003Jq0 c1003Jq1 : arrayList3) {
                    arrayList7.add(new PO0(c1003Jq1.a, AbstractC6552oM.Q(AbstractC5868ln2.d0(c1003Jq1.b, new char[]{'\n'}, 0, 6), "\n", null, null, new C8006tm1(new C5597kn(), 23), 30)));
                }
                return new C5911ly1(strQ, arrayList7);
        }
    }
}
