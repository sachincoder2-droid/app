package defpackage;

/* JADX INFO: renamed from: uA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8114uA2 {
    public static final C8114uA2 c = new C8114uA2(Xa3.m(0), Xa3.m(0));
    public final long a;
    public final long b;

    public C8114uA2(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8114uA2)) {
            return false;
        }
        C8114uA2 c8114uA2 = (C8114uA2) obj;
        return C3298cB2.a(this.a, c8114uA2.a) && C3298cB2.a(this.b, c8114uA2.b);
    }

    public final int hashCode() {
        C3566dB2[] c3566dB2Arr = C3298cB2.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) C3298cB2.d(this.a)) + ", restLine=" + ((Object) C3298cB2.d(this.b)) + ')';
    }
}
