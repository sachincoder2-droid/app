package defpackage;

/* JADX INFO: renamed from: lu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5893lu extends AbstractC6697ou {
    public final C5625ku a;

    public C5893lu(C5625ku c5625ku) {
        this.a = c5625ku;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5893lu) && AbstractC2894ag3.b(this.a, ((C5893lu) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Existing(profile=" + this.a + ")";
    }
}
