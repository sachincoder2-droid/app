package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CH1 extends AbstractC3944ec3 {
    public final String a;
    public final C7397rW1 b;
    public final String c;

    public CH1(String str, C7397rW1 c7397rW1, String str2) {
        this.a = str;
        this.b = c7397rW1;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CH1)) {
            return false;
        }
        CH1 ch1 = (CH1) obj;
        return AbstractC2894ag3.b(this.a, ch1.a) && AbstractC2894ag3.b(this.b, ch1.b) && AbstractC2894ag3.b(this.c, ch1.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomMoved(room=");
        sb.append(this.a);
        sb.append(", move=");
        sb.append(this.b);
        sb.append(", turn=");
        return NK.h(sb, this.c, ")");
    }
}
