package defpackage;

import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: Zl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2646Zl0 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Map e;
    public final File f;

    public C2646Zl0(String str, String str2, String str3, long j, Map map, File file) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = map;
        this.f = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2646Zl0)) {
            return false;
        }
        C2646Zl0 c2646Zl0 = (C2646Zl0) obj;
        return AbstractC2894ag3.b(this.a, c2646Zl0.a) && AbstractC2894ag3.b(this.b, c2646Zl0.b) && AbstractC2894ag3.b(this.c, c2646Zl0.c) && this.d == c2646Zl0.d && AbstractC2894ag3.b(this.e, c2646Zl0.e) && AbstractC2894ag3.b(this.f, c2646Zl0.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + PU1.b(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31)) * 31);
    }

    public final String toString() {
        return "State(repo=" + this.a + ", branch=" + this.b + ", baseSha=" + this.c + ", clonedAt=" + this.d + ", hashes=" + this.e + ", dir=" + this.f + ")";
    }
}
