package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: mh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6108mh0 implements InterfaceC6656oj2 {
    public final InterfaceC6656oj2 O;

    public AbstractC6108mh0(InterfaceC6656oj2 interfaceC6656oj2) {
        this.O = interfaceC6656oj2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.O.close();
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return this.O.f();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.O + ')';
    }
}
