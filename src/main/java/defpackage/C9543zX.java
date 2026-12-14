package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: zX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9543zX implements InterfaceC5485kN0 {
    public final /* synthetic */ int O;
    public final Object P;
    public final Object Q;

    public /* synthetic */ C9543zX(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        switch (this.O) {
            case 0:
                int i = AbstractC9275yX.a[enumC3077bN0.ordinal()];
                InterfaceC9007xX interfaceC9007xX = (InterfaceC9007xX) this.P;
                switch (i) {
                    case 1:
                        interfaceC9007xX.getClass();
                        break;
                    case 2:
                        interfaceC9007xX.onStart(interfaceC6289nN0);
                        break;
                    case 3:
                        interfaceC9007xX.onResume(interfaceC6289nN0);
                        break;
                    case 4:
                        interfaceC9007xX.getClass();
                        break;
                    case 5:
                        interfaceC9007xX.onStop(interfaceC6289nN0);
                        break;
                    case 6:
                        interfaceC9007xX.getClass();
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC5485kN0 interfaceC5485kN0 = (InterfaceC5485kN0) this.Q;
                if (interfaceC5485kN0 != null) {
                    interfaceC5485kN0.w(interfaceC6289nN0, enumC3077bN0);
                    return;
                }
                return;
            case 1:
                if (enumC3077bN0 == EnumC3077bN0.ON_START) {
                    ((C6825pN0) this.P).f(this);
                    ((U70) this.Q).f();
                    return;
                }
                return;
            default:
                HashMap map = ((C7603sH) this.Q).a;
                List list = (List) map.get(enumC3077bN0);
                Object obj = this.P;
                C7603sH.a(list, interfaceC6289nN0, enumC3077bN0, obj);
                C7603sH.a((List) map.get(EnumC3077bN0.ON_ANY), interfaceC6289nN0, enumC3077bN0, obj);
                return;
        }
    }

    public C9543zX(Object obj) {
        this.O = 2;
        this.P = obj;
        C8139uH c8139uH = C8139uH.c;
        Class<?> cls = obj.getClass();
        C7603sH c7603sH = (C7603sH) c8139uH.a.get(cls);
        this.Q = c7603sH == null ? c8139uH.a(cls, null) : c7603sH;
    }
}
