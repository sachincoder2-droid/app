package defpackage;

import java.net.InetAddress;

/* JADX INFO: renamed from: cx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3498cx1 extends AbstractC4301fx1 {
    public final InetAddress a;

    public C3498cx1(InetAddress inetAddress) {
        this.a = inetAddress;
    }

    public final InetAddress a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3498cx1) && AbstractC2894ag3.b(this.a, ((C3498cx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Joined(groupOwner=" + this.a + ")";
    }
}
