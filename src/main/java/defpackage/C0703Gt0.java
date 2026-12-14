package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: Gt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0703Gt0 {
    public final String a;
    public final String b;
    public final JSONObject c;

    public C0703Gt0(String str, String str2, JSONObject jSONObject) {
        this.a = str;
        this.b = str2;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0703Gt0)) {
            return false;
        }
        C0703Gt0 c0703Gt0 = (C0703Gt0) obj;
        return AbstractC2894ag3.b(this.a, c0703Gt0.a) && AbstractC2894ag3.b(this.b, c0703Gt0.b) && AbstractC2894ag3.b(this.c, c0703Gt0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Res(id=" + this.a + ", req=" + this.b + ", body=" + this.c + ")";
    }
}
