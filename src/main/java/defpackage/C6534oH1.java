package defpackage;

/* JADX INFO: renamed from: oH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6534oH1 extends AbstractC3944ec3 {
    public final C3971ei0 a;

    public C6534oH1(C3971ei0 c3971ei0) {
        this.a = c3971ei0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6534oH1) && AbstractC2894ag3.b(this.a, ((C6534oH1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FriendAdded(friend=" + this.a + ")";
    }
}
