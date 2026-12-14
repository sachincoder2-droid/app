package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CR0 {
    public final long a;
    public final AbstractC8032tt b;
    public final C6986pz0 c;

    public CR0(long j, EN0 en0, C6986pz0 c6986pz0) {
        this.a = j;
        this.b = en0;
        this.c = c6986pz0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CR0)) {
            return false;
        }
        CR0 cr0 = (CR0) obj;
        return C8427vM.c(this.a, cr0.a) && AbstractC2894ag3.b(this.b, cr0.b) && AbstractC2894ag3.b(this.c, cr0.c);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        C6986pz0 c6986pz0 = this.c;
        return iHashCode + (c6986pz0 == null ? 0 : c6986pz0.hashCode());
    }

    public final String toString() {
        return "Look(accent=" + C8427vM.i(this.a) + ", ground=" + this.b + ", icon=" + this.c + ")";
    }
}
