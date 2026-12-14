package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: iS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4973iS2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final boolean m;
    public final Boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final int s;
    public final int t;
    public final boolean u;
    public final String v;
    public final List w;
    public final int x;
    public final boolean y;
    public static final Set z = B52.i("submit", "button", "reset", "image");
    public static final List A = AbstractC6820pM.i("select", "choose", "--", "pick", "चुनें");

    public C4973iS2(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z2, Boolean bool, boolean z3, boolean z4, boolean z5, boolean z6, int i2, int i3, boolean z7, String str12, List list, int i4, boolean z8) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = z2;
        this.n = bool;
        this.o = z3;
        this.p = z4;
        this.q = z5;
        this.r = z6;
        this.s = i2;
        this.t = i3;
        this.u = z7;
        this.v = str12;
        this.w = list;
        this.x = i4;
        this.y = z8;
    }

    public final String a() {
        Object next;
        String string;
        int iC = AbstractC0094Ax.C(c());
        String str = this.i;
        String str2 = this.h;
        String str3 = this.f;
        String str4 = this.g;
        String str5 = this.e;
        Iterator it = ((iC == 3 || iC == 4) ? AbstractC6820pM.i(str3, str5, str4, str2, str) : AbstractC6820pM.i(str5, str4, str3, str2, str)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!AbstractC8011tn2.o((String) next)));
        String str6 = (String) next;
        return (str6 == null || (string = AbstractC5868ln2.s0(str6).toString()) == null) ? "" : AbstractC5868ln2.p0(80, string);
    }

    public final boolean b() {
        return c() == 1 || c() == 3 || c() == 2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008f, code lost:
    
        if (defpackage.AbstractC2894ag3.b(r1, "link") != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c() {
        /*
            r8 = this;
            java.lang.String r0 = r8.b
            java.lang.String r1 = "select"
            boolean r1 = defpackage.AbstractC2894ag3.b(r0, r1)
            if (r1 == 0) goto Ld
            r0 = 3
            goto L92
        Ld:
            java.lang.String r1 = "input"
            boolean r2 = defpackage.AbstractC2894ag3.b(r0, r1)
            r3 = 2
            java.lang.String r4 = "radio"
            java.lang.String r5 = "checkbox"
            java.lang.String r6 = r8.c
            if (r2 == 0) goto L2b
            boolean r2 = defpackage.AbstractC2894ag3.b(r6, r5)
            if (r2 != 0) goto L28
            boolean r2 = defpackage.AbstractC2894ag3.b(r6, r4)
            if (r2 == 0) goto L2b
        L28:
            r0 = r3
            goto L92
        L2b:
            boolean r2 = defpackage.AbstractC2894ag3.b(r0, r1)
            r7 = 4
            if (r2 == 0) goto L3c
            java.util.Set r2 = defpackage.C4973iS2.z
            boolean r2 = r2.contains(r6)
            if (r2 == 0) goto L3c
        L3a:
            r0 = r7
            goto L92
        L3c:
            boolean r1 = defpackage.AbstractC2894ag3.b(r0, r1)
            r2 = 1
            if (r1 != 0) goto L75
            java.lang.String r1 = "textarea"
            boolean r1 = defpackage.AbstractC2894ag3.b(r0, r1)
            if (r1 != 0) goto L75
            java.lang.String r1 = "editable"
            boolean r1 = defpackage.AbstractC2894ag3.b(r0, r1)
            if (r1 == 0) goto L55
            goto L75
        L55:
            java.lang.String r1 = r8.d
            boolean r5 = defpackage.AbstractC2894ag3.b(r1, r5)
            if (r5 != 0) goto L28
            boolean r4 = defpackage.AbstractC2894ag3.b(r1, r4)
            if (r4 != 0) goto L28
            java.lang.String r4 = "switch"
            boolean r4 = defpackage.AbstractC2894ag3.b(r1, r4)
            if (r4 == 0) goto L6c
            goto L28
        L6c:
            java.lang.String r3 = "textbox"
            boolean r3 = defpackage.AbstractC2894ag3.b(r1, r3)
            if (r3 == 0) goto L77
        L75:
            r0 = r2
            goto L92
        L77:
            java.lang.String r2 = "a"
            boolean r0 = defpackage.AbstractC2894ag3.b(r0, r2)
            r2 = 5
            if (r0 == 0) goto L89
            java.lang.String r0 = "button"
            boolean r0 = defpackage.AbstractC2894ag3.b(r1, r0)
            if (r0 != 0) goto L89
            goto L75
        L89:
            java.lang.String r0 = "link"
            boolean r0 = defpackage.AbstractC2894ag3.b(r1, r0)
            if (r0 == 0) goto L3a
            goto L75
        L92:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4973iS2.c():int");
    }

    public final String d() {
        List listI = AbstractC6820pM.i(this.e, this.g, this.h, this.i, this.f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " | ", null, null, null, 62);
    }

    public final boolean e() {
        int i;
        if (c() != 3 || (i = this.x) < 0 || this.y) {
            return false;
        }
        String str = (String) AbstractC6552oM.L(i, this.w);
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (i != 0) {
            return true;
        }
        if (lowerCase.length() != 0) {
            List list = A;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC8011tn2.u(lowerCase, (String) it.next(), false)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4973iS2)) {
            return false;
        }
        C4973iS2 c4973iS2 = (C4973iS2) obj;
        return this.a == c4973iS2.a && AbstractC2894ag3.b(this.b, c4973iS2.b) && AbstractC2894ag3.b(this.c, c4973iS2.c) && AbstractC2894ag3.b(this.d, c4973iS2.d) && AbstractC2894ag3.b(this.e, c4973iS2.e) && AbstractC2894ag3.b(this.f, c4973iS2.f) && AbstractC2894ag3.b(this.g, c4973iS2.g) && AbstractC2894ag3.b(this.h, c4973iS2.h) && AbstractC2894ag3.b(this.i, c4973iS2.i) && AbstractC2894ag3.b(this.j, c4973iS2.j) && AbstractC2894ag3.b(this.k, c4973iS2.k) && AbstractC2894ag3.b(this.l, c4973iS2.l) && this.m == c4973iS2.m && AbstractC2894ag3.b(this.n, c4973iS2.n) && this.o == c4973iS2.o && this.p == c4973iS2.p && this.q == c4973iS2.q && this.r == c4973iS2.r && this.s == c4973iS2.s && this.t == c4973iS2.t && this.u == c4973iS2.u && AbstractC2894ag3.b(this.v, c4973iS2.v) && AbstractC2894ag3.b(this.w, c4973iS2.w) && this.x == c4973iS2.x && this.y == c4973iS2.y;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), this.i, 31), this.j, 31), this.k, 31), this.l, 31), 31, this.m);
        Boolean bool = this.n;
        return Boolean.hashCode(this.y) + AbstractC0707Gu0.q(this.x, AbstractC9355yo2.e(this.w, AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.t, AbstractC0707Gu0.q(this.s, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i((i + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31), 31), 31, this.u), this.v, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebElement(id=");
        sb.append(this.a);
        sb.append(", tag=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", role=");
        sb.append(this.d);
        sb.append(", label=");
        sb.append(this.e);
        sb.append(", text=");
        sb.append(this.f);
        sb.append(", placeholder=");
        sb.append(this.g);
        sb.append(", name=");
        sb.append(this.h);
        sb.append(", htmlId=");
        sb.append(this.i);
        sb.append(", autocomplete=");
        sb.append(this.j);
        sb.append(", inputMode=");
        sb.append(this.k);
        sb.append(", value=");
        sb.append(this.l);
        sb.append(", filled=");
        sb.append(this.m);
        sb.append(", checked=");
        sb.append(this.n);
        sb.append(", required=");
        sb.append(this.o);
        sb.append(", visible=");
        sb.append(this.p);
        sb.append(", disabled=");
        sb.append(this.q);
        sb.append(", readOnly=");
        sb.append(this.r);
        sb.append(", maxLength=");
        sb.append(this.s);
        sb.append(", form=");
        sb.append(this.t);
        sb.append(", submit=");
        sb.append(this.u);
        sb.append(", href=");
        sb.append(this.v);
        sb.append(", options=");
        sb.append(this.w);
        sb.append(", selectedIndex=");
        sb.append(this.x);
        sb.append(", selectedEmpty=");
        return PU1.e(sb, this.y, ")");
    }
}
