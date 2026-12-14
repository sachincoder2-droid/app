package defpackage;

/* JADX INFO: renamed from: fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4255fm {
    public final long a;
    public final C0674Gm b;
    public final C1086Kl c;

    public C4255fm(long j, C0674Gm c0674Gm, C1086Kl c1086Kl) {
        this.a = j;
        this.b = c0674Gm;
        this.c = c1086Kl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4255fm)) {
            return false;
        }
        C4255fm c4255fm = (C4255fm) obj;
        return this.a == c4255fm.a && this.b.equals(c4255fm.b) && this.c.equals(c4255fm.c);
    }

    public final int hashCode() {
        long j = this.a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
