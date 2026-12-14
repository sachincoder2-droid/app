package defpackage;

/* JADX INFO: renamed from: nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6429nu extends AbstractC6697ou {
    public final C5625ku a;

    public C6429nu(C5625ku c5625ku) {
        this.a = c5625ku;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6429nu) && AbstractC2894ag3.b(this.a, ((C6429nu) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "New(profile=" + this.a + ")";
    }
}
