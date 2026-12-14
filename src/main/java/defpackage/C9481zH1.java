package defpackage;

/* JADX INFO: renamed from: zH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9481zH1 extends AbstractC3944ec3 {
    public final C7130qW1 a;

    public C9481zH1(C7130qW1 c7130qW1) {
        this.a = c7130qW1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9481zH1) && AbstractC2894ag3.b(this.a, ((C9481zH1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RoomChatLine(line=" + this.a + ")";
    }
}
