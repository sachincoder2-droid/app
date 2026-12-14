package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: jN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5216jN {
    public final Object a;
    public final InterfaceC1453Nz b;
    public final InterfaceC0139Bi0 c;
    public final Object d;
    public final Throwable e;

    public C5216jN(Object obj, InterfaceC1453Nz interfaceC1453Nz, InterfaceC0139Bi0 interfaceC0139Bi0, Object obj2, Throwable th) {
        this.a = obj;
        this.b = interfaceC1453Nz;
        this.c = interfaceC0139Bi0;
        this.d = obj2;
        this.e = th;
    }

    public static C5216jN a(C5216jN c5216jN, InterfaceC1453Nz interfaceC1453Nz, CancellationException cancellationException, int i) {
        Object obj = c5216jN.a;
        if ((i & 2) != 0) {
            interfaceC1453Nz = c5216jN.b;
        }
        InterfaceC1453Nz interfaceC1453Nz2 = interfaceC1453Nz;
        InterfaceC0139Bi0 interfaceC0139Bi0 = c5216jN.c;
        Object obj2 = c5216jN.d;
        Throwable th = cancellationException;
        if ((i & 16) != 0) {
            th = c5216jN.e;
        }
        c5216jN.getClass();
        return new C5216jN(obj, interfaceC1453Nz2, interfaceC0139Bi0, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5216jN)) {
            return false;
        }
        C5216jN c5216jN = (C5216jN) obj;
        return AbstractC2894ag3.b(this.a, c5216jN.a) && AbstractC2894ag3.b(this.b, c5216jN.b) && AbstractC2894ag3.b(this.c, c5216jN.c) && AbstractC2894ag3.b(this.d, c5216jN.d) && AbstractC2894ag3.b(this.e, c5216jN.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC1453Nz interfaceC1453Nz = this.b;
        int iHashCode2 = (iHashCode + (interfaceC1453Nz == null ? 0 : interfaceC1453Nz.hashCode())) * 31;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.c;
        int iHashCode3 = (iHashCode2 + (interfaceC0139Bi0 == null ? 0 : interfaceC0139Bi0.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ C5216jN(Object obj, InterfaceC1453Nz interfaceC1453Nz, InterfaceC0139Bi0 interfaceC0139Bi0, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : interfaceC1453Nz, (i & 4) != 0 ? null : interfaceC0139Bi0, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
