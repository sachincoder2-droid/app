package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: xd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9035xd0 implements X42 {
    public final X42 a;
    public final boolean b;
    public final InterfaceC0139Bi0 c;

    public C9035xd0(X42 x42, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = x42;
        this.b = z;
        this.c = interfaceC0139Bi0;
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        return new C8767wd0(this);
    }
}
