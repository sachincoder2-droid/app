package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class QL {
    public static final LQ1 s;
    public static final LQ1 t;
    public static final LQ1 u;
    public static final LQ1 v;
    public static final LQ1 w;
    public static final LQ1 x;
    public static final LQ1 y;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final String g;
    public final String h;
    public final boolean i;
    public final List j;
    public final List k;
    public final List l;
    public final List m;
    public final List n;
    public final List o;
    public final List p;
    public final List q;
    public final NL r;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        s = new LQ1("^\\s*<{3,}\\s*SEARCH\\s*$", mq1);
        t = new LQ1("^\\s*>{3,}\\s*REPLACE\\s*$", mq1);
        u = new LQ1("^\\s*```");
        v = new LQ1("^\\s*(?:[-*>]\\s*)?(?:[0-9]+[.)]\\s*)?\\**\\s*(LIST|READ|LINES|GREP|WRITE|APPEND|DELETE|NOTE|REMEMBER|ASK|DONE|SEARCH_WEB|READ_URL|RUN|LOOK|PLAN|STEP_DONE)\\b\\**\\s*:?\\s*(.*)$");
        w = new LQ1("^(.*?)[\\s:]+([0-9]+)\\s*(?:-|to|\\s)\\s*([0-9]+)\\s*$", mq1);
        x = new LQ1("^\\s*(?:[0-9]+[.)]|[-*])\\s+(.+?)\\s*$");
        y = new LQ1("[0-9]+");
    }

    public QL(List list, List list2, List list3, List list4, List list5, List list6, String str, String str2, boolean z, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, NL nl) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        this.f = list6;
        this.g = str;
        this.h = str2;
        this.i = z;
        this.j = list7;
        this.k = list8;
        this.l = list9;
        this.m = list10;
        this.n = list11;
        this.o = list12;
        this.p = list13;
        this.q = list14;
        this.r = nl;
    }

    public static QL a(QL ql, ArrayList arrayList) {
        return new QL(ql.a, ql.b, ql.c, ql.d, ql.e, ql.f, ql.g, ql.h, ql.i, ql.j, arrayList, ql.l, ql.m, ql.n, ql.o, ql.p, ql.q, ql.r);
    }

    public final List b() {
        return this.q;
    }

    public final List c() {
        return this.c;
    }

    public final List d() {
        return this.n;
    }

    public final List e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QL)) {
            return false;
        }
        QL ql = (QL) obj;
        return AbstractC2894ag3.b(this.a, ql.a) && AbstractC2894ag3.b(this.b, ql.b) && AbstractC2894ag3.b(this.c, ql.c) && AbstractC2894ag3.b(this.d, ql.d) && AbstractC2894ag3.b(this.e, ql.e) && AbstractC2894ag3.b(this.f, ql.f) && AbstractC2894ag3.b(this.g, ql.g) && AbstractC2894ag3.b(this.h, ql.h) && this.i == ql.i && AbstractC2894ag3.b(this.j, ql.j) && AbstractC2894ag3.b(this.k, ql.k) && AbstractC2894ag3.b(this.l, ql.l) && AbstractC2894ag3.b(this.m, ql.m) && AbstractC2894ag3.b(this.n, ql.n) && AbstractC2894ag3.b(this.o, ql.o) && AbstractC2894ag3.b(this.p, ql.p) && AbstractC2894ag3.b(this.q, ql.q) && AbstractC2894ag3.b(this.r, ql.r);
    }

    public final List f() {
        return this.o;
    }

    public final List g() {
        return this.b;
    }

    public final List h() {
        return this.f;
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.f, AbstractC9355yo2.e(this.e, AbstractC9355yo2.e(this.d, AbstractC9355yo2.e(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
        String str = this.g;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iE2 = AbstractC9355yo2.e(this.n, AbstractC9355yo2.e(this.m, AbstractC9355yo2.e(this.l, AbstractC9355yo2.e(this.k, AbstractC9355yo2.e(this.j, AbstractC7055qD2.i((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.i), 31), 31), 31), 31), 31);
        List list = this.o;
        int iE3 = AbstractC9355yo2.e(this.q, AbstractC9355yo2.e(this.p, (iE2 + (list == null ? 0 : list.hashCode())) * 31, 31), 31);
        NL nl = this.r;
        return iE3 + (nl != null ? nl.hashCode() : 0);
    }

    public final List i() {
        return this.m;
    }

    public final boolean j() {
        return (this.a.isEmpty() ^ true) || (this.k.isEmpty() ^ true) || (this.d.isEmpty() ^ true) || (this.q.isEmpty() ^ true);
    }

    public final boolean k() {
        return this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty() && this.j.isEmpty() && !this.i && this.g == null && this.h == null && this.k.isEmpty() && this.l.isEmpty() && this.m.isEmpty() && this.n.isEmpty() && this.o == null && this.p.isEmpty() && this.q.isEmpty() && this.r == null;
    }

    public final String toString() {
        return "CodeTurn(blocks=" + this.a + ", reads=" + this.b + ", greps=" + this.c + ", deletes=" + this.d + ", notes=" + this.e + ", remembers=" + this.f + ", ask=" + this.g + ", done=" + this.h + ", list=" + this.i + ", searches=" + this.j + ", writes=" + this.k + ", readUrls=" + this.l + ", runs=" + this.m + ", looks=" + this.n + ", plan=" + this.o + ", stepsDone=" + this.p + ", appends=" + this.q + ", cut=" + this.r + ")";
    }
}
