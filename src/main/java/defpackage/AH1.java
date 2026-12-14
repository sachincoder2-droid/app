package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AH1 extends AbstractC3944ec3 {
    public final String a;
    public final String b;

    public AH1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AH1)) {
            return false;
        }
        AH1 ah1 = (AH1) obj;
        return AbstractC2894ag3.b(this.a, ah1.a) && AbstractC2894ag3.b(this.b, ah1.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomChatRequest(room=");
        sb.append(this.a);
        sb.append(", from=");
        return NK.h(sb, this.b, ")");
    }
}
