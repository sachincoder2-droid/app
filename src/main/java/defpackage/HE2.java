package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class HE2 implements X42 {
    public final X42 a;
    public final InterfaceC0139Bi0 b;

    public HE2(X42 x42, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = x42;
        this.b = interfaceC0139Bi0;
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        return new GE2(this);
    }
}
