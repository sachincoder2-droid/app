package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: xC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8926xC2 extends AbstractC9028xb3 {
    public final String a;
    public final JSONObject b;
    public final AC2 c;

    public C8926xC2(String str, JSONObject jSONObject, AC2 ac2) {
        this.a = str;
        this.b = jSONObject;
        this.c = ac2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8926xC2)) {
            return false;
        }
        C8926xC2 c8926xC2 = (C8926xC2) obj;
        return AbstractC2894ag3.b(this.a, c8926xC2.a) && AbstractC2894ag3.b(this.b, c8926xC2.b) && AbstractC2894ag3.b(this.c, c8926xC2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Run(name=" + this.a + ", args=" + this.b + ", site=" + this.c + ")";
    }
}
