package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes2.dex */
public final class SW1 {
    public final X2 a;
    public final Proxy b;
    public final InetSocketAddress c;

    public SW1(X2 x2, Proxy proxy, InetSocketAddress inetSocketAddress) {
        this.a = x2;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SW1) {
            SW1 sw1 = (SW1) obj;
            if (AbstractC2894ag3.b(sw1.a, this.a) && AbstractC2894ag3.b(sw1.b, this.b) && AbstractC2894ag3.b(sw1.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.c + '}';
    }
}
