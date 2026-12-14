package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KV1 {
    public final int a;
    public final long b;
    public final String c;
    public final String d;
    public final Long e;
    public final boolean f;

    public /* synthetic */ KV1(int i, long j, String str, String str2, Long l, int i2) {
        this((i2 & 1) != 0 ? 35 : i, (i2 & 2) != 0 ? 4000L : j, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : l, false);
    }

    public static KV1 a(KV1 kv1, long j, Long l, int i) {
        int i2 = kv1.a;
        if ((i & 2) != 0) {
            j = kv1.b;
        }
        long j2 = j;
        String str = kv1.c;
        String str2 = kv1.d;
        boolean z = (i & 32) != 0 ? kv1.f : false;
        kv1.getClass();
        return new KV1(i2, j2, str, str2, l, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KV1)) {
            return false;
        }
        KV1 kv1 = (KV1) obj;
        return this.a == kv1.a && this.b == kv1.b && AbstractC2894ag3.b(this.c, kv1.c) && AbstractC2894ag3.b(this.d, kv1.d) && AbstractC2894ag3.b(this.e, kv1.e) && this.f == kv1.f;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31);
        Long l = this.e;
        return Boolean.hashCode(this.f) + ((iD + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RingOffer(ringSec=");
        sb.append(this.a);
        sb.append(", ttlMs=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", persona=");
        sb.append(this.d);
        sb.append(", stampMs=");
        sb.append(this.e);
        sb.append(", local=");
        return PU1.e(sb, this.f, ")");
    }

    public KV1(int i, long j, String str, String str2, Long l, boolean z) {
        this.a = i;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = l;
        this.f = z;
    }
}
