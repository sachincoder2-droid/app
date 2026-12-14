package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: h10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4586h10 implements InterfaceC3992en0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Iterable b;

    public /* synthetic */ C4586h10(Iterable iterable, int i) {
        this.a = i;
        this.b = iterable;
    }

    @Override // defpackage.InterfaceC3992en0
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return (String) obj;
            case 1:
                return ((XS) obj).c.P;
            default:
                return Long.valueOf(((IJ2) obj).b);
        }
    }

    @Override // defpackage.InterfaceC3992en0
    public final Iterator b() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.iterator();
    }
}
