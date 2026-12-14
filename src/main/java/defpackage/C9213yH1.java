package defpackage;

/* JADX INFO: renamed from: yH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9213yH1 extends AbstractC3944ec3 {
    public final String a;
    public final boolean b;

    public C9213yH1(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9213yH1)) {
            return false;
        }
        C9213yH1 c9213yH1 = (C9213yH1) obj;
        return AbstractC2894ag3.b(this.a, c9213yH1.a) && this.b == c9213yH1.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "RoomChatAnswer(room=" + this.a + ", accept=" + this.b + ")";
    }
}
