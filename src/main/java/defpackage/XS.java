package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class XS {
    public final long a;
    public final long b;
    public final YS c;
    public final EnumC4438gT d;
    public final String e;
    public final String f;
    public final String g;
    public final List h;
    public final String i;
    public final String j;
    public final List k;
    public final List l;
    public final String m;
    public final EnumC8723wT n;
    public final long o;
    public final long p;
    public final long q;
    public final long r;
    public final long s;
    public final List t;

    public XS(long j, long j2, YS ys, EnumC4438gT enumC4438gT, String str, String str2, String str3, List list, String str4, String str5, List list2, List list3, String str6, EnumC8723wT enumC8723wT, long j3, long j4, long j5, long j6, long j7, List list4) {
        this.a = j;
        this.b = j2;
        this.c = ys;
        this.d = enumC4438gT;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = list;
        this.i = str4;
        this.j = str5;
        this.k = list2;
        this.l = list3;
        this.m = str6;
        this.n = enumC8723wT;
        this.o = j3;
        this.p = j4;
        this.q = j5;
        this.r = j6;
        this.s = j7;
        this.t = list4;
    }

    public static XS a(XS xs, long j, String str, String str2, String str3, List list, String str4, String str5, List list2, List list3, EnumC8723wT enumC8723wT, long j2, long j3, long j4, long j5, long j6, List list4, int i) {
        long j7 = (i & 1) != 0 ? xs.a : j;
        long j8 = xs.b;
        YS ys = xs.c;
        EnumC4438gT enumC4438gT = xs.d;
        String str6 = (i & 16) != 0 ? xs.e : str;
        String str7 = (i & 32) != 0 ? xs.f : str2;
        String str8 = (i & 64) != 0 ? xs.g : str3;
        List list5 = (i & 128) != 0 ? xs.h : list;
        String str9 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? xs.i : str4;
        String str10 = (i & 512) != 0 ? xs.j : str5;
        List list6 = (i & 1024) != 0 ? xs.k : list2;
        List list7 = (i & 2048) != 0 ? xs.l : list3;
        String str11 = xs.m;
        EnumC8723wT enumC8723wT2 = (i & 8192) != 0 ? xs.n : enumC8723wT;
        long j9 = (i & 16384) != 0 ? xs.o : j2;
        long j10 = (32768 & i) != 0 ? xs.p : j3;
        long j11 = (65536 & i) != 0 ? xs.q : j4;
        long j12 = (131072 & i) != 0 ? xs.r : j5;
        long j13 = (262144 & i) != 0 ? xs.s : j6;
        List list8 = (i & 524288) != 0 ? xs.t : list4;
        xs.getClass();
        return new XS(j7, j8, ys, enumC4438gT, str6, str7, str8, list5, str9, str10, list6, list7, str11, enumC8723wT2, j9, j10, j11, j12, j13, list8);
    }

    public final String b() {
        String str = this.e;
        if (AbstractC8011tn2.o(str)) {
            str = this.f;
        }
        if (AbstractC8011tn2.o(str) && (str = (String) Z42.g(AbstractC5868ln2.R(this.g))) == null) {
            str = "";
        }
        if (AbstractC8011tn2.o(str)) {
            str = this.c.P;
        }
        return AbstractC5868ln2.p0(80, str);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    public final boolean c() {
        int iOrdinal = this.c.ordinal();
        if (iOrdinal == 0) {
            if (AbstractC8011tn2.o(this.g)) {
                return false;
            }
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4 && iOrdinal != 5) {
                        throw new C6288nN();
                    }
                    if (AbstractC8011tn2.o(this.j)) {
                        return false;
                    }
                } else if (AbstractC8011tn2.o(this.g)) {
                    return false;
                }
            } else if (this.k.size() < 3) {
                return false;
            }
        } else if (!(!AbstractC8011tn2.o(this.f)) || this.l.size() < 2) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XS)) {
            return false;
        }
        XS xs = (XS) obj;
        return this.a == xs.a && this.b == xs.b && this.c == xs.c && this.d == xs.d && AbstractC2894ag3.b(this.e, xs.e) && AbstractC2894ag3.b(this.f, xs.f) && AbstractC2894ag3.b(this.g, xs.g) && AbstractC2894ag3.b(this.h, xs.h) && AbstractC2894ag3.b(this.i, xs.i) && AbstractC2894ag3.b(this.j, xs.j) && AbstractC2894ag3.b(this.k, xs.k) && AbstractC2894ag3.b(this.l, xs.l) && AbstractC2894ag3.b(this.m, xs.m) && this.n == xs.n && this.o == xs.o && this.p == xs.p && this.q == xs.q && this.r == xs.r && this.s == xs.s && AbstractC2894ag3.b(this.t, xs.t);
    }

    public final int hashCode() {
        return this.t.hashCode() + PU1.b(this.s, PU1.b(this.r, PU1.b(this.q, PU1.b(this.p, PU1.b(this.o, (this.n.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.e(this.l, AbstractC9355yo2.e(this.k, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.e(this.h, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d((this.d.hashCode() + ((this.c.hashCode() + PU1.b(this.b, Long.hashCode(this.a) * 31, 31)) * 31)) * 31, this.e, 31), this.f, 31), this.g, 31), 31), this.i, 31), this.j, 31), 31), 31), this.m, 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentItem(id=");
        sb.append(this.a);
        sb.append(", businessId=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", platform=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append(this.e);
        sb.append(", hook=");
        sb.append(this.f);
        sb.append(", caption=");
        sb.append(this.g);
        sb.append(", hashtags=");
        sb.append(this.h);
        sb.append(", cta=");
        sb.append(this.i);
        sb.append(", body=");
        sb.append(this.j);
        sb.append(", slides=");
        sb.append(this.k);
        sb.append(", scenes=");
        sb.append(this.l);
        sb.append(", pillar=");
        sb.append(this.m);
        sb.append(", status=");
        sb.append(this.n);
        sb.append(", plannedAt=");
        sb.append(this.o);
        sb.append(", createdAt=");
        sb.append(this.p);
        sb.append(", updatedAt=");
        sb.append(this.q);
        sb.append(", publishedAt=");
        sb.append(this.r);
        sb.append(", notifiedAt=");
        sb.append(this.s);
        sb.append(", images=");
        return AbstractC3708dj.m(sb, this.t, ")");
    }
}
