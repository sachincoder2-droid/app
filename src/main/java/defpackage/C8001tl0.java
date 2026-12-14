package defpackage;

/* JADX INFO: renamed from: tl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8001tl0 {
    public final boolean a;
    public final long b;

    public C8001tl0(long j, boolean z) {
        this.a = z;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8001tl0)) {
            return false;
        }
        C8001tl0 c8001tl0 = (C8001tl0) obj;
        return this.a == c8001tl0.a && this.b == c8001tl0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "GiftTurn(task=" + this.a + ", talkMs=" + this.b + ")";
    }
}
