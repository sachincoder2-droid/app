package defpackage;

/* JADX INFO: renamed from: qH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7070qH1 extends AbstractC3944ec3 {
    public final XI1 a;

    public C7070qH1(XI1 xi1) {
        this.a = xi1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7070qH1) && AbstractC2894ag3.b(this.a, ((C7070qH1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FriendRequestIn(from=" + this.a + ")";
    }
}
