package defpackage;

/* JADX INFO: renamed from: hi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4775hi0 extends Q93 {
    public final C3971ei0 a;

    public C4775hi0(C3971ei0 c3971ei0) {
        this.a = c3971ei0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4775hi0) && AbstractC2894ag3.b(this.a, ((C4775hi0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "One(friend=" + this.a + ")";
    }
}
