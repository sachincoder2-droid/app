package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class GQ1 {
    public final JSONObject a;
    public final int b;
    public final boolean c;

    public GQ1(int i, JSONObject jSONObject, boolean z) {
        this.a = jSONObject;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GQ1)) {
            return false;
        }
        GQ1 gq1 = (GQ1) obj;
        return AbstractC2894ag3.b(this.a, gq1.a) && this.b == gq1.b && this.c == gq1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hit(result=");
        sb.append(this.a);
        sb.append(", repeats=");
        sb.append(this.b);
        sb.append(", rotate=");
        return PU1.e(sb, this.c, ")");
    }
}
