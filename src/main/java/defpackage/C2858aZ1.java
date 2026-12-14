package defpackage;

/* JADX INFO: renamed from: aZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2858aZ1 extends AbstractC6379nh3 {
    public final C7409rZ1 a;

    public C2858aZ1(C7409rZ1 c7409rZ1) {
        this.a = c7409rZ1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2858aZ1) && AbstractC2894ag3.b(this.a, ((C2858aZ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FireSoon(task=" + this.a + ")";
    }
}
