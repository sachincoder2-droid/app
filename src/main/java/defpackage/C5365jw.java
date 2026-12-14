package defpackage;

/* JADX INFO: renamed from: jw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5365jw extends Hf3 {
    public final Object d;
    public final String e;
    public final KV1 f;

    public C5365jw(Object obj, String str, KV1 kv1) {
        this.d = obj;
        this.e = str;
        this.f = kv1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5365jw)) {
            return false;
        }
        C5365jw c5365jw = (C5365jw) obj;
        return AbstractC2894ag3.b(this.d, c5365jw.d) && AbstractC2894ag3.b(this.e, c5365jw.e) && AbstractC2894ag3.b(this.f, c5365jw.f);
    }

    public final int hashCode() {
        Object obj = this.d;
        return this.f.hashCode() + AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.e, 31);
    }

    public final String toString() {
        return "RingPush(from=" + this.d + ", callId=" + this.e + ", offer=" + this.f + ")";
    }
}
