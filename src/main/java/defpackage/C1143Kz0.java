package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Kz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1143Kz0 extends AbstractC3776e0 implements InterfaceC1246Lz0 {
    public final InterfaceC1246Lz0 O;
    public final int P;
    public final int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public C1143Kz0(InterfaceC1246Lz0 interfaceC1246Lz0, int i, int i2) {
        this.O = interfaceC1246Lz0;
        this.P = i;
        Hh3.c(i, i2, ((J) interfaceC1246Lz0).d());
        this.Q = i2 - i;
    }

    @Override // defpackage.J
    public final int d() {
        return this.Q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Hh3.a(i, this.Q);
        return this.O.get(this.P + i);
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final List subList(int i, int i2) {
        Hh3.c(i, i2, this.Q);
        int i3 = this.P;
        return new C1143Kz0(this.O, i + i3, i3 + i2);
    }
}
