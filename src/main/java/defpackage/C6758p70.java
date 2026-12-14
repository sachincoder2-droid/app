package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: renamed from: p70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6758p70 {
    public final long a;
    public final long b;
    public final EnumC7293r70 c;
    public final String d;
    public final S2 e;
    public final List f;
    public final C7026q70 g;
    public final EnumC2167Uv1 h;
    public final EnumC2606Zb0 i;
    public final boolean j;
    public final List k;

    public /* synthetic */ C6758p70(long j, long j2, EnumC7293r70 enumC7293r70, String str, S2 s2, List list, C7026q70 c7026q70, EnumC2167Uv1 enumC2167Uv1, EnumC2606Zb0 enumC2606Zb0, List list2, int i) {
        this(j, j2, enumC7293r70, str, s2, list, c7026q70, (i & 128) != 0 ? null : enumC2167Uv1, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : enumC2606Zb0, false, (i & 1024) != 0 ? Q50.O : list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6758p70)) {
            return false;
        }
        C6758p70 c6758p70 = (C6758p70) obj;
        return this.a == c6758p70.a && this.b == c6758p70.b && this.c == c6758p70.c && AbstractC2894ag3.b(this.d, c6758p70.d) && this.e == c6758p70.e && AbstractC2894ag3.b(this.f, c6758p70.f) && AbstractC2894ag3.b(this.g, c6758p70.g) && this.h == c6758p70.h && this.i == c6758p70.i && this.j == c6758p70.j && AbstractC2894ag3.b(this.k, c6758p70.k);
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + AbstractC9355yo2.e(this.f, (this.e.hashCode() + AbstractC9355yo2.d((this.c.hashCode() + PU1.b(this.b, Long.hashCode(this.a) * 31, 31)) * 31, this.d, 31)) * 31, 31)) * 31;
        EnumC2167Uv1 enumC2167Uv1 = this.h;
        int iHashCode2 = (iHashCode + (enumC2167Uv1 == null ? 0 : enumC2167Uv1.hashCode())) * 31;
        EnumC2606Zb0 enumC2606Zb0 = this.i;
        return this.k.hashCode() + AbstractC7055qD2.i((iHashCode2 + (enumC2606Zb0 != null ? enumC2606Zb0.hashCode() : 0)) * 31, 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(id=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", summary=");
        sb.append(this.d);
        sb.append(", actor=");
        sb.append(this.e);
        sb.append(", tools=");
        sb.append(this.f);
        sb.append(", context=");
        sb.append(this.g);
        sb.append(", outcome=");
        sb.append(this.h);
        sb.append(", failReason=");
        sb.append(this.i);
        sb.append(", consumed=");
        sb.append(this.j);
        sb.append(", linkedIds=");
        return AbstractC3708dj.m(sb, this.k, ")");
    }

    public C6758p70(long j, long j2, EnumC7293r70 enumC7293r70, String str, S2 s2, List list, C7026q70 c7026q70, EnumC2167Uv1 enumC2167Uv1, EnumC2606Zb0 enumC2606Zb0, boolean z, List list2) {
        this.a = j;
        this.b = j2;
        this.c = enumC7293r70;
        this.d = str;
        this.e = s2;
        this.f = list;
        this.g = c7026q70;
        this.h = enumC2167Uv1;
        this.i = enumC2606Zb0;
        this.j = z;
        this.k = list2;
    }
}
