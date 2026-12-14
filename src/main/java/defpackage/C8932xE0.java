package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: xE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8932xE0 implements InterfaceC8554vp1 {
    public final /* synthetic */ int a;

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new C60("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
                interfaceC8822wp1.a(CM1.g, entry.getKey());
                interfaceC8822wp1.a(CM1.h, entry.getValue());
                return;
            default:
                throw new C60("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
