package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: mb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6080mb2 implements InterfaceC6884pb2 {
    public final JSONObject a;

    public C6080mb2(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6080mb2) && AbstractC2894ag3.b(this.a, ((C6080mb2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(json=" + this.a + ")";
    }
}
