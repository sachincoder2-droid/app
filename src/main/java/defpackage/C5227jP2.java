package defpackage;

/* JADX INFO: renamed from: jP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5227jP2 {
    public final String a;
    public final String b;

    public C5227jP2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5227jP2)) {
            return false;
        }
        C5227jP2 c5227jP2 = (C5227jP2) obj;
        return AbstractC2894ag3.b(this.a, c5227jP2.a) && AbstractC2894ag3.b(this.b, c5227jP2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoiceReplyOffer(chat=");
        sb.append(this.a);
        sb.append(", language=");
        return NK.h(sb, this.b, ")");
    }
}
