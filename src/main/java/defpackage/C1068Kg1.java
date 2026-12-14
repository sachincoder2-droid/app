package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Kg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1068Kg1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;
    public final List f;
    public final String g;
    public final long h;
    public final Long i;

    public C1068Kg1(String str, String str2, String str3, List list, String str4, List list2, String str5, long j, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = str4;
        this.f = list2;
        this.g = str5;
        this.h = j;
        this.i = l;
    }

    public static C1068Kg1 a(C1068Kg1 c1068Kg1, List list, String str, ArrayList arrayList, String str2, Long l, int i) {
        return new C1068Kg1(c1068Kg1.a, c1068Kg1.b, c1068Kg1.c, (i & 8) != 0 ? c1068Kg1.d : list, (i & 16) != 0 ? c1068Kg1.e : str, (i & 32) != 0 ? c1068Kg1.f : arrayList, (i & 64) != 0 ? c1068Kg1.g : str2, c1068Kg1.h, (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c1068Kg1.i : l);
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1068Kg1)) {
            return false;
        }
        C1068Kg1 c1068Kg1 = (C1068Kg1) obj;
        return AbstractC2894ag3.b(this.a, c1068Kg1.a) && AbstractC2894ag3.b(this.b, c1068Kg1.b) && AbstractC2894ag3.b(this.c, c1068Kg1.c) && AbstractC2894ag3.b(this.d, c1068Kg1.d) && AbstractC2894ag3.b(this.e, c1068Kg1.e) && AbstractC2894ag3.b(this.f, c1068Kg1.f) && AbstractC2894ag3.b(this.g, c1068Kg1.g) && this.h == c1068Kg1.h && AbstractC2894ag3.b(this.i, c1068Kg1.i);
    }

    public final int hashCode() {
        int iB = PU1.b(this.h, AbstractC9355yo2.d(AbstractC9355yo2.e(this.f, AbstractC9355yo2.d(AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), this.e, 31), 31), this.g, 31), 31);
        Long l = this.i;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Mission(id=" + this.a + ", task=" + this.b + ", normalizedTask=" + this.c + ", plan=" + this.d + ", status=" + this.e + ", steps=" + this.f + ", report=" + this.g + ", startedAt=" + this.h + ", endedAt=" + this.i + ")";
    }
}
