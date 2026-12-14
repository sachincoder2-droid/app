package defpackage;

import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TZ2 implements InterfaceC8554vp1 {
    public static final /* synthetic */ TZ2 b = new TZ2(0);
    public static final /* synthetic */ TZ2 c = new TZ2(1);
    public final /* synthetic */ int a;

    public /* synthetic */ TZ2(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC8822wp1 interfaceC8822wp1 = (InterfaceC8822wp1) obj2;
                Charset charset = WZ2.f;
                interfaceC8822wp1.a(WZ2.g, entry.getKey());
                interfaceC8822wp1.a(WZ2.h, entry.getValue());
                return;
            case 1:
                throw new C60("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                InterfaceC8822wp1 interfaceC8822wp2 = (InterfaceC8822wp1) obj2;
                interfaceC8822wp2.a(Q43.g, entry2.getKey());
                interfaceC8822wp2.a(Q43.h, entry2.getValue());
                return;
            default:
                throw new C60("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
