package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: i10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4854i10 implements InterfaceC3992en0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Iterable b;

    public /* synthetic */ C4854i10(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // defpackage.InterfaceC3992en0
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return (String) obj;
            case 1:
                return ((P90) obj).b.a;
            default:
                return ((XS) obj).n;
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
