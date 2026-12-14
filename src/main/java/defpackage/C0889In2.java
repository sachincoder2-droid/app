package defpackage;

import java.util.List;

/* JADX INFO: renamed from: In2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0889In2 {
    public final String a;
    public final String b;
    public final List c;
    public final boolean d;
    public final boolean e;
    public final Long f;
    public final EnumC4642hD g;
    public final Long h;

    public C0889In2(String str, String str2, List list, boolean z, boolean z2, Long l, EnumC4642hD enumC4642hD, Long l2, int i) {
        z = (i & 8) != 0 ? false : z;
        z2 = (i & 16) != 0 ? false : z2;
        l = (i & 32) != 0 ? null : l;
        enumC4642hD = (i & 64) != 0 ? null : enumC4642hD;
        l2 = (i & 128) != 0 ? null : l2;
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = z;
        this.e = z2;
        this.f = l;
        this.g = enumC4642hD;
        this.h = l2;
    }

    public final String a() {
        return this.a;
    }

    public final List b() {
        return this.c;
    }

    public final boolean c() {
        return this.e;
    }

    public final String d() {
        if (this.c.isEmpty()) {
            return "";
        }
        if (this.a == null) {
            return AbstractC5868ln2.p0(400, AbstractC6552oM.Q(this.c, "; ", null, null, null, 62));
        }
        return AbstractC5868ln2.p0(400, AbstractC1329Mu.j(new StringBuilder(), this.b, " ne kiya (pehle: ", AbstractC6552oM.Q(this.c, "; ", null, null, null, 62), ")"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0889In2)) {
            return false;
        }
        C0889In2 c0889In2 = (C0889In2) obj;
        return AbstractC2894ag3.b(this.a, c0889In2.a) && AbstractC2894ag3.b(this.b, c0889In2.b) && AbstractC2894ag3.b(this.c, c0889In2.c) && this.d == c0889In2.d && this.e == c0889In2.e && AbstractC2894ag3.b(this.f, c0889In2.f) && this.g == c0889In2.g && AbstractC2894ag3.b(this.h, c0889In2.h);
    }

    public final int hashCode() {
        String str = this.a;
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.e(this.c, AbstractC9355yo2.d((str == null ? 0 : str.hashCode()) * 31, this.b, 31), 31), 31, this.d), 31, this.e);
        Long l = this.f;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        EnumC4642hD enumC4642hD = this.g;
        int iHashCode2 = (iHashCode + (enumC4642hD == null ? 0 : enumC4642hD.hashCode())) * 31;
        Long l2 = this.h;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "StreamResult(text=" + this.a + ", provider=" + this.b + ", trouble=" + this.c + ", transient=" + this.d + ", truncated=" + this.e + ", rateLimitedAllMs=" + this.f + ", fault=" + this.g + ", resetAtMs=" + this.h + ")";
    }
}
