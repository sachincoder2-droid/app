package defpackage;

/* JADX INFO: renamed from: yH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9214yH2 extends AH2 {
    public final C7606sH2 a;
    public final int b;
    public final long c;

    public C9214yH2(C7606sH2 c7606sH2, int i, long j) {
        this.a = c7606sH2;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9214yH2)) {
            return false;
        }
        C9214yH2 c9214yH2 = (C9214yH2) obj;
        return AbstractC2894ag3.b(this.a, c9214yH2.a) && this.b == c9214yH2.b && this.c == c9214yH2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Unlocked(grant=");
        sb.append(this.a);
        sb.append(", source=");
        int i = this.b;
        if (i != 1) {
            str = i != 2 ? "null" : "GRACE";
        } else {
            str = "SERVER";
        }
        sb.append(str);
        sb.append(", graceAgeMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
