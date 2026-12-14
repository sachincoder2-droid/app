package defpackage;

/* JADX INFO: renamed from: vm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8543vm2 extends AbstractC8811wm2 {
    public final boolean a;
    public final String b;

    public C8543vm2(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8543vm2)) {
            return false;
        }
        C8543vm2 c8543vm2 = (C8543vm2) obj;
        return this.a == c8543vm2.a && AbstractC2894ag3.b(this.b, c8543vm2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Stop(success=" + this.a + ", message=" + this.b + ")";
    }
}
