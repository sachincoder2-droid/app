package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Hn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0785Hn2 {
    public final String a;
    public final String b;
    public final List c;
    public final boolean d;
    public final EnumC4642hD e;
    public final Long f;

    public /* synthetic */ C0785Hn2(String str, String str2, List list, EnumC4642hD enumC4642hD, int i) {
        this(str, str2, list, false, (i & 16) != 0 ? null : enumC4642hD, null);
    }

    public final boolean a() {
        return this.a != null;
    }

    public final Long b() {
        return this.f;
    }

    public final String c() {
        if (this.c.isEmpty()) {
            return "";
        }
        if (this.a == null) {
            return AbstractC5868ln2.p0(400, AbstractC6552oM.Q(this.c, "; ", null, null, null, 62));
        }
        return AbstractC5868ln2.p0(400, AbstractC1329Mu.j(new StringBuilder(), this.b, " ne kiya (pehle fail: ", AbstractC6552oM.Q(this.c, "; ", null, null, null, 62), ")"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0785Hn2)) {
            return false;
        }
        C0785Hn2 c0785Hn2 = (C0785Hn2) obj;
        return AbstractC2894ag3.b(this.a, c0785Hn2.a) && AbstractC2894ag3.b(this.b, c0785Hn2.b) && AbstractC2894ag3.b(this.c, c0785Hn2.c) && this.d == c0785Hn2.d && this.e == c0785Hn2.e && AbstractC2894ag3.b(this.f, c0785Hn2.f);
    }

    public final int hashCode() {
        String str = this.a;
        int i = AbstractC7055qD2.i(AbstractC9355yo2.e(this.c, AbstractC9355yo2.d((str == null ? 0 : str.hashCode()) * 31, this.b, 31), 31), 31, this.d);
        EnumC4642hD enumC4642hD = this.e;
        int iHashCode = (i + (enumC4642hD == null ? 0 : enumC4642hD.hashCode())) * 31;
        Long l = this.f;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "Detailed(text=" + this.a + ", provider=" + this.b + ", trouble=" + this.c + ", transient=" + this.d + ", fault=" + this.e + ", resetAtMs=" + this.f + ")";
    }

    public C0785Hn2(String str, String str2, List list, boolean z, EnumC4642hD enumC4642hD, Long l) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = z;
        this.e = enumC4642hD;
        this.f = l;
    }
}
