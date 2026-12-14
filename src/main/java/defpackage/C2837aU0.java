package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: renamed from: aU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2837aU0 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final long f;
    public final int g;
    public final List h;
    public final boolean i;

    public C2837aU0(long j, String str, String str2, String str3, List list, long j2, int i, List list2, boolean z) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = list;
        this.f = j2;
        this.g = i;
        this.h = list2;
        this.i = z;
    }

    public static C2837aU0 a(C2837aU0 c2837aU0, long j, int i, boolean z, int i2) {
        long j2 = (i2 & 1) != 0 ? c2837aU0.a : j;
        String str = c2837aU0.b;
        String str2 = c2837aU0.c;
        String str3 = c2837aU0.d;
        List list = c2837aU0.e;
        long j3 = c2837aU0.f;
        int i3 = (i2 & 64) != 0 ? c2837aU0.g : i;
        List list2 = c2837aU0.h;
        boolean z2 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c2837aU0.i : z;
        c2837aU0.getClass();
        return new C2837aU0(j2, str, str2, str3, list, j3, i3, list2, z2);
    }

    public final List b() {
        List list = this.h;
        return list.isEmpty() ^ true ? list : AbstractC6820pM.j(this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2837aU0)) {
            return false;
        }
        C2837aU0 c2837aU0 = (C2837aU0) obj;
        return this.a == c2837aU0.a && AbstractC2894ag3.b(this.b, c2837aU0.b) && AbstractC2894ag3.b(this.c, c2837aU0.c) && AbstractC2894ag3.b(this.d, c2837aU0.d) && AbstractC2894ag3.b(this.e, c2837aU0.e) && this.f == c2837aU0.f && this.g == c2837aU0.g && AbstractC2894ag3.b(this.h, c2837aU0.h) && this.i == c2837aU0.i;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
        String str = this.d;
        return Boolean.hashCode(this.i) + AbstractC9355yo2.e(this.h, AbstractC0707Gu0.q(this.g, PU1.b(this.f, AbstractC9355yo2.e(this.e, (iD + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Macro(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", intent=");
        sb.append(this.c);
        sb.append(", paramName=");
        sb.append(this.d);
        sb.append(", steps=");
        sb.append(this.e);
        sb.append(", createdAt=");
        sb.append(this.f);
        sb.append(", playCount=");
        sb.append(this.g);
        sb.append(", params=");
        sb.append(this.h);
        sb.append(", builtin=");
        return PU1.e(sb, this.i, ")");
    }
}
