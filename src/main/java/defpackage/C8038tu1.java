package defpackage;

import java.util.List;

/* JADX INFO: renamed from: tu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8038tu1 extends AbstractC2371Wu1 {
    public static final C8038tu1 c = new C8038tu1(0, 2, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        int i = ((C3033bC0) c1961Sw.f(0)).a;
        List list = (List) c1961Sw.f(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            interfaceC5041ii.a(i3, obj);
            interfaceC5041ii.c(i3, obj);
        }
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "effectiveNodeIndex";
        }
        return AbstractC9445z83.a(i, 1) ? "nodes" : super.c(i);
    }
}
