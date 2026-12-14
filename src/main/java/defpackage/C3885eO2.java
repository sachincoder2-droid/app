package defpackage;

/* JADX INFO: renamed from: eO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3885eO2 {
    public final long a;
    public final long b;

    public C3885eO2(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3885eO2)) {
            return false;
        }
        C3885eO2 c3885eO2 = (C3885eO2) obj;
        return this.a == c3885eO2.a && this.b == c3885eO2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoiceLag(ttsMs=");
        sb.append(this.a);
        sb.append(", fromTextMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
