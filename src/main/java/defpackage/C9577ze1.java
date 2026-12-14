package defpackage;

/* JADX INFO: renamed from: ze1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9577ze1 extends AbstractC0124Be1 {
    public final C0228Ce1 a;

    public C9577ze1(C0228Ce1 c0228Ce1) {
        this.a = c0228Ce1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9577ze1) && AbstractC2894ag3.b(this.a, ((C9577ze1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Kept(result=" + this.a + ")";
    }
}
