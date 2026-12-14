package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TS {
    public final InterfaceC0035Ai0 a;
    public final InterfaceC2077Tz b;

    public TS(TX0 tx0, C2181Uz c2181Uz) {
        this.a = tx0;
        this.b = c2181Uz;
    }

    public final String toString() {
        InterfaceC2077Tz interfaceC2077Tz = this.b;
        AbstractC0707Gu0.n(interfaceC2077Tz.h().N(TU.P));
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        Qg3.g(16);
        sb.append(Integer.toString(iHashCode, 16));
        sb.append("(currentBounds()=");
        sb.append(this.a.a());
        sb.append(", continuation=");
        sb.append(interfaceC2077Tz);
        sb.append(')');
        return sb.toString();
    }
}
