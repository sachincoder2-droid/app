package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: lX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5793lX0 extends AbstractC6923pj1 {
    public final JSONObject c;

    public C5793lX0(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5793lX0) && AbstractC2894ag3.b(this.c, ((C5793lX0) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Problem(answer=" + this.c + ")";
    }
}
