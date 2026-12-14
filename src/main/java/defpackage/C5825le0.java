package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: le0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5825le0 implements X42 {
    public final X42 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0139Bi0 c;

    public C5825le0(X42 x42, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        this.a = x42;
        this.b = interfaceC0139Bi0;
        this.c = interfaceC0139Bi1;
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        return new C5557ke0(this);
    }
}
