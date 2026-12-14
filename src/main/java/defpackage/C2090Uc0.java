package defpackage;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: Uc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2090Uc0 implements X42 {
    public final File a;
    public final int b;
    public final InterfaceC0139Bi0 c;
    public final InterfaceC0139Bi0 d;
    public final InterfaceC0555Fi0 e;
    public final int f;

    public C2090Uc0(File file, int i, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0555Fi0 interfaceC0555Fi0, int i2) {
        this.a = file;
        this.b = i;
        this.c = interfaceC0139Bi0;
        this.d = interfaceC0139Bi1;
        this.e = interfaceC0555Fi0;
        this.f = i2;
    }

    @Override // defpackage.X42
    public final Iterator iterator() {
        return new C1882Sc0(this);
    }
}
