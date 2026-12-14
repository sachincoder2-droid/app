package defpackage;

/* JADX INFO: renamed from: uu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8307uu2 extends AbstractC8575vu2 {
    public final C0584Fp1 a;
    public final long b;

    public C8307uu2(C0584Fp1 c0584Fp1, long j) {
        this.a = c0584Fp1;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8307uu2)) {
            return false;
        }
        C8307uu2 c8307uu2 = (C8307uu2) obj;
        return AbstractC2894ag3.b(this.a, c8307uu2.a) && this.b == c8307uu2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WaitingForSender(offer=" + this.a + ", deadlineMs=" + this.b + ")";
    }
}
