package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: bE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3042bE1 {
    public final int a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public /* synthetic */ C3042bE1() {
        this(0, 0L, 0L, 0L, 0L);
    }

    public final String a() {
        return new JSONObject().put("f", this.a).put("w", this.b).put("sw", this.c).put("se", this.d).put("b", this.e).toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3042bE1)) {
            return false;
        }
        C3042bE1 c3042bE1 = (C3042bE1) obj;
        return this.a == c3042bE1.a && this.b == c3042bE1.b && this.c == c3042bE1.c && this.d == c3042bE1.d && this.e == c3042bE1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(failures=");
        sb.append(this.a);
        sb.append(", waitMs=");
        sb.append(this.b);
        sb.append(", startWall=");
        sb.append(this.c);
        sb.append(", startElapsed=");
        sb.append(this.d);
        sb.append(", boot=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }

    public C3042bE1(int i, long j, long j2, long j3, long j4) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
    }
}
